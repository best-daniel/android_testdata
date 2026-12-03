package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class cl0 implements jqa {
    public final /* synthetic */ int a;
    public final long b;
    public final Object c;

    public cl0(long j, long j2) {
        this.a = 2;
        this.b = j;
        lqa lqaVar = j2 == 0 ? lqa.c : new lqa(0L, j2);
        this.c = new iqa(lqaVar, lqaVar);
    }

    @Override // defpackage.jqa
    public final boolean b() {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.jqa
    public final iqa e(long j) {
        int i = this.a;
        int i2 = 1;
        Object obj = this.c;
        switch (i) {
            case 0:
                dl0 dl0Var = (dl0) obj;
                iqa iqaVarB = dl0Var.i[0].b(j);
                while (true) {
                    vr2[] vr2VarArr = dl0Var.i;
                    if (i2 >= vr2VarArr.length) {
                        return iqaVarB;
                    }
                    iqa iqaVarB2 = vr2VarArr[i2].b(j);
                    if (iqaVarB2.a.b < iqaVarB.a.b) {
                        iqaVarB = iqaVarB2;
                    }
                    i2++;
                }
                break;
            case 1:
                s15 s15Var = (s15) obj;
                s15Var.k.getClass();
                hs3 hs3Var = s15Var.k;
                long[] jArr = (long[]) hs3Var.b;
                long[] jArr2 = (long[]) hs3Var.c;
                int iD = mmc.d(jArr, mmc.h((((long) s15Var.e) * j) / 1000000, 0L, s15Var.j - 1), false);
                long j2 = iD == -1 ? 0L : jArr[iD];
                long j3 = iD != -1 ? jArr2[iD] : 0L;
                int i3 = s15Var.e;
                long j4 = (j2 * 1000000) / ((long) i3);
                long j5 = this.b;
                lqa lqaVar = new lqa(j4, j3 + j5);
                if (j4 == j || iD == jArr.length - 1) {
                    return new iqa(lqaVar, lqaVar);
                }
                int i4 = iD + 1;
                return new iqa(lqaVar, new lqa((jArr[i4] * 1000000) / ((long) i3), j5 + jArr2[i4]));
            default:
                return (iqa) obj;
        }
    }

    @Override // defpackage.jqa
    public final long g() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((s15) this.c).b();
            default:
                return this.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public cl0(long j) {
        this(j, 0L);
        this.a = 2;
    }

    public /* synthetic */ cl0(Object obj, long j, int i) {
        this.a = i;
        this.c = obj;
        this.b = j;
    }
}
