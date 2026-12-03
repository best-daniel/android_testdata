package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class es7 implements xx7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public es7(String str, byte[] bArr, int i, int i2) {
        byte b;
        str.getClass();
        boolean z = false;
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                crf.f(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                crf.f(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                crf.f(z);
                break;
            case "auxiliary.tracks.map":
                crf.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    public final ArrayList d() {
        crf.o("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i++) {
            arrayList.add(Integer.valueOf(bArr[i + 2] & 255));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && es7.class == obj.getClass()) {
            es7 es7Var = (es7) obj;
            if (this.a.equals(es7Var.a) && Arrays.equals(this.b, es7Var.b) && this.c == es7Var.c && this.d == es7Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + ksb.h(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0093  */
    /* JADX WARN: Code duplicated, block: B:24:0x009e  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:52:0x0107  */
    /* JADX WARN: Code duplicated, block: B:54:0x0110  */
    /* JADX WARN: Code duplicated, block: B:55:0x0113 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0115  */
    /* JADX WARN: Code duplicated, block: B:57:0x0117  */
    /* JADX WARN: Code duplicated, block: B:60:0x011c  */
    /* JADX WARN: Code duplicated, block: B:65:0x014d A[EDGE_INSN: B:65:0x014d->B:67:0x0153 BREAK  A[LOOP:0: B:25:0x00a4->B:66:0x014f]] */
    /* JADX WARN: Code duplicated, block: B:66:0x014f A[LOOP:0: B:25:0x00a4->B:66:0x014f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x0157  */
    /* JADX WARN: Code duplicated, block: B:70:0x0159  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x009e, please report this as an issue */
    public final String toString() {
        String string;
        up0 up0Var;
        wp0 up0Var2;
        tp0 tp0Var;
        char[] cArr;
        int i;
        int length;
        int i2;
        boolean z;
        char[] cArr2;
        int i3;
        tp0 tp0Var2;
        byte[] bArr;
        byte[] bArrCopyOf;
        int i4;
        int i5;
        byte b;
        byte b2;
        boolean z2;
        char c;
        char c2;
        char c3;
        char c4;
        int i6 = this.d;
        if (i6 != 0) {
            if (i6 == 1) {
                byte[] bArr2 = this.b;
                String str = mmc.a;
                string = new String(bArr2, StandardCharsets.UTF_8);
            } else if (i6 == 23) {
                string = String.valueOf(Float.intBitsToFloat(oxe.k(this.b)));
            } else if (i6 == 67) {
                string = String.valueOf(oxe.k(this.b));
            } else if (i6 == 75) {
                string = String.valueOf(Byte.toUnsignedInt(this.b[0]));
            } else if (i6 != 78) {
                byte[] bArr3 = this.b;
                String str2 = mmc.a;
                int length2 = bArr3.length;
                up0Var = wp0.e;
                up0Var2 = up0Var.c;
                if (up0Var2 == null) {
                    tp0Var = up0Var.a;
                    cArr = tp0Var.b;
                    for (char c5 : cArr) {
                        if (fsd.d(c5)) {
                            length = cArr.length;
                            i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    z = false;
                                    break;
                                }
                                c4 = cArr[i2];
                                if (c4 < 'a' && c4 <= 'z') {
                                    z = true;
                                    break;
                                }
                                i2++;
                            }
                            crf.o("Cannot call lowerCase() on a mixed-case alphabet", !z);
                            cArr2 = new char[cArr.length];
                            for (i3 = 0; i3 < cArr.length; i3++) {
                                c3 = cArr[i3];
                                if (fsd.d(c3)) {
                                    c3 = (char) (c3 ^ ' ');
                                }
                                cArr2[i3] = c3;
                            }
                            tp0Var2 = new tp0(ch0.l(new StringBuilder(), tp0Var.a, ".lowerCase()"), cArr2);
                            if (tp0Var.i) {
                                tp0Var = tp0Var2;
                                break;
                            }
                            bArr = tp0Var2.g;
                            if (tp0Var2.i) {
                                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                                for (i4 = 65; i4 <= 90; i4++) {
                                    i5 = i4 | 32;
                                    b = bArr[i4];
                                    b2 = bArr[i5];
                                    if (b == -1) {
                                        bArrCopyOf[i4] = b2;
                                    } else {
                                        if (b2 == -1) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        c = (char) i4;
                                        c2 = (char) i5;
                                        if (z2) {
                                            oq3.j(l5f.c("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c), Character.valueOf(c2)));
                                            return null;
                                        }
                                        bArrCopyOf[i5] = b;
                                    }
                                }
                                tp0Var = new tp0(ch0.l(new StringBuilder(), tp0Var2.a, ".ignoreCase()"), tp0Var2.b, bArrCopyOf, true);
                                break;
                            }
                            tp0Var = tp0Var2;
                            break;
                        }
                    }
                    if (tp0Var == up0Var.a) {
                        up0Var2 = up0Var;
                    } else {
                        up0Var2 = new up0(tp0Var);
                    }
                    up0Var.c = up0Var2;
                }
                string = up0Var2.c(bArr3, length2);
            } else {
                string = String.valueOf(new os8(this.b).F());
            }
        } else if (this.a.equals("auxiliary.tracks.map")) {
            ArrayList arrayListD = d();
            StringBuilder sb = new StringBuilder();
            sb.append("track types = ");
            new nf(String.valueOf(',')).e(sb, arrayListD.iterator());
            string = sb.toString();
        } else {
            byte[] bArr4 = this.b;
            String str3 = mmc.a;
            int length3 = bArr4.length;
            up0Var = wp0.e;
            up0Var2 = up0Var.c;
            if (up0Var2 == null) {
                tp0Var = up0Var.a;
                cArr = tp0Var.b;
                while (i < r7) {
                    if (fsd.d(c5)) {
                        length = cArr.length;
                        i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                z = false;
                                break;
                            }
                            c4 = cArr[i2];
                            if (c4 < 'a') {
                            }
                            i2++;
                        }
                        crf.o("Cannot call lowerCase() on a mixed-case alphabet", !z);
                        cArr2 = new char[cArr.length];
                        while (i3 < cArr.length) {
                            c3 = cArr[i3];
                            if (fsd.d(c3)) {
                                c3 = (char) (c3 ^ ' ');
                            }
                            cArr2[i3] = c3;
                        }
                        tp0Var2 = new tp0(ch0.l(new StringBuilder(), tp0Var.a, ".lowerCase()"), cArr2);
                        if (tp0Var.i) {
                            tp0Var = tp0Var2;
                            break;
                        }
                        bArr = tp0Var2.g;
                        if (tp0Var2.i) {
                            bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                            while (i4 <= 90) {
                                i5 = i4 | 32;
                                b = bArr[i4];
                                b2 = bArr[i5];
                                if (b == -1) {
                                    bArrCopyOf[i4] = b2;
                                } else {
                                    if (b2 == -1) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    c = (char) i4;
                                    c2 = (char) i5;
                                    if (z2) {
                                        oq3.j(l5f.c("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c), Character.valueOf(c2)));
                                        return null;
                                    }
                                    bArrCopyOf[i5] = b;
                                }
                            }
                            tp0Var = new tp0(ch0.l(new StringBuilder(), tp0Var2.a, ".ignoreCase()"), tp0Var2.b, bArrCopyOf, true);
                            break;
                        }
                        tp0Var = tp0Var2;
                        break;
                    }
                }
                if (tp0Var == up0Var.a) {
                    up0Var2 = up0Var;
                } else {
                    up0Var2 = new up0(tp0Var);
                }
                up0Var.c = up0Var2;
            }
            string = up0Var2.c(bArr4, length3);
        }
        return hh3.k(new StringBuilder("mdta: key="), this.a, ", value=", string);
    }
}
