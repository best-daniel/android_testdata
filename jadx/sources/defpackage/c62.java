package defpackage;

import android.view.View;
import com.google.android.libraries.places.internal.zzbtb;
import com.google.android.libraries.places.internal.zzbtc;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.interfaces.RSAPublicKey;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c62 implements jg9 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public Object e;

    public c62(m0 m0Var, int i) {
        this.a = 7;
        if (m0Var == null) {
            s16.u("treeDigest == null");
            throw null;
        }
        this.e = m0Var;
        this.b = i;
        int i2 = 16;
        this.c = 16;
        double d = i * 8;
        int i3 = 0;
        int i4 = 16;
        int i5 = 0;
        while (true) {
            i4 >>= 1;
            if (i4 == 0) {
                break;
            } else {
                i5++;
            }
        }
        int iCeil = (int) Math.ceil(d / ((double) i5));
        int i6 = 15 * iCeil;
        int i7 = 0;
        while (true) {
            i6 >>= 1;
            if (i6 == 0) {
                break;
            } else {
                i7++;
            }
        }
        while (true) {
            i2 >>= 1;
            if (i2 == 0) {
                break;
            } else {
                i3++;
            }
        }
        int iFloor = ((int) Math.floor(i7 / i3)) + 1 + iCeil;
        this.d = iFloor;
        String strB = d74.b(m0Var);
        if (((qvc) qvc.b.get(qvc.a(i, iFloor, strB))) != null) {
            return;
        }
        oq3.n("cannot find OID for digest algorithm: ".concat(strB));
        throw null;
    }

    public static final void I(int i) throws zzbtc {
        if ((i & 3) == 0) {
            return;
        }
        omc.i("Failed to parse the message.");
    }

    public static final void J(int i) throws zzbtc {
        if ((i & 7) == 0) {
            return;
        }
        omc.i("Failed to parse the message.");
    }

    public void A(tyd tydVar) throws zzbtc {
        int iK;
        int iK2;
        fo7 fo7Var = (fo7) this.e;
        boolean z = tydVar instanceof oyd;
        int i = this.b;
        if (z) {
            oyd oydVar = (oyd) tydVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    omc.a();
                    return;
                }
                int iF = fo7Var.f() + fo7Var.y();
                while (fo7Var.f() < iF) {
                    oydVar.zzh(fo7Var.C());
                }
                H(iF);
                return;
            }
            do {
                oydVar.zzh(fo7Var.C());
                if (fo7Var.e()) {
                    return;
                } else {
                    iK2 = fo7Var.k();
                }
            } while (iK2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    omc.a();
                    return;
                }
                int iF2 = fo7Var.f() + fo7Var.y();
                while (fo7Var.f() < iF2) {
                    tydVar.add(Integer.valueOf(fo7Var.C()));
                }
                H(iF2);
                return;
            }
            do {
                tydVar.add(Integer.valueOf(fo7Var.C()));
                if (fo7Var.e()) {
                    return;
                } else {
                    iK = fo7Var.k();
                }
            } while (iK == this.b);
            iK2 = iK;
        }
        this.d = iK2;
    }

    public void B(tyd tydVar) throws zzbtc {
        int iK;
        int iK2;
        fo7 fo7Var = (fo7) this.e;
        boolean z = tydVar instanceof bzd;
        int i = this.b;
        if (z) {
            bzd bzdVar = (bzd) tydVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    omc.a();
                    return;
                }
                int iF = fo7Var.f() + fo7Var.y();
                while (fo7Var.f() < iF) {
                    bzdVar.f(fo7Var.D());
                }
                H(iF);
                return;
            }
            do {
                bzdVar.f(fo7Var.D());
                if (fo7Var.e()) {
                    return;
                } else {
                    iK2 = fo7Var.k();
                }
            } while (iK2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    omc.a();
                    return;
                }
                int iF2 = fo7Var.f() + fo7Var.y();
                while (fo7Var.f() < iF2) {
                    tydVar.add(Long.valueOf(fo7Var.D()));
                }
                H(iF2);
                return;
            }
            do {
                tydVar.add(Long.valueOf(fo7Var.D()));
                if (fo7Var.e()) {
                    return;
                } else {
                    iK = fo7Var.k();
                }
            } while (iK == this.b);
            iK2 = iK;
        }
        this.d = iK2;
    }

    public void C(dzd dzdVar, u5c u5cVar, dyd dydVar) throws zzbtb {
        D(2);
        fo7 fo7Var = (fo7) this.e;
        int iF = fo7Var.F(fo7Var.y());
        Long l = 0L;
        Object objG = l;
        Object objG2 = objG;
        while (true) {
            try {
                int iK = K();
                if (iK == Integer.MAX_VALUE || fo7Var.e()) {
                    break;
                }
                if (iK == 1) {
                    objG = G((b0e) u5cVar.b, null, null);
                } else if (iK != 2) {
                    try {
                        if (!L()) {
                            throw new zzbtc("Unable to parse map entry.");
                        }
                    } catch (zzbtb e) {
                        if (!L()) {
                            throw new zzbtc("Unable to parse map entry.", e);
                        }
                    }
                } else {
                    objG2 = G((b0e) u5cVar.c, l.getClass(), dydVar);
                }
            } catch (Throwable th) {
                fo7Var.G(iF);
                throw th;
            }
        }
        dzdVar.put(objG, objG2);
        if (fo7Var.d() != 0) {
            throw new zzbtc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        fo7Var.G(iF);
    }

    public void D(int i) throws zzbtb {
        if ((this.b & 7) == i) {
            return;
        }
        omc.a();
    }

    public void E(Object obj, ozd ozdVar, dyd dydVar) throws zzbtc {
        fo7 fo7Var = (fo7) this.e;
        int iE = fo7Var.E();
        fo7Var.h();
        int iF = fo7Var.F(iE);
        fo7Var.a++;
        ozdVar.f(obj, this, dydVar);
        fo7Var.l(0);
        fo7Var.a--;
        if (fo7Var.d() == 0) {
            fo7Var.G(iF);
        } else {
            omc.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public void F(Object obj, ozd ozdVar, dyd dydVar) throws zzbtc {
        fo7 fo7Var = (fo7) this.e;
        fo7Var.h();
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        fo7Var.b++;
        try {
            ozdVar.f(obj, this, dydVar);
            if (this.b != this.c) {
                throw new zzbtc("Failed to parse the message.");
            }
            fo7Var.b--;
            this.c = i;
        } catch (Throwable th) {
            fo7Var.b--;
            this.c = i;
            throw th;
        }
    }

    public Object G(b0e b0eVar, Class cls, dyd dydVar) throws zzbtc {
        fo7 fo7Var = (fo7) this.e;
        b0e b0eVar2 = b0e.c;
        switch (b0eVar.ordinal()) {
            case 0:
                D(1);
                return Double.valueOf(fo7Var.n());
            case 1:
                D(5);
                return Float.valueOf(fo7Var.o());
            case 2:
                D(0);
                return Long.valueOf(fo7Var.q());
            case 3:
                D(0);
                return Long.valueOf(fo7Var.p());
            case 4:
                D(0);
                return Integer.valueOf(fo7Var.r());
            case 5:
                D(1);
                return Long.valueOf(fo7Var.s());
            case 6:
                D(5);
                return Integer.valueOf(fo7Var.t());
            case 7:
                D(0);
                return Boolean.valueOf(fo7Var.u());
            case 8:
                D(2);
                return fo7Var.w();
            case 9:
            default:
                oq3.n("unsupported field type.");
                return null;
            case 10:
                D(2);
                ozd ozdVarA = izd.b.a(cls);
                Object objZza = ozdVarA.zza();
                E(objZza, ozdVarA, dydVar);
                ozdVarA.a(objZza);
                return objZza;
            case 11:
                return M();
            case 12:
                D(0);
                return Integer.valueOf(fo7Var.y());
            case 13:
                D(0);
                return Integer.valueOf(fo7Var.z());
            case 14:
                D(5);
                return Integer.valueOf(fo7Var.A());
            case 15:
                D(1);
                return Long.valueOf(fo7Var.B());
            case 16:
                D(0);
                return Integer.valueOf(fo7Var.C());
            case 17:
                D(0);
                return Long.valueOf(fo7Var.D());
        }
    }

    public void H(int i) throws zzbtc {
        if (((fo7) this.e).f() == i) {
            return;
        }
        omc.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public int K() {
        int iK = this.d;
        if (iK != 0) {
            this.b = iK;
            this.d = 0;
        } else {
            iK = ((fo7) this.e).k();
            this.b = iK;
        }
        if (iK == 0 || iK == this.c) {
            return Integer.MAX_VALUE;
        }
        return iK >>> 3;
    }

    public boolean L() {
        int i;
        fo7 fo7Var = (fo7) this.e;
        if (fo7Var.e() || (i = this.b) == this.c) {
            return false;
        }
        return fo7Var.m(i);
    }

    public wxd M() throws zzbtb {
        D(2);
        return ((fo7) this.e).x();
    }

    public void a(d57 d57Var) {
        d57Var.c = null;
        d57Var.a = null;
        d57Var.b = null;
        d57Var.Y = 1;
        int i = this.b;
        if (i > 0) {
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                this.d = i2 + 1;
                i--;
                this.b = i;
                this.c++;
            }
        }
        d57Var.a = (d57) this.e;
        this.e = d57Var;
        int i3 = this.d;
        int i4 = i3 + 1;
        this.d = i4;
        if (i > 0 && (i4 & 1) == 0) {
            this.d = i3 + 2;
            this.b = i - 1;
            this.c++;
        }
        int i5 = 4;
        while (true) {
            int i6 = i5 - 1;
            if ((this.d & i6) != i6) {
                return;
            }
            int i7 = this.c;
            if (i7 == 0) {
                d57 d57Var2 = (d57) this.e;
                d57 d57Var3 = d57Var2.a;
                d57 d57Var4 = d57Var3.a;
                d57Var3.a = d57Var4.a;
                this.e = d57Var3;
                d57Var3.b = d57Var4;
                d57Var3.c = d57Var2;
                d57Var3.Y = d57Var2.Y + 1;
                d57Var4.a = d57Var3;
                d57Var2.a = d57Var3;
            } else if (i7 == 1) {
                d57 d57Var5 = (d57) this.e;
                d57 d57Var6 = d57Var5.a;
                this.e = d57Var6;
                d57Var6.c = d57Var5;
                d57Var6.Y = d57Var5.Y + 1;
                d57Var5.a = d57Var6;
                this.c = 0;
            } else if (i7 == 2) {
                this.c = 0;
            }
            i5 *= 2;
        }
    }

    public synchronized ji b() {
        ji jiVar;
        try {
            int i = this.c + 1;
            this.c = i;
            int i2 = this.d;
            if (i2 > 0) {
                ji[] jiVarArr = (ji[]) this.e;
                int i3 = i2 - 1;
                this.d = i3;
                jiVar = jiVarArr[i3];
                jiVar.getClass();
                ((ji[]) this.e)[this.d] = null;
            } else {
                ji jiVar2 = new ji(new byte[65536], 0);
                ji[] jiVarArr2 = (ji[]) this.e;
                if (i > jiVarArr2.length) {
                    this.e = (ji[]) Arrays.copyOf(jiVarArr2, jiVarArr2.length * 2);
                }
                jiVar = jiVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return jiVar;
    }

    public void c() {
        View view = (View) this.e;
        int top = this.d - (view.getTop() - this.b);
        WeakHashMap weakHashMap = rsc.a;
        view.offsetTopAndBottom(top);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.c));
    }

    public int d() {
        return this.d - this.c;
    }

    public int e(int i) {
        return ((nm8) this.e).g[this.c + i];
    }

    public Object f(int i) {
        return ((nm8) this.e).i[this.d + i];
    }

    public synchronized void g(sy0 sy0Var) {
        while (sy0Var != null) {
            ji[] jiVarArr = (ji[]) this.e;
            int i = this.d;
            this.d = i + 1;
            ji jiVar = (ji) sy0Var.c;
            jiVar.getClass();
            jiVarArr[i] = jiVar;
            this.c--;
            sy0Var = (sy0) sy0Var.d;
            if (sy0Var == null || ((ji) sy0Var.c) == null) {
                sy0Var = null;
            }
        }
    }

    public synchronized void h(int i) {
        boolean z = i < this.b;
        this.b = i;
        if (z) {
            i();
        }
    }

    public synchronized void i() {
        int iMax = Math.max(0, mmc.e(this.b, 65536) - this.c);
        int i = this.d;
        if (iMax >= i) {
            return;
        }
        Arrays.fill((ji[]) this.e, iMax, i, (Object) null);
        this.d = iMax;
    }

    public void j(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        RSAPublicKey rSAPublicKey = (RSAPublicKey) this.e;
        BigInteger publicExponent = rSAPublicKey.getPublicExponent();
        BigInteger modulus = rSAPublicKey.getModulus();
        int iBitLength = (modulus.bitLength() + 7) / 8;
        int iBitLength2 = (modulus.bitLength() + 6) / 8;
        if (iBitLength != bArr.length) {
            s16.m("invalid signature's length");
            return;
        }
        BigInteger bigIntegerG = zve.g(bArr);
        if (bigIntegerG.compareTo(modulus) >= 0) {
            s16.m("signature out of range");
            return;
        }
        byte[] bArrI = zve.i(iBitLength2, bigIntegerG.modPow(publicExponent, modulus));
        byte b = 1;
        int iBitLength3 = modulus.bitLength() - 1;
        int i = this.b;
        mnc.e(i);
        MessageDigest messageDigest = (MessageDigest) gp4.e.a.z(c6f.d(i));
        byte[] bArrDigest = messageDigest.digest(bArr2);
        int digestLength = messageDigest.getDigestLength();
        int length = bArrI.length;
        int i2 = this.d;
        if (length < digestLength + i2 + 2) {
            s16.m("inconsistent");
            return;
        }
        if (bArrI[bArrI.length - 1] != -68) {
            s16.m("inconsistent");
            return;
        }
        int i3 = length - digestLength;
        int i4 = i3 - 1;
        byte[] bArrCopyOf = Arrays.copyOf(bArrI, i4);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrI, bArrCopyOf.length, bArrCopyOf.length + digestLength);
        int i5 = 0;
        while (true) {
            int i6 = i5;
            byte b2 = b;
            long j = (((long) length) * 8) - ((long) iBitLength3);
            if (i5 < j) {
                if (((bArrCopyOf[i6 / 8] >> (7 - (i6 % 8))) & 1) != 0) {
                    s16.m("inconsistent");
                    return;
                } else {
                    i5 = i6 + 1;
                    b = b2;
                }
            } else {
                byte[] bArrC = c6f.c(bArrCopyOfRange, i4, this.c);
                int length2 = bArrC.length;
                byte[] bArr3 = new byte[length2];
                for (int i7 = 0; i7 < length2; i7++) {
                    bArr3[i7] = (byte) (bArrC[i7] ^ bArrCopyOf[i7]);
                }
                for (int i8 = 0; i8 <= j; i8++) {
                    int i9 = i8 / 8;
                    bArr3[i9] = (byte) ((~(b2 << (7 - (i8 % 8)))) & bArr3[i9]);
                }
                int i10 = 0;
                while (true) {
                    int i11 = (i3 - i2) - 2;
                    if (i10 >= i11) {
                        if (bArr3[i11] != b2) {
                            s16.m("inconsistent");
                            return;
                        }
                        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr3, length2 - i2, length2);
                        int i12 = digestLength + 8;
                        byte[] bArr4 = new byte[i2 + i12];
                        System.arraycopy(bArrDigest, 0, bArr4, 8, bArrDigest.length);
                        System.arraycopy(bArrCopyOfRange2, 0, bArr4, i12, bArrCopyOfRange2.length);
                        if (MessageDigest.isEqual(messageDigest.digest(bArr4), bArrCopyOfRange)) {
                            return;
                        }
                        s16.m("inconsistent");
                        return;
                    }
                    if (bArr3[i10] != 0) {
                        s16.m("inconsistent");
                        return;
                    }
                    i10++;
                }
            }
        }
    }

    public void k(tyd tydVar) throws zzbtc {
        int iK;
        fo7 fo7Var = (fo7) this.e;
        int i = this.b & 7;
        if (i == 1) {
            do {
                tydVar.add(Double.valueOf(fo7Var.n()));
                if (fo7Var.e()) {
                    return;
                } else {
                    iK = fo7Var.k();
                }
            } while (iK == this.b);
            this.d = iK;
            return;
        }
        if (i != 2) {
            omc.a();
            return;
        }
        int iY = fo7Var.y();
        J(iY);
        int iF = fo7Var.f() + iY;
        while (fo7Var.f() < iF) {
            tydVar.add(Double.valueOf(fo7Var.n()));
        }
        H(iF);
    }

    public void l(tyd tydVar) throws zzbtc {
        int iK;
        fo7 fo7Var = (fo7) this.e;
        int i = this.b & 7;
        if (i == 2) {
            int iY = fo7Var.y();
            I(iY);
            int iF = fo7Var.f() + iY;
            while (fo7Var.f() < iF) {
                tydVar.add(Float.valueOf(fo7Var.o()));
            }
            H(iF);
            return;
        }
        if (i != 5) {
            omc.a();
            return;
        }
        do {
            tydVar.add(Float.valueOf(fo7Var.o()));
            if (fo7Var.e()) {
                return;
            } else {
                iK = fo7Var.k();
            }
        } while (iK == this.b);
        this.d = iK;
    }

    public void m(tyd tydVar) throws zzbtc {
        int iK;
        int iK2;
        fo7 fo7Var = (fo7) this.e;
        boolean z = tydVar instanceof bzd;
        int i = this.b;
        if (z) {
            bzd bzdVar = (bzd) tydVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    omc.a();
                    return;
                }
                int iF = fo7Var.f() + fo7Var.y();
                while (fo7Var.f() < iF) {
                    bzdVar.f(fo7Var.p());
                }
                H(iF);
                return;
            }
            do {
                bzdVar.f(fo7Var.p());
                if (fo7Var.e()) {
                    return;
                } else {
                    iK2 = fo7Var.k();
                }
            } while (iK2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    omc.a();
                    return;
                }
                int iF2 = fo7Var.f() + fo7Var.y();
                while (fo7Var.f() < iF2) {
                    tydVar.add(Long.valueOf(fo7Var.p()));
                }
                H(iF2);
                return;
            }
            do {
                tydVar.add(Long.valueOf(fo7Var.p()));
                if (fo7Var.e()) {
                    return;
                } else {
                    iK = fo7Var.k();
                }
            } while (iK == this.b);
            iK2 = iK;
        }
        this.d = iK2;
    }

    public void n(tyd tydVar) throws zzbtc {
        int iK;
        int iK2;
        fo7 fo7Var = (fo7) this.e;
        boolean z = tydVar instanceof bzd;
        int i = this.b;
        if (z) {
            bzd bzdVar = (bzd) tydVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    omc.a();
                    return;
                }
                int iF = fo7Var.f() + fo7Var.y();
                while (fo7Var.f() < iF) {
                    bzdVar.f(fo7Var.q());
                }
                H(iF);
                return;
            }
            do {
                bzdVar.f(fo7Var.q());
                if (fo7Var.e()) {
                    return;
                } else {
                    iK2 = fo7Var.k();
                }
            } while (iK2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    omc.a();
                    return;
                }
                int iF2 = fo7Var.f() + fo7Var.y();
                while (fo7Var.f() < iF2) {
                    tydVar.add(Long.valueOf(fo7Var.q()));
                }
                H(iF2);
                return;
            }
            do {
                tydVar.add(Long.valueOf(fo7Var.q()));
                if (fo7Var.e()) {
                    return;
                } else {
                    iK = fo7Var.k();
                }
            } while (iK == this.b);
            iK2 = iK;
        }
        this.d = iK2;
    }

    public void o(tyd tydVar) throws zzbtc {
        int iK;
        int iK2;
        fo7 fo7Var = (fo7) this.e;
        boolean z = tydVar instanceof oyd;
        int i = this.b;
        if (z) {
            oyd oydVar = (oyd) tydVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    omc.a();
                    return;
                }
                int iF = fo7Var.f() + fo7Var.y();
                while (fo7Var.f() < iF) {
                    oydVar.zzh(fo7Var.r());
                }
                H(iF);
                return;
            }
            do {
                oydVar.zzh(fo7Var.r());
                if (fo7Var.e()) {
                    return;
                } else {
                    iK2 = fo7Var.k();
                }
            } while (iK2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    omc.a();
                    return;
                }
                int iF2 = fo7Var.f() + fo7Var.y();
                while (fo7Var.f() < iF2) {
                    tydVar.add(Integer.valueOf(fo7Var.r()));
                }
                H(iF2);
                return;
            }
            do {
                tydVar.add(Integer.valueOf(fo7Var.r()));
                if (fo7Var.e()) {
                    return;
                } else {
                    iK = fo7Var.k();
                }
            } while (iK == this.b);
            iK2 = iK;
        }
        this.d = iK2;
    }

    public void p(tyd tydVar) throws zzbtc {
        int iK;
        int iK2;
        fo7 fo7Var = (fo7) this.e;
        boolean z = tydVar instanceof bzd;
        int i = this.b;
        if (z) {
            bzd bzdVar = (bzd) tydVar;
            int i2 = i & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    omc.a();
                    return;
                }
                int iY = fo7Var.y();
                J(iY);
                int iF = fo7Var.f() + iY;
                while (fo7Var.f() < iF) {
                    bzdVar.f(fo7Var.s());
                }
                H(iF);
                return;
            }
            do {
                bzdVar.f(fo7Var.s());
                if (fo7Var.e()) {
                    return;
                } else {
                    iK2 = fo7Var.k();
                }
            } while (iK2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    omc.a();
                    return;
                }
                int iY2 = fo7Var.y();
                J(iY2);
                int iF2 = fo7Var.f() + iY2;
                while (fo7Var.f() < iF2) {
                    tydVar.add(Long.valueOf(fo7Var.s()));
                }
                H(iF2);
                return;
            }
            do {
                tydVar.add(Long.valueOf(fo7Var.s()));
                if (fo7Var.e()) {
                    return;
                } else {
                    iK = fo7Var.k();
                }
            } while (iK == this.b);
            iK2 = iK;
        }
        this.d = iK2;
    }

    public void q(tyd tydVar) throws zzbtc {
        int iK;
        fo7 fo7Var = (fo7) this.e;
        boolean z = tydVar instanceof oyd;
        int i = this.b;
        if (z) {
            oyd oydVar = (oyd) tydVar;
            int i2 = i & 7;
            if (i2 == 2) {
                int iY = fo7Var.y();
                I(iY);
                int iF = fo7Var.f() + iY;
                while (fo7Var.f() < iF) {
                    oydVar.zzh(fo7Var.t());
                }
                H(iF);
                return;
            }
            if (i2 != 5) {
                omc.a();
                return;
            }
            do {
                oydVar.zzh(fo7Var.t());
                if (fo7Var.e()) {
                    return;
                } else {
                    iK = fo7Var.k();
                }
            } while (iK == this.b);
        } else {
            int i3 = i & 7;
            if (i3 == 2) {
                int iY2 = fo7Var.y();
                I(iY2);
                int iF2 = fo7Var.f() + iY2;
                while (fo7Var.f() < iF2) {
                    tydVar.add(Integer.valueOf(fo7Var.t()));
                }
                H(iF2);
                return;
            }
            if (i3 != 5) {
                omc.a();
                return;
            }
            do {
                tydVar.add(Integer.valueOf(fo7Var.t()));
                if (fo7Var.e()) {
                    return;
                } else {
                    iK = fo7Var.k();
                }
            } while (iK == this.b);
        }
        this.d = iK;
    }

    public void r(tyd tydVar) throws zzbtc {
        int iK;
        fo7 fo7Var = (fo7) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                tydVar.add(Boolean.valueOf(fo7Var.u()));
                if (fo7Var.e()) {
                    return;
                } else {
                    iK = fo7Var.k();
                }
            } while (iK == this.b);
            this.d = iK;
            return;
        }
        if (i != 2) {
            omc.a();
            return;
        }
        int iF = fo7Var.f() + fo7Var.y();
        while (fo7Var.f() < iF) {
            tydVar.add(Boolean.valueOf(fo7Var.u()));
        }
        H(iF);
    }

    public void s(tyd tydVar, boolean z) throws zzbtb {
        String strV;
        int iK;
        fo7 fo7Var = (fo7) this.e;
        if ((this.b & 7) != 2) {
            omc.a();
            return;
        }
        do {
            if (z) {
                D(2);
                strV = fo7Var.w();
            } else {
                D(2);
                strV = fo7Var.v();
            }
            tydVar.add(strV);
            if (fo7Var.e()) {
                return;
            } else {
                iK = fo7Var.k();
            }
        } while (iK == this.b);
        this.d = iK;
    }

    public void t(tyd tydVar, ozd ozdVar, dyd dydVar) throws zzbtc {
        int iK;
        int i = this.b;
        if ((i & 7) != 2) {
            omc.a();
            return;
        }
        do {
            Object objZza = ozdVar.zza();
            E(objZza, ozdVar, dydVar);
            ozdVar.a(objZza);
            tydVar.add(objZza);
            fo7 fo7Var = (fo7) this.e;
            if (fo7Var.e() || this.d != 0) {
                return;
            } else {
                iK = fo7Var.k();
            }
        } while (iK == i);
        this.d = iK;
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "";
            default:
                return super.toString();
        }
    }

    public void u(tyd tydVar, ozd ozdVar, dyd dydVar) throws zzbtc {
        int iK;
        int i = this.b;
        if ((i & 7) != 3) {
            omc.a();
            return;
        }
        do {
            Object objZza = ozdVar.zza();
            F(objZza, ozdVar, dydVar);
            ozdVar.a(objZza);
            tydVar.add(objZza);
            fo7 fo7Var = (fo7) this.e;
            if (fo7Var.e() || this.d != 0) {
                return;
            } else {
                iK = fo7Var.k();
            }
        } while (iK == i);
        this.d = iK;
    }

    public void v(tyd tydVar) throws zzbtb {
        int iK;
        if ((this.b & 7) != 2) {
            omc.a();
            return;
        }
        do {
            tydVar.add(M());
            fo7 fo7Var = (fo7) this.e;
            if (fo7Var.e()) {
                return;
            } else {
                iK = fo7Var.k();
            }
        } while (iK == this.b);
        this.d = iK;
    }

    public void w(tyd tydVar) throws zzbtc {
        int iK;
        int iK2;
        fo7 fo7Var = (fo7) this.e;
        boolean z = tydVar instanceof oyd;
        int i = this.b;
        if (z) {
            oyd oydVar = (oyd) tydVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    omc.a();
                    return;
                }
                int iF = fo7Var.f() + fo7Var.y();
                while (fo7Var.f() < iF) {
                    oydVar.zzh(fo7Var.y());
                }
                H(iF);
                return;
            }
            do {
                oydVar.zzh(fo7Var.y());
                if (fo7Var.e()) {
                    return;
                } else {
                    iK2 = fo7Var.k();
                }
            } while (iK2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    omc.a();
                    return;
                }
                int iF2 = fo7Var.f() + fo7Var.y();
                while (fo7Var.f() < iF2) {
                    tydVar.add(Integer.valueOf(fo7Var.y()));
                }
                H(iF2);
                return;
            }
            do {
                tydVar.add(Integer.valueOf(fo7Var.y()));
                if (fo7Var.e()) {
                    return;
                } else {
                    iK = fo7Var.k();
                }
            } while (iK == this.b);
            iK2 = iK;
        }
        this.d = iK2;
    }

    public void x(tyd tydVar) throws zzbtc {
        int iK;
        int iK2;
        fo7 fo7Var = (fo7) this.e;
        boolean z = tydVar instanceof oyd;
        int i = this.b;
        if (z) {
            oyd oydVar = (oyd) tydVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    omc.a();
                    return;
                }
                int iF = fo7Var.f() + fo7Var.y();
                while (fo7Var.f() < iF) {
                    oydVar.zzh(fo7Var.z());
                }
                H(iF);
                return;
            }
            do {
                oydVar.zzh(fo7Var.z());
                if (fo7Var.e()) {
                    return;
                } else {
                    iK2 = fo7Var.k();
                }
            } while (iK2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    omc.a();
                    return;
                }
                int iF2 = fo7Var.f() + fo7Var.y();
                while (fo7Var.f() < iF2) {
                    tydVar.add(Integer.valueOf(fo7Var.z()));
                }
                H(iF2);
                return;
            }
            do {
                tydVar.add(Integer.valueOf(fo7Var.z()));
                if (fo7Var.e()) {
                    return;
                } else {
                    iK = fo7Var.k();
                }
            } while (iK == this.b);
            iK2 = iK;
        }
        this.d = iK2;
    }

    public void y(tyd tydVar) throws zzbtc {
        int iK;
        fo7 fo7Var = (fo7) this.e;
        boolean z = tydVar instanceof oyd;
        int i = this.b;
        if (z) {
            oyd oydVar = (oyd) tydVar;
            int i2 = i & 7;
            if (i2 == 2) {
                int iY = fo7Var.y();
                I(iY);
                int iF = fo7Var.f() + iY;
                while (fo7Var.f() < iF) {
                    oydVar.zzh(fo7Var.A());
                }
                H(iF);
                return;
            }
            if (i2 != 5) {
                omc.a();
                return;
            }
            do {
                oydVar.zzh(fo7Var.A());
                if (fo7Var.e()) {
                    return;
                } else {
                    iK = fo7Var.k();
                }
            } while (iK == this.b);
        } else {
            int i3 = i & 7;
            if (i3 == 2) {
                int iY2 = fo7Var.y();
                I(iY2);
                int iF2 = fo7Var.f() + iY2;
                while (fo7Var.f() < iF2) {
                    tydVar.add(Integer.valueOf(fo7Var.A()));
                }
                H(iF2);
                return;
            }
            if (i3 != 5) {
                omc.a();
                return;
            }
            do {
                tydVar.add(Integer.valueOf(fo7Var.A()));
                if (fo7Var.e()) {
                    return;
                } else {
                    iK = fo7Var.k();
                }
            } while (iK == this.b);
        }
        this.d = iK;
    }

    public void z(tyd tydVar) throws zzbtc {
        int iK;
        int iK2;
        fo7 fo7Var = (fo7) this.e;
        boolean z = tydVar instanceof bzd;
        int i = this.b;
        if (z) {
            bzd bzdVar = (bzd) tydVar;
            int i2 = i & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    omc.a();
                    return;
                }
                int iY = fo7Var.y();
                J(iY);
                int iF = fo7Var.f() + iY;
                while (fo7Var.f() < iF) {
                    bzdVar.f(fo7Var.B());
                }
                H(iF);
                return;
            }
            do {
                bzdVar.f(fo7Var.B());
                if (fo7Var.e()) {
                    return;
                } else {
                    iK2 = fo7Var.k();
                }
            } while (iK2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    omc.a();
                    return;
                }
                int iY2 = fo7Var.y();
                J(iY2);
                int iF2 = fo7Var.f() + iY2;
                while (fo7Var.f() < iF2) {
                    tydVar.add(Long.valueOf(fo7Var.B()));
                }
                H(iF2);
                return;
            }
            do {
                tydVar.add(Long.valueOf(fo7Var.B()));
                if (fo7Var.e()) {
                    return;
                } else {
                    iK = fo7Var.k();
                }
            } while (iK == this.b);
            iK2 = iK;
        }
        this.d = iK2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c62(m0 m0Var) {
        this.a = 7;
        z64 z64VarA = d74.a(m0Var);
        String algorithmName = z64VarA.getAlgorithmName();
        this(m0Var, algorithmName.equals("SHAKE128") ? 32 : algorithmName.equals("SHAKE256") ? 64 : z64VarA.f());
    }

    public /* synthetic */ c62(int i) {
        this.a = i;
    }

    public /* synthetic */ c62(Object obj, int i) {
        this.a = i;
        this.e = obj;
    }

    public c62(fo7 fo7Var) {
        this.a = 8;
        this.d = 0;
        this.e = fo7Var;
        fo7Var.d = this;
    }

    public c62(RSAPublicKey rSAPublicKey, int i, int i2, int i3) throws GeneralSecurityException {
        this.a = 5;
        if (ksb.c(2)) {
            mnc.e(i);
            mnc.c(rSAPublicKey.getModulus().bitLength());
            mnc.d(rSAPublicKey.getPublicExponent());
            this.e = rSAPublicKey;
            this.b = i;
            this.c = i2;
            this.d = i3;
            return;
        }
        s16.m("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        throw null;
    }

    public c62(int i, int i2, int i3, String str) {
        this.a = 0;
        this.b = i;
        this.c = i2;
        this.e = str;
        this.d = i3;
    }
}
