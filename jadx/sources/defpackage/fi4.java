package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fi4 {
    public final zr2 a;
    public final long[] b;

    public fi4(int i) {
        switch (i) {
            case 1:
                this.a = new zr2(20);
                this.b = new long[10];
                break;
            default:
                fi4 fi4Var = qze.b;
                this.a = new zr2(fi4Var.a);
                this.b = Arrays.copyOf(fi4Var.b, 10);
                break;
        }
    }

    public static void a(fi4 fi4Var, fi4 fi4Var2) {
        zr2 zr2Var = fi4Var.a;
        long[] jArr = (long[]) zr2Var.b;
        zr2 zr2Var2 = fi4Var2.a;
        long[] jArr2 = (long[]) zr2Var2.b;
        long[] jArr3 = fi4Var2.b;
        b1f.d(jArr, jArr2, jArr3);
        long[] jArr4 = (long[]) zr2Var.c;
        long[] jArr5 = (long[]) zr2Var2.c;
        long[] jArr6 = (long[]) zr2Var2.d;
        b1f.d(jArr4, jArr5, jArr6);
        b1f.d((long[]) zr2Var.d, jArr6, jArr3);
        b1f.d(fi4Var.b, (long[]) zr2Var2.b, jArr5);
    }

    public fi4(zr2 zr2Var, long[] jArr) {
        this.a = zr2Var;
        this.b = jArr;
    }
}
