package defpackage;

import java.io.IOException;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d5d extends iz4 {
    public static final du8 f;
    public final du8 c;
    public final iz4 d;
    public final LinkedHashMap e;

    static {
        String str = du8.b;
        f = ir6.e("/");
    }

    public d5d(du8 du8Var, iz4 iz4Var, LinkedHashMap linkedHashMap) {
        iz4Var.getClass();
        this.c = du8Var;
        this.d = iz4Var;
        this.e = linkedHashMap;
    }

    @Override // defpackage.iz4
    public final y7b B(du8 du8Var, boolean z) throws IOException {
        du8Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.iz4
    public final ygb C(du8 du8Var) throws Throwable {
        Throwable th;
        cm9 cm9Var;
        du8Var.getClass();
        du8 du8Var2 = f;
        du8Var2.getClass();
        c5d c5dVar = (c5d) this.e.get(f.a(du8Var2, du8Var, true));
        if (c5dVar == null) {
            ms4.g(du8Var, "no such file: ");
            return null;
        }
        long j = c5dVar.f;
        rp6 rp6VarZ = this.d.z(this.c);
        try {
            cm9Var = new cm9(rp6VarZ.a(c5dVar.h));
            try {
                rp6VarZ.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (rp6VarZ != null) {
                try {
                    rp6VarZ.close();
                } catch (Throwable th4) {
                    yqf.a(th3, th4);
                }
            }
            th = th3;
            cm9Var = null;
        }
        if (th != null) {
            throw th;
        }
        cm9Var.getClass();
        wmf.h(cm9Var, null);
        if (c5dVar.g == 0) {
            return new g15(cm9Var, j, true);
        }
        return new g15(new f86(new cm9(new g15(cm9Var, c5dVar.e, true)), new Inflater(true)), j, false);
    }

    @Override // defpackage.iz4
    public final y7b a(du8 du8Var) throws IOException {
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.iz4
    public final void c(du8 du8Var, du8 du8Var2) throws IOException {
        du8Var2.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.iz4
    public final void h(du8 du8Var) throws IOException {
        du8Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.iz4
    public final void i(du8 du8Var) throws IOException {
        du8Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.iz4
    public final List s(du8 du8Var) throws IOException {
        du8Var.getClass();
        du8 du8Var2 = f;
        du8Var2.getClass();
        c5d c5dVar = (c5d) this.e.get(f.a(du8Var2, du8Var, true));
        if (c5dVar != null) {
            return jv2.v0(c5dVar.q);
        }
        omc.h(du8Var, "not a directory: ");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00cf  */
    @Override // defpackage.iz4
    public final my3 u(du8 du8Var) throws Throwable {
        Long lValueOf;
        Long lValueOf2;
        Long l;
        Long lValueOf3;
        Throwable th;
        Throwable th2;
        du8Var.getClass();
        du8 du8Var2 = f;
        du8Var2.getClass();
        c5d c5dVarH = (c5d) this.e.get(f.a(du8Var2, du8Var, true));
        if (c5dVarH == null) {
            return null;
        }
        long j = c5dVarH.h;
        if (j != -1) {
            rp6 rp6VarZ = this.d.z(this.c);
            try {
                cm9 cm9Var = new cm9(rp6VarZ.a(j));
                try {
                    c5dVarH = wmf.h(cm9Var, c5dVarH);
                    c5dVarH.getClass();
                    try {
                        cm9Var.close();
                        th2 = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        cm9Var.close();
                    } catch (Throwable th5) {
                        yqf.a(th4, th5);
                    }
                    th2 = th4;
                    c5dVarH = null;
                }
                if (th2 != null) {
                    throw th2;
                }
                try {
                    rp6VarZ.close();
                    th = null;
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                if (rp6VarZ != null) {
                    try {
                        rp6VarZ.close();
                    } catch (Throwable th8) {
                        yqf.a(th7, th8);
                    }
                }
                th = th7;
                c5dVarH = null;
            }
            if (th != null) {
                throw th;
            }
        }
        boolean z = c5dVarH.b;
        boolean z2 = !z;
        Long lValueOf4 = z ? null : Long.valueOf(c5dVarH.f);
        Long l2 = c5dVarH.m;
        if (l2 != null) {
            lValueOf = Long.valueOf((l2.longValue() / 10000) - 11644473600000L);
        } else {
            Integer num = c5dVarH.p;
            lValueOf = num != null ? Long.valueOf(((long) num.intValue()) * 1000) : null;
        }
        Long l3 = c5dVarH.k;
        if (l3 != null) {
            lValueOf2 = Long.valueOf((l3.longValue() / 10000) - 11644473600000L);
        } else {
            Integer num2 = c5dVarH.n;
            if (num2 != null) {
                lValueOf2 = Long.valueOf(((long) num2.intValue()) * 1000);
            } else {
                int i = c5dVarH.j;
                if (i != -1) {
                    int i2 = c5dVarH.i;
                    if (i == -1) {
                        lValueOf2 = null;
                    } else {
                        int i3 = (i >> 11) & 31;
                        int i4 = (i >> 5) & 63;
                        int i5 = (i & 31) << 1;
                        GregorianCalendar gregorianCalendar = new GregorianCalendar();
                        gregorianCalendar.set(14, 0);
                        gregorianCalendar.set(((i2 >> 9) & 127) + 1980, ((i2 >> 5) & 15) - 1, i2 & 31, i3, i4, i5);
                        lValueOf2 = Long.valueOf(gregorianCalendar.getTime().getTime());
                    }
                } else {
                    lValueOf2 = null;
                }
            }
        }
        Long l4 = c5dVarH.l;
        if (l4 == null) {
            Integer num3 = c5dVarH.o;
            if (num3 != null) {
                lValueOf3 = Long.valueOf(((long) num3.intValue()) * 1000);
            } else {
                l = null;
            }
            return new my3(z2, z, null, lValueOf4, lValueOf, lValueOf2, l);
        }
        lValueOf3 = Long.valueOf((l4.longValue() / 10000) - 11644473600000L);
        l = lValueOf3;
        return new my3(z2, z, null, lValueOf4, lValueOf, lValueOf2, l);
    }

    @Override // defpackage.iz4
    public final rp6 z(du8 du8Var) {
        throw new UnsupportedOperationException("not implemented yet!");
    }
}
