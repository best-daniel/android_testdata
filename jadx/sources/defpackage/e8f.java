package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e8f implements o1e {
    public final n1e A1;
    public final o1e X;
    public final bbf Y;
    public final o1e Z;
    public final m1e a;
    public final m1e b;
    public final o1e c;
    public final m1e d;
    public final o1e e;
    public final n1e f;
    public final n1e g;
    public final a3f y1;
    public final n1e z1;

    public e8f(m1e m1eVar, m1e m1eVar2, m1e m1eVar3, m1e m1eVar4, q1e q1eVar, n1e n1eVar, n1e n1eVar2, m1e m1eVar5, bbf bbfVar, pwe pweVar, a3f a3fVar, n1e n1eVar3, n1e n1eVar4) {
        this.a = m1eVar;
        this.b = m1eVar2;
        this.c = m1eVar3;
        this.d = m1eVar4;
        this.e = q1eVar;
        this.f = n1eVar;
        this.g = n1eVar2;
        this.X = m1eVar5;
        this.Y = bbfVar;
        this.Z = pweVar;
        this.y1 = a3fVar;
        this.z1 = n1eVar3;
        this.A1 = n1eVar4;
    }

    @Override // defpackage.jke
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final b8f zzb() {
        mff mffVar = (mff) this.a.zzb();
        mff mffVar2 = (mff) this.b.zzb();
        q5e q5eVar = (q5e) this.c.zzb();
        kff kffVar = (kff) this.d.zzb();
        n9f n9fVar = new n9f();
        if (((n1e) this.f.b).b != null) {
            lb8.a();
            return null;
        }
        qu6 qu6Var = new qu6(22);
        nh5 nh5VarA = this.g.a();
        Object objZzb = this.X.zzb();
        aj0 aj0VarA = this.Y.a();
        aqd aqdVar = new aqd(new r0d(((pwe) this.Z).a, 5), 0);
        a3f a3fVar = this.y1;
        ((n1e) a3fVar.c).a();
        if (this.z1.b == null) {
            return new b8f(mffVar, mffVar2, q5eVar, kffVar, n9fVar, qu6Var, nh5VarA, (gaf) objZzb, aj0VarA, aqdVar, (f0e) this.A1.b);
        }
        lb8.a();
        return null;
    }
}
