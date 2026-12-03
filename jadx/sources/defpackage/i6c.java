package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i6c {
    public static final i6c d = new i6c(0, 0, null, null, null, 0, null, 0, 0, null, null, 0, 16777215);
    public final jhb a;
    public final tr8 b;
    public final w19 c;

    /* JADX WARN: Illegal instructions before constructor call */
    public i6c(long j, long j2, w65 w65Var, w55 w55Var, String str, long j3, qg7 qg7Var, int i, long j4, w19 w19Var, i47 i47Var, int i2, int i3) {
        long j5 = (i3 & 1) != 0 ? qv2.j : j;
        long j6 = (i3 & 2) != 0 ? k6c.c : j2;
        w65 w65Var2 = (i3 & 4) != 0 ? null : w65Var;
        w55 w55Var2 = (i3 & 32) != 0 ? null : w55Var;
        String str2 = (i3 & 64) != 0 ? null : str;
        long j7 = (i3 & 128) != 0 ? k6c.c : j3;
        qg7 qg7Var2 = (i3 & 1024) != 0 ? null : qg7Var;
        long j8 = qv2.j;
        int i4 = (32768 & i3) != 0 ? 0 : i;
        long j9 = (131072 & i3) != 0 ? k6c.c : j4;
        w19 w19Var2 = (524288 & i3) != 0 ? null : w19Var;
        i47 i47Var2 = (1048576 & i3) != 0 ? null : i47Var;
        int i5 = (i3 & 2097152) != 0 ? 0 : i2;
        w19 w19Var3 = w19Var2;
        this(new jhb(j5, j6, w65Var2, (s65) null, (t65) null, w55Var2, str2, j7, (mq0) null, (w3c) null, qg7Var2, j8, (g2c) null, (b3b) null, w19Var2 != null ? w19Var2.a : null), new tr8(i4, 0, j9, null, w19Var3 != null ? w19Var3.b : null, i47Var2, i5, 0, null), w19Var3);
    }

    public static i6c a(i6c i6cVar, long j, long j2, w65 w65Var, w55 w55Var, String str, long j3, int i, long j4, w19 w19Var, i47 i47Var, int i2) {
        v3c fw2Var;
        long jA = (i2 & 1) != 0 ? i6cVar.a.a.a() : j;
        long j5 = (i2 & 2) != 0 ? i6cVar.a.b : j2;
        w65 w65Var2 = (i2 & 4) != 0 ? i6cVar.a.c : w65Var;
        jhb jhbVar = i6cVar.a;
        s65 s65Var = jhbVar.d;
        t65 t65Var = jhbVar.e;
        w55 w55Var2 = (i2 & 32) != 0 ? jhbVar.f : w55Var;
        String str2 = (i2 & 64) != 0 ? jhbVar.g : str;
        long j6 = (i2 & 128) != 0 ? jhbVar.h : j3;
        mq0 mq0Var = jhbVar.i;
        w3c w3cVar = jhbVar.j;
        qg7 qg7Var = jhbVar.k;
        long j7 = jhbVar.l;
        g2c g2cVar = jhbVar.m;
        b3b b3bVar = jhbVar.n;
        qc4 qc4Var = jhbVar.p;
        int i3 = (i2 & 32768) != 0 ? i6cVar.b.a : i;
        tr8 tr8Var = i6cVar.b;
        int i4 = tr8Var.b;
        long j8 = (i2 & 131072) != 0 ? tr8Var.c : j4;
        x3c x3cVar = tr8Var.d;
        w19 w19Var2 = (i2 & 524288) != 0 ? i6cVar.c : w19Var;
        i47 i47Var2 = (i2 & 1048576) != 0 ? tr8Var.f : i47Var;
        int i5 = tr8Var.g;
        int i6 = tr8Var.h;
        n5c n5cVar = tr8Var.i;
        long jA2 = jhbVar.a.a();
        int i7 = qv2.k;
        if (ngc.a(jA, jA2)) {
            fw2Var = jhbVar.a;
        } else {
            fw2Var = jA != 16 ? new fw2(jA) : u3c.a;
        }
        return new i6c(new jhb(fw2Var, j5, w65Var2, s65Var, t65Var, w55Var2, str2, j6, mq0Var, w3cVar, qg7Var, j7, g2cVar, b3bVar, w19Var2 != null ? w19Var2.a : null, qc4Var), new tr8(i3, i4, j8, x3cVar, w19Var2 != null ? w19Var2.b : null, i47Var2, i5, i6, n5cVar), w19Var2);
    }

    public static i6c e(i6c i6cVar, long j, long j2, w65 w65Var, w55 w55Var, long j3, int i, long j4, int i2) {
        long j5 = (i2 & 2) != 0 ? k6c.c : j2;
        w65 w65Var2 = (i2 & 4) != 0 ? null : w65Var;
        w55 w55Var2 = (i2 & 32) != 0 ? null : w55Var;
        long j6 = (i2 & 128) != 0 ? k6c.c : j3;
        long j7 = qv2.j;
        int i3 = (32768 & i2) != 0 ? 0 : i;
        long j8 = (i2 & 131072) != 0 ? k6c.c : j4;
        jhb jhbVarA = khb.a(i6cVar.a, j, null, Float.NaN, j5, w65Var2, null, null, w55Var2, null, j6, null, null, null, j7, null, null, null, null);
        tr8 tr8VarA = ur8.a(i6cVar.b, i3, 0, j8, null, null, null, 0, 0, null);
        return (i6cVar.a == jhbVarA && i6cVar.b == tr8VarA) ? i6cVar : new i6c(jhbVarA, tr8VarA);
    }

    public final long b() {
        return this.a.a.a();
    }

    public final boolean c(i6c i6cVar) {
        if (this != i6cVar) {
            return rg6.d(this.b, i6cVar.b) && this.a.a(i6cVar.a);
        }
        return true;
    }

    public final i6c d(i6c i6cVar) {
        return (i6cVar == null || i6cVar.equals(d)) ? this : new i6c(this.a.c(i6cVar.a), this.b.a(i6cVar.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i6c)) {
            return false;
        }
        i6c i6cVar = (i6c) obj;
        return rg6.d(this.a, i6cVar.a) && rg6.d(this.b, i6cVar.b) && rg6.d(this.c, i6cVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        w19 w19Var = this.c;
        return iHashCode + (w19Var != null ? w19Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) qv2.i(b()));
        sb.append(", brush=");
        jhb jhbVar = this.a;
        sb.append(jhbVar.a.b());
        sb.append(", alpha=");
        sb.append(jhbVar.a.c());
        sb.append(", fontSize=");
        sb.append((Object) k6c.e(jhbVar.b));
        sb.append(", fontWeight=");
        sb.append(jhbVar.c);
        sb.append(", fontStyle=");
        sb.append(jhbVar.d);
        sb.append(", fontSynthesis=");
        sb.append(jhbVar.e);
        sb.append(", fontFamily=");
        sb.append(jhbVar.f);
        sb.append(", fontFeatureSettings=");
        sb.append(jhbVar.g);
        sb.append(", letterSpacing=");
        sb.append((Object) k6c.e(jhbVar.h));
        sb.append(", baselineShift=");
        sb.append(jhbVar.i);
        sb.append(", textGeometricTransform=");
        sb.append(jhbVar.j);
        sb.append(", localeList=");
        sb.append(jhbVar.k);
        sb.append(", background=");
        qq6.n(jhbVar.l, ", textDecoration=", sb);
        sb.append(jhbVar.m);
        sb.append(", shadow=");
        sb.append(jhbVar.n);
        sb.append(", drawStyle=");
        sb.append(jhbVar.p);
        sb.append(", textAlign=");
        tr8 tr8Var = this.b;
        sb.append((Object) c1c.a(tr8Var.a));
        sb.append(", textDirection=");
        sb.append((Object) i2c.a(tr8Var.b));
        sb.append(", lineHeight=");
        sb.append((Object) k6c.e(tr8Var.c));
        sb.append(", textIndent=");
        sb.append(tr8Var.d);
        sb.append(", platformStyle=");
        sb.append(this.c);
        sb.append(", lineHeightStyle=");
        sb.append(tr8Var.f);
        sb.append(", lineBreak=");
        sb.append((Object) b47.a(tr8Var.g));
        sb.append(", hyphens=");
        sb.append((Object) w06.a(tr8Var.h));
        sb.append(", textMotion=");
        sb.append(tr8Var.i);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i6c(jhb jhbVar, tr8 tr8Var) {
        r19 r19Var = jhbVar.o;
        j19 j19Var = tr8Var.e;
        this(jhbVar, tr8Var, (r19Var == null && j19Var == null) ? null : new w19(r19Var, j19Var));
    }

    public i6c(jhb jhbVar, tr8 tr8Var, w19 w19Var) {
        this.a = jhbVar;
        this.b = tr8Var;
        this.c = w19Var;
    }
}
