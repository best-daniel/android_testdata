package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c95 implements jqa {
    public final SparseArray a;
    public final SparseArray b;
    public final long c;
    public final long d;
    public final int e;

    public c95(SparseArray sparseArray, SparseArray sparseArray2, long j, long j2, int i) {
        this.a = sparseArray;
        this.b = sparseArray2;
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    @Override // defpackage.jqa
    public final boolean b() {
        return true;
    }

    @Override // defpackage.jqa
    public final iqa e(long j) {
        SparseArray sparseArray = this.a;
        int i = this.e;
        long[] jArr = (long[]) sparseArray.get(i);
        SparseArray sparseArray2 = this.b;
        long[] jArr2 = (long[]) sparseArray2.get(i);
        if (jArr == null || jArr2 == null) {
            jArr = (long[]) sparseArray.get(i);
            jArr2 = (long[]) sparseArray2.get(i);
            if (jArr == null || jArr2 == null) {
                jArr = (long[]) sparseArray.valueAt(0);
                jArr2 = (long[]) sparseArray2.valueAt(0);
            }
        }
        if (jArr.length == 0 || j < jArr[0]) {
            lqa lqaVar = new lqa(0L, this.d);
            return new iqa(lqaVar, lqaVar);
        }
        int iD = mmc.d(jArr, j, true);
        lqa lqaVar2 = new lqa(jArr[iD], jArr2[iD]);
        return new iqa(lqaVar2, lqaVar2);
    }

    @Override // defpackage.jqa
    public final long g() {
        return this.c;
    }
}
