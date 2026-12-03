package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ht2 implements y8a {
    public final y8a a;
    public final boolean b;
    public boolean c;
    public final /* synthetic */ it2 d;

    public ht2(it2 it2Var, y8a y8aVar, boolean z) {
        this.d = it2Var;
        this.a = y8aVar;
        this.b = z;
    }

    @Override // defpackage.y8a
    public final int b() {
        int iB = this.a.b();
        if (this.d.Z != Long.MIN_VALUE) {
            iB |= 1;
        }
        return this.b ? (iB & (-3)) | 4 : iB;
    }

    @Override // defpackage.y8a
    public final void i() {
        this.a.i();
    }

    @Override // defpackage.y8a
    public final boolean isReady() {
        return !this.d.n() && this.a.isReady();
    }

    @Override // defpackage.y8a
    public final int j(long j) {
        if (this.d.n()) {
            return -3;
        }
        return this.a.j(j);
    }

    @Override // defpackage.y8a
    public final int m(hs3 hs3Var, gr3 gr3Var, int i) {
        it2 it2Var = this.d;
        if (it2Var.n()) {
            return -3;
        }
        boolean z = it2Var.z1;
        y8a y8aVar = this.a;
        if (z) {
            int iM = y8aVar.m(hs3Var, gr3Var, i);
            if (iM != -5) {
                return iM;
            }
            it2.t(hs3Var, it2Var.Y, it2Var.Z);
            return -5;
        }
        if (this.c) {
            gr3Var.b = 4;
            return -4;
        }
        long jQ = it2Var.q();
        int iM2 = y8aVar.m(hs3Var, gr3Var, i);
        if (it2Var.X != -9223372036854775807L && iM2 != -3) {
            it2Var.X = -9223372036854775807L;
        }
        if (iM2 == -5) {
            it2.t(hs3Var, it2Var.Y, it2Var.Z);
            return -5;
        }
        long j = it2Var.Z;
        if (j == Long.MIN_VALUE || ((iM2 != -4 || gr3Var.g < j) && !(iM2 == -3 && jQ == Long.MIN_VALUE && !gr3Var.f))) {
            return iM2;
        }
        gr3Var.m();
        gr3Var.b = 4;
        this.c = true;
        return -4;
    }
}
