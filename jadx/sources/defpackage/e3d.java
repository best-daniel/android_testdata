package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e3d {
    public c3d a;

    public abstract c3d a();

    public final synchronized c3d b() {
        c3d c3dVarA;
        c3dVarA = this.a;
        if (c3dVarA == null) {
            c3dVarA = a();
            this.a = c3dVarA;
        }
        return c3dVarA;
    }
}
