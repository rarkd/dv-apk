package org.cocos2dx.okhttp3.internal.cache;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import org.cocos2dx.okhttp3.internal.Util;
import org.cocos2dx.okhttp3.internal.io.FileSystem;
import org.cocos2dx.okhttp3.internal.platform.Platform;
import org.cocos2dx.okio.BufferedSink;
import org.cocos2dx.okio.BufferedSource;
import org.cocos2dx.okio.Okio;
import org.cocos2dx.okio.Sink;
import org.cocos2dx.okio.Source;

/* JADX INFO: loaded from: classes.dex */
public final class DiskLruCache implements Closeable, Flushable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final long ANY_SEQUENCE_NUMBER = -1;
    private static final String CLEAN = "CLEAN";
    private static final String DIRTY = "DIRTY";
    static final String JOURNAL_FILE = "journal";
    static final String JOURNAL_FILE_BACKUP = "journal.bkp";
    static final String JOURNAL_FILE_TEMP = "journal.tmp";
    static final Pattern LEGAL_KEY_PATTERN = Pattern.compile("[a-z0-9_-]{1,120}");
    static final String MAGIC = "libcore.io.DiskLruCache";
    private static final String READ = "READ";
    private static final String REMOVE = "REMOVE";
    static final String VERSION_1 = "1";
    private final int appVersion;
    boolean closed;
    final File directory;
    private final Executor executor;
    final FileSystem fileSystem;
    boolean hasJournalErrors;
    boolean initialized;
    private final File journalFile;
    private final File journalFileBackup;
    private final File journalFileTmp;
    BufferedSink journalWriter;
    private long maxSize;
    boolean mostRecentRebuildFailed;
    boolean mostRecentTrimFailed;
    int redundantOpCount;
    final int valueCount;
    private long size = 0;
    final LinkedHashMap<String, d> lruEntries = new LinkedHashMap<>(0, 0.75f, true);
    private long nextSequenceNumber = 0;
    private final Runnable cleanupRunnable = new a();

    public final class Editor {
        private boolean done;
        final d entry;
        final boolean[] written;

        class a extends org.cocos2dx.okhttp3.internal.cache.a {
            a(Sink sink) {
                super(sink);
            }

            @Override // org.cocos2dx.okhttp3.internal.cache.a
            protected void a(IOException iOException) {
                synchronized (DiskLruCache.this) {
                    Editor.this.detach();
                }
            }
        }

        Editor(d dVar) {
            this.entry = dVar;
            this.written = dVar.f3559e ? null : new boolean[DiskLruCache.this.valueCount];
        }

        public void abort() {
            synchronized (DiskLruCache.this) {
                try {
                    if (this.done) {
                        throw new IllegalStateException();
                    }
                    if (this.entry.f3560f == this) {
                        DiskLruCache.this.completeEdit(this, DiskLruCache.$assertionsDisabled);
                    }
                    this.done = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void abortUnlessCommitted() {
            synchronized (DiskLruCache.this) {
                if (!this.done && this.entry.f3560f == this) {
                    try {
                        DiskLruCache.this.completeEdit(this, DiskLruCache.$assertionsDisabled);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        public void commit() {
            synchronized (DiskLruCache.this) {
                try {
                    if (this.done) {
                        throw new IllegalStateException();
                    }
                    if (this.entry.f3560f == this) {
                        DiskLruCache.this.completeEdit(this, true);
                    }
                    this.done = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void detach() {
            if (this.entry.f3560f != this) {
                return;
            }
            int i2 = 0;
            while (true) {
                DiskLruCache diskLruCache = DiskLruCache.this;
                if (i2 >= diskLruCache.valueCount) {
                    this.entry.f3560f = null;
                    return;
                } else {
                    try {
                        diskLruCache.fileSystem.delete(this.entry.f3558d[i2]);
                    } catch (IOException unused) {
                    }
                    i2++;
                }
            }
        }

        public Sink newSink(int i2) {
            synchronized (DiskLruCache.this) {
                try {
                    if (this.done) {
                        throw new IllegalStateException();
                    }
                    d dVar = this.entry;
                    if (dVar.f3560f != this) {
                        return Okio.blackhole();
                    }
                    if (!dVar.f3559e) {
                        this.written[i2] = true;
                    }
                    try {
                        return new a(DiskLruCache.this.fileSystem.sink(dVar.f3558d[i2]));
                    } catch (FileNotFoundException unused) {
                        return Okio.blackhole();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public Source newSource(int i2) {
            synchronized (DiskLruCache.this) {
                try {
                    if (this.done) {
                        throw new IllegalStateException();
                    }
                    d dVar = this.entry;
                    if (!dVar.f3559e || dVar.f3560f != this) {
                        return null;
                    }
                    try {
                        return DiskLruCache.this.fileSystem.source(dVar.f3557c[i2]);
                    } catch (FileNotFoundException unused) {
                        return null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final class Snapshot implements Closeable {
        private final String key;
        private final long[] lengths;
        private final long sequenceNumber;
        private final Source[] sources;

        Snapshot(String str, long j2, Source[] sourceArr, long[] jArr) {
            this.key = str;
            this.sequenceNumber = j2;
            this.sources = sourceArr;
            this.lengths = jArr;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (Source source : this.sources) {
                Util.closeQuietly(source);
            }
        }

        @Nullable
        public Editor edit() {
            return DiskLruCache.this.edit(this.key, this.sequenceNumber);
        }

        public long getLength(int i2) {
            return this.lengths[i2];
        }

        public Source getSource(int i2) {
            return this.sources[i2];
        }

        public String key() {
            return this.key;
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (DiskLruCache.this) {
                DiskLruCache diskLruCache = DiskLruCache.this;
                if ((!diskLruCache.initialized) || diskLruCache.closed) {
                    return;
                }
                try {
                    diskLruCache.trimToSize();
                } catch (IOException unused) {
                    DiskLruCache.this.mostRecentTrimFailed = true;
                }
                try {
                    if (DiskLruCache.this.journalRebuildRequired()) {
                        DiskLruCache.this.rebuildJournal();
                        DiskLruCache.this.redundantOpCount = 0;
                    }
                } catch (IOException unused2) {
                    DiskLruCache diskLruCache2 = DiskLruCache.this;
                    diskLruCache2.mostRecentRebuildFailed = true;
                    diskLruCache2.journalWriter = Okio.buffer(Okio.blackhole());
                }
            }
        }
    }

    class b extends org.cocos2dx.okhttp3.internal.cache.a {
        b(Sink sink) {
            super(sink);
        }

        @Override // org.cocos2dx.okhttp3.internal.cache.a
        protected void a(IOException iOException) {
            DiskLruCache.this.hasJournalErrors = true;
        }
    }

    class c implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator f3551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Snapshot f3552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Snapshot f3553c;

        c() {
            this.f3551a = new ArrayList(DiskLruCache.this.lruEntries.values()).iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Snapshot next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Snapshot snapshot = this.f3552b;
            this.f3553c = snapshot;
            this.f3552b = null;
            return snapshot;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Snapshot snapshotC;
            if (this.f3552b != null) {
                return true;
            }
            synchronized (DiskLruCache.this) {
                try {
                    if (DiskLruCache.this.closed) {
                        return DiskLruCache.$assertionsDisabled;
                    }
                    while (this.f3551a.hasNext()) {
                        d dVar = (d) this.f3551a.next();
                        if (dVar.f3559e && (snapshotC = dVar.c()) != null) {
                            this.f3552b = snapshotC;
                            return true;
                        }
                    }
                    return DiskLruCache.$assertionsDisabled;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            Snapshot snapshot = this.f3553c;
            if (snapshot == null) {
                throw new IllegalStateException("remove() before next()");
            }
            try {
                DiskLruCache.this.remove(snapshot.key);
            } catch (IOException unused) {
            } finally {
                this.f3553c = null;
            }
        }
    }

    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f3555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long[] f3556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final File[] f3557c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final File[] f3558d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f3559e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Editor f3560f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f3561g;

        d(String str) {
            this.f3555a = str;
            int i2 = DiskLruCache.this.valueCount;
            this.f3556b = new long[i2];
            this.f3557c = new File[i2];
            this.f3558d = new File[i2];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i3 = 0; i3 < DiskLruCache.this.valueCount; i3++) {
                sb.append(i3);
                this.f3557c[i3] = new File(DiskLruCache.this.directory, sb.toString());
                sb.append(".tmp");
                this.f3558d[i3] = new File(DiskLruCache.this.directory, sb.toString());
                sb.setLength(length);
            }
        }

        private IOException a(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        void b(String[] strArr) throws IOException {
            if (strArr.length != DiskLruCache.this.valueCount) {
                throw a(strArr);
            }
            for (int i2 = 0; i2 < strArr.length; i2++) {
                try {
                    this.f3556b[i2] = Long.parseLong(strArr[i2]);
                } catch (NumberFormatException unused) {
                    throw a(strArr);
                }
            }
        }

        Snapshot c() {
            DiskLruCache diskLruCache;
            Source source;
            if (!Thread.holdsLock(DiskLruCache.this)) {
                throw new AssertionError();
            }
            Source[] sourceArr = new Source[DiskLruCache.this.valueCount];
            long[] jArr = (long[]) this.f3556b.clone();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                try {
                    DiskLruCache diskLruCache2 = DiskLruCache.this;
                    if (i3 >= diskLruCache2.valueCount) {
                        return diskLruCache2.new Snapshot(this.f3555a, this.f3561g, sourceArr, jArr);
                    }
                    sourceArr[i3] = diskLruCache2.fileSystem.source(this.f3557c[i3]);
                    i3++;
                } catch (FileNotFoundException unused) {
                    while (true) {
                        diskLruCache = DiskLruCache.this;
                        if (i2 >= diskLruCache.valueCount || (source = sourceArr[i2]) == null) {
                            break;
                        }
                        Util.closeQuietly(source);
                        i2++;
                    }
                    try {
                        diskLruCache.removeEntry(this);
                        return null;
                    } catch (IOException unused2) {
                        return null;
                    }
                }
            }
        }

        void d(BufferedSink bufferedSink) {
            for (long j2 : this.f3556b) {
                bufferedSink.writeByte(32).writeDecimalLong(j2);
            }
        }
    }

    DiskLruCache(FileSystem fileSystem, File file, int i2, int i3, long j2, Executor executor) {
        this.fileSystem = fileSystem;
        this.directory = file;
        this.appVersion = i2;
        this.journalFile = new File(file, JOURNAL_FILE);
        this.journalFileTmp = new File(file, JOURNAL_FILE_TEMP);
        this.journalFileBackup = new File(file, JOURNAL_FILE_BACKUP);
        this.valueCount = i3;
        this.maxSize = j2;
        this.executor = executor;
    }

    private synchronized void checkNotClosed() {
        if (isClosed()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public static DiskLruCache create(FileSystem fileSystem, File file, int i2, int i3, long j2) {
        if (j2 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i3 > 0) {
            return new DiskLruCache(fileSystem, file, i2, i3, j2, new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Util.threadFactory("OkHttp DiskLruCache", true)));
        }
        throw new IllegalArgumentException("valueCount <= 0");
    }

    private BufferedSink newJournalWriter() {
        return Okio.buffer(new b(this.fileSystem.appendingSink(this.journalFile)));
    }

    private void processJournal() {
        this.fileSystem.delete(this.journalFileTmp);
        Iterator<d> it = this.lruEntries.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i2 = 0;
            if (next.f3560f == null) {
                while (i2 < this.valueCount) {
                    this.size += next.f3556b[i2];
                    i2++;
                }
            } else {
                next.f3560f = null;
                while (i2 < this.valueCount) {
                    this.fileSystem.delete(next.f3557c[i2]);
                    this.fileSystem.delete(next.f3558d[i2]);
                    i2++;
                }
                it.remove();
            }
        }
    }

    private void readJournal() {
        BufferedSource bufferedSourceBuffer = Okio.buffer(this.fileSystem.source(this.journalFile));
        try {
            String utf8LineStrict = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict2 = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict3 = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict4 = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict5 = bufferedSourceBuffer.readUtf8LineStrict();
            if (!MAGIC.equals(utf8LineStrict) || !VERSION_1.equals(utf8LineStrict2) || !Integer.toString(this.appVersion).equals(utf8LineStrict3) || !Integer.toString(this.valueCount).equals(utf8LineStrict4) || !"".equals(utf8LineStrict5)) {
                throw new IOException("unexpected journal header: [" + utf8LineStrict + ", " + utf8LineStrict2 + ", " + utf8LineStrict4 + ", " + utf8LineStrict5 + "]");
            }
            int i2 = 0;
            while (true) {
                try {
                    readJournalLine(bufferedSourceBuffer.readUtf8LineStrict());
                    i2++;
                } catch (EOFException unused) {
                    this.redundantOpCount = i2 - this.lruEntries.size();
                    if (bufferedSourceBuffer.exhausted()) {
                        this.journalWriter = newJournalWriter();
                    } else {
                        rebuildJournal();
                    }
                    Util.closeQuietly(bufferedSourceBuffer);
                    return;
                }
            }
        } catch (Throwable th) {
            Util.closeQuietly(bufferedSourceBuffer);
            throw th;
        }
    }

    private void readJournalLine(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i2 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i2);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i2);
            if (iIndexOf == 6 && str.startsWith(REMOVE)) {
                this.lruEntries.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i2, iIndexOf2);
        }
        d dVar = this.lruEntries.get(strSubstring);
        if (dVar == null) {
            dVar = new d(strSubstring);
            this.lruEntries.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith(CLEAN)) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f3559e = true;
            dVar.f3560f = null;
            dVar.b(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith(DIRTY)) {
            dVar.f3560f = new Editor(dVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith(READ)) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    private void validateKey(String str) {
        if (LEGAL_KEY_PATTERN.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.initialized && !this.closed) {
                for (d dVar : (d[]) this.lruEntries.values().toArray(new d[this.lruEntries.size()])) {
                    Editor editor = dVar.f3560f;
                    if (editor != null) {
                        editor.abort();
                    }
                }
                trimToSize();
                this.journalWriter.close();
                this.journalWriter = null;
                this.closed = true;
                return;
            }
            this.closed = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void completeEdit(Editor editor, boolean z2) {
        d dVar = editor.entry;
        if (dVar.f3560f != editor) {
            throw new IllegalStateException();
        }
        if (z2 && !dVar.f3559e) {
            for (int i2 = 0; i2 < this.valueCount; i2++) {
                if (!editor.written[i2]) {
                    editor.abort();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                }
                if (!this.fileSystem.exists(dVar.f3558d[i2])) {
                    editor.abort();
                    return;
                }
            }
        }
        for (int i3 = 0; i3 < this.valueCount; i3++) {
            File file = dVar.f3558d[i3];
            if (!z2) {
                this.fileSystem.delete(file);
            } else if (this.fileSystem.exists(file)) {
                File file2 = dVar.f3557c[i3];
                this.fileSystem.rename(file, file2);
                long j2 = dVar.f3556b[i3];
                long size = this.fileSystem.size(file2);
                dVar.f3556b[i3] = size;
                this.size = (this.size - j2) + size;
            }
        }
        this.redundantOpCount++;
        dVar.f3560f = null;
        if (dVar.f3559e || z2) {
            dVar.f3559e = true;
            this.journalWriter.writeUtf8(CLEAN).writeByte(32);
            this.journalWriter.writeUtf8(dVar.f3555a);
            dVar.d(this.journalWriter);
            this.journalWriter.writeByte(10);
            if (z2) {
                long j3 = this.nextSequenceNumber;
                this.nextSequenceNumber = 1 + j3;
                dVar.f3561g = j3;
            }
        } else {
            this.lruEntries.remove(dVar.f3555a);
            this.journalWriter.writeUtf8(REMOVE).writeByte(32);
            this.journalWriter.writeUtf8(dVar.f3555a);
            this.journalWriter.writeByte(10);
        }
        this.journalWriter.flush();
        if (this.size > this.maxSize || journalRebuildRequired()) {
            this.executor.execute(this.cleanupRunnable);
        }
    }

    public void delete() {
        close();
        this.fileSystem.deleteContents(this.directory);
    }

    @Nullable
    public Editor edit(String str) {
        return edit(str, ANY_SEQUENCE_NUMBER);
    }

    public synchronized void evictAll() {
        try {
            initialize();
            for (d dVar : (d[]) this.lruEntries.values().toArray(new d[this.lruEntries.size()])) {
                removeEntry(dVar);
            }
            this.mostRecentTrimFailed = $assertionsDisabled;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.initialized) {
            checkNotClosed();
            trimToSize();
            this.journalWriter.flush();
        }
    }

    public synchronized Snapshot get(String str) {
        initialize();
        checkNotClosed();
        validateKey(str);
        d dVar = this.lruEntries.get(str);
        if (dVar != null && dVar.f3559e) {
            Snapshot snapshotC = dVar.c();
            if (snapshotC == null) {
                return null;
            }
            this.redundantOpCount++;
            this.journalWriter.writeUtf8(READ).writeByte(32).writeUtf8(str).writeByte(10);
            if (journalRebuildRequired()) {
                this.executor.execute(this.cleanupRunnable);
            }
            return snapshotC;
        }
        return null;
    }

    public File getDirectory() {
        return this.directory;
    }

    public synchronized long getMaxSize() {
        return this.maxSize;
    }

    public synchronized void initialize() {
        try {
            if (this.initialized) {
                return;
            }
            if (this.fileSystem.exists(this.journalFileBackup)) {
                if (this.fileSystem.exists(this.journalFile)) {
                    this.fileSystem.delete(this.journalFileBackup);
                } else {
                    this.fileSystem.rename(this.journalFileBackup, this.journalFile);
                }
            }
            if (this.fileSystem.exists(this.journalFile)) {
                try {
                    readJournal();
                    processJournal();
                    this.initialized = true;
                    return;
                } catch (IOException e2) {
                    Platform.get().log(5, "DiskLruCache " + this.directory + " is corrupt: " + e2.getMessage() + ", removing", e2);
                    try {
                        delete();
                        this.closed = $assertionsDisabled;
                        rebuildJournal();
                        this.initialized = true;
                    } catch (Throwable th) {
                        this.closed = $assertionsDisabled;
                        throw th;
                    }
                }
            }
            rebuildJournal();
            this.initialized = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized boolean isClosed() {
        return this.closed;
    }

    boolean journalRebuildRequired() {
        int i2 = this.redundantOpCount;
        if (i2 < 2000 || i2 < this.lruEntries.size()) {
            return $assertionsDisabled;
        }
        return true;
    }

    synchronized void rebuildJournal() {
        try {
            BufferedSink bufferedSink = this.journalWriter;
            if (bufferedSink != null) {
                bufferedSink.close();
            }
            BufferedSink bufferedSinkBuffer = Okio.buffer(this.fileSystem.sink(this.journalFileTmp));
            try {
                bufferedSinkBuffer.writeUtf8(MAGIC).writeByte(10);
                bufferedSinkBuffer.writeUtf8(VERSION_1).writeByte(10);
                bufferedSinkBuffer.writeDecimalLong(this.appVersion).writeByte(10);
                bufferedSinkBuffer.writeDecimalLong(this.valueCount).writeByte(10);
                bufferedSinkBuffer.writeByte(10);
                for (d dVar : this.lruEntries.values()) {
                    if (dVar.f3560f != null) {
                        bufferedSinkBuffer.writeUtf8(DIRTY).writeByte(32);
                        bufferedSinkBuffer.writeUtf8(dVar.f3555a);
                        bufferedSinkBuffer.writeByte(10);
                    } else {
                        bufferedSinkBuffer.writeUtf8(CLEAN).writeByte(32);
                        bufferedSinkBuffer.writeUtf8(dVar.f3555a);
                        dVar.d(bufferedSinkBuffer);
                        bufferedSinkBuffer.writeByte(10);
                    }
                }
                bufferedSinkBuffer.close();
                if (this.fileSystem.exists(this.journalFile)) {
                    this.fileSystem.rename(this.journalFile, this.journalFileBackup);
                }
                this.fileSystem.rename(this.journalFileTmp, this.journalFile);
                this.fileSystem.delete(this.journalFileBackup);
                this.journalWriter = newJournalWriter();
                this.hasJournalErrors = $assertionsDisabled;
                this.mostRecentRebuildFailed = $assertionsDisabled;
            } catch (Throwable th) {
                bufferedSinkBuffer.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized boolean remove(String str) {
        initialize();
        checkNotClosed();
        validateKey(str);
        d dVar = this.lruEntries.get(str);
        if (dVar == null) {
            return $assertionsDisabled;
        }
        boolean zRemoveEntry = removeEntry(dVar);
        if (zRemoveEntry && this.size <= this.maxSize) {
            this.mostRecentTrimFailed = $assertionsDisabled;
        }
        return zRemoveEntry;
    }

    boolean removeEntry(d dVar) {
        Editor editor = dVar.f3560f;
        if (editor != null) {
            editor.detach();
        }
        for (int i2 = 0; i2 < this.valueCount; i2++) {
            this.fileSystem.delete(dVar.f3557c[i2]);
            long j2 = this.size;
            long[] jArr = dVar.f3556b;
            this.size = j2 - jArr[i2];
            jArr[i2] = 0;
        }
        this.redundantOpCount++;
        this.journalWriter.writeUtf8(REMOVE).writeByte(32).writeUtf8(dVar.f3555a).writeByte(10);
        this.lruEntries.remove(dVar.f3555a);
        if (journalRebuildRequired()) {
            this.executor.execute(this.cleanupRunnable);
        }
        return true;
    }

    public synchronized void setMaxSize(long j2) {
        this.maxSize = j2;
        if (this.initialized) {
            this.executor.execute(this.cleanupRunnable);
        }
    }

    public synchronized long size() {
        initialize();
        return this.size;
    }

    public synchronized Iterator<Snapshot> snapshots() {
        initialize();
        return new c();
    }

    void trimToSize() {
        while (this.size > this.maxSize) {
            removeEntry(this.lruEntries.values().iterator().next());
        }
        this.mostRecentTrimFailed = $assertionsDisabled;
    }

    synchronized Editor edit(String str, long j2) {
        initialize();
        checkNotClosed();
        validateKey(str);
        d dVar = this.lruEntries.get(str);
        if (j2 != ANY_SEQUENCE_NUMBER && (dVar == null || dVar.f3561g != j2)) {
            return null;
        }
        if (dVar != null && dVar.f3560f != null) {
            return null;
        }
        if (!this.mostRecentTrimFailed && !this.mostRecentRebuildFailed) {
            this.journalWriter.writeUtf8(DIRTY).writeByte(32).writeUtf8(str).writeByte(10);
            this.journalWriter.flush();
            if (this.hasJournalErrors) {
                return null;
            }
            if (dVar == null) {
                dVar = new d(str);
                this.lruEntries.put(str, dVar);
            }
            Editor editor = new Editor(dVar);
            dVar.f3560f = editor;
            return editor;
        }
        this.executor.execute(this.cleanupRunnable);
        return null;
    }
}
