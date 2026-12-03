package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.security.Provider;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gie extends iie {
    public final Method e;
    public final Method f;
    public final Method g;
    public final Class h;
    public final Class i;

    public gie(Method method, Method method2, Method method3, Class cls, Class cls2, Provider provider) {
        super(provider);
        this.e = method;
        this.f = method2;
        this.g = method3;
        this.h = cls;
        this.i = cls2;
    }

    @Override // defpackage.iie
    public final void a(SSLSocket sSLSocket, String str, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            jie jieVar = (jie) list.get(i);
            if (jieVar != jie.HTTP_1_0) {
                arrayList.add(jieVar.a);
            }
        }
        try {
            this.e.invoke(null, sSLSocket, Proxy.newProxyInstance(iie.class.getClassLoader(), new Class[]{this.h, this.i}, new hie(arrayList)));
        } catch (IllegalAccessException e) {
            oq3.h(e);
        } catch (InvocationTargetException e2) {
            oq3.h(e2);
        }
    }

    @Override // defpackage.iie
    public final String b(SSLSocket sSLSocket) {
        try {
            hie hieVar = (hie) Proxy.getInvocationHandler(this.f.invoke(null, sSLSocket));
            boolean z = hieVar.b;
            if (!z && hieVar.c == null) {
                iie.b.logp(Level.INFO, "io.grpc.okhttp.internal.Platform$JdkWithJettyBootPlatform", "getSelectedProtocol", "ALPN callback dropped: SPDY and HTTP/2 are disabled. Is alpn-boot on the boot class path?");
                return null;
            }
            if (z) {
                return null;
            }
            return hieVar.c;
        } catch (IllegalAccessException unused) {
            lb8.q();
            return null;
        } catch (InvocationTargetException unused2) {
            lb8.q();
            return null;
        }
    }

    @Override // defpackage.iie
    public final int c() {
        return 1;
    }

    @Override // defpackage.iie
    public final void d(SSLSocket sSLSocket) {
        try {
            this.g.invoke(null, sSLSocket);
        } catch (IllegalAccessException unused) {
            lb8.q();
        } catch (InvocationTargetException e) {
            iie.b.logp(Level.FINE, "io.grpc.okhttp.internal.Platform$JdkWithJettyBootPlatform", "afterHandshake", "Failed to remove SSLSocket from Jetty ALPN", (Throwable) e);
        }
    }
}
