package org.cocos2dx.okhttp3.internal.http2;

import java.util.List;
import org.cocos2dx.okio.BufferedSource;

/* JADX INFO: loaded from: classes.dex */
public interface PushObserver {
    public static final PushObserver CANCEL = new a();

    class a implements PushObserver {
        a() {
        }

        @Override // org.cocos2dx.okhttp3.internal.http2.PushObserver
        public boolean onData(int i2, BufferedSource bufferedSource, int i3, boolean z2) {
            bufferedSource.skip(i3);
            return true;
        }

        @Override // org.cocos2dx.okhttp3.internal.http2.PushObserver
        public boolean onHeaders(int i2, List list, boolean z2) {
            return true;
        }

        @Override // org.cocos2dx.okhttp3.internal.http2.PushObserver
        public boolean onRequest(int i2, List list) {
            return true;
        }

        @Override // org.cocos2dx.okhttp3.internal.http2.PushObserver
        public void onReset(int i2, ErrorCode errorCode) {
        }
    }

    boolean onData(int i2, BufferedSource bufferedSource, int i3, boolean z2);

    boolean onHeaders(int i2, List<Header> list, boolean z2);

    boolean onRequest(int i2, List<Header> list);

    void onReset(int i2, ErrorCode errorCode);
}
