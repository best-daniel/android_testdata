package defpackage;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class dn3 extends q0 {
    public final byte[] a;

    public dn3(byte[] bArr) {
        this.a = bArr;
    }

    @Override // defpackage.q0, defpackage.i0
    public final int hashCode() {
        return hrd.n(this.a);
    }

    @Override // defpackage.q0
    public final boolean l(q0 q0Var) {
        if (q0Var instanceof dn3) {
            return Arrays.equals(this.a, ((dn3) q0Var).a);
        }
        return false;
    }

    @Override // defpackage.q0
    public final void n(pm7 pm7Var, boolean z) throws IOException {
        pm7Var.e0(12, z, this.a);
    }

    @Override // defpackage.q0
    public final boolean o() {
        return false;
    }

    @Override // defpackage.q0
    public final int q(boolean z) {
        return pm7.S(this.a.length, z);
    }

    public final String toString() {
        String str = pob.a;
        byte[] bArr = this.a;
        int length = bArr.length;
        char[] cArr = new char[length];
        short[] sArr = dhc.a;
        int i = 0;
        int i2 = 0;
        loop0: while (i < length) {
            int i3 = i + 1;
            byte b = bArr[i];
            if (b < 0) {
                short s = dhc.a[b & 127];
                int i4 = s >>> 8;
                byte b2 = (byte) s;
                while (true) {
                    if (b2 >= 0) {
                        if (i3 < length) {
                            int i5 = i3 + 1;
                            byte b3 = bArr[i3];
                            i4 = (i4 << 6) | (b3 & 63);
                            b2 = dhc.b[b2 + ((b3 & 255) >>> 4)];
                            i3 = i5;
                        }
                    } else if (b2 != -2) {
                        if (i4 <= 65535) {
                            if (i2 < length) {
                                cArr[i2] = (char) i4;
                                i2++;
                                i = i3;
                            }
                        } else if (i2 < length - 1) {
                            int i6 = i2 + 1;
                            cArr[i2] = (char) ((i4 >>> 10) + 55232);
                            i2 += 2;
                            cArr[i6] = (char) ((i4 & 1023) | 56320);
                            i = i3;
                        }
                    }
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= length) {
                i2 = -1;
                break;
            }
            cArr[i2] = (char) b;
            i = i3;
            i2++;
        }
        if (i2 >= 0) {
            return new String(cArr, 0, i2);
        }
        oq3.n("Invalid UTF-8 input");
        return null;
    }
}
