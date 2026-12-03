package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cu3 {
    public int a;
    public boolean b;
    public int c;
    public float d;
    public Object e;

    public static int a(k07 k07Var, boolean z) {
        return z ? ((l07) jv2.W(k07Var.k)).a + 1 : ((l07) jv2.N(k07Var.k)).a - 1;
    }

    public static int b(zx6 zx6Var, boolean z) {
        an8 an8Var = an8.a;
        if (z) {
            ay6 ay6Var = (ay6) jv2.W(zx6Var.m);
            return (zx6Var.q == an8Var ? ay6Var.u : ay6Var.v) + 1;
        }
        ay6 ay6Var2 = (ay6) jv2.N(zx6Var.m);
        return (zx6Var.q == an8Var ? ay6Var2.u : ay6Var2.v) - 1;
    }
}
