package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class gg4 extends orf {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ pg4 d;

    public gg4(pg4 pg4Var, int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
        this.d = pg4Var;
    }

    @Override // defpackage.orf
    public final int b() {
        return this.a;
    }

    @Override // defpackage.orf
    public final hh4 d(int i) {
        int i2 = this.b;
        byte[] bArr = new byte[i2];
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < this.a; i4++) {
            int i5 = ((i4 ^ i) - 1) >> 31;
            for (int i6 = 0; i6 < i2; i6++) {
                byte b = bArr[i6];
                byte[] bArr3 = this.c;
                bArr[i6] = (byte) (b ^ (bArr3[i3 + i6] & i5));
                bArr2[i6] = (byte) (bArr2[i6] ^ (bArr3[(i3 + i2) + i6] & i5));
            }
            i3 += i2 * 2;
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        pg4 pg4Var = this.d;
        return pg4Var.e(pg4Var.j(bigInteger), pg4Var.j(new BigInteger(1, bArr2)));
    }

    @Override // defpackage.orf
    public final hh4 e(int i) {
        int i2 = this.b;
        byte[] bArr = new byte[i2];
        byte[] bArr2 = new byte[i2];
        int i3 = i * i2 * 2;
        for (int i4 = 0; i4 < i2; i4++) {
            byte[] bArr3 = this.c;
            bArr[i4] = bArr3[i3 + i4];
            bArr2[i4] = bArr3[i3 + i2 + i4];
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        pg4 pg4Var = this.d;
        return pg4Var.e(pg4Var.j(bigInteger), pg4Var.j(new BigInteger(1, bArr2)));
    }
}
