package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hk implements ft2 {
    public final ik a;

    public hk(ik ikVar) {
        this.a = ikVar;
    }

    public final void a(et2 et2Var) {
        ik ikVar = this.a;
        if (et2Var == null) {
            ikVar.a().clearPrimaryClip();
        } else {
            ikVar.a().setPrimaryClip(et2Var.a);
        }
    }
}
