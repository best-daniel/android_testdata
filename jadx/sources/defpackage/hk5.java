package defpackage;

import org.bouncycastle.crypto.DataLengthException;

/* JADX INFO: loaded from: classes2.dex */
public final class hk5 {
    public static final byte[] c = pob.b("HPKE-v1");
    public final zh1 a;
    public final int b;

    public hk5(short s) {
        ev4 f4aVar;
        if (s == 1) {
            f4aVar = new f4a();
        } else if (s == 2) {
            f4aVar = new g4a();
        } else {
            if (s != 3) {
                oq3.n("invalid kdf id");
                throw null;
            }
            f4aVar = new i4a();
        }
        zh1 zh1Var = new zh1();
        int iE = f4aVar.e();
        ik5 ik5Var = new ik5();
        ik5Var.a = f4aVar;
        int iF = f4aVar.f();
        ik5Var.b = iF;
        ik5Var.c = iE;
        ik5Var.f = new byte[iE];
        ik5Var.g = new byte[iE + iF];
        zh1Var.c = ik5Var;
        zh1Var.a = f4aVar.f();
        this.a = zh1Var;
        this.b = f4aVar.f();
    }

    public final byte[] a(byte[] bArr, byte[] bArr2, String str, byte[] bArr3, int i) {
        if (i > 65536) {
            oq3.n("Expand length cannot be larger than 2^16");
            return null;
        }
        byte[] bArr4 = new byte[2];
        eof.k((short) i, bArr4, 0);
        byte[] bArrF = hrd.f(hrd.h(bArr4, c, bArr2, pob.b(str)), bArr3);
        byte[] bArrE = hrd.e(bArr);
        byte[] bArrE2 = bArrF == null ? new byte[0] : hrd.e(bArrF);
        zh1 zh1Var = this.a;
        ik5 ik5Var = (ik5) zh1Var.c;
        byte[] bArrE3 = hrd.e(bArrE);
        ik5Var.b(new kr6(bArrE3, bArrE3.length));
        zh1Var.d = hrd.e(bArrE2);
        zh1Var.b = 0;
        int i2 = zh1Var.a;
        zh1Var.e = new byte[i2];
        byte[] bArr5 = new byte[i];
        if (i > i2 * 255) {
            throw new DataLengthException("HKDF may only be used for 255 * HashLen bytes of output");
        }
        if (0 % i2 == 0) {
            zh1Var.b();
        }
        int i3 = zh1Var.b % i2;
        int iMin = Math.min(i2 - i3, i);
        System.arraycopy((byte[]) zh1Var.e, i3, bArr5, 0, iMin);
        zh1Var.b += iMin;
        int i4 = i - iMin;
        while (i4 > 0) {
            zh1Var.b();
            int iMin2 = Math.min(i2, i4);
            System.arraycopy((byte[]) zh1Var.e, 0, bArr5, iMin, iMin2);
            zh1Var.b += iMin2;
            i4 -= iMin2;
            iMin += iMin2;
        }
        return bArr5;
    }

    public final byte[] b(String str, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            bArr = new byte[this.b];
        }
        byte[] bArrH = hrd.h(c, bArr2, pob.b(str), bArr3);
        zh1 zh1Var = this.a;
        int i = zh1Var.a;
        ik5 ik5Var = (ik5) zh1Var.c;
        ik5Var.b(new kr6(bArr, bArr.length));
        ik5Var.c(bArrH, 0, bArrH.length);
        byte[] bArr4 = new byte[i];
        ik5Var.a(bArr4);
        return bArr4;
    }
}
