package defpackage;

import com.google.android.libraries.places.internal.zzccw;
import com.google.android.libraries.places.internal.zzccy;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f7e {
    public static final List d;
    public static final f7e e;
    public static final f7e f;
    public static final f7e g;
    public static final f7e h;
    public static final f7e i;
    public static final f7e j;
    public static final f7e k;
    public static final f7e l;
    public static final f7e m;
    public static final w5e n;
    public static final w5e o;
    public final c7e a;
    public final String b;
    public final Throwable c;

    static {
        TreeMap treeMap = new TreeMap();
        boolean z = false;
        for (c7e c7eVar : c7e.values()) {
            f7e f7eVar = (f7e) treeMap.put(Integer.valueOf(c7eVar.a), new f7e(c7eVar, null, null));
            if (f7eVar != null) {
                String strName = f7eVar.a.name();
                String strName2 = c7eVar.name();
                oq3.j(qq6.j(new StringBuilder(String.valueOf(strName).length() + 34 + String.valueOf(strName2).length()), "Code value duplication between ", strName, " & ", strName2));
                return;
            }
        }
        d = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        e = c7e.OK.a();
        f = c7e.CANCELLED.a();
        g = c7e.UNKNOWN.a();
        c7e.INVALID_ARGUMENT.a();
        h = c7e.DEADLINE_EXCEEDED.a();
        c7e.NOT_FOUND.a();
        c7e.ALREADY_EXISTS.a();
        i = c7e.PERMISSION_DENIED.a();
        c7e.UNAUTHENTICATED.a();
        j = c7e.RESOURCE_EXHAUSTED.a();
        k = c7e.FAILED_PRECONDITION.a();
        c7e.ABORTED.a();
        c7e.OUT_OF_RANGE.a();
        c7e.UNIMPLEMENTED.a();
        l = c7e.INTERNAL.a();
        m = c7e.UNAVAILABLE.a();
        c7e.DATA_LOSS.a();
        d7e d7eVar = new d7e();
        BitSet bitSet = v5e.c;
        n = new w5e("grpc-status", z, d7eVar);
        o = new w5e("grpc-message", z, new e7e());
    }

    public f7e(c7e c7eVar, String str, Throwable th) {
        this.a = c7eVar;
        this.b = str;
        this.c = th;
    }

    public static f7e a(int i2) {
        if (i2 >= 0) {
            List list = d;
            if (i2 < list.size()) {
                return (f7e) list.get(i2);
            }
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 13);
        sb.append("Unknown code ");
        sb.append(i2);
        return g.e(sb.toString());
    }

    public static f7e b(Throwable th) {
        crf.l(th, "t");
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof zzccw) {
                return ((zzccw) cause).a;
            }
            if (cause instanceof zzccy) {
                return ((zzccy) cause).a;
            }
        }
        return g.d(th);
    }

    public static String c(f7e f7eVar) {
        String str = f7eVar.b;
        c7e c7eVar = f7eVar.a;
        if (str == null) {
            return c7eVar.toString();
        }
        String strValueOf = String.valueOf(c7eVar);
        return hh3.k(new StringBuilder(strValueOf.length() + 2 + str.length()), strValueOf, ": ", str);
    }

    public final f7e d(Throwable th) {
        return jmf.a(this.c, th) ? this : new f7e(this.a, this.b, th);
    }

    public final f7e e(String str) {
        return jmf.a(this.b, str) ? this : new f7e(this.a, str, this.c);
    }

    public final f7e f(String str) {
        Throwable th = this.c;
        String str2 = this.b;
        c7e c7eVar = this.a;
        if (str2 == null) {
            return new f7e(c7eVar, str, th);
        }
        StringBuilder sb = new StringBuilder(str2.length() + 1 + str.length());
        sb.append(str2);
        sb.append('\n');
        sb.append(str);
        return new f7e(c7eVar, sb.toString(), th);
    }

    public final boolean g() {
        return c7e.OK == this.a;
    }

    public final String toString() {
        m30 m30VarG = fjf.g(this);
        m30VarG.f(this.a.name(), "code");
        m30VarG.f(this.b, "description");
        Throwable th = this.c;
        Object string = th;
        if (th != null) {
            Object obj = h7c.a;
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            string = stringWriter.toString();
        }
        m30VarG.f(string, "cause");
        return m30VarG.toString();
    }
}
