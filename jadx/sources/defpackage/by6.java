package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class by6 {
    public final int a;
    public final ay6[] b;
    public final gi4 c;
    public final List d;
    public final int e;
    public final int f;
    public final int g;

    public by6(int i, ay6[] ay6VarArr, gi4 gi4Var, List list, int i2) {
        this.a = i;
        this.b = ay6VarArr;
        this.c = gi4Var;
        this.d = list;
        this.e = i2;
        int iMax = 0;
        for (ay6 ay6Var : ay6VarArr) {
            iMax = Math.max(iMax, ay6Var.n);
        }
        this.f = iMax;
        int i3 = iMax + this.e;
        this.g = i3 >= 0 ? i3 : 0;
    }

    public final ay6[] a(int i, int i2, int i3) {
        ay6[] ay6VarArr = this.b;
        int length = ay6VarArr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < length) {
            ay6 ay6Var = ay6VarArr[i4];
            int i7 = i5 + 1;
            int i8 = (int) ((dj5) this.d.get(i5)).a;
            ay6Var.l(i, this.c.b[i6], i2, i3, this.a, i6);
            i6 += i8;
            i4++;
            i5 = i7;
        }
        return ay6VarArr;
    }
}
