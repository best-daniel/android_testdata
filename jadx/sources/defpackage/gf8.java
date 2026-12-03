package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gf8 implements hp8 {
    public final hp8 a;

    public gf8(hp8 hp8Var) {
        this.a = hp8Var;
    }

    @Override // defpackage.hp8
    public final gp8 a() {
        return new ff8(this.a.a());
    }

    public final boolean equals(Object obj) {
        return (obj instanceof gf8) && ((gf8) obj).a.equals(this.a);
    }

    @Override // defpackage.hp8
    public final int hashCode() {
        return this.a.hashCode();
    }
}
