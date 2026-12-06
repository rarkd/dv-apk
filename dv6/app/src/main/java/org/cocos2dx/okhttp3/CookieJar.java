package org.cocos2dx.okhttp3;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface CookieJar {
    public static final CookieJar NO_COOKIES = new a();

    class a implements CookieJar {
        a() {
        }

        @Override // org.cocos2dx.okhttp3.CookieJar
        public List loadForRequest(HttpUrl httpUrl) {
            return Collections.emptyList();
        }

        @Override // org.cocos2dx.okhttp3.CookieJar
        public void saveFromResponse(HttpUrl httpUrl, List list) {
        }
    }

    List<Cookie> loadForRequest(HttpUrl httpUrl);

    void saveFromResponse(HttpUrl httpUrl, List<Cookie> list);
}
