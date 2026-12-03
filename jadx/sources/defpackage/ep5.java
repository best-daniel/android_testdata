package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ep5 implements e3b {
    public static final ep5 b = new ep5(0);
    public static final ep5 c = new ep5(1);
    public static final ep5 d = new ep5(2);
    public final /* synthetic */ int a;

    public /* synthetic */ ep5(int i) {
        this.a = i;
    }

    @Override // defpackage.e3b
    public final onf a(long j, vv6 vv6Var, p24 p24Var) {
        switch (this.a) {
            case 0:
                float fZ0 = p24Var.z0(30.0f);
                return new sn8(new fn9(0.0f, -fZ0, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)) + fZ0));
            case 1:
                vv6Var.getClass();
                p24Var.getClass();
                return new sn8(new fn9(-1.0f, -1.0f, Float.intBitsToFloat((int) (j >> 32)) + 1.0f, Float.intBitsToFloat((int) (j & 4294967295L)) + 1.0f));
            case 2:
                float fZ1 = p24Var.z0(30.0f);
                return new sn8(new fn9(-fZ1, 0.0f, Float.intBitsToFloat((int) (j >> 32)) + fZ1, Float.intBitsToFloat((int) (j & 4294967295L))));
            default:
                return new sn8(lq3.h(0L, j));
        }
    }

    public String toString() {
        switch (this.a) {
            case 3:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }
}
