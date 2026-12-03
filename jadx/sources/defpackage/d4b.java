package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d4b extends j4 {
    public long a;
    public ji1 b;

    @Override // defpackage.j4
    public final boolean a(i4 i4Var) {
        c4b c4bVar = (c4b) i4Var;
        if (this.a >= 0) {
            return false;
        }
        long j = c4bVar.Y;
        if (j < c4bVar.Z) {
            c4bVar.Z = j;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.j4
    public final jf3[] b(i4 i4Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((c4b) i4Var).w(j);
    }
}
