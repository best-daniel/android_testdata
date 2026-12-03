package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.logging.Level;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c3e extends r5e {
    public abstract uce a();

    public final void b() {
        uce uceVar = ((dhe) this).a;
        uceVar.getClass();
        uceVar.k = Math.max(300000L, uce.r);
    }

    public final q5e c() {
        URI uri;
        m7e m7eVar;
        String str;
        aqd aqdVar;
        r7e r7eVarC;
        String str2;
        uce uceVarA = a();
        dhe dheVar = (dhe) uceVarA.n.b;
        bie bieVar = dheVar.f;
        ybe ybeVar = dheVar.b;
        int i = dheVar.g;
        int i2 = i - 1;
        aqd aqdVar2 = null;
        if (i == 0) {
            throw null;
        }
        if (i2 != 0) {
            ms4.h("Unknown negotiation type: TLS");
            return null;
        }
        try {
            SSLSocketFactory socketFactory = dheVar.e;
            if (socketFactory == null) {
                socketFactory = SSLContext.getInstance("Default", iie.d.a).getSocketFactory();
                dheVar.e = socketFactory;
            }
            che cheVar = new che(dheVar.c, dheVar.d, socketFactory, bieVar, ybeVar);
            boolean z = b3e.a;
            String str3 = uceVarA.g;
            w6e w6eVar = uceVarA.e;
            if (z) {
                String strJ = "";
                StringBuilder sb = new StringBuilder();
                try {
                    try {
                        r7eVarC = r7e.a(str3);
                    } catch (IllegalArgumentException e) {
                        throw new URISyntaxException(str3, e.getMessage());
                    }
                } catch (URISyntaxException e2) {
                    sb.append(e2.getMessage());
                    r7eVarC = null;
                }
                s6e s6eVarA = r7eVarC != null ? w6eVar.a(r7eVarC.a) : null;
                if (s6eVarA == null && !uce.v.matcher(str3).matches()) {
                    synchronized (w6eVar) {
                        str2 = w6eVar.a;
                    }
                    q7e q7eVar = new q7e(0);
                    Locale locale = Locale.ROOT;
                    q7eVar.a(str2.toLowerCase(locale));
                    q7eVar.f = r7e.f("".toLowerCase(locale), r7e.l);
                    q7eVar.b = r7e.f("/".concat(String.valueOf(str3)), r7e.o);
                    r7eVarC = q7eVar.c();
                    s6eVarA = w6eVar.a(r7eVarC.a);
                }
                if (s6eVarA == null) {
                    if (sb.length() > 0) {
                        String string = sb.toString();
                        strJ = hh3.j(new StringBuilder(string.length() + 3), " (", string, ')');
                    }
                    throw new IllegalArgumentException(oe9.m("Could not find a NameResolverProvider for ", str3, strJ));
                }
                m7eVar = new m7e(2, new oge(r7eVarC), s6eVarA);
            } else {
                String strJ2 = "";
                StringBuilder sb2 = new StringBuilder();
                try {
                    uri = new URI(str3);
                } catch (URISyntaxException e3) {
                    sb2.append(e3.getMessage());
                    uri = null;
                }
                s6e s6eVarA2 = uri != null ? w6eVar.a(uri.getScheme()) : null;
                if (s6eVarA2 == null && !uce.v.matcher(str3).matches()) {
                    synchronized (w6eVar) {
                        str = w6eVar.a;
                    }
                    try {
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 1);
                        sb3.append('/');
                        sb3.append(str3);
                        URI uri2 = new URI(str, "", sb3.toString(), null);
                        s6eVarA2 = w6eVar.a(uri2.getScheme());
                        uri = uri2;
                    } catch (URISyntaxException e4) {
                        s16.t(e4);
                        return null;
                    }
                }
                if (s6eVarA2 == null) {
                    if (sb2.length() > 0) {
                        String string2 = sb2.toString();
                        strJ2 = hh3.j(new StringBuilder(string2.length() + 3), " (", string2, ')');
                    }
                    throw new IllegalArgumentException(oe9.m("Could not find a NameResolverProvider for ", str3, strJ2));
                }
                m7eVar = new m7e(2, new pge(uri), s6eVarA2);
            }
            bie bieVar2 = dhe.h;
            Set setSingleton = Collections.singleton(InetSocketAddress.class);
            if (setSingleton != null && !setSingleton.containsAll(((s6e) m7eVar.c).c())) {
                omc.k("Address types of NameResolver '%s' for '%s' not supported by transport", new Object[]{"dns", (qge) m7eVar.b});
                return null;
            }
            qge qgeVar = (qge) m7eVar.b;
            s6e s6eVar = (s6e) m7eVar.c;
            fae faeVar = new fae();
            jcc jccVar = new jcc(abe.p, 12);
            wae waeVar = abe.r;
            qgeVar.toString();
            ArrayList arrayList = uceVarA.d;
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                arrayList2.add((aqd) obj);
            }
            synchronized (k2e.a()) {
            }
            Method method = uce.w;
            if (method != null) {
                try {
                    Boolean bool = Boolean.TRUE;
                    aqdVar = (aqd) method.invoke(null, bool, bool, Boolean.FALSE, bool);
                } catch (IllegalAccessException e5) {
                    uce.p.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e5);
                    aqdVar = null;
                } catch (InvocationTargetException e6) {
                    uce.p.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e6);
                    aqdVar = null;
                }
            } else {
                aqdVar = null;
            }
            if (aqdVar != null) {
                arrayList2.add(0, aqdVar);
            }
            try {
                aqdVar2 = (aqd) t7e.class.getDeclaredMethod("getClientInterceptor", null).invoke(null, null);
            } catch (ClassNotFoundException e7) {
                uce.p.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e7);
            } catch (IllegalAccessException e8) {
                uce.p.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e8);
            } catch (NoSuchMethodException e9) {
                uce.p.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e9);
            } catch (InvocationTargetException e10) {
                uce.p.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e10);
            }
            if (aqdVar2 != null) {
                arrayList2.add(0, aqdVar2);
            }
            return new wce(new sce(uceVarA, cheVar, qgeVar, s6eVar, faeVar, jccVar, waeVar, arrayList2, lge.a));
        } catch (GeneralSecurityException e11) {
            lb8.p("TLS Provider failure", e11);
            return null;
        }
    }

    public final String toString() {
        m30 m30VarG = fjf.g(this);
        m30VarG.f(a(), "delegate");
        return m30VarG.toString();
    }
}
