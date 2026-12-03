package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hlb extends t08 implements oc4 {
    @Override // defpackage.oc4
    public final void w0(nw6 nw6Var) {
        oo9 oo9Var = new oo9();
        kv2.t(this, pt2.Z, new fa0(oo9Var, 3));
        Object obj = oo9Var.a;
        if (obj == null) {
            oq3.n("Required value was null.");
            return;
        }
        flb flbVar = (flb) obj;
        pi5 pi5VarB = flbVar.I1;
        if (pi5VarB == null) {
            pi5VarB = ((zk) anf.k(flbVar)).getGraphicsContext().b();
            flbVar.I1 = pi5VarB;
        }
        pc4.y0(nw6Var, pi5VarB, new a36(nw6Var, 3));
    }
}
