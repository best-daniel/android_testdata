package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dbd extends nbd {
    public final transient int X;
    public final transient int Y;
    public final /* synthetic */ nbd Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dbd(nbd nbdVar, int i, int i2) {
        super(1);
        this.Z = nbdVar;
        this.X = i;
        this.Y = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        e50.d(i, this.Y);
        return this.Z.get(i + this.X);
    }

    @Override // defpackage.a6d
    public final int j() {
        return this.Z.n() + this.X + this.Y;
    }

    @Override // defpackage.a6d
    public final int n() {
        return this.Z.n() + this.X;
    }

    @Override // defpackage.a6d
    public final Object[] q() {
        return this.Z.q();
    }

    @Override // defpackage.nbd, java.util.List
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final nbd subList(int i, int i2) {
        e50.f(i, i2, this.Y);
        int i3 = this.X;
        return this.Z.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Y;
    }
}
