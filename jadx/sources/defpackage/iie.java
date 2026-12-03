package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class iie {
    public static final Logger b = Logger.getLogger(iie.class.getName());
    public static final String[] c = {"com.google.android.gms.org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLProvider", "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider", "com.google.android.libraries.stitch.sslguard.SslGuardProvider"};
    public static final iie d;
    public final Provider a;

    static {
        Provider provider;
        Provider provider2;
        iie iieVar;
        int i;
        Provider[] providers = Security.getProviders();
        int length = providers.length;
        int i2 = 0;
        loop0: while (true) {
            if (i2 >= length) {
                provider = null;
                break;
            }
            Provider provider3 = providers[i2];
            String[] strArr = c;
            int length2 = strArr.length;
            for (int i3 = 0; i3 < 5; i3++) {
                String str = strArr[i3];
                if (str.equals(provider3.getClass().getName())) {
                    b.logp(Level.FINE, "io.grpc.okhttp.internal.Platform", "getAndroidSecurityProvider", "Found registered provider {0}", str);
                    provider = provider3;
                    break loop0;
                }
            }
            i2++;
        }
        if (provider != null) {
            int i4 = 3;
            s4e s4eVar = new s4e(3, null, "setUseSessionTickets", new Class[]{Boolean.TYPE});
            s4e s4eVar2 = new s4e(3, null, "setHostname", new Class[]{String.class});
            s4e s4eVar3 = new s4e(3, byte[].class, "getAlpnSelectedProtocol", new Class[0]);
            s4e s4eVar4 = new s4e(3, null, "setAlpnProtocols", new Class[]{byte[].class});
            try {
                Class<?> cls = Class.forName("android.net.TrafficStats");
                cls.getMethod("tagSocket", Socket.class);
                cls.getMethod("untagSocket", Socket.class);
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
            }
            if (!provider.getName().equals("GmsCore_OpenSSL") && !provider.getName().equals("Conscrypt") && !provider.getName().equals("Ssl_Guard")) {
                try {
                    iie.class.getClassLoader().loadClass("android.net.Network");
                } catch (ClassNotFoundException e) {
                    b.logp(Level.FINE, "io.grpc.okhttp.internal.Platform", "isAtLeastAndroid5", "Can't find class", (Throwable) e);
                    try {
                        iie.class.getClassLoader().loadClass("android.app.ActivityOptions");
                        i4 = 2;
                    } catch (ClassNotFoundException e2) {
                        b.logp(Level.FINE, "io.grpc.okhttp.internal.Platform", "isAtLeastAndroid41", "Can't find class", (Throwable) e2);
                    }
                    i = i4;
                }
            }
            i = 1;
            iieVar = new eie(s4eVar, s4eVar2, s4eVar3, s4eVar4, provider, i);
        } else {
            try {
                Provider provider4 = SSLContext.getDefault().getProvider();
                try {
                    try {
                        SSLContext sSLContext = SSLContext.getInstance("TLS", provider4);
                        sSLContext.init(null, null, null);
                        SSLEngine.class.getMethod("getApplicationProtocol", null).invoke(sSLContext.createSSLEngine(), null);
                        iieVar = new fie(provider4, SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", null));
                    } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException unused2) {
                        Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN");
                        StringBuilder sb = new StringBuilder(36);
                        sb.append("org.eclipse.jetty.alpn.ALPN");
                        sb.append("$Provider");
                        Class<?> cls3 = Class.forName(sb.toString());
                        StringBuilder sb2 = new StringBuilder(42);
                        sb2.append("org.eclipse.jetty.alpn.ALPN");
                        sb2.append("$ClientProvider");
                        Class<?> cls4 = Class.forName(sb2.toString());
                        StringBuilder sb3 = new StringBuilder(42);
                        sb3.append("org.eclipse.jetty.alpn.ALPN");
                        sb3.append("$ServerProvider");
                        try {
                            iieVar = new gie(cls2.getMethod("put", SSLSocket.class, cls3), cls2.getMethod("get", SSLSocket.class), cls2.getMethod("remove", SSLSocket.class), cls4, Class.forName(sb3.toString()), provider4);
                        } catch (ClassNotFoundException | NoSuchMethodException unused3) {
                            provider2 = provider4;
                            iieVar = new iie(provider2);
                        }
                    }
                } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                    provider2 = provider4;
                    iieVar = new iie(provider2);
                }
            } catch (NoSuchAlgorithmException e3) {
                ms4.l(e3);
                return;
            }
        }
        d = iieVar;
    }

    public iie(Provider provider) {
        this.a = provider;
    }

    public static byte[] e(List list) {
        z11 z11Var = new z11();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            jie jieVar = (jie) list.get(i);
            if (jieVar != jie.HTTP_1_0) {
                z11Var.z0(jieVar.a.length());
                z11Var.G0(jieVar.a);
            }
        }
        return z11Var.J(z11Var.b);
    }

    public String b(SSLSocket sSLSocket) {
        return null;
    }

    public int c() {
        return 3;
    }

    public void d(SSLSocket sSLSocket) {
    }

    public void a(SSLSocket sSLSocket, String str, List list) {
    }
}
