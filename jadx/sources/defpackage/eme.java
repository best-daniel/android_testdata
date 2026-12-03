package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.a;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class eme implements Iterable, Serializable {
    public static final bme b = new bme(bqe.b);
    public int a = 0;

    static {
        int i = lje.a;
    }

    public static eme f(int i, Iterator it) {
        if (i <= 0) {
            oq3.n(qq6.f(i, "length (", ") must be >= 1"));
            return null;
        }
        if (i == 1) {
            return (eme) it.next();
        }
        int i2 = i >>> 1;
        eme emeVarF = f(i2, it);
        eme emeVarF2 = f(i - i2, it);
        if (Integer.MAX_VALUE - emeVarF.h() < emeVarF2.h()) {
            oq3.n(qq6.h("ByteString would be too long: ", emeVarF.h(), emeVarF2.h(), "+"));
            return null;
        }
        if (emeVarF2.h() == 0) {
            return emeVarF;
        }
        if (emeVarF.h() == 0) {
            return emeVarF2;
        }
        int iH = emeVarF2.h() + emeVarF.h();
        if (iH < 128) {
            int iH2 = emeVarF.h();
            int iH3 = emeVarF2.h();
            int i3 = iH2 + iH3;
            byte[] bArr = new byte[i3];
            t(0, iH2, emeVarF.h());
            t(0, iH2, i3);
            if (iH2 > 0) {
                emeVarF.i(bArr, 0, 0, iH2);
            }
            t(0, iH3, emeVarF2.h());
            t(iH2, i3, i3);
            if (iH3 > 0) {
                emeVarF2.i(bArr, 0, iH2, iH3);
            }
            return new bme(bArr);
        }
        if (emeVarF instanceof kve) {
            kve kveVar = (kve) emeVarF;
            eme emeVar = kveVar.d;
            eme emeVar2 = kveVar.e;
            if (emeVarF2.h() + emeVar2.h() < 128) {
                int iH4 = emeVar2.h();
                int iH5 = emeVarF2.h();
                int i4 = iH4 + iH5;
                byte[] bArr2 = new byte[i4];
                t(0, iH4, emeVar2.h());
                t(0, iH4, i4);
                if (iH4 > 0) {
                    emeVar2.i(bArr2, 0, 0, iH4);
                }
                t(0, iH5, emeVarF2.h());
                t(iH4, i4, i4);
                if (iH5 > 0) {
                    emeVarF2.i(bArr2, 0, iH4, iH5);
                }
                return new kve(emeVar, new bme(bArr2));
            }
            if (emeVar.j() > emeVar2.j() && kveVar.g > emeVarF2.j()) {
                return new kve(emeVar, new kve(emeVar2, emeVarF2));
            }
        }
        if (iH >= kve.y(Math.max(emeVarF.j(), emeVarF2.j()) + 1)) {
            return new kve(emeVarF, emeVarF2);
        }
        r0d r0dVar = new r0d();
        r0dVar.a(emeVarF);
        r0dVar.a(emeVarF2);
        ArrayDeque arrayDeque = (ArrayDeque) r0dVar.b;
        eme kveVar2 = (eme) arrayDeque.pop();
        while (!arrayDeque.isEmpty()) {
            kveVar2 = new kve((eme) arrayDeque.pop(), kveVar2);
        }
        return kveVar2;
    }

    public static int t(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            rr3.g(qq6.f(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            rr3.g(qq6.h("Beginning index larger than ending index: ", i, i2, ", "));
            return 0;
        }
        rr3.g(qq6.h("End index: ", i2, i3, " >= "));
        return 0;
    }

    public static bme v(byte[] bArr, int i, int i2) {
        t(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new bme(bArr2);
    }

    public static eme w(InputStream inputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        int iMin = 256;
        while (true) {
            byte[] bArr = new byte[iMin];
            int i = 0;
            while (i < iMin) {
                int i2 = inputStream.read(bArr, i, iMin - i);
                if (i2 == -1) {
                    break;
                }
                i += i2;
            }
            bme bmeVarV = i == 0 ? null : v(bArr, 0, i);
            if (bmeVarV == null) {
                break;
            }
            arrayList.add(bmeVarV);
            iMin = Math.min(iMin + iMin, 8192);
        }
        int size = arrayList.size();
        return size == 0 ? b : f(size, arrayList.iterator());
    }

    public static void x(int i, int i2) {
        if (((i2 - (i + 1)) | i) < 0) {
            if (i >= 0) {
                throw new ArrayIndexOutOfBoundsException(qq6.h("Index > length: ", i, i2, ", "));
            }
            throw new ArrayIndexOutOfBoundsException(oe9.j(i, "Index < 0: "));
        }
    }

    public abstract byte a(int i);

    public abstract byte c(int i);

    public abstract int h();

    public final int hashCode() {
        int iN = this.a;
        if (iN == 0) {
            int iH = h();
            iN = n(iH, 0, iH);
            if (iN == 0) {
                iN = 1;
            }
            this.a = iN;
        }
        return iN;
    }

    public abstract void i(byte[] bArr, int i, int i2, int i3);

    public abstract int j();

    public abstract boolean l();

    public abstract int n(int i, int i2, int i3);

    public abstract int o(int i, int i2, int i3);

    public abstract eme p(int i, int i2);

    public abstract String q(Charset charset);

    public abstract void r(a aVar);

    public abstract boolean s();

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return ch0.l(ch0.m(h(), "<ByteString@", hexString, " size=", " contents=\""), h() <= 50 ? drf.c(this) : drf.c(p(0, 47)).concat("..."), "\">");
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public oic iterator() {
        return new wke(this);
    }
}
