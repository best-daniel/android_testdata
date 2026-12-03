package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class da9 extends s40 {
    public sgb[] f;
    public sgb[] g;
    public int h;
    public n08 i;

    @Override // defpackage.s40
    public final sgb d(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.h; i2++) {
            sgb[] sgbVarArr = this.f;
            sgb sgbVar = sgbVarArr[i2];
            if (!zArr[sgbVar.b]) {
                n08 n08Var = this.i;
                n08Var.b = sgbVar;
                int i3 = 8;
                if (i != -1) {
                    sgb sgbVar2 = sgbVarArr[i];
                    while (i3 >= 0) {
                        float f = sgbVar2.X[i3];
                        float f2 = ((sgb) n08Var.b).X[i3];
                        if (f2 != f) {
                            if (f2 >= f) {
                                break;
                            }
                            i = i2;
                            break;
                            break;
                        }
                        i3--;
                    }
                } else {
                    while (i3 >= 0) {
                        float f3 = ((sgb) n08Var.b).X[i3];
                        if (f3 > 0.0f) {
                            break;
                        }
                        if (f3 < 0.0f) {
                            i = i2;
                            break;
                        }
                        i3--;
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f[i];
    }

    @Override // defpackage.s40
    public final boolean e() {
        return this.h == 0;
    }

    @Override // defpackage.s40
    public final void i(s47 s47Var, s40 s40Var, boolean z) {
        sgb sgbVar = s40Var.a;
        if (sgbVar == null) {
            return;
        }
        float[] fArr = sgbVar.X;
        i40 i40Var = s40Var.d;
        int iD = i40Var.d();
        for (int i = 0; i < iD; i++) {
            sgb sgbVarE = i40Var.e(i);
            float f = i40Var.f(i);
            n08 n08Var = this.i;
            n08Var.b = sgbVarE;
            if (sgbVarE.a) {
                boolean z2 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr2 = ((sgb) n08Var.b).X;
                    float f2 = (fArr[i2] * f) + fArr2[i2];
                    fArr2[i2] = f2;
                    if (Math.abs(f2) < 1.0E-4f) {
                        ((sgb) n08Var.b).X[i2] = 0.0f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((da9) n08Var.c).k((sgb) n08Var.b);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f3 = fArr[i3];
                    if (f3 != 0.0f) {
                        float f4 = f3 * f;
                        if (Math.abs(f4) < 1.0E-4f) {
                            f4 = 0.0f;
                        }
                        ((sgb) n08Var.b).X[i3] = f4;
                    } else {
                        ((sgb) n08Var.b).X[i3] = 0.0f;
                    }
                }
                j(sgbVarE);
            }
            this.b = (s40Var.b * f) + this.b;
        }
        k(sgbVar);
    }

    public final void j(sgb sgbVar) {
        int i;
        sgb[] sgbVarArr;
        int i2 = this.h + 1;
        sgb[] sgbVarArr2 = this.f;
        if (i2 > sgbVarArr2.length) {
            sgb[] sgbVarArr3 = (sgb[]) Arrays.copyOf(sgbVarArr2, sgbVarArr2.length * 2);
            this.f = sgbVarArr3;
            this.g = (sgb[]) Arrays.copyOf(sgbVarArr3, sgbVarArr3.length * 2);
        }
        sgb[] sgbVarArr4 = this.f;
        int i3 = this.h;
        sgbVarArr4[i3] = sgbVar;
        int i4 = i3 + 1;
        this.h = i4;
        if (i4 > 1 && sgbVarArr4[i3].b > sgbVar.b) {
            int i5 = 0;
            while (true) {
                i = this.h;
                sgbVarArr = this.g;
                if (i5 >= i) {
                    break;
                }
                sgbVarArr[i5] = this.f[i5];
                i5++;
            }
            Arrays.sort(sgbVarArr, 0, i, new qx7(3));
            for (int i6 = 0; i6 < this.h; i6++) {
                this.f[i6] = this.g[i6];
            }
        }
        sgbVar.a = true;
        sgbVar.a(this);
    }

    public final void k(sgb sgbVar) {
        int i = 0;
        while (i < this.h) {
            if (this.f[i] == sgbVar) {
                while (true) {
                    int i2 = this.h;
                    if (i >= i2 - 1) {
                        this.h = i2 - 1;
                        sgbVar.a = false;
                        return;
                    } else {
                        sgb[] sgbVarArr = this.f;
                        int i3 = i + 1;
                        sgbVarArr[i] = sgbVarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.s40
    public final String toString() {
        n08 n08Var = this.i;
        String strK = px3.k(new StringBuilder(" goal -> ("), this.b, ") : ");
        for (int i = 0; i < this.h; i++) {
            n08Var.b = this.f[i];
            strK = strK + n08Var + " ";
        }
        return strK;
    }
}
