package defpackage;

import com.google.common.base.VerifyException;
import java.io.IOException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dae extends r6e {
    public static final Logger r = Logger.getLogger(dae.class.getName());
    public static final Set s = Collections.unmodifiableSet(new HashSet(Arrays.asList("clientLanguage", "percentage", "clientHostname", "serviceConfig")));
    public static final boolean t;
    public static final boolean u;
    public static final boolean v;
    public static String w;
    public final fee b;
    public final Random c = new Random();
    public final AtomicReference d = new AtomicReference();
    public final String e;
    public final String f;
    public final int g;
    public final lde h;
    public final long i;
    public final n7e j;
    public final pfe k;
    public final qmb l;
    public boolean m;
    public boolean n;
    public Executor o;
    public boolean p;
    public h6e q;

    static {
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");
        t = Boolean.parseBoolean(property);
        u = Boolean.parseBoolean(property2);
        v = Boolean.parseBoolean(property3);
        try {
            try {
                try {
                    if (Class.forName("io.grpc.internal.JndiResourceResolverFactory", true, dae.class.getClassLoader()).asSubclass(cae.class).getConstructor(null).newInstance(null) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (Exception e) {
                    r.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Can't construct JndiResourceResolverFactory, skipping.", (Throwable) e);
                }
            } catch (Exception e2) {
                r.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Can't find JndiResourceResolverFactory ctor, skipping.", (Throwable) e2);
            }
        } catch (ClassCastException e3) {
            r.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Unable to cast JndiResourceResolverFactory, skipping.", (Throwable) e3);
        } catch (ClassNotFoundException e4) {
            r.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Unable to find JndiResourceResolverFactory, skipping.", (Throwable) e4);
        }
    }

    public dae(String str, e6e e6eVar, zfe zfeVar, qmb qmbVar, boolean z) {
        long nanos;
        crf.l(e6eVar, "args");
        crf.l(str, "name");
        URI uriCreate = URI.create("//".concat(str));
        crf.h(uriCreate.getHost() != null, "Invalid DNS name: %s", str);
        String authority = uriCreate.getAuthority();
        if (authority == null) {
            s16.u(l5f.c("nameUri (%s) doesn't have an authority", uriCreate));
            throw null;
        }
        this.e = authority;
        this.f = uriCreate.getHost();
        if (uriCreate.getPort() == -1) {
            this.g = e6eVar.a;
        } else {
            this.g = uriCreate.getPort();
        }
        fee feeVar = e6eVar.b;
        crf.l(feeVar, "proxyDetector");
        this.b = feeVar;
        Executor executor = e6eVar.g;
        if (executor != null) {
            ss3 ss3Var = new ss3();
            crf.l(executor, "object");
            ss3Var.a = executor;
            this.h = ss3Var;
        } else {
            this.h = new jcc(zfeVar, 12);
        }
        if (z) {
            nanos = 30000000000L;
        } else {
            String property = System.getProperty("networkaddress.cache.ttl");
            nanos = 30;
            if (property != null) {
                try {
                    nanos = Long.parseLong(property);
                } catch (NumberFormatException unused) {
                    r.logp(Level.WARNING, "io.grpc.internal.DnsNameResolver", "getNetworkAddressCacheTtlNanos", "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
                }
            }
            if (nanos > 0) {
                nanos = TimeUnit.SECONDS.toNanos(nanos);
            }
        }
        this.i = nanos;
        this.l = qmbVar;
        n7e n7eVar = e6eVar.c;
        crf.l(n7eVar, "syncContext");
        this.j = n7eVar;
        pfe pfeVar = e6eVar.d;
        crf.l(pfeVar, "serviceConfigParser");
        this.k = pfeVar;
    }

    @Override // defpackage.r6e
    public final String a() {
        return this.e;
    }

    @Override // defpackage.r6e
    public final void b(h6e h6eVar) {
        crf.o("already started", this.q == null);
        this.o = (Executor) this.h.zza();
        this.q = h6eVar;
        g();
    }

    @Override // defpackage.r6e
    public final void c() {
        if (this.n) {
            return;
        }
        this.n = true;
        Executor executor = this.o;
        if (executor != null) {
            this.h.zzb(executor);
            this.o = null;
        }
    }

    @Override // defpackage.r6e
    public final void d() {
        crf.o("not started", this.q != null);
        g();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01f1 A[Catch: RuntimeException -> 0x01d5, TryCatch #1 {RuntimeException -> 0x01d5, blocks: (B:93:0x01c9, B:99:0x01d9, B:101:0x01e1, B:103:0x01e7, B:104:0x01eb, B:106:0x01f1, B:108:0x01fd, B:114:0x020b, B:115:0x021a), top: B:204:0x01c9 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0203  */
    /* JADX WARN: Code duplicated, block: B:200:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:227:0x020b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x01ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x01fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:? A[LOOP:8: B:104:0x01eb->B:245:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b8 A[Catch: RuntimeException -> 0x0180, TRY_LEAVE, TryCatch #6 {RuntimeException -> 0x0180, blocks: (B:67:0x015c, B:68:0x0164, B:70:0x016a, B:73:0x0185, B:75:0x018d, B:77:0x0193, B:78:0x0197, B:80:0x019d, B:85:0x01b0, B:87:0x01b8), top: B:212:0x015c }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.List] */
    public final p6e e() {
        boolean z;
        f6e f6eVar;
        f6e f6eVar2;
        Object obj;
        f6e f6eVar3;
        lfe lfeVar;
        dde ddeVar;
        ?? r3;
        Map mapV;
        Double dW;
        List listU;
        Map mapV2;
        Iterator it;
        int iIntValue;
        boolean z2;
        String str = this.f;
        o6e o6eVar = new o6e();
        boolean z3 = true;
        f6e f6eVar4 = null;
        try {
            List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(str)));
            ArrayList arrayList = new ArrayList(listUnmodifiableList.size());
            Iterator it2 = listUnmodifiableList.iterator();
            while (it2.hasNext()) {
                arrayList.add(new a3e(Collections.singletonList(new InetSocketAddress((InetAddress) it2.next(), this.g)), r1e.b));
            }
            o6eVar.a = new g7e(null, Collections.unmodifiableList(arrayList));
        } catch (Exception e) {
            r.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "doResolve", "Address resolution failure", (Throwable) e);
            f7e f7eVarD = f7e.m.e("Unable to resolve host ".concat(String.valueOf(str))).d(e);
            g7e g7eVar = new g7e(f7eVarD, null);
            crf.h(!f7eVarD.g(), "cannot use OK status: %s", f7eVarD);
            o6eVar.a = g7eVar;
        }
        if (v) {
            List<String> list = Collections.EMPTY_LIST;
            if (t) {
                if ("localhost".equalsIgnoreCase(str)) {
                    if (u) {
                        if (this.d.get() != null) {
                            lb8.a();
                            return null;
                        }
                    }
                } else if (!str.contains(":")) {
                    boolean z4 = true;
                    for (int i = 0; i < str.length(); i++) {
                        char cCharAt = str.charAt(i);
                        if (cCharAt != '.') {
                            z4 &= cCharAt >= '0' && cCharAt <= '9';
                        }
                    }
                    if (!z4) {
                        if (this.d.get() != null) {
                            lb8.a();
                            return null;
                        }
                    }
                }
            }
            if (list.isEmpty()) {
                r.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "resolveServiceConfig", "No TXT records found for {0}", new Object[]{str});
            } else {
                Random random = this.c;
                String hostName = w;
                if (hostName == null) {
                    try {
                        hostName = InetAddress.getLocalHost().getHostName();
                        w = hostName;
                    } catch (UnknownHostException e2) {
                        ms4.l(e2);
                        return null;
                    }
                }
                try {
                    ArrayList arrayList2 = new ArrayList();
                    for (String str2 : list) {
                        if (str2.startsWith("grpc_config=")) {
                            Object objA = ube.a(str2.substring(12));
                            if (!(objA instanceof List)) {
                                throw new ClassCastException("wrong type ".concat(String.valueOf(objA)));
                            }
                            List list2 = (List) objA;
                            zof.b0(list2);
                            arrayList2.addAll(list2);
                        } else {
                            r.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "parseTxtResults", "Ignoring non service config {0}", new Object[]{str2});
                        }
                    }
                    int size = arrayList2.size();
                    Map map = null;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            z = z3;
                            break;
                        }
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        Map map2 = (Map) obj2;
                        try {
                            for (Map.Entry entry : map2.entrySet()) {
                                wjf.H(s.contains(entry.getKey()), "Bad key: %s", entry);
                            }
                            List listU2 = zof.U("clientLanguage", map2);
                            if (listU2 == null || listU2.isEmpty()) {
                                dW = zof.W("percentage", map2);
                                if (dW != null) {
                                    iIntValue = dW.intValue();
                                    if (iIntValue >= 0 || iIntValue > 100) {
                                        z = z3;
                                        z2 = false;
                                    } else {
                                        z2 = z3;
                                        z = z2;
                                    }
                                    try {
                                        wjf.H(z2, "Bad percentage: %s", dW);
                                        if (random.nextInt(100) >= iIntValue) {
                                        }
                                        map = null;
                                    } catch (RuntimeException e3) {
                                        e = e3;
                                        f6eVar = new f6e(f7e.g.e("failed to pick service config choice").d(e));
                                    }
                                } else {
                                    z = z3;
                                }
                                listU = zof.U("clientHostname", map2);
                                if (listU != null && !listU.isEmpty()) {
                                    it = listU.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            map = null;
                                        } else if (((String) it.next()).equals(hostName)) {
                                        }
                                    }
                                }
                                mapV2 = zof.V("serviceConfig", map2);
                                if (mapV2 != null) {
                                    throw new VerifyException(String.format("key '%s' missing in '%s'", map2, "serviceConfig"));
                                }
                                map = mapV2;
                            } else {
                                Iterator it3 = listU2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        z = z3;
                                    } else if ("java".equalsIgnoreCase((String) it3.next())) {
                                        dW = zof.W("percentage", map2);
                                        if (dW != null) {
                                            iIntValue = dW.intValue();
                                            if (iIntValue >= 0) {
                                                z = z3;
                                                z2 = false;
                                            } else {
                                                z = z3;
                                                z2 = false;
                                            }
                                            wjf.H(z2, "Bad percentage: %s", dW);
                                            if (random.nextInt(100) >= iIntValue) {
                                            }
                                        } else {
                                            z = z3;
                                        }
                                        listU = zof.U("clientHostname", map2);
                                        if (listU != null) {
                                            it = listU.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    if (((String) it.next()).equals(hostName)) {
                                                    }
                                                }
                                            }
                                        }
                                        mapV2 = zof.V("serviceConfig", map2);
                                        if (mapV2 != null) {
                                            throw new VerifyException(String.format("key '%s' missing in '%s'", map2, "serviceConfig"));
                                        }
                                        map = mapV2;
                                    }
                                    map = null;
                                }
                            }
                            if (map != null) {
                                break;
                            }
                            z3 = z;
                        } catch (RuntimeException e4) {
                            e = e4;
                            z = z3;
                        }
                    }
                    f6eVar = map == null ? null : new f6e(map);
                } catch (IOException | RuntimeException e5) {
                    z = true;
                    f6eVar = new f6e(f7e.g.e("failed to parse TXT records").d(e5));
                }
                if (f6eVar != null) {
                    f7e f7eVar = f6eVar.a;
                    if (f7eVar != null) {
                        f6eVar4 = new f6e(f7eVar);
                    } else {
                        Map map3 = (Map) f6eVar.b;
                        pfe pfeVar = this.k;
                        pfeVar.getClass();
                        try {
                            f6e f6eVarC = pfeVar.b.c(map3);
                            if (f6eVarC == null) {
                                obj = null;
                            } else {
                                f7e f7eVar2 = f6eVarC.a;
                                if (f7eVar2 != null) {
                                    f6eVar3 = new f6e(f7eVar2);
                                } else {
                                    obj = f6eVarC.b;
                                }
                                f6eVar4 = f6eVar3;
                            }
                            boolean z5 = pfeVar.a;
                            if (!z5 || map3 == null || (mapV = zof.V("retryThrottling", map3)) == null) {
                                lfeVar = null;
                            } else {
                                float fFloatValue = zof.W("maxTokens", mapV).floatValue();
                                float fFloatValue2 = zof.W("tokenRatio", mapV).floatValue();
                                crf.o("maxToken should be greater than zero", fFloatValue > 0.0f ? z : false);
                                crf.o("tokenRatio should be greater than zero", fFloatValue2 > 0.0f ? z : false);
                                lfeVar = new lfe(fFloatValue, fFloatValue2);
                            }
                            HashMap map4 = new HashMap();
                            HashMap map5 = new HashMap();
                            Map mapV3 = map3 == null ? null : zof.V("healthCheckConfig", map3);
                            List<Map> listT = zof.T("methodConfig", map3);
                            if (listT == null) {
                                listT = null;
                            } else {
                                zof.b0(listT);
                            }
                            if (listT == null) {
                                ddeVar = new dde(null, map4, map5, lfeVar, obj, mapV3);
                            } else {
                                bde bdeVar = null;
                                for (Map map6 : listT) {
                                    bde bdeVar2 = new bde(map6, z5);
                                    List listT2 = zof.T("name", map6);
                                    if (listT2 == null) {
                                        r3 = f6eVar4;
                                    } else {
                                        zof.b0(listT2);
                                    }
                                    if (r3 != 0) {
                                        r3 = listT2;
                                        if (!r3.isEmpty()) {
                                            for (Map map7 : r3) {
                                                String strY = zof.Y("service", map7);
                                                f6e f6eVar5 = f6eVar4;
                                                String strY2 = zof.Y("method", map7);
                                                if (tpf.d(strY)) {
                                                    crf.h(tpf.d(strY2), "missing service name for method %s", strY2);
                                                    crf.h(bdeVar == null ? z : false, "Duplicate default method config in service config %s", map3);
                                                    bdeVar = bdeVar2;
                                                } else if (tpf.d(strY2)) {
                                                    crf.h(!map5.containsKey(strY), "Duplicate service %s", strY);
                                                    map5.put(strY, bdeVar2);
                                                } else {
                                                    String strI = z71.i(strY, strY2);
                                                    crf.h(!map4.containsKey(strI), "Duplicate method name %s", strI);
                                                    map4.put(strI, bdeVar2);
                                                }
                                                f6eVar4 = f6eVar5;
                                            }
                                        }
                                    } else {
                                        r3 = listT2;
                                    }
                                    f6eVar4 = f6eVar4;
                                }
                                ddeVar = new dde(bdeVar, map4, map5, lfeVar, obj, mapV3);
                            }
                            f6eVar3 = new f6e(ddeVar);
                            f6eVar4 = f6eVar3;
                        } catch (RuntimeException e6) {
                            f6eVar2 = new f6e(f7e.g.e("failed to parse service config").d(e6));
                            f6eVar4 = f6eVar2;
                        } catch (Throwable th) {
                            f6eVar2 = new f6e(f7e.l.e("Unexpected error parsing service config").d(th));
                            f6eVar4 = f6eVar2;
                        }
                    }
                }
            }
            o6eVar.c = f6eVar4;
        }
        return new p6e(o6eVar.a, o6eVar.b, o6eVar.c);
    }

    public final a3e f() throws IOException {
        URL url;
        g3e g3eVar;
        InetSocketAddress inetSocketAddressCreateUnresolved = InetSocketAddress.createUnresolved(this.f, this.g);
        fee feeVar = this.b;
        feeVar.getClass();
        if (inetSocketAddressCreateUnresolved == null) {
            g3eVar = null;
        } else {
            Logger logger = fee.b;
            try {
                URI uri = new URI("https", null, inetSocketAddressCreateUnresolved.getHostString(), inetSocketAddressCreateUnresolved.getPort(), null, null, null);
                feeVar.a.getClass();
                ProxySelector proxySelector = ProxySelector.getDefault();
                if (proxySelector == null) {
                    logger.logp(Level.FINE, "io.grpc.internal.ProxyDetectorImpl", "detectProxy", "proxy selector is null, so continuing without proxy lookup");
                } else {
                    List<Proxy> listSelect = proxySelector.select(uri);
                    if (listSelect == null || listSelect.isEmpty()) {
                        String name = proxySelector.getClass().getName();
                        int length = name.length();
                        String str = listSelect == null ? "null" : "an empty list";
                        StringBuilder sb = new StringBuilder(str.length() + length + 24 + 64);
                        qq6.o(sb, "ProxySelector ", name, " returned ", str);
                        sb.append(", which violates the java.net.ProxySelector#select(URI) contract");
                        throw new IOException(sb.toString());
                    }
                    if (listSelect.size() > 1) {
                        logger.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl", "detectProxy", "More than 1 proxy detected, gRPC will select the first one");
                    }
                    Proxy proxy = listSelect.get(0);
                    if (proxy.type() != Proxy.Type.DIRECT) {
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) proxy.address();
                        String hostString = inetSocketAddress.getHostString();
                        InetAddress address = inetSocketAddress.getAddress();
                        int port = inetSocketAddress.getPort();
                        try {
                            url = new URL("https", hostString, port, "");
                        } catch (MalformedURLException unused) {
                            fee.b.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl$1", "requestPasswordAuthentication", "failed to create URL for Authenticator: {0} {1}", new Object[]{"https", hostString});
                            url = null;
                        }
                        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostString, address, port, "https", "", null, url, Authenticator.RequestorType.PROXY);
                        if (inetSocketAddress.isUnresolved()) {
                            inetSocketAddress = new InetSocketAddress(InetAddress.getByName(inetSocketAddress.getHostName()), inetSocketAddress.getPort());
                        }
                        int i = g3e.f;
                        f3e f3eVar = new f3e(0);
                        f3eVar.b = inetSocketAddressCreateUnresolved;
                        f3eVar.a = inetSocketAddress;
                        if (passwordAuthenticationRequestPasswordAuthentication == null) {
                            g3eVar = new g3e(f3eVar.a, f3eVar.b, f3eVar.c, f3eVar.d, f3eVar.e);
                        } else {
                            f3eVar.d = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                            f3eVar.e = passwordAuthenticationRequestPasswordAuthentication.getPassword() == null ? null : new String(passwordAuthenticationRequestPasswordAuthentication.getPassword());
                            g3eVar = new g3e(f3eVar.a, f3eVar.b, f3eVar.c, f3eVar.d, f3eVar.e);
                        }
                    }
                }
            } catch (URISyntaxException e) {
                fee.b.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl", "detectProxy", "Failed to construct URI for proxy lookup, proceeding without proxy", (Throwable) e);
            }
            g3eVar = null;
        }
        if (g3eVar != null) {
            return new a3e(Collections.singletonList(g3eVar), r1e.b);
        }
        return null;
    }

    public final void g() {
        if (this.p || this.n) {
            return;
        }
        if (this.m) {
            long j = this.i;
            if (j != 0) {
                if (j <= 0) {
                    return;
                }
                qmb qmbVar = this.l;
                if ((qmbVar.a ? System.nanoTime() - qmbVar.b : 0L) <= j) {
                    return;
                }
            }
        }
        this.p = true;
        this.o.execute(new zle(this, this.q));
    }
}
