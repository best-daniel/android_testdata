package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dz6 {
    public bd3 b;
    public int c;
    public int d;
    public int f;
    public int g;
    public final /* synthetic */ fz6 h;
    public zy6[] a = v7f.a;
    public int e = 1;

    public dz6(fz6 fz6Var) {
        this.h = fz6Var;
    }

    public static void b(dz6 dz6Var, mz6 mz6Var, xh3 xh3Var, ni5 ni5Var, int i, int i2) {
        dz6Var.h.getClass();
        long jI = mz6Var.i(0);
        dz6Var.a(mz6Var, xh3Var, ni5Var, i, i2, (int) (!mz6Var.g() ? jI & 4294967295L : jI >> 32));
    }

    public final void a(mz6 mz6Var, xh3 xh3Var, ni5 ni5Var, int i, int i2, int i3) {
        zy6[] zy6VarArr;
        zy6[] zy6VarArr2 = this.a;
        int length = zy6VarArr2.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                this.f = i;
                this.g = i2;
                break;
            } else {
                zy6 zy6Var = zy6VarArr2[i4];
                if (zy6Var != null && zy6Var.f) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        int iB = mz6Var.b();
        int length2 = this.a.length;
        while (true) {
            zy6VarArr = this.a;
            if (iB >= length2) {
                break;
            }
            zy6 zy6Var2 = zy6VarArr[iB];
            if (zy6Var2 != null) {
                zy6Var2.c();
            }
            iB++;
        }
        if (zy6VarArr.length != mz6Var.b()) {
            this.a = (zy6[]) Arrays.copyOf(this.a, mz6Var.b());
        }
        this.b = new bd3(mz6Var.f());
        this.c = i3;
        this.d = mz6Var.j();
        this.e = mz6Var.d();
        int iB2 = mz6Var.b();
        for (int i5 = 0; i5 < iB2; i5++) {
            Object objE = mz6Var.e(i5);
            qy6 qy6Var = objE instanceof qy6 ? (qy6) objE : null;
            zy6[] zy6VarArr3 = this.a;
            if (qy6Var == null) {
                zy6 zy6Var3 = zy6VarArr3[i5];
                if (zy6Var3 != null) {
                    zy6Var3.c();
                }
                this.a[i5] = null;
            } else {
                zy6 zy6Var4 = zy6VarArr3[i5];
                if (zy6Var4 == null) {
                    zy6Var4 = new zy6(xh3Var, ni5Var, new nd6(this.h, 4));
                    this.a[i5] = zy6Var4;
                }
                zy6Var4.d = qy6Var.C1;
                zy6Var4.e = qy6Var.D1;
            }
        }
    }
}
