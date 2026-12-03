package defpackage;

import java.net.IDN;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eje {
    public String a;
    public String b;
    public int c = -1;

    /* JADX WARN: Code duplicated, block: B:101:0x0154  */
    /* JADX WARN: Code duplicated, block: B:104:0x0159  */
    /* JADX WARN: Code duplicated, block: B:106:0x015c  */
    /* JADX WARN: Code duplicated, block: B:113:0x016d  */
    /* JADX WARN: Code duplicated, block: B:114:0x016f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0172  */
    /* JADX WARN: Code duplicated, block: B:121:0x017f  */
    /* JADX WARN: Code duplicated, block: B:127:0x018f  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:175:0x0116 A[EDGE_INSN: B:175:0x0116->B:85:0x0116 BREAK  A[LOOP:3: B:80:0x0103->B:84:0x0110], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x018d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x017c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e8 A[LOOP:8: B:60:0x00cd->B:71:0x00e8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f0 A[LOOP:7: B:52:0x00ba->B:74:0x00f0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x0105  */
    /* JADX WARN: Code duplicated, block: B:84:0x0110 A[LOOP:3: B:80:0x0103->B:84:0x0110, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x014a A[EDGE_INSN: B:98:0x014a->B:150:0x01e5 BREAK  A[LOOP:9: B:138:0x01c3->B:148:0x01e1]] */
    /* JADX WARN: Code duplicated, block: B:99:0x014d  */
    public final void a(String str) {
        int i;
        String strSubstring;
        String strC0;
        int i2;
        InetAddress byAddress;
        byte[] address;
        int i3;
        int i4;
        z11 z11Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        char cCharAt;
        int i10;
        int i11;
        int iA;
        if (str == null) {
            oq3.n("host == null");
            return;
        }
        int i12 = 0;
        int iCharCount = 0;
        while (true) {
            int length = str.length();
            i = -1;
            if (iCharCount >= length) {
                strSubstring = str.substring(0, length);
                break;
            }
            if (str.charAt(iCharCount) == '%') {
                z11 z11Var2 = new z11();
                z11Var2.F0(0, iCharCount, str);
                while (iCharCount < length) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt != 37) {
                        z11Var2.H0(iCodePointAt);
                    } else {
                        int i13 = iCharCount + 2;
                        if (i13 < length) {
                            int iA2 = fje.a(str.charAt(iCharCount + 1));
                            int iA3 = fje.a(str.charAt(i13));
                            if (iA2 != -1 && iA3 != -1) {
                                z11Var2.z0((iA2 << 4) + iA3);
                                iCharCount = i13;
                                iCodePointAt = 37;
                            }
                        }
                        iCodePointAt = 37;
                        z11Var2.H0(iCodePointAt);
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                strSubstring = z11Var2.c0();
                break;
            }
            iCharCount++;
        }
        if (!strSubstring.startsWith("[") || !strSubstring.endsWith("]")) {
            int i14 = 0;
            try {
                String lowerCase = IDN.toASCII(strSubstring).toLowerCase(Locale.US);
                if (!lowerCase.isEmpty()) {
                    while (true) {
                        if (i14 >= lowerCase.length()) {
                            strC0 = lowerCase;
                            break;
                        }
                        char cCharAt2 = lowerCase.charAt(i14);
                        if (cCharAt2 > 31 && cCharAt2 < 127 && " #%/:?@[\\]".indexOf(cCharAt2) == -1) {
                            i14++;
                        }
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
            strC0 = null;
            break;
        }
        int length2 = strSubstring.length() - 1;
        byte[] bArr = new byte[16];
        int i15 = 0;
        int i16 = -1;
        int i17 = -1;
        int i18 = 1;
        while (true) {
            try {
                if (i18 < length2) {
                    if (i15 != 16) {
                        int i19 = i18 + 2;
                        if (i19 > length2 || !strSubstring.regionMatches(i18, "::", i12, 2)) {
                            if (i15 != 0) {
                                if (strSubstring.regionMatches(i18, ":", i12, 1)) {
                                    i18++;
                                } else {
                                    if (strSubstring.regionMatches(i18, ".", i12, 1)) {
                                        int i20 = i15 - 2;
                                        int i21 = i20;
                                        while (true) {
                                            if (i17 >= length2) {
                                                i15 += 2;
                                                if (i21 == i15) {
                                                }
                                            } else if (i21 != 16) {
                                                if (i21 == i20) {
                                                    i8 = i12;
                                                    i9 = i17;
                                                    while (true) {
                                                        if (i9 >= length2) {
                                                            cCharAt = strSubstring.charAt(i9);
                                                            if (cCharAt < '0' && cCharAt <= '9') {
                                                                if (i8 != 0) {
                                                                    i8 = ((i8 * 10) + cCharAt) - 48;
                                                                    if (i8 <= 255) {
                                                                        i9++;
                                                                    }
                                                                } else if (i17 == i9) {
                                                                    i8 = 0;
                                                                    i8 = ((i8 * 10) + cCharAt) - 48;
                                                                    if (i8 <= 255) {
                                                                        i9++;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (i9 - i17 != 0) {
                                                            bArr[i21] = (byte) i8;
                                                            i21++;
                                                            i17 = i9;
                                                            i12 = 0;
                                                        }
                                                    }
                                                } else if (strSubstring.charAt(i17) == '.') {
                                                    i17++;
                                                    i8 = i12;
                                                    i9 = i17;
                                                    while (true) {
                                                        if (i9 >= length2) {
                                                            cCharAt = strSubstring.charAt(i9);
                                                            if (cCharAt < '0') {
                                                            }
                                                        }
                                                        if (i9 - i17 != 0) {
                                                            bArr[i21] = (byte) i8;
                                                            i21++;
                                                            i17 = i9;
                                                            i12 = 0;
                                                        }
                                                        i9++;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (byAddress == null) {
                                        strC0 = null;
                                        break;
                                    }
                                    address = byAddress.getAddress();
                                    if (address.length != 16) {
                                        lb8.q();
                                        return;
                                    }
                                    i3 = i2;
                                    i4 = i3;
                                    while (i3 < address.length) {
                                        i5 = i3;
                                        while (i5 < 16 && address[i5] == 0 && address[i5 + 1] == 0) {
                                            i5 += 2;
                                        }
                                        i6 = i5 - i3;
                                        if (i6 > i4) {
                                            i7 = i6;
                                        } else {
                                            i7 = i4;
                                        }
                                        if (i6 > i4) {
                                            i = i3;
                                        }
                                        i3 = i5 + 2;
                                        i4 = i7;
                                    }
                                    z11Var = new z11();
                                    while (i2 < address.length) {
                                        if (i2 == i) {
                                            z11Var.z0(58);
                                            i2 += i4;
                                            if (i2 == 16) {
                                                z11Var.z0(58);
                                            }
                                        } else {
                                            if (i2 > 0) {
                                                z11Var.z0(58);
                                            }
                                            z11Var.B0(((address[i2] & 255) << 8) | (address[i2 + 1] & 255));
                                            i2 += 2;
                                        }
                                    }
                                    strC0 = z11Var.c0();
                                }
                                byAddress = null;
                                i2 = 0;
                                if (byAddress == null) {
                                    strC0 = null;
                                    break;
                                }
                                address = byAddress.getAddress();
                                if (address.length != 16) {
                                    lb8.q();
                                    return;
                                }
                                i3 = i2;
                                i4 = i3;
                                while (i3 < address.length) {
                                    i5 = i3;
                                    while (i5 < 16) {
                                        i5 += 2;
                                    }
                                    i6 = i5 - i3;
                                    if (i6 > i4) {
                                        i7 = i6;
                                    } else {
                                        i7 = i4;
                                    }
                                    if (i6 > i4) {
                                        i = i3;
                                    }
                                    i3 = i5 + 2;
                                    i4 = i7;
                                }
                                z11Var = new z11();
                                while (i2 < address.length) {
                                    if (i2 == i) {
                                        z11Var.z0(58);
                                        i2 += i4;
                                        if (i2 == 16) {
                                            z11Var.z0(58);
                                        }
                                    } else {
                                        if (i2 > 0) {
                                            z11Var.z0(58);
                                        }
                                        z11Var.B0(((address[i2] & 255) << 8) | (address[i2 + 1] & 255));
                                        i2 += 2;
                                    }
                                }
                                strC0 = z11Var.c0();
                            }
                            i17 = i18;
                            i18 = i17;
                            i10 = 0;
                            while (i18 < length2) {
                                iA = fje.a(strSubstring.charAt(i18));
                                if (iA == -1) {
                                    break;
                                }
                                i18++;
                                i10 = (i10 << 4) + iA;
                            }
                            i11 = i18 - i17;
                            if (i11 != 0 || i11 > 4) {
                                byAddress = null;
                                i2 = 0;
                                if (byAddress == null) {
                                    strC0 = null;
                                    break;
                                }
                                address = byAddress.getAddress();
                                if (address.length != 16) {
                                    lb8.q();
                                    return;
                                }
                                i3 = i2;
                                i4 = i3;
                                while (i3 < address.length) {
                                    i5 = i3;
                                    while (i5 < 16) {
                                        i5 += 2;
                                    }
                                    i6 = i5 - i3;
                                    if (i6 > i4) {
                                        i7 = i6;
                                    } else {
                                        i7 = i4;
                                    }
                                    if (i6 > i4) {
                                        i = i3;
                                    }
                                    i3 = i5 + 2;
                                    i4 = i7;
                                }
                                z11Var = new z11();
                                while (i2 < address.length) {
                                    if (i2 == i) {
                                        z11Var.z0(58);
                                        i2 += i4;
                                        if (i2 == 16) {
                                            z11Var.z0(58);
                                        }
                                    } else {
                                        if (i2 > 0) {
                                            z11Var.z0(58);
                                        }
                                        z11Var.B0(((address[i2] & 255) << 8) | (address[i2 + 1] & 255));
                                        i2 += 2;
                                    }
                                }
                                strC0 = z11Var.c0();
                            } else {
                                int i22 = i15 + 1;
                                bArr[i15] = (byte) (255 & (i10 >>> 8));
                                i15 += 2;
                                bArr[i22] = (byte) (i10 & 255);
                                i12 = 0;
                            }
                        } else if (i16 == -1) {
                            i15 += 2;
                            if (i19 == length2) {
                                i16 = i15;
                            } else {
                                i16 = i15;
                                i17 = i19;
                                i18 = i17;
                                i10 = 0;
                                while (i18 < length2) {
                                    iA = fje.a(strSubstring.charAt(i18));
                                    if (iA == -1) {
                                        break;
                                        break;
                                    } else {
                                        i18++;
                                        i10 = (i10 << 4) + iA;
                                    }
                                }
                                i11 = i18 - i17;
                                if (i11 != 0) {
                                }
                                byAddress = null;
                                i2 = 0;
                                if (byAddress == null) {
                                    strC0 = null;
                                    break;
                                }
                                address = byAddress.getAddress();
                                if (address.length != 16) {
                                    lb8.q();
                                    return;
                                }
                                i3 = i2;
                                i4 = i3;
                                while (i3 < address.length) {
                                    i5 = i3;
                                    while (i5 < 16) {
                                        i5 += 2;
                                    }
                                    i6 = i5 - i3;
                                    if (i6 > i4) {
                                        i7 = i6;
                                    } else {
                                        i7 = i4;
                                    }
                                    if (i6 > i4) {
                                        i = i3;
                                    }
                                    i3 = i5 + 2;
                                    i4 = i7;
                                }
                                z11Var = new z11();
                                while (i2 < address.length) {
                                    if (i2 == i) {
                                        z11Var.z0(58);
                                        i2 += i4;
                                        if (i2 == 16) {
                                            z11Var.z0(58);
                                        }
                                    } else {
                                        if (i2 > 0) {
                                            z11Var.z0(58);
                                        }
                                        z11Var.B0(((address[i2] & 255) << 8) | (address[i2 + 1] & 255));
                                        i2 += 2;
                                    }
                                }
                                strC0 = z11Var.c0();
                            }
                        }
                    }
                    i2 = i12;
                    byAddress = null;
                    if (byAddress == null) {
                        strC0 = null;
                        break;
                    }
                    address = byAddress.getAddress();
                    if (address.length != 16) {
                        lb8.q();
                        return;
                    }
                    i3 = i2;
                    i4 = i3;
                    while (i3 < address.length) {
                        i5 = i3;
                        while (i5 < 16) {
                            i5 += 2;
                        }
                        i6 = i5 - i3;
                        if (i6 > i4) {
                            i7 = i6;
                        } else {
                            i7 = i4;
                        }
                        if (i6 > i4) {
                            i = i3;
                        }
                        i3 = i5 + 2;
                        i4 = i7;
                    }
                    z11Var = new z11();
                    while (i2 < address.length) {
                        if (i2 == i) {
                            z11Var.z0(58);
                            i2 += i4;
                            if (i2 == 16) {
                                z11Var.z0(58);
                            }
                        } else {
                            if (i2 > 0) {
                                z11Var.z0(58);
                            }
                            z11Var.B0(((address[i2] & 255) << 8) | (address[i2 + 1] & 255));
                            i2 += 2;
                        }
                    }
                    strC0 = z11Var.c0();
                }
                if (i15 != 16) {
                    if (i16 == -1) {
                        byAddress = null;
                        i2 = 0;
                    } else {
                        int i23 = i15 - i16;
                        System.arraycopy(bArr, i16, bArr, 16 - i23, i23);
                        i2 = 0;
                        Arrays.fill(bArr, i16, (16 - i15) + i16, (byte) 0);
                    }
                    if (byAddress == null) {
                        strC0 = null;
                        break;
                    }
                    address = byAddress.getAddress();
                    if (address.length != 16) {
                        lb8.q();
                        return;
                    }
                    i3 = i2;
                    i4 = i3;
                    while (i3 < address.length) {
                        i5 = i3;
                        while (i5 < 16) {
                            i5 += 2;
                        }
                        i6 = i5 - i3;
                        if (i6 > i4) {
                            i7 = i6;
                        } else {
                            i7 = i4;
                        }
                        if (i6 > i4) {
                            i = i3;
                        }
                        i3 = i5 + 2;
                        i4 = i7;
                    }
                    z11Var = new z11();
                    while (i2 < address.length) {
                        if (i2 == i) {
                            z11Var.z0(58);
                            i2 += i4;
                            if (i2 == 16) {
                                z11Var.z0(58);
                            }
                        } else {
                            if (i2 > 0) {
                                z11Var.z0(58);
                            }
                            z11Var.B0(((address[i2] & 255) << 8) | (address[i2 + 1] & 255));
                            i2 += 2;
                        }
                    }
                    strC0 = z11Var.c0();
                } else {
                    i2 = 0;
                }
                byAddress = InetAddress.getByAddress(bArr);
                if (byAddress == null) {
                    strC0 = null;
                    break;
                }
                address = byAddress.getAddress();
                if (address.length != 16) {
                    lb8.q();
                    return;
                }
                i3 = i2;
                i4 = i3;
                while (i3 < address.length) {
                    i5 = i3;
                    while (i5 < 16) {
                        i5 += 2;
                    }
                    i6 = i5 - i3;
                    if (i6 > i4) {
                        i7 = i6;
                    } else {
                        i7 = i4;
                    }
                    if (i6 > i4) {
                        i = i3;
                    }
                    i3 = i5 + 2;
                    i4 = i7;
                }
                z11Var = new z11();
                while (i2 < address.length) {
                    if (i2 == i) {
                        z11Var.z0(58);
                        i2 += i4;
                        if (i2 == 16) {
                            z11Var.z0(58);
                        }
                    } else {
                        if (i2 > 0) {
                            z11Var.z0(58);
                        }
                        z11Var.B0(((address[i2] & 255) << 8) | (address[i2 + 1] & 255));
                        i2 += 2;
                    }
                }
                strC0 = z11Var.c0();
            } catch (UnknownHostException unused2) {
                lb8.q();
                return;
            }
        }
        if (strC0 != null) {
            this.b = strC0;
        } else {
            oq3.n("unexpected host: ".concat(str));
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("://");
        int i = -1;
        if (this.b.indexOf(58) != -1) {
            sb.append('[');
            sb.append(this.b);
            sb.append(']');
        } else {
            sb.append(this.b);
        }
        int i2 = this.c;
        if (i2 == -1) {
            String str = this.a;
            if (str.equals("http")) {
                i2 = 80;
            } else {
                i2 = str.equals("https") ? 443 : -1;
            }
        }
        String str2 = this.a;
        if (str2.equals("http")) {
            i = 80;
        } else if (str2.equals("https")) {
            i = 443;
        }
        if (i2 != i) {
            sb.append(':');
            sb.append(i2);
        }
        return sb.toString();
    }
}
