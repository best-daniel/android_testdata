package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h8c implements xv9 {
    public final long b;
    public final xv9 c;

    public h8c(long j, xv9 xv9Var) {
        frf.a("Timeout must be non-negative.", j >= 0);
        this.b = j;
        this.c = xv9Var;
    }

    @Override // defpackage.xv9
    public final long a() {
        return this.b;
    }

    @Override // defpackage.xv9
    public final wv9 b(jg1 jg1Var) {
        wv9 wv9VarB = this.c.b(jg1Var);
        long j = this.b;
        return (j <= 0 || jg1Var.b < j - wv9VarB.a) ? wv9VarB : wv9.d;
    }
}
