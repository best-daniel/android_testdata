package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dc9 extends kf3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ec9 Y;
    public int Z;
    public boolean a;
    public float b;
    public float c;
    public float d;
    public float e;
    public lo9 f;
    public lo9 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc9(ec9 ec9Var, kf3 kf3Var) {
        super(kf3Var);
        this.Y = ec9Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.f(false, 0.0f, this);
    }
}
