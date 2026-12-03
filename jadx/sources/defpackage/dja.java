package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dja {
    public final gja a;
    public final zf6 b;
    public Integer c;

    public dja(gja gjaVar, zf6 zf6Var) {
        gjaVar.getClass();
        zf6Var.getClass();
        this.a = gjaVar;
        this.b = zf6Var;
    }

    public final void a() {
        ma5 ma5Var;
        v7 v7Var;
        jg jgVar;
        int iG = this.a.g();
        Integer num = this.c;
        if (num != null && iG == num.intValue()) {
            return;
        }
        this.c = Integer.valueOf(iG);
        zf6 zf6Var = this.b;
        tf6 tf6Var = zf6Var.b;
        if (tf6Var == null) {
            return;
        }
        double d = ((double) iG) / ((double) zf6Var.p);
        Function1 function1 = zf6Var.k;
        if (function1 != null) {
            function1.invoke(Double.valueOf(d));
        }
        Function1 function2 = zf6Var.l;
        if (function2 != null) {
            function2.invoke(Double.valueOf(d));
        }
        v7 v7Var2 = zf6Var.f;
        if (v7Var2 != null && (jgVar = (jg) v7Var2.e) != null) {
            jgVar.invoke(Double.valueOf(d));
        }
        if (zf6Var.e == 0 && ((Boolean) tf6Var.g.invoke()).booleanValue() && (v7Var = zf6Var.f) != null) {
            v7Var.d = null;
        }
        int iIntValue = ((Number) tf6Var.c.invoke()).intValue();
        int iIntValue2 = ((Number) tf6Var.d.invoke()).intValue();
        int i = zf6Var.q;
        int i2 = (iIntValue2 - i) - zf6Var.r;
        int i3 = (i + i2) - (iG + iIntValue);
        if (i2 <= iIntValue || i3 >= ((double) iIntValue) * 2.0d || (ma5Var = zf6Var.n) == null) {
            return;
        }
        ma5Var.invoke();
    }
}
