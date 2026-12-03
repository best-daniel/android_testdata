package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bec implements afc {
    public final jfc a;
    public final boolean b;
    public final hi6 c;

    public bec(hi6 hi6Var, jfc jfcVar, boolean z) {
        this.c = hi6Var;
        this.a = jfcVar;
        this.b = z;
    }

    @Override // defpackage.afc
    public final zec b(v7 v7Var, jfc jfcVar) {
        jfc jfcVar2 = this.a;
        if (jfcVar2.equals(jfcVar) || (this.b && jfcVar2.b == jfcVar.a)) {
            return new cec(this.c, v7Var, jfcVar, this, true);
        }
        return null;
    }
}
