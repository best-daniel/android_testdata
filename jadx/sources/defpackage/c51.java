package defpackage;

import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c51 implements Iterable, Serializable {
    public static final z41 b = new z41(ub6.b);
    public static final w41 c;
    public int a;

    static {
        c = gj.a() ? new pt2(17) : new uue();
    }

    public static int c(int i, int i2, int i3) {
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

    public static z41 f(byte[] bArr, int i, int i2) {
        c(i, i + i2, bArr.length);
        return new z41(c.b(bArr, i, i2));
    }

    public abstract byte a(int i);

    public abstract void h(byte[] bArr, int i);

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int size = size();
        z41 z41Var = (z41) this;
        int iJ = z41Var.j();
        int i2 = size;
        for (int i3 = iJ; i3 < iJ + size; i3++) {
            i2 = (i2 * 31) + z41Var.d[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    public final byte[] i() {
        int size = size();
        if (size == 0) {
            return ub6.b;
        }
        byte[] bArr = new byte[size];
        h(bArr, size);
        return bArr;
    }

    public abstract int size();

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = h9f.f(this);
        } else {
            z41 z41Var = (z41) this;
            int iC = c(0, 47, z41Var.size());
            strConcat = h9f.f(iC == 0 ? b : new t41(z41Var.d, z41Var.j(), iC)).concat("...");
        }
        return ch0.l(ch0.m(size, "<ByteString@", hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
