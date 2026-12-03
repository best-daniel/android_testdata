package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i07 extends aq0 {
    public final /* synthetic */ int A1;
    public final /* synthetic */ long B1;
    public final /* synthetic */ p07 C1;
    public final /* synthetic */ int X;
    public final /* synthetic */ ds0 Y;
    public final /* synthetic */ es0 Z;
    public final g07 b;
    public final lz6 c;
    public final long d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ lz6 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ boolean y1;
    public final /* synthetic */ int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i07(long j, boolean z, g07 g07Var, lz6 lz6Var, int i, int i2, ds0 ds0Var, es0 es0Var, boolean z2, int i3, int i4, long j2, p07 p07Var) {
        super(7);
        this.e = z;
        this.f = lz6Var;
        this.g = i;
        this.X = i2;
        this.Y = ds0Var;
        this.Z = es0Var;
        this.y1 = z2;
        this.z1 = i3;
        this.A1 = i4;
        this.B1 = j2;
        this.C1 = p07Var;
        this.b = g07Var;
        this.c = lz6Var;
        this.d = dd3.b(0, z ? bd3.h(j) : Integer.MAX_VALUE, 0, z ? Integer.MAX_VALUE : bd3.g(j), 5);
    }

    public final l07 A0(int i, long j) {
        g07 g07Var = this.b;
        Object objB = g07Var.b(i);
        Object objA = g07Var.b.a(i);
        return new l07(i, A(this.c, i, j), this.e, this.Y, this.Z, this.f.b.getLayoutDirection(), this.y1, this.z1, this.A1, i == this.g + (-1) ? 0 : this.X, this.B1, objB, objA, this.C1.n, j);
    }

    @Override // defpackage.aq0
    public final mz6 o(int i, int i2, int i3, long j) {
        return A0(i, j);
    }
}
