package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b46 extends ir8 {
    public final e26 f;

    public b46(e26 e26Var) {
        this.f = e26Var;
    }

    @Override // defpackage.ir8
    public final long h() {
        e26 e26Var = this.f;
        int width = e26Var.getWidth();
        float f = width > 0 ? width : Float.NaN;
        int height = e26Var.getHeight();
        return (((long) Float.floatToRawIntBits(height > 0 ? height : Float.NaN)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32);
    }

    @Override // defpackage.ir8
    public final void i(pc4 pc4Var) {
        e26 e26Var = this.f;
        int width = e26Var.getWidth();
        float fIntBitsToFloat = width > 0 ? Float.intBitsToFloat((int) (pc4Var.f() >> 32)) / width : 1.0f;
        int height = e26Var.getHeight();
        float fIntBitsToFloat2 = height > 0 ? Float.intBitsToFloat((int) (pc4Var.f() & 4294967295L)) / height : 1.0f;
        b20 b20VarP0 = pc4Var.p0();
        long jL = b20VarP0.L();
        b20VarP0.B().i();
        try {
            ((h9d) b20VarP0.a).x(fIntBitsToFloat, fIntBitsToFloat2, 0L);
            e26Var.c(dk.a(pc4Var.p0().B()));
        } finally {
            ch0.u(b20VarP0, jL);
        }
    }
}
