package org.cocos2dx.okhttp3.internal.platform;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.cocos2dx.okhttp3.internal.Util;

/* JADX INFO: loaded from: classes.dex */
class c extends Platform {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f3693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f3694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Method f3695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class f3696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class f3697e;

    private static class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f3698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f3699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f3700c;

        a(List list) {
            this.f3698a = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = Util.EMPTY_STRING_ARRAY;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f3699b = true;
                return null;
            }
            if (name.equals("protocols") && objArr.length == 0) {
                return this.f3698a;
            }
            if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof List) {
                    List list = (List) obj2;
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (this.f3698a.contains(list.get(i2))) {
                            String str = (String) list.get(i2);
                            this.f3700c = str;
                            return str;
                        }
                    }
                    String str2 = (String) this.f3698a.get(0);
                    this.f3700c = str2;
                    return str2;
                }
            }
            if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                return method.invoke(this, objArr);
            }
            this.f3700c = (String) objArr[0];
            return null;
        }
    }

    c(Method method, Method method2, Method method3, Class cls, Class cls2) {
        this.f3693a = method;
        this.f3694b = method2;
        this.f3695c = method3;
        this.f3696d = cls;
        this.f3697e = cls2;
    }

    public static Platform a() {
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN");
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
            return new c(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // org.cocos2dx.okhttp3.internal.platform.Platform
    public void afterHandshake(SSLSocket sSLSocket) {
        try {
            this.f3695c.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw Util.assertionError("unable to remove alpn", e2);
        }
    }

    @Override // org.cocos2dx.okhttp3.internal.platform.Platform
    public void configureTlsExtensions(SSLSocket sSLSocket, String str, List list) {
        try {
            this.f3693a.invoke(null, sSLSocket, Proxy.newProxyInstance(Platform.class.getClassLoader(), new Class[]{this.f3696d, this.f3697e}, new a(Platform.alpnProtocolNames(list))));
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw Util.assertionError("unable to set alpn", e2);
        }
    }

    @Override // org.cocos2dx.okhttp3.internal.platform.Platform
    public String getSelectedProtocol(SSLSocket sSLSocket) {
        try {
            a aVar = (a) Proxy.getInvocationHandler(this.f3694b.invoke(null, sSLSocket));
            boolean z2 = aVar.f3699b;
            if (!z2 && aVar.f3700c == null) {
                Platform.get().log(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            }
            if (z2) {
                return null;
            }
            return aVar.f3700c;
        } catch (IllegalAccessException e2) {
            e = e2;
            throw Util.assertionError("unable to get selected protocol", e);
        } catch (InvocationTargetException e3) {
            e = e3;
            throw Util.assertionError("unable to get selected protocol", e);
        }
    }
}
