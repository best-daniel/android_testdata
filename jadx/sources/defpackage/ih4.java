package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class ih4 extends i0 {
    public final t0 a;

    public ih4(int i, BigInteger bigInteger, mm3 mm3Var, z2d z2dVar) {
        int i2 = (i + 7) / 8;
        BigInteger bigInteger2 = is0.a;
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length != i2) {
            int i3 = (byteArray[0] != 0 || byteArray.length == 1) ? 0 : 1;
            int length = byteArray.length - i3;
            if (length > i2) {
                oq3.n("standard length exceeded for value");
                throw null;
            }
            byte[] bArr = new byte[i2];
            System.arraycopy(byteArray, i3, bArr, i2 - length, length);
            byteArray = bArr;
        }
        b0 b0Var = new b0(4);
        b0Var.d(g0.f);
        b0Var.d(new vm3(byteArray));
        b0Var.d(new vn0(true, 0, (a0) z2dVar, 1));
        b0Var.d(new vn0(true, 1, (a0) mm3Var, 1));
        an3 an3Var = new an3(b0Var, 0);
        an3Var.d = -1;
        this.a = an3Var;
    }

    @Override // defpackage.i0, defpackage.a0
    public final q0 c() {
        return this.a;
    }

    public ih4(t0 t0Var) {
        this.a = t0Var;
    }
}
