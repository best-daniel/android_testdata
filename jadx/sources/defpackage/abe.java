package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class abe {
    public static final Logger a = Logger.getLogger(abe.class.getName());
    public static final Set b = Collections.unmodifiableSet(EnumSet.of(c7e.OK, c7e.INVALID_ARGUMENT, c7e.NOT_FOUND, c7e.ALREADY_EXISTS, c7e.FAILED_PRECONDITION, c7e.ABORTED, c7e.OUT_OF_RANGE, c7e.DATA_LOSS));
    public static final t5e c;
    public static final t5e d;
    public static final w5e e;
    public static final t5e f;
    public static final w5e g;
    public static final t5e h;
    public static final t5e i;
    public static final t5e j;
    public static final t5e k;
    public static final long l;
    public static final fee m;
    public static final t1e n;
    public static final pae o;
    public static final qae p;
    public static final vae q;
    public static final wae r;

    static {
        Charset.forName("US-ASCII");
        c = new t5e("grpc-timeout", new zae());
        s5e s5eVar = y5e.d;
        d = new t5e("grpc-encoding", s5eVar);
        e = p3e.a("grpc-accept-encoding", new xae());
        f = new t5e("content-encoding", s5eVar);
        g = p3e.a("accept-encoding", new xae());
        h = new t5e("content-length", s5eVar);
        i = new t5e("content-type", s5eVar);
        j = new t5e("te", s5eVar);
        k = new t5e("user-agent", s5eVar);
        dq1.c.getClass();
        l = 20000000000L;
        m = new fee();
        n = new t1e("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER", 0, null);
        o = new pae();
        p = new qae();
        q = new vae();
        r = new wae();
    }

    private abe() {
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0029  */
    /* JADX WARN: Code duplicated, block: B:25:0x0035  */
    public static f7e a(int i2) {
        c7e c7eVar;
        if ((i2 >= 100 && i2 < 200) || i2 == 400) {
            c7eVar = c7e.INTERNAL;
        } else if (i2 == 401) {
            c7eVar = c7e.UNAUTHENTICATED;
        } else if (i2 == 403) {
            c7eVar = c7e.PERMISSION_DENIED;
        } else if (i2 == 404) {
            c7eVar = c7e.UNIMPLEMENTED;
        } else if (i2 == 429) {
            c7eVar = c7e.UNAVAILABLE;
        } else if (i2 != 431) {
            switch (i2) {
                case 502:
                case 503:
                case 504:
                    c7eVar = c7e.UNAVAILABLE;
                    break;
                default:
                    c7eVar = c7e.UNKNOWN;
                    break;
            }
        } else {
            c7eVar = c7e.INTERNAL;
        }
        f7e f7eVarA = c7eVar.a();
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 17);
        sb.append("HTTP status code ");
        sb.append(i2);
        return f7eVarA.e(sb.toString());
    }

    public static URI b(String str) {
        String str2;
        crf.l(str, "authority");
        try {
            str2 = str;
            try {
                return new URI(null, str2, null, null, null);
            } catch (URISyntaxException e2) {
                e = e2;
                throw new IllegalArgumentException("Invalid authority: ".concat(str2), e);
            }
        } catch (URISyntaxException e3) {
            e = e3;
            str2 = str;
        }
    }

    public static w6c c(String str) {
        Boolean bool = Boolean.TRUE;
        String.format(Locale.ROOT, str, 0);
        return new w6c(Executors.defaultThreadFactory(), str, new AtomicLong(0L), bool, null);
    }

    public static r8e d(x4e x4eVar, boolean z) {
        lbe lbeVar;
        b5e b5eVar = x4eVar.a;
        f7e f7eVar = x4eVar.b;
        if (b5eVar == null) {
            lbeVar = null;
        } else {
            sbe sbeVar = (sbe) b5eVar.e();
            lbeVar = sbeVar.w;
            if (lbeVar == null) {
                n7e n7eVar = sbeVar.m;
                n7eVar.b(new hbe(sbeVar, 1));
                n7eVar.a();
                lbeVar = null;
            }
        }
        if (lbeVar != null) {
            return lbeVar;
        }
        if (!f7eVar.g()) {
            if (x4eVar.c) {
                return new iae(g(f7eVar), p8e.c);
            }
            if (!z) {
                return new iae(g(f7eVar), p8e.a);
            }
        }
        return null;
    }

    public static e2e[] e(u1e u1eVar, y5e y5eVar, int i2, boolean z, boolean z2) {
        List list = u1eVar.d;
        int size = list.size();
        e2e[] e2eVarArr = new e2e[size + 1];
        new d2e();
        for (int i3 = 0; i3 < list.size(); i3++) {
            e2eVarArr[i3] = ((c2e) list.get(i3)).a();
        }
        e2eVarArr[size] = o;
        return e2eVarArr;
    }

    public static void f(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e2) {
            a.logp(Level.WARNING, "io.grpc.internal.GrpcUtil", "closeQuietly", "exception caught in closeQuietly", (Throwable) e2);
        }
    }

    public static f7e g(f7e f7eVar) {
        crf.f(f7eVar != null);
        if (!b.contains(f7eVar.a)) {
            return f7eVar;
        }
        f7e f7eVar2 = f7e.l;
        String strValueOf = String.valueOf(f7eVar.a);
        String str = f7eVar.b;
        StringBuilder sb = new StringBuilder(strValueOf.length() + 47 + String.valueOf(str).length());
        sb.append("Inappropriate status code from control plane: ");
        sb.append(strValueOf);
        sb.append(' ');
        sb.append(str);
        return f7eVar2.e(sb.toString()).d(f7eVar.c);
    }
}
