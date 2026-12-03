package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b15 extends t08 implements dw6 {
    public z05 C1;

    public static int b1(p24 p24Var, akb akbVar) {
        l77 l77Var = akbVar.b;
        return Math.max(p24Var.z0((float) (l77Var != null ? l77Var.read() : akbVar.a)), 0);
    }

    @Override // defpackage.dw6
    public final int A0(nl7 nl7Var, fs7 fs7Var, int i) {
        fs7Var.getClass();
        return a1(nl7Var, rg6.d(this.C1.g, "both") ? fs7Var.u(i) : fs7Var.n(i));
    }

    public final int a1(nl7 nl7Var, int i) {
        int iZ0;
        z05 z05Var = this.C1;
        akb akbVar = z05Var.b;
        if (akbVar != null) {
            return b1(nl7Var, akbVar);
        }
        akb akbVar2 = z05Var.d;
        if (akbVar2 != null) {
            iZ0 = b1(nl7Var, akbVar2);
        } else {
            iZ0 = z05Var.e != null ? nl7Var.z0((float) z05Var.f) : 0;
        }
        return Math.max(i, iZ0);
    }

    @Override // defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        int iMax;
        int iH;
        int iD;
        fs7Var.getClass();
        z05 z05Var = this.C1;
        akb akbVar = z05Var.b;
        String str = z05Var.g;
        Integer numValueOf = null;
        Integer numValueOf2 = akbVar != null ? Integer.valueOf(b1(ls7Var, akbVar)) : null;
        akb akbVar2 = z05Var.c;
        Integer numValueOf3 = akbVar2 != null ? Integer.valueOf(b1(ls7Var, akbVar2)) : null;
        akb akbVar3 = z05Var.d;
        Integer numValueOf4 = akbVar3 != null ? Integer.valueOf(b1(ls7Var, akbVar3)) : null;
        boolean zD = rg6.d(str, "both");
        boolean z = zD || rg6.d(str, "vertical");
        Double d = z05Var.e;
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            int iH2 = bd3.d(j) ? bd3.h(j) : 0;
            double d2 = ((double) iH2) * dDoubleValue;
            numValueOf = Integer.valueOf(Math.min(Math.max(Double.isNaN(d2) ? 0 : qr7.n(d2), ls7Var.z0((float) z05Var.f)), iH2));
        }
        int iIntValue = Integer.MAX_VALUE;
        if (bd3.d(j)) {
            iMax = Math.max(bd3.h(j), numValueOf4 != null ? numValueOf4.intValue() : 0);
        } else {
            iMax = Integer.MAX_VALUE;
        }
        if (zD) {
            iH = Integer.MAX_VALUE;
        } else if (numValueOf2 != null) {
            iH = numValueOf2.intValue();
        } else if (numValueOf != null) {
            iH = numValueOf.intValue();
        } else {
            iH = numValueOf4 != null ? iMax : bd3.h(j);
        }
        if (!z) {
            iIntValue = numValueOf3 != null ? numValueOf3.intValue() : bd3.g(j);
        }
        p09 p09VarZ = fs7Var.z(dd3.b(0, iH, 0, iIntValue, 5));
        long jY = (((long) p09VarZ.Y()) << 32) | (((long) p09VarZ.U()) & 4294967295L);
        if (numValueOf2 != null) {
            iD = numValueOf2.intValue();
        } else if (numValueOf != null) {
            iD = numValueOf.intValue();
        } else {
            iD = numValueOf4 != null ? pj1.d((int) (jY >> 32), numValueOf4.intValue(), iMax) : (int) (jY >> 32);
        }
        int iJ = bd3.j(j);
        if (iD < iJ) {
            iD = iJ;
        }
        int iIntValue2 = numValueOf3 != null ? numValueOf3.intValue() : (int) (jY & 4294967295L);
        int i = bd3.i(j);
        int i2 = iIntValue2 < i ? i : iIntValue2;
        int i3 = iD;
        return ls7Var.w(i3, i2, cn4.a, new a15(z05Var, jY, i3, i2, ls7Var, p09VarZ, 0));
    }

    @Override // defpackage.dw6
    public final int e0(nl7 nl7Var, fs7 fs7Var, int i) {
        fs7Var.getClass();
        akb akbVar = this.C1.c;
        return akbVar != null ? b1(nl7Var, akbVar) : fs7Var.b(i);
    }

    @Override // defpackage.dw6
    public final int g(nl7 nl7Var, fs7 fs7Var, int i) {
        fs7Var.getClass();
        return a1(nl7Var, fs7Var.u(i));
    }

    @Override // defpackage.dw6
    public final int o0(nl7 nl7Var, fs7 fs7Var, int i) {
        fs7Var.getClass();
        z05 z05Var = this.C1;
        akb akbVar = z05Var.c;
        if (akbVar != null) {
            return b1(nl7Var, akbVar);
        }
        return z05Var.g != null ? fs7Var.b(i) : fs7Var.R(i);
    }
}
