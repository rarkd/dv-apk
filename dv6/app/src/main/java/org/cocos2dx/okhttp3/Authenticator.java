package org.cocos2dx.okhttp3;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface Authenticator {
    public static final Authenticator NONE = new a();

    class a implements Authenticator {
        a() {
        }

        @Override // org.cocos2dx.okhttp3.Authenticator
        public Request authenticate(Route route, Response response) {
            return null;
        }
    }

    @Nullable
    Request authenticate(@Nullable Route route, Response response);
}
