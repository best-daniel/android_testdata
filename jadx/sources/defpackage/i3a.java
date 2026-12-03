package defpackage;

import java.io.IOException;
import java.io.Serializable;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;
import java.util.List;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i3a implements ig9 {
    public int a;
    public int b;
    public int c;
    public final Object d;
    public Serializable e;

    public i3a(RSAPrivateCrtKey rSAPrivateCrtKey, int i, int i2, int i3) throws GeneralSecurityException {
        if (!ksb.c(2)) {
            s16.m("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        mnc.e(i);
        mnc.c(rSAPrivateCrtKey.getModulus().bitLength());
        mnc.d(rSAPrivateCrtKey.getPublicExponent());
        this.d = rSAPrivateCrtKey;
        this.e = (RSAPublicKey) ((KeyFactory) gp4.g.a.z("RSA")).generatePublic(new RSAPublicKeySpec(rSAPrivateCrtKey.getModulus(), rSAPrivateCrtKey.getPublicExponent()));
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public void a() {
        int i = this.c;
        this.c = i == Integer.MIN_VALUE ? this.a : i + this.b;
        this.e = ((String) this.d) + this.c;
    }

    public void b() {
        if (this.c != Integer.MIN_VALUE) {
            return;
        }
        oq3.j("generateNewId() must be called before retrieving ids.");
    }

    public byte[] c(byte[] bArr) throws GeneralSecurityException {
        int i;
        RSAPublicKey rSAPublicKey = (RSAPublicKey) this.e;
        int iBitLength = rSAPublicKey.getModulus().bitLength();
        int i2 = iBitLength - 1;
        int i3 = this.a;
        mnc.e(i3);
        MessageDigest messageDigest = (MessageDigest) gp4.e.a.z(c6f.d(i3));
        byte[] bArrDigest = messageDigest.digest(bArr);
        int digestLength = messageDigest.getDigestLength();
        int i4 = 1;
        int i5 = ((iBitLength - 2) / 8) + 1;
        int i6 = this.c;
        if (i5 < digestLength + i6 + 2) {
            s16.m("encoding error");
            return null;
        }
        byte[] bArrA = kl9.a(i6);
        int i7 = digestLength + 8;
        byte[] bArr2 = new byte[i7 + i6];
        System.arraycopy(bArrDigest, 0, bArr2, 8, digestLength);
        System.arraycopy(bArrA, 0, bArr2, i7, bArrA.length);
        byte[] bArrDigest2 = messageDigest.digest(bArr2);
        int i8 = (i5 - digestLength) - 1;
        byte[] bArr3 = new byte[i8];
        int i9 = (i5 - i6) - digestLength;
        bArr3[i9 - 2] = 1;
        System.arraycopy(bArrA, 0, bArr3, i9 - 1, bArrA.length);
        byte[] bArrC = c6f.c(bArrDigest2, i8, this.b);
        byte[] bArr4 = new byte[i8];
        for (int i10 = 0; i10 < i8; i10++) {
            bArr4[i10] = (byte) (bArr3[i10] ^ bArrC[i10]);
        }
        int i11 = 0;
        while (true) {
            i = i4;
            if (i11 >= (((long) i5) * 8) - ((long) i2)) {
                break;
            }
            int i12 = i11 / 8;
            bArr4[i12] = (byte) ((~(i << (7 - (i11 % 8)))) & bArr4[i12]);
            i11++;
            i4 = i;
        }
        int i13 = digestLength + i8;
        byte[] bArr5 = new byte[i13 + 1];
        System.arraycopy(bArr4, 0, bArr5, 0, i8);
        System.arraycopy(bArrDigest2, 0, bArr5, i8, bArrDigest2.length);
        bArr5[i13] = -68;
        gp4 gp4Var = gp4.b;
        Cipher cipher = (Cipher) gp4Var.a.z("RSA/ECB/NOPADDING");
        cipher.init(2, (RSAPrivateCrtKey) this.d);
        byte[] bArrDoFinal = cipher.doFinal(bArr5);
        Cipher cipher2 = (Cipher) gp4Var.a.z("RSA/ECB/NOPADDING");
        cipher2.init(i, rSAPublicKey);
        if (new BigInteger(i, bArr5).equals(new BigInteger(i, cipher2.doFinal(bArrDoFinal)))) {
            return bArrDoFinal;
        }
        ms4.h("Security bug: RSA signature computation error");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    public void d(List list) throws IOException {
        int i;
        int i2;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            tie tieVar = (tie) list.get(i3);
            e51 e51VarQ = tieVar.a.q();
            e51 e51Var = tieVar.b;
            Integer num = (Integer) vie.c.get(e51VarQ);
            if (num != null) {
                int iIntValue = num.intValue();
                i2 = iIntValue + 1;
                if (i2 < 2 || i2 > 7) {
                    i = i2;
                    i2 = -1;
                } else {
                    tie[] tieVarArr = vie.b;
                    if (tieVarArr[iIntValue].b.equals(e51Var)) {
                        i = i2;
                    } else if (tieVarArr[i2].b.equals(e51Var)) {
                        i2 = iIntValue + 2;
                        i = i2;
                    } else {
                        i = i2;
                        i2 = -1;
                    }
                }
            } else {
                i = -1;
                i2 = -1;
            }
            if (i2 == -1) {
                int i4 = this.b;
                while (true) {
                    i4++;
                    tie[] tieVarArr2 = (tie[]) this.e;
                    if (i4 >= tieVarArr2.length) {
                        i2 = -1;
                        break;
                    }
                    if (tieVarArr2[i4].a.equals(e51VarQ)) {
                        if (((tie[]) this.e)[i4].b.equals(e51Var)) {
                            int i5 = i4 - this.b;
                            int length = vie.b.length;
                            i2 = i5 + 61;
                            break;
                        } else if (i == -1) {
                            int i6 = i4 - this.b;
                            int length2 = vie.b.length;
                            i = i6 + 61;
                        }
                    }
                }
            }
            if (i2 != -1) {
                e(i2, 127, 128);
            } else if (i == -1) {
                ((z11) this.d).z0(64);
                f(e51VarQ);
                f(e51Var);
                g(tieVar);
            } else {
                e51 e51Var2 = vie.a;
                e51VarQ.getClass();
                e51Var2.getClass();
                if (!e51VarQ.l(0, e51Var2, e51Var2.d()) || tie.h.equals(e51VarQ)) {
                    e(i, 63, 64);
                    f(e51Var);
                    g(tieVar);
                } else {
                    e(i, 15, 0);
                    f(e51Var);
                }
            }
        }
    }

    public void e(int i, int i2, int i3) throws IOException {
        z11 z11Var = (z11) this.d;
        if (i < i2) {
            z11Var.z0(i | i3);
            return;
        }
        z11Var.z0(i3 | i2);
        int i4 = i - i2;
        if (i4 > 268435455) {
            ms4.o("Varint would overflow reader");
            return;
        }
        while (i4 >= 128) {
            z11Var.z0(128 | (i4 & 127));
            i4 >>>= 7;
        }
        z11Var.z0(i4);
    }

    public void f(e51 e51Var) throws IOException {
        e(e51Var.d(), 127, 0);
        ((z11) this.d).x0(e51Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.Serializable, java.lang.Object, tie[]] */
    public void g(tie tieVar) {
        int i;
        int i2 = tieVar.c;
        if (i2 > 4096) {
            Arrays.fill((tie[]) this.e, (Object) null);
            this.b = ((tie[]) this.e).length - 1;
            this.a = 0;
            this.c = 0;
            return;
        }
        int i3 = (this.c + i2) - 4096;
        if (i3 > 0) {
            int length = ((tie[]) this.e).length - 1;
            int i4 = 0;
            while (true) {
                i = this.b;
                if (length < i || i3 <= 0) {
                    break;
                }
                int i5 = ((tie[]) this.e)[length].c;
                i3 -= i5;
                this.c -= i5;
                this.a--;
                i4++;
                length--;
            }
            tie[] tieVarArr = (tie[]) this.e;
            int i6 = i + 1;
            System.arraycopy(tieVarArr, i6, tieVarArr, i6 + i4, this.a);
            this.b += i4;
        }
        int i7 = this.a + 1;
        tie[] tieVarArr2 = (tie[]) this.e;
        int length2 = tieVarArr2.length;
        Object[] objArr = tieVarArr2;
        if (i7 > length2) {
            ?? r1 = new tie[length2 + length2];
            System.arraycopy(tieVarArr2, 0, r1, length2, length2);
            this.b = ((tie[]) this.e).length - 1;
            this.e = r1;
            objArr = r1;
        }
        int i8 = this.b;
        this.b = i8 - 1;
        objArr[i8] = tieVar;
        this.a++;
        this.c += i2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Serializable, tie[]] */
    public i3a(z11 z11Var) {
        this.e = new tie[8];
        this.b = 7;
        this.d = z11Var;
    }

    public i3a(int i, int i2) {
        this(Integer.MIN_VALUE, i, i2);
    }

    public i3a(int i, int i2, int i3) {
        String strG;
        if (i == Integer.MIN_VALUE) {
            strG = "";
        } else {
            strG = ih1.g(i, "/");
        }
        this.d = strG;
        this.a = i2;
        this.b = i3;
        this.c = Integer.MIN_VALUE;
        this.e = "";
    }
}
