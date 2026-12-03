package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h37 extends etc {
    public final o58 a;

    public h37() {
        o58 o58Var = oa6.a;
        this.a = new o58();
    }

    @Override // defpackage.etc
    public final void onCleared() {
        o58 o58Var = this.a;
        int[] iArr = o58Var.b;
        Object[] objArr = o58Var.c;
        long[] jArr = o58Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        int i5 = iArr[i4];
                        g68 g68Var = (g68) objArr[i4];
                        Object[] objArr2 = g68Var.a;
                        int i6 = g68Var.b;
                        for (int i7 = 0; i7 < i6; i7++) {
                            g37 g37Var = (g37) objArr2[i7];
                            ki1 ki1Var = g37Var.d;
                            if (ki1Var != null) {
                                ki1Var.cancel();
                            }
                            g37Var.d = null;
                            sn7 sn7Var = (sn7) g37Var.a.b;
                            sn7Var.b = true;
                            sn7Var.a = false;
                            sn7Var.a();
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }
}
