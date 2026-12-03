package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a4b implements d94 {
    public final c4b a;
    public final long b;
    public final Object c;
    public final ji1 d;

    public a4b(c4b c4bVar, long j, Object obj, ji1 ji1Var) {
        this.a = c4bVar;
        this.b = j;
        this.c = obj;
        this.d = ji1Var;
    }

    @Override // defpackage.d94
    public final void a() {
        c4b c4bVar = this.a;
        synchronized (c4bVar) {
            if (this.b >= c4bVar.q()) {
                Object[] objArr = c4bVar.X;
                objArr.getClass();
                long j = this.b;
                if (objArr[((int) j) & (objArr.length - 1)] == this) {
                    hmf.g(objArr, j, hmf.a);
                    c4bVar.l();
                }
            }
        }
    }
}
