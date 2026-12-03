package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d51 implements Iterable, Serializable {
    public static final a51 b = new a51(vb6.b);
    public static final x41 c;
    public int a;

    static {
        c = hj.a() ? new gj4(17) : new qff();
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

    public static a51 f(byte[] bArr, int i, int i2) {
        c(i, i + i2, bArr.length);
        return new a51(c.b(bArr, i, i2));
    }

    public abstract byte a(int i);

    public abstract void h(byte[] bArr, int i);

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int size = size();
        a51 a51Var = (a51) this;
        int iL = a51Var.l();
        int i2 = size;
        for (int i3 = iL; i3 < iL + size; i3++) {
            i2 = (i2 * 31) + a51Var.d[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    public abstract byte i(int i);

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new s41(this);
    }

    public final byte[] j() {
        int size = size();
        if (size == 0) {
            return vb6.b;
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
            strConcat = k9f.d(this);
        } else {
            a51 a51Var = (a51) this;
            int iC = c(0, 47, a51Var.size());
            strConcat = k9f.d(iC == 0 ? b : new u41(a51Var.d, a51Var.l(), iC)).concat("...");
        }
        return ch0.l(ch0.m(size, "<ByteString@", hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
