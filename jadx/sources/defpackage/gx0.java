package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gx0 extends u14 implements tta {
    public dx0 E1;
    public float F1;
    public rgb G1;
    public e3b H1;
    public final y51 I1;

    public gx0(float f, rgb rgbVar, e3b e3bVar) {
        this.F1 = f;
        this.G1 = rgbVar;
        this.H1 = e3bVar;
        y51 y51Var = new y51(new a61(), new y1(this, 13));
        a1(y51Var);
        this.I1 = y51Var;
    }

    @Override // defpackage.tta
    public final void J0(eua euaVar) {
        cua.i(euaVar, this.H1);
    }

    @Override // defpackage.t08
    public final boolean P0() {
        return false;
    }

    @Override // defpackage.tta
    public final boolean k() {
        return false;
    }
}
