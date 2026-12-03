package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class h3d extends h0 implements j3d {
    public l0 a = j3d.t0;
    public p0 b;

    public h3d(int i, int i2, int i3, int i4) {
        vz9 vz9Var = new vz9(3);
        vz9Var.m(new f0(i));
        if (i3 == 0) {
            if (i4 != 0) {
                oq3.n("inconsistent k values");
                throw null;
            }
            vz9Var.m(j3d.u0);
            vz9Var.m(new f0(i2));
        } else {
            if (i3 <= i2 || i4 <= i3) {
                oq3.n("inconsistent k values");
                throw null;
            }
            vz9Var.m(j3d.v0);
            vz9 vz9Var2 = new vz9(3);
            vz9Var2.m(new f0(i2));
            vz9Var2.m(new f0(i3));
            vz9Var2.m(new f0(i4));
            vz9Var.m(new zm3(vz9Var2));
        }
        this.b = new zm3(vz9Var);
    }

    @Override // defpackage.h0
    public final p0 a() {
        vz9 vz9Var = new vz9(3);
        vz9Var.m(this.a);
        vz9Var.m(this.b);
        return new zm3(vz9Var);
    }
}
