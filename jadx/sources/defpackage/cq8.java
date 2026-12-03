package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cq8 extends t08 implements dw6 {
    public zp8 C1;

    public static int b1(p24 p24Var, akb akbVar) {
        l77 l77Var = akbVar.b;
        return p24Var.z0((float) (l77Var != null ? l77Var.read() : akbVar.a));
    }

    @Override // defpackage.dw6
    public final int A0(nl7 nl7Var, fs7 fs7Var, int i) {
        fs7Var.getClass();
        int iC1 = c1(nl7Var);
        if (i != Integer.MAX_VALUE) {
            i = Math.max(i - iC1, 0);
        }
        return Math.max(a1(nl7Var) + fs7Var.n(i), 0);
    }

    public final int a1(nl7 nl7Var) {
        return b1(nl7Var, this.C1.d) + b1(nl7Var, this.C1.b);
    }

    public final int c1(nl7 nl7Var) {
        return b1(nl7Var, this.C1.e) + b1(nl7Var, this.C1.c);
    }

    @Override // defpackage.dw6
    public final ks7 d(final ls7 ls7Var, fs7 fs7Var, long j) {
        fs7Var.getClass();
        final int iB1 = b1(ls7Var, this.C1.b);
        final int iB2 = b1(ls7Var, this.C1.c);
        final int iB3 = b1(ls7Var, this.C1.d);
        int i = iB1 + iB3;
        int iB4 = b1(ls7Var, this.C1.e) + iB2;
        final p09 p09VarZ = fs7Var.z(dd3.i(-i, j, -iB4));
        int iMax = Math.max(p09VarZ.Y() + i, 0);
        int iJ = bd3.j(j);
        if (iMax < iJ) {
            iMax = iJ;
        }
        int iMax2 = Math.max(p09VarZ.U() + iB4, 0);
        int i2 = bd3.i(j);
        if (iMax2 < i2) {
            iMax2 = i2;
        }
        return ls7Var.w(iMax, iMax2, cn4.a, new Function1() { // from class: bq8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                o09 o09Var = (o09) obj;
                o09Var.getClass();
                ppb.g(o09Var, p09VarZ, ls7Var.getLayoutDirection() == vv6.b ? iB3 : iB1, iB2);
                return iic.a;
            }
        });
    }

    @Override // defpackage.dw6
    public final int e0(nl7 nl7Var, fs7 fs7Var, int i) {
        fs7Var.getClass();
        int iA1 = a1(nl7Var);
        if (i != Integer.MAX_VALUE) {
            i = Math.max(i - iA1, 0);
        }
        return Math.max(c1(nl7Var) + fs7Var.b(i), 0);
    }

    @Override // defpackage.dw6
    public final int g(nl7 nl7Var, fs7 fs7Var, int i) {
        fs7Var.getClass();
        int iC1 = c1(nl7Var);
        if (i != Integer.MAX_VALUE) {
            i = Math.max(i - iC1, 0);
        }
        return Math.max(a1(nl7Var) + fs7Var.u(i), 0);
    }

    @Override // defpackage.dw6
    public final int o0(nl7 nl7Var, fs7 fs7Var, int i) {
        fs7Var.getClass();
        int iA1 = a1(nl7Var);
        if (i != Integer.MAX_VALUE) {
            i = Math.max(i - iA1, 0);
        }
        return Math.max(c1(nl7Var) + fs7Var.R(i), 0);
    }
}
