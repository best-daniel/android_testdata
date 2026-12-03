package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class bo3 extends i0 {
    public static final byte[] d = {-87, -42, -21, 69, -15, 60, 112, -126, -128, -60, -106, 123, 35, 31, 94, -83, -10, 88, -21, -92, -64, 55, 41, 29, 56, -39, 107, -16, 37, -54, 78, 23, -8, -23, 114, 13, -58, 21, -76, 58, 40, -105, 95, 11, -63, -34, -93, 100, 56, -75, 100, -22, 44, 23, -97, -48, 18, 62, 109, -72, -6, -59, 121, 4};
    public m0 a;
    public zn3 b;
    public byte[] c;

    @Override // defpackage.i0, defpackage.a0
    public final q0 c() {
        b0 b0Var = new b0(2);
        a0 a0Var = this.a;
        if (a0Var == null) {
            a0Var = this.b;
        }
        b0Var.d(a0Var);
        if (!Arrays.equals(this.c, d)) {
            b0Var.d(new vm3(this.c));
        }
        an3 an3Var = new an3(b0Var, 0);
        an3Var.d = -1;
        return an3Var;
    }
}
