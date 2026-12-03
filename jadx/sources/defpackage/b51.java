package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class b51 implements Iterable, Serializable {
    public static final b51 c = new b51(wb6.b);
    public static final y41 d;
    public int a = 0;
    public final byte[] b;

    static {
        d = ij.a() ? new mm5() : new mnf(16);
    }

    public b51(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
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

    public static b51 f(byte[] bArr, int i, int i2) {
        c(i, i + i2, bArr.length);
        return new b51(d.b(bArr, i, i2));
    }

    public byte a(int i) {
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof b51) && size() == ((b51) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof b51)) {
                return obj.equals(this);
            }
            b51 b51Var = (b51) obj;
            int i = this.a;
            int i2 = b51Var.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > b51Var.size()) {
                    omc.e(size, size());
                    return false;
                }
                if (size > b51Var.size()) {
                    x21.h(b51Var.size(), px3.m(size, "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = b51Var.b;
                int i3 = i() + size;
                int i4 = i();
                int i5 = b51Var.i();
                while (i4 < i3) {
                    if (this.b[i4] == bArr[i5]) {
                        i4++;
                        i5++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public void h(byte[] bArr, int i) {
        System.arraycopy(this.b, 0, bArr, 0, i);
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int size = size();
        int i2 = i();
        int i3 = size;
        for (int i4 = i2; i4 < i2 + size; i4++) {
            i3 = (i3 * 31) + this.b[i4];
        }
        if (i3 == 0) {
            i3 = 1;
        }
        this.a = i3;
        return i3;
    }

    public int i() {
        return 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new s41(this);
    }

    public byte j(int i) {
        return this.b[i];
    }

    public int size() {
        return this.b.length;
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = m9f.a(this);
        } else {
            int iC = c(0, 47, size());
            strConcat = m9f.a(iC == 0 ? c : new v41(this.b, i(), iC)).concat("...");
        }
        return ch0.l(ch0.m(size, "<ByteString@", hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
