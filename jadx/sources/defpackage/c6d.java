package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c6d extends d6d {
    public final transient int X;
    public final transient int Y;
    public final /* synthetic */ d6d Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6d(d6d d6dVar, int i, int i2) {
        super(0);
        this.Z = d6dVar;
        this.X = i;
        this.Y = i2;
    }

    @Override // defpackage.a6d
    public final int c() {
        return this.Z.f() + this.X + this.Y;
    }

    @Override // defpackage.a6d
    public final int f() {
        return this.Z.f() + this.X;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ymf.a(i, this.Y);
        return this.Z.get(i + this.X);
    }

    @Override // defpackage.a6d
    public final Object[] h() {
        return this.Z.h();
    }

    @Override // defpackage.d6d, java.util.List
    /* JADX INFO: renamed from: s */
    public final d6d subList(int i, int i2) {
        ymf.b(i, i2, this.Y);
        int i3 = this.X;
        return this.Z.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.Y;
    }
}
