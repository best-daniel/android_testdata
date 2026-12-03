package defpackage;

import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dh3 extends u14 implements tta {
    public rcc E1;
    public t3c F1;
    public t17 G1;
    public boolean H1;
    public boolean I1;
    public boolean J1;
    public qh8 K1;
    public l3c L1;
    public l56 M1;
    public d55 N1;

    public static void d1(t17 t17Var, String str, boolean z, boolean z2) {
        if (z || !z2) {
            return;
        }
        y4c y4cVar = t17Var.e;
        rg3 rg3Var = t17Var.v;
        if (y4cVar == null) {
            int length = str.length();
            rg3Var.invoke(new t3c(str, faf.d(length, length), 4));
        } else {
            t3c t3cVarA = t17Var.d.a(kv2.n(new i24(), new bx2(str, 1)));
            y4cVar.a(null, t3cVarA);
            rg3Var.invoke(t3cVarA);
        }
    }

    @Override // defpackage.tta
    public final void J0(eua euaVar) {
        boolean z = this.J1;
        su suVar = this.F1.a;
        fq6[] fq6VarArr = cua.a;
        dua duaVar = aua.F;
        fq6[] fq6VarArr2 = cua.a;
        fq6 fq6Var = fq6VarArr2[18];
        euaVar.a(duaVar, suVar);
        su suVar2 = this.E1.a;
        dua duaVar2 = aua.G;
        fq6 fq6Var2 = fq6VarArr2[19];
        euaVar.a(duaVar2, suVar2);
        long j = this.F1.b;
        dua duaVar3 = aua.H;
        fq6 fq6Var3 = fq6VarArr2[20];
        euaVar.a(duaVar3, new p5c(j));
        vl vlVar = gj4.d;
        dua duaVar4 = aua.s;
        fq6 fq6Var4 = fq6VarArr2[9];
        euaVar.a(duaVar4, vlVar);
        um umVar = new um(AutofillValue.forText(this.F1.a));
        dua duaVar5 = aua.t;
        fq6 fq6Var5 = fq6VarArr2[10];
        euaVar.a(duaVar5, umVar);
        boolean z2 = false;
        z2 = false;
        euaVar.a(pta.h, new v4(null, new ch3(this, z2 ? 1 : 0)));
        int i = this.M1.d;
        if (i == 6) {
            ve3.a.getClass();
            cua.d(euaVar, ue3.c);
        } else if (i == 7 || i == 8) {
            ve3.a.getClass();
            cua.d(euaVar, ue3.b);
        } else if (i == 4) {
            ve3.a.getClass();
            cua.d(euaVar, ue3.p);
        }
        boolean z3 = this.I1;
        iic iicVar = iic.a;
        if (!z3) {
            euaVar.a(aua.j, iicVar);
        }
        if (z) {
            euaVar.a(aua.L, iicVar);
        }
        int i2 = 1;
        if (this.I1 && !this.H1) {
            z2 = true;
        }
        dua duaVar6 = aua.O;
        fq6 fq6Var6 = fq6VarArr2[28];
        euaVar.a(duaVar6, Boolean.valueOf(z2));
        cua.a(euaVar, new ch3(this, i2));
        int i3 = 2;
        if (z2) {
            euaVar.a(pta.k, new v4(null, new ch3(this, i3)));
            euaVar.a(pta.o, new v4(null, new ch3(this, euaVar)));
        }
        euaVar.a(pta.j, new v4(null, new e21(this, 12)));
        int i4 = this.M1.e;
        bh3 bh3Var = new bh3(this, 6);
        euaVar.a(aua.I, new k56(i4));
        euaVar.a(pta.p, new v4(null, bh3Var));
        cua.b(euaVar, new bh3(this, 7));
        euaVar.a(pta.c, new v4(null, new bh3(this, 1)));
        if (!p5c.c(this.F1.b) && !z) {
            euaVar.a(pta.q, new v4(null, new bh3(this, 2)));
            if (this.I1 && !this.H1) {
                euaVar.a(pta.r, new v4(null, new bh3(this, 3)));
            }
        }
        if (!this.I1 || this.H1) {
            return;
        }
        euaVar.a(pta.s, new v4(null, new bh3(this, 5)));
    }

    @Override // defpackage.tta
    public final boolean L0() {
        return true;
    }
}
