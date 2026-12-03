package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class iae implements r8e {
    public final f7e a;
    public final p8e b;

    public iae(f7e f7eVar, p8e p8eVar) {
        crf.c("error must not be OK", !f7eVar.g());
        this.a = f7eVar;
        this.b = p8eVar;
    }

    @Override // defpackage.r8e
    public final o8e a(z71 z71Var, y5e y5eVar, u1e u1eVar, e2e[] e2eVarArr) {
        return new hae(this.a, this.b, e2eVarArr);
    }

    @Override // defpackage.m3e
    public final n3e zzc() {
        throw new UnsupportedOperationException("Not a real transport");
    }
}
