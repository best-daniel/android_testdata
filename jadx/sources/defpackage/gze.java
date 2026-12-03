package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.media3.common.ParserException;
import androidx.media3.common.b;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gze {
    public static final int[] a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    public static final int[] c = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    public static final int[] d = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
    public static final int[] e = {5, 8, 10, 12};
    public static final int[] f = {6, 9, 12, 15};
    public static final int[] g = {2, 4, 6, 8};
    public static final int[] h = {9, 11, 13, 16};
    public static final int[] i = {5, 8, 10, 12};

    public static xj6 a(wj6 wj6Var) {
        float f2;
        xj6 xj6Var = new xj6(0.2f, 3.2f, 0.22f, 1.6f, 9.0f, 0.45f, 0.9f, 0.32f, 0.18f, 0.012f, 0.6f);
        switch (wj6Var) {
            case wj6.Basic:
                return xj6Var;
            case wj6.Jelly:
                return xj6.a(xj6Var, 0.24f, 2.6f, 0.11f, 1.4f, 0.0f, 0.35f, 0.0f, 0.11f, 0.022f, 1.1f, 2135901183);
            case wj6.Fur:
            case wj6.Knit:
                return xj6.a(xj6Var, 0.1f, 4.5f, 0.42f, 1.1f, 0.0f, 0.25f, 0.18f, 0.4f, 0.004f, 0.0f, 2144158719);
            case wj6.Glow:
                return xj6.a(xj6Var, 0.0f, 0.0f, 0.0f, 1.7f, 7.5f, 0.5f, 0.0f, 0.0f, 0.0f, 0.0f, 2147426303);
            case wj6.Clay:
                return xj6.a(xj6Var, 0.26f, 2.4f, 0.55f, 0.9f, 0.0f, 0.15f, 0.26f, 0.4f, 0.004f, 0.0f, 2144093183);
            case wj6.Ice:
            case wj6.Gem:
            case wj6.Metal:
                int iOrdinal = wj6Var.ordinal();
                if (iOrdinal != 6) {
                    f2 = iOrdinal != 10 ? 1.1f : 0.9f;
                } else {
                    f2 = 1.2f;
                }
                return xj6.a(xj6Var, 0.05f, 6.0f, 0.55f, f2, wj6Var == wj6.Metal ? 11.0f : 9.0f, 0.4f, 0.1f, 0.5f, 0.002f, 0.0f, 2144142335);
            case wj6.Icecream:
                return xj6.a(xj6Var, 0.22f, 2.6f, 0.38f, 1.0f, 0.0f, 0.22f, 0.0f, 0.3f, 0.008f, 0.7f, 2135901183);
            case wj6.Donut:
                return xj6.a(xj6Var, 0.16f, 3.0f, 0.3f, 1.3f, 0.0f, 0.35f, 0.0f, 0.0f, 0.01f, 0.0f, 2145338367);
            case wj6.Balloon:
                return xj6.a(xj6Var, 0.18f, 3.6f, 0.24f, 2.1f, 0.0f, 0.55f, 0.0f, 0.0f, 0.0f, 0.0f, 2147435519);
            default:
                x21.d();
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public static int b(byte[] bArr) {
        int i2;
        byte b2;
        int i3;
        int i4;
        byte b3;
        boolean z = false;
        byte b4 = bArr[0];
        if (b4 != -2) {
            if (b4 == -1) {
                i4 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b3 = bArr[9];
            } else if (b4 != 31) {
                i2 = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b2 = bArr[7];
            } else {
                i4 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b3 = bArr[8];
            }
            i3 = (((b3 & 60) >> 2) | i4) + 1;
            z = true;
            if (z) {
                return (i3 * 16) / 14;
            }
            return i3;
        }
        i2 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b2 = bArr[6];
        i3 = (((b2 & 240) >> 4) | i2) + 1;
        if (z) {
            return (i3 * 16) / 14;
        }
        return i3;
    }

    public static int c(int i2) {
        if (i2 == 2147385345 || i2 == -25230976 || i2 == 536864768 || i2 == -14745368) {
            return 1;
        }
        if (i2 == 1683496997 || i2 == 622876772) {
            return 2;
        }
        if (i2 == 1078008818 || i2 == -233094848) {
            return 3;
        }
        return (i2 == 1908687592 || i2 == -398277519) ? 4 : 0;
    }

    public static rn1 d(byte[] bArr) {
        byte[] bArr2;
        byte b2 = bArr[0];
        if (b2 == 127 || b2 == 100 || b2 == 64 || b2 == 113) {
            return new rn1(bArr, bArr.length);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b3 = bArrCopyOf[0];
        if (b3 == -2 || b3 == -1 || b3 == 37 || b3 == -14 || b3 == -24) {
            for (int i2 = 0; i2 < bArrCopyOf.length - 1; i2 += 2) {
                byte b4 = bArrCopyOf[i2];
                int i3 = i2 + 1;
                bArrCopyOf[i2] = bArrCopyOf[i3];
                bArrCopyOf[i3] = b4;
            }
        }
        rn1 rn1Var = new rn1(bArrCopyOf, bArrCopyOf.length);
        if (bArrCopyOf[0] == 31) {
            rn1 rn1Var2 = new rn1(bArrCopyOf, bArrCopyOf.length);
            while (rn1Var2.b() >= 16) {
                rn1Var2.o(2);
                int iG = rn1Var2.g(14) & 16383;
                int iMin = Math.min(8 - rn1Var.d, 14);
                int i4 = rn1Var.d;
                int i5 = (8 - i4) - iMin;
                byte[] bArr3 = rn1Var.b;
                int i6 = rn1Var.c;
                byte b5 = (byte) (((65280 >> i4) | ((1 << i5) - 1)) & bArr3[i6]);
                bArr3[i6] = b5;
                int i7 = 14 - iMin;
                bArr3[i6] = (byte) (b5 | ((iG >>> i7) << i5));
                int i8 = i6 + 1;
                while (true) {
                    bArr2 = rn1Var.b;
                    if (i7 > 8) {
                        bArr2[i8] = (byte) (iG >>> (i7 - 8));
                        i7 -= 8;
                        i8++;
                    }
                }
                int i9 = 8 - i7;
                byte b6 = (byte) (bArr2[i8] & ((1 << i9) - 1));
                bArr2[i8] = b6;
                bArr2[i8] = (byte) (((iG & ((1 << i7) - 1)) << i9) | b6);
                rn1Var.o(14);
                rn1Var.a();
            }
        }
        rn1Var.l(bArrCopyOf, bArrCopyOf.length);
        return rn1Var;
    }

    public static Object e(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return k5.d(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static int f(int i2) {
        int i3 = (i2 & 1) != 0 ? 1 : 0;
        if ((i2 & 2) != 0) {
            i3 += 2;
        }
        if ((i2 & 4) != 0) {
            i3 += 2;
        }
        if ((i2 & 8) != 0) {
            i3++;
        }
        if ((i2 & 16) != 0) {
            i3++;
        }
        if ((i2 & 32) != 0) {
            i3 += 2;
        }
        if ((i2 & 64) != 0) {
            i3 += 2;
        }
        if ((i2 & 128) != 0) {
            i3++;
        }
        if ((i2 & 256) != 0) {
            i3++;
        }
        if ((i2 & 512) != 0) {
            i3 += 2;
        }
        if ((i2 & 1024) != 0) {
            i3 += 2;
        }
        if ((i2 & 2048) != 0) {
            i3 += 2;
        }
        if ((i2 & 4096) != 0) {
            i3++;
        }
        if ((i2 & 8192) != 0) {
            i3 += 2;
        }
        if ((i2 & 16384) != 0) {
            i3++;
        }
        return (i2 & 32768) != 0 ? i3 + 2 : i3;
    }

    public static boolean g(String str) {
        return Objects.equals(str, "audio/vnd.dts") || Objects.equals(str, "audio/vnd.dts.hd");
    }

    public static boolean h(c9c c9cVar) {
        c9cVar.getClass();
        b9c b9cVar = c9cVar instanceof b9c ? (b9c) c9cVar : null;
        if (b9cVar == null) {
            return true;
        }
        double d2 = b9cVar.d;
        double d3 = 1.0d - ((1.0d - b9cVar.a) * d2);
        double d4 = 1.0d - ((1.0d - b9cVar.b) * d2);
        double d5 = 1.0d - ((1.0d - b9cVar.c) * d2);
        return 1.0d - ((0.0722d * d5) + ((0.7152d * d4) + (0.2126d * d3))) > 0.12d || Math.max(d3, Math.max(d4, d5)) - Math.min(d3, Math.min(d4, d5)) > 0.12d;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x021d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0221 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0223  */
    /* JADX WARN: Code duplicated, block: B:108:0x0225  */
    /* JADX WARN: Code duplicated, block: B:110:0x0239  */
    /* JADX WARN: Code duplicated, block: B:115:0x0248  */
    /* JADX WARN: Code duplicated, block: B:117:0x0250 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0252  */
    /* JADX WARN: Code duplicated, block: B:120:0x0255  */
    /* JADX WARN: Code duplicated, block: B:122:0x0258  */
    /* JADX WARN: Code duplicated, block: B:123:0x025c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0270  */
    /* JADX WARN: Code duplicated, block: B:126:0x0274  */
    /* JADX WARN: Code duplicated, block: B:129:0x0285  */
    /* JADX WARN: Code duplicated, block: B:31:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:52:0x010f  */
    /* JADX WARN: Code duplicated, block: B:55:0x011e A[LOOP:2: B:54:0x011c->B:55:0x011e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x012b  */
    /* JADX WARN: Code duplicated, block: B:60:0x013d A[LOOP:4: B:59:0x013b->B:60:0x013d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x015c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0172  */
    /* JADX WARN: Code duplicated, block: B:69:0x017b  */
    /* JADX WARN: Code duplicated, block: B:78:0x019e  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:85:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:89:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ee A[LOOP:8: B:98:0x01ec->B:99:0x01ee, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:108:0x0225, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:123:0x025c, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    public static se4 i(byte[] bArr) throws ParserException {
        int i2;
        int i3;
        int i4;
        boolean zF;
        int iG;
        int iG2;
        int[] iArr;
        int i5;
        String str;
        int i6;
        long jP;
        int i7;
        int i8;
        int iG3;
        int i9;
        int i10;
        ?? r19;
        ?? r11;
        boolean zF2;
        int iG4;
        String str2;
        boolean zF3;
        int length;
        int i11;
        int i12;
        int[] iArr2;
        int i13;
        int length2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        ?? r12;
        ?? F;
        int iG5;
        int iG6;
        int[] iArr3;
        int i21;
        int i22;
        int iF;
        int iG7;
        int i23;
        boolean zF4;
        rn1 rn1VarD = d(bArr);
        rn1VarD.o(40);
        int iG8 = rn1VarD.g(2);
        if (rn1VarD.f()) {
            i2 = 20;
            i3 = 12;
        } else {
            i2 = 16;
            i3 = 8;
        }
        rn1VarD.o(i3);
        int i24 = 1;
        int iG9 = rn1VarD.g(i2) + 1;
        boolean zF5 = rn1VarD.f();
        if (zF5) {
            iG2 = rn1VarD.g(2);
            iG = (rn1VarD.g(3) + 1) * 512;
            if (rn1VarD.f()) {
                rn1VarD.o(36);
            }
            int iG10 = rn1VarD.g(3) + 1;
            int iG11 = rn1VarD.g(3) + 1;
            if (iG10 != 1 || iG11 != 1) {
                throw ParserException.b("Multiple audio presentations or assets not supported");
            }
            int i25 = iG8 + 1;
            int iG12 = rn1VarD.g(i25);
            for (int i26 = 0; i26 < i25; i26++) {
                if (((iG12 >> i26) & 1) == 1) {
                    rn1VarD.o(8);
                }
            }
            i4 = 0;
            zF = rn1VarD.f();
            if (zF) {
                rn1VarD.o(2);
                int iG13 = (rn1VarD.g(2) + 1) << 2;
                int iG14 = rn1VarD.g(2) + 1;
                iArr = new int[iG14];
                for (int i27 = 0; i27 < iG14; i27++) {
                    iArr[i27] = f(rn1VarD.g(iG13));
                }
            }
            rn1VarD.o(i2);
            rn1VarD.o(12);
            if (zF5) {
                if (rn1VarD.f()) {
                    rn1VarD.o(4);
                }
                if (rn1VarD.f()) {
                    rn1VarD.o(24);
                }
                if (rn1VarD.f()) {
                    rn1VarD.p(rn1VarD.g(10) + 1);
                }
                i8 = 5;
                rn1VarD.o(5);
                i5 = d[rn1VarD.g(4)];
                iG3 = rn1VarD.g(8) + 1;
                i9 = 6;
                if (rn1VarD.f()) {
                    if (iG3 > 2) {
                        zF4 = rn1VarD.f();
                    } else {
                        r12 = i4;
                    }
                    if (iG3 > 6) {
                        r12 = zF4;
                        F = rn1VarD.f();
                    } else {
                        r12 = zF4;
                        F = i4;
                    }
                    if (rn1VarD.f()) {
                        iG5 = (rn1VarD.g(2) + 1) << 2;
                        rn1VarD.o(iG5);
                    } else {
                        iG5 = i4;
                    }
                    iG6 = rn1VarD.g(3);
                    iArr3 = new int[iG6];
                    for (i21 = i4; i21 < iG6; i21++) {
                        iArr3[i21] = rn1VarD.g(iG5);
                    }
                    i22 = i4;
                    while (i22 < iG6) {
                        iF = f(iArr3[i22]);
                        int i28 = i8;
                        iG7 = rn1VarD.g(i8) + 1;
                        i23 = i4;
                        while (i23 < iF) {
                            rn1VarD.o(Integer.bitCount(rn1VarD.g(iG7)) * 5);
                            i23++;
                            iArr3 = iArr3;
                        }
                        i22++;
                        i8 = i28;
                    }
                    i10 = i8;
                    r11 = r12;
                    r19 = F;
                } else {
                    i10 = 5;
                    i24 = 1;
                    rn1VarD.o(3);
                    int i29 = i4;
                    r19 = i29 == true ? 1 : 0;
                    r11 = i29;
                }
                zF2 = rn1VarD.f();
                if (zF2) {
                    rn1VarD.o(8);
                }
                if (rn1VarD.f()) {
                    rn1VarD.o(i10);
                }
                if (zF2 && r11 != 0) {
                    rn1VarD.o(8);
                }
                if (zF && rn1VarD.f()) {
                    iArr.getClass();
                    rn1VarD.o(7);
                    if (rn1VarD.g(2) < 3) {
                        rn1VarD.o(3);
                    } else {
                        rn1VarD.o(8);
                    }
                    zF3 = rn1VarD.f();
                    length = iArr.length;
                    i11 = i4;
                    while (i11 < length) {
                        i19 = iArr[i11];
                        if (zF3) {
                            rn1VarD.o(i19 * 6);
                            i20 = i9;
                        } else {
                            i20 = i9;
                            rn1VarD.o(i20);
                        }
                        i11++;
                        i9 = i20;
                    }
                    i12 = i9;
                    iArr2 = new int[3];
                    iArr2[i4] = iG3;
                    if (r19 != 0) {
                        iArr2[i24] = i12;
                        i13 = 2;
                    } else {
                        i13 = i24;
                    }
                    if (r11 != 0) {
                        iArr2[i13] = 2;
                        i13++;
                    }
                    length2 = iArr.length;
                    for (i14 = i4; i14 < length2; i14++) {
                        i15 = iArr[i14];
                        for (i16 = i4; i16 < i13; i16++) {
                            i17 = iArr2[i16];
                            i18 = i4;
                            while (i18 < i17) {
                                rn1VarD.o(Integer.bitCount(rn1VarD.g(i15)) * 6);
                                i18++;
                                iArr2 = iArr2;
                            }
                        }
                    }
                }
                iG4 = rn1VarD.g(2);
                str2 = "audio/vnd.dts.hd";
                if (iG4 != 0) {
                    if (iG4 != i24) {
                        if (iG4 != 2) {
                            throw ParserException.a(null, "Unsupported coding mode in DTS HD header: " + iG4);
                        }
                        str2 = "audio/vnd.dts.hd;profile=lbr";
                    }
                } else if ((rn1VarD.g(12) & 256) != 0) {
                    str2 = "audio/vnd.dts.hd;profile=lbr";
                }
                i6 = iG3;
                str = str2;
            } else {
                i5 = -2147483647;
                str = null;
                i6 = -1;
            }
            int i30 = i5;
            if (zF5) {
                if (iG2 != 0) {
                    i7 = 32000;
                } else if (iG2 != 1) {
                    i7 = 44100;
                } else {
                    if (iG2 == 2) {
                        throw ParserException.a(null, "Unsupported reference clock code in DTS HD header: " + iG2);
                    }
                    i7 = 48000;
                }
                long j = i7;
                String str3 = mmc.a;
                jP = mmc.P(iG, 1000000L, j, RoundingMode.DOWN);
            } else {
                jP = -9223372036854775807L;
            }
            return new se4(str, i6, i30, iG9, jP);
        }
        i4 = 0;
        zF = false;
        iG = 0;
        iG2 = -1;
        iArr = null;
        rn1VarD.o(i2);
        rn1VarD.o(12);
        if (zF5) {
            if (rn1VarD.f()) {
                rn1VarD.o(4);
            }
            if (rn1VarD.f()) {
                rn1VarD.o(24);
            }
            if (rn1VarD.f()) {
                rn1VarD.p(rn1VarD.g(10) + 1);
            }
            i8 = 5;
            rn1VarD.o(5);
            i5 = d[rn1VarD.g(4)];
            iG3 = rn1VarD.g(8) + 1;
            i9 = 6;
            if (rn1VarD.f()) {
                if (iG3 > 2) {
                    zF4 = rn1VarD.f();
                } else {
                    r12 = i4;
                }
                if (iG3 > 6) {
                    r12 = zF4;
                    F = rn1VarD.f();
                } else {
                    r12 = zF4;
                    F = i4;
                }
                if (rn1VarD.f()) {
                    iG5 = (rn1VarD.g(2) + 1) << 2;
                    rn1VarD.o(iG5);
                } else {
                    iG5 = i4;
                }
                iG6 = rn1VarD.g(3);
                iArr3 = new int[iG6];
                while (i21 < iG6) {
                    iArr3[i21] = rn1VarD.g(iG5);
                }
                i22 = i4;
                while (i22 < iG6) {
                    iF = f(iArr3[i22]);
                    int i210 = i8;
                    iG7 = rn1VarD.g(i8) + 1;
                    i23 = i4;
                    while (i23 < iF) {
                        rn1VarD.o(Integer.bitCount(rn1VarD.g(iG7)) * 5);
                        i23++;
                        iArr3 = iArr3;
                    }
                    i22++;
                    i8 = i210;
                }
                i10 = i8;
                r11 = r12;
                r19 = F;
            } else {
                i10 = 5;
                i24 = 1;
                rn1VarD.o(3);
                int i211 = i4;
                r19 = i211 == true ? 1 : 0;
                r11 = i211;
            }
            zF2 = rn1VarD.f();
            if (zF2) {
                rn1VarD.o(8);
            }
            if (rn1VarD.f()) {
                rn1VarD.o(i10);
            }
            if (zF2) {
                rn1VarD.o(8);
            }
            if (zF) {
                iArr.getClass();
                rn1VarD.o(7);
                if (rn1VarD.g(2) < 3) {
                    rn1VarD.o(3);
                } else {
                    rn1VarD.o(8);
                }
                zF3 = rn1VarD.f();
                length = iArr.length;
                i11 = i4;
                while (i11 < length) {
                    i19 = iArr[i11];
                    if (zF3) {
                        rn1VarD.o(i19 * 6);
                        i20 = i9;
                    } else {
                        i20 = i9;
                        rn1VarD.o(i20);
                    }
                    i11++;
                    i9 = i20;
                }
                i12 = i9;
                iArr2 = new int[3];
                iArr2[i4] = iG3;
                if (r19 != 0) {
                    iArr2[i24] = i12;
                    i13 = 2;
                } else {
                    i13 = i24;
                }
                if (r11 != 0) {
                    iArr2[i13] = 2;
                    i13++;
                }
                length2 = iArr.length;
                while (i14 < length2) {
                    i15 = iArr[i14];
                    while (i16 < i13) {
                        i17 = iArr2[i16];
                        i18 = i4;
                        while (i18 < i17) {
                            rn1VarD.o(Integer.bitCount(rn1VarD.g(i15)) * 6);
                            i18++;
                            iArr2 = iArr2;
                        }
                    }
                }
            }
            iG4 = rn1VarD.g(2);
            str2 = "audio/vnd.dts.hd";
            if (iG4 != 0) {
                if (iG4 != i24) {
                    if (iG4 != 2) {
                        throw ParserException.a(null, "Unsupported coding mode in DTS HD header: " + iG4);
                    }
                    str2 = "audio/vnd.dts.hd;profile=lbr";
                }
            } else if ((rn1VarD.g(12) & 256) != 0) {
                str2 = "audio/vnd.dts.hd;profile=lbr";
            }
            i6 = iG3;
            str = str2;
        } else {
            i5 = -2147483647;
            str = null;
            i6 = -1;
        }
        int i31 = i5;
        if (zF5) {
            if (iG2 != 0) {
                i7 = 32000;
            } else if (iG2 != 1) {
                i7 = 44100;
            } else {
                if (iG2 == 2) {
                    throw ParserException.a(null, "Unsupported reference clock code in DTS HD header: " + iG2);
                }
                i7 = 48000;
            }
            long j2 = i7;
            String str4 = mmc.a;
            jP = mmc.P(iG, 1000000L, j2, RoundingMode.DOWN);
        } else {
            jP = -9223372036854775807L;
        }
        return new se4(str, i6, i31, iG9, jP);
    }

    public static int j(rn1 rn1Var, int[] iArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < 3 && rn1Var.f(); i3++) {
            i2++;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 += 1 << iArr[i5];
        }
        return rn1Var.g(iArr[i2]) + i4;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0096 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0097  */
    public static b k(jw4 jw4Var, int i2, b bVar) {
        rn1 rn1VarD;
        int i3;
        int iG;
        String str;
        os8 os8Var = new os8(i2);
        if (jw4Var.i(os8Var.a, 0, i2, true)) {
            jw4Var.t();
            int i4 = os8Var.i();
            if (c(i4) != 1) {
                if (c(i4) == 2 && os8Var.a() >= 7) {
                    int i5 = os8Var.b;
                    byte[] bArr = new byte[7];
                    os8Var.k(bArr, 0, 7);
                    os8Var.M(i5);
                    rn1VarD = d(bArr);
                    rn1VarD.o(42);
                    if (rn1VarD.f()) {
                        i3 = 12;
                    } else {
                        i3 = 8;
                    }
                    iG = rn1VarD.g(i3) + 1;
                    if (iG > 0 && os8Var.a() >= iG) {
                        byte[] bArr2 = new byte[iG];
                        os8Var.k(bArr2, 0, iG);
                        str = i(bArr2).a;
                        if (str == null) {
                            str = "audio/vnd.dts.hd";
                        }
                        if (Objects.equals(bVar.p, str)) {
                            return bVar;
                        }
                        e75 e75VarA = bVar.a();
                        e75VarA.o = vy7.l(str);
                        return new b(e75VarA);
                    }
                }
            } else if (os8Var.a() >= 10) {
                byte[] bArr3 = new byte[10];
                os8Var.k(bArr3, 0, 10);
                int iB = b(bArr3);
                if (iB > 0 && os8Var.c >= iB + 4) {
                    os8Var.M(iB);
                    i4 = os8Var.i();
                    if (c(i4) == 2) {
                        int i6 = os8Var.b;
                        byte[] bArr4 = new byte[7];
                        os8Var.k(bArr4, 0, 7);
                        os8Var.M(i6);
                        rn1VarD = d(bArr4);
                        rn1VarD.o(42);
                        if (rn1VarD.f()) {
                            i3 = 12;
                        } else {
                            i3 = 8;
                        }
                        iG = rn1VarD.g(i3) + 1;
                        if (iG > 0) {
                            byte[] bArr5 = new byte[iG];
                            os8Var.k(bArr5, 0, iG);
                            str = i(bArr5).a;
                            if (str == null) {
                                str = "audio/vnd.dts.hd";
                            }
                            if (Objects.equals(bVar.p, str)) {
                                return bVar;
                            }
                            e75 e75VarA2 = bVar.a();
                            e75VarA2.o = vy7.l(str);
                            return new b(e75VarA2);
                        }
                    }
                }
            }
        }
        return bVar;
    }
}
