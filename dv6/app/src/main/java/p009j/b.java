package p009j;

import android.content.res.AssetFileDescriptor;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap f2908a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f2909b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ByteBuffer f2910c = ByteBuffer.allocate(4);

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File f2911a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2912b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f2913c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f2914d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2915e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f2916f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f2917g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f2918h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f2919i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f2920j = -1;

        public a(String str, File file, String str2) {
            this.f2912b = str2;
            this.f2913c = str;
            this.f2911a = file;
        }

        public AssetFileDescriptor a() {
            if (this.f2915e != 0) {
                return null;
            }
            try {
                return new AssetFileDescriptor(ParcelFileDescriptor.open(this.f2911a, 268435456), b(), this.f2919i);
            } catch (FileNotFoundException e2) {
                e2.printStackTrace();
                return null;
            }
        }

        public long b() {
            return this.f2920j;
        }

        public void c(RandomAccessFile randomAccessFile, ByteBuffer byteBuffer) {
            long j2 = this.f2914d;
            try {
                randomAccessFile.seek(j2);
                randomAccessFile.readFully(byteBuffer.array());
                if (byteBuffer.getInt(0) != 67324752) {
                    Log.w("zipro", "didn't find signature at start of lfh");
                    throw new IOException();
                }
                this.f2920j = j2 + 30 + ((long) (byteBuffer.getShort(26) & 65535)) + ((long) (byteBuffer.getShort(28) & 65535));
            } catch (FileNotFoundException e2) {
                e2.printStackTrace();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
    }

    public b(String str) throws IOException {
        a(str);
    }

    private static int c(RandomAccessFile randomAccessFile) {
        return d(randomAccessFile.readInt());
    }

    private static int d(int i2) {
        return ((i2 & 255) << 24) + ((65280 & i2) << 8) + ((16711680 & i2) >>> 8) + ((i2 >>> 24) & 255);
    }

    void a(String str) throws IOException {
        String str2 = str;
        File file = new File(str2);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        long length = randomAccessFile.length();
        if (length < 22) {
            throw new IOException();
        }
        long j2 = 65557 > length ? length : 65557L;
        randomAccessFile.seek(0L);
        int iC = c(randomAccessFile);
        if (iC == 101010256) {
            Log.i("zipro", "Found Zip archive, but it looks empty");
            throw new IOException();
        }
        if (iC != 67324752) {
            Log.v("zipro", "Not a Zip archive");
            throw new IOException();
        }
        randomAccessFile.seek(length - j2);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) j2);
        byte[] bArrArray = byteBufferAllocate.array();
        randomAccessFile.readFully(bArrArray);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        int length2 = bArrArray.length - 22;
        while (length2 >= 0 && (bArrArray[length2] != 80 || byteBufferAllocate.getInt(length2) != 101010256)) {
            length2--;
        }
        if (length2 < 0) {
            Log.d("zipro", "Zip: EOCD not found, " + str2 + " is not zip");
        }
        short s2 = byteBufferAllocate.getShort(length2 + 8);
        long j3 = ((long) byteBufferAllocate.getInt(length2 + 12)) & 4294967295L;
        long j4 = ((long) byteBufferAllocate.getInt(length2 + 16)) & 4294967295L;
        if (j4 + j3 > length) {
            Log.w("zipro", "bad offsets (dir " + j4 + ", size " + j3 + ", eocd " + length2 + ")");
            throw new IOException();
        }
        if (s2 == 0) {
            Log.w("zipro", "empty archive?");
            throw new IOException();
        }
        MappedByteBuffer map = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, j4, j3);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        map.order(byteOrder);
        short s3 = 65535;
        byte[] bArr = new byte[65535];
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(30);
        byteBufferAllocate2.order(byteOrder);
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < s2) {
            if (map.getInt(i4) != 33639248) {
                Log.w("zipro", "Missed a central dir sig (at " + i4 + ")");
                throw new IOException();
            }
            int i5 = map.getShort(i4 + 28) & s3;
            int i6 = map.getShort(i4 + 30) & s3;
            int i7 = map.getShort(i4 + 32) & s3;
            map.position(i4 + 46);
            map.get(bArr, i2, i5);
            map.position(i2);
            String str3 = new String(bArr, i2, i5);
            a aVar = new a(str2, file, str3);
            aVar.f2915e = map.getShort(i4 + 10) & 65535;
            aVar.f2916f = ((long) map.getInt(i4 + 12)) & 4294967295L;
            aVar.f2917g = map.getLong(i4 + 16) & 4294967295L;
            aVar.f2918h = map.getLong(i4 + 20) & 4294967295L;
            aVar.f2919i = map.getLong(i4 + 24) & 4294967295L;
            aVar.f2914d = ((long) map.getInt(i4 + 42)) & 4294967295L;
            byteBufferAllocate2.clear();
            aVar.c(randomAccessFile, byteBufferAllocate2);
            this.f2908a.put(str3, aVar);
            i4 += i5 + 46 + i6 + i7;
            i3++;
            str2 = str;
            file = file;
            i2 = 0;
            s3 = 65535;
        }
    }

    public AssetFileDescriptor b(String str) {
        a aVar = (a) this.f2908a.get(str);
        if (aVar != null) {
            return aVar.a();
        }
        return null;
    }
}
