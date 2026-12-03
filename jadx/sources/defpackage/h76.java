package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h76 implements jqa {
    public final jk7 a;
    public final jk7 b;
    public long c;

    public h76(long j, long[] jArr, long[] jArr2) {
        jk7 jk7Var;
        jk7 jk7Var2;
        crf.f(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            jk7Var = new jk7(length);
            this.a = jk7Var;
            jk7Var2 = new jk7(length);
            this.b = jk7Var2;
        } else {
            int i = length + 1;
            jk7Var = new jk7(i);
            this.a = jk7Var;
            jk7Var2 = new jk7(i);
            this.b = jk7Var2;
            jk7Var.a(0L);
            jk7Var2.a(0L);
        }
        jk7Var.b(jArr);
        jk7Var2.b(jArr2);
        this.c = j;
    }

    @Override // defpackage.jqa
    public final boolean b() {
        return this.b.b > 0;
    }

    @Override // defpackage.jqa
    public final iqa e(long j) {
        jk7 jk7Var = this.b;
        if (jk7Var.b == 0) {
            lqa lqaVar = lqa.c;
            return new iqa(lqaVar, lqaVar);
        }
        int iB = mmc.b(jk7Var, j);
        long jD = jk7Var.d(iB);
        jk7 jk7Var2 = this.a;
        lqa lqaVar2 = new lqa(jD, jk7Var2.d(iB));
        if (jD == j || iB == jk7Var.b - 1) {
            return new iqa(lqaVar2, lqaVar2);
        }
        int i = iB + 1;
        return new iqa(lqaVar2, new lqa(jk7Var.d(i), jk7Var2.d(i)));
    }

    @Override // defpackage.jqa
    public final long g() {
        return this.c;
    }
}
