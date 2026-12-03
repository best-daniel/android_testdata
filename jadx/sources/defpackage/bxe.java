package defpackage;

import com.google.zxing.FormatException;
import io.jsonwebtoken.JwtParser;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bxe {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', ' ', '$', '%', '*', '+', '-', JwtParser.SEPARATOR_CHAR, '/', ':'};

    public static int a(int i, int i2, int i3) {
        int i4 = i2 & ((i >>> i3) ^ i);
        return i ^ (i4 ^ (i4 << i3));
    }

    public static long b(long j, int i, long j2) {
        long j3 = j2 & ((j >>> i) ^ j);
        return j ^ (j3 ^ (j3 << i));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    public static void c(unc uncVar, StringBuilder sb, int i, boolean z) throws FormatException {
        while (i > 1) {
            if (uncVar.b() < 11) {
                throw FormatException.a();
            }
            int iC = uncVar.c(11);
            sb.append(o(iC / 45));
            sb.append(o(iC % 45));
            i -= 2;
        }
        if (i == 1) {
            if (uncVar.b() < 6) {
                throw FormatException.a();
            }
            sb.append(o(uncVar.c(6)));
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        } else {
                            sb.setCharAt(length, (char) 29);
                        }
                    } else {
                        sb.setCharAt(length, (char) 29);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0147  */
    /* JADX WARN: Code duplicated, block: B:121:0x0153 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x0157  */
    /* JADX WARN: Code duplicated, block: B:125:0x015b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x0160  */
    /* JADX WARN: Code duplicated, block: B:129:0x0164 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x016d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x016f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0178  */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:140:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x017d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x018c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x018e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0191 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x0196  */
    /* JADX WARN: Code duplicated, block: B:155:0x0199  */
    /* JADX WARN: Code duplicated, block: B:23:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x0083 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x009e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00be  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f1 A[PHI: r17
      0x00f1: PHI (r17v2 int) = (r17v1 int), (r17v1 int), (r17v4 int), (r17v1 int) binds: [B:68:0x00d5, B:74:0x00e1, B:81:0x00ef, B:80:0x00ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:93:0x0109 A[PHI: r28
      0x0109: PHI (r28v6 boolean) = (r28v5 boolean), (r28v5 boolean), (r28v5 boolean), (r28v7 boolean), (r28v7 boolean), (r28v7 boolean) binds: [B:95:0x010f, B:97:0x0113, B:99:0x0117, B:86:0x00fb, B:88:0x00ff, B:90:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x010b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111  */
    public static void d(unc uncVar, StringBuilder sb, int i, oq1 oq1Var, ArrayList arrayList, Map map) throws FormatException {
        Charset charsetForName;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z4;
        boolean z5;
        boolean z6;
        Charset charset;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        byte b;
        int i9;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        byte b2;
        if (i * 8 > uncVar.b()) {
            throw FormatException.a();
        }
        byte[] bArr = new byte[i];
        int i11 = 0;
        for (int i12 = 0; i12 < i; i12++) {
            bArr[i12] = (byte) uncVar.c(8);
        }
        if (oq1Var == null) {
            Charset charset2 = oob.b;
            if (map != null) {
                xq3 xq3Var = xq3.b;
                if (map.containsKey(xq3Var)) {
                    charsetForName = Charset.forName(map.get(xq3Var).toString());
                } else {
                    z = true;
                    if (i > 2 || !(((b2 = bArr[0]) == -2 && bArr[1] == -1) || (b2 == -1 && bArr[1] == -2))) {
                        if (charset2 != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i <= 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        int i13 = 0;
                        int i14 = 0;
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                        i7 = 0;
                        i8 = 0;
                        int i15 = 0;
                        int i16 = 0;
                        z4 = z2;
                        z5 = true;
                        while (i2 < i && (z || z4 || z5)) {
                            z10 = z;
                            b = bArr[i2];
                            Charset charset3 = charset2;
                            i9 = b & 255;
                            if (z5) {
                                if (i3 > 0) {
                                    if ((b & 128) != 0) {
                                        i3--;
                                    }
                                    if (!z10) {
                                        z12 = z10;
                                    } else if (i9 > 127 || i9 >= 160) {
                                        if (i9 > 159 && (i9 < 192 || i9 == 215 || i9 == 247)) {
                                            i8++;
                                        }
                                        z12 = z10;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z4) {
                                        z13 = z12;
                                    } else if (i4 > 0) {
                                        z13 = z12;
                                        if (i9 >= 64 || i9 == 127 || i9 > 252) {
                                            z4 = false;
                                        } else {
                                            i4--;
                                        }
                                    } else {
                                        z13 = z12;
                                        if (i9 != 128 || i9 == 160 || i9 > 239) {
                                            z4 = false;
                                        } else if (i9 <= 160 || i9 >= 224) {
                                            if (i9 > 127) {
                                                i4++;
                                                int i17 = i15 + 1;
                                                if (i17 > i13) {
                                                    i13 = i17;
                                                    i15 = i13;
                                                } else {
                                                    i15 = i17;
                                                }
                                            } else {
                                                i15 = 0;
                                            }
                                            i16 = 0;
                                        } else {
                                            i14++;
                                            int i18 = i16 + 1;
                                            if (i18 > i11) {
                                                i11 = i18;
                                                i16 = i11;
                                            } else {
                                                i16 = i18;
                                            }
                                            i15 = 0;
                                        }
                                    }
                                    i2++;
                                    z = z13;
                                    charset2 = charset3;
                                } else {
                                    z11 = z5;
                                    if ((b & 128) != 0) {
                                        if ((b & 64) != 0) {
                                            i10 = i3 + 1;
                                            if ((b & 32) == 0) {
                                                i5++;
                                            } else {
                                                i10 = i3 + 2;
                                                if ((b & 16) == 0) {
                                                    i6++;
                                                } else {
                                                    i3 += 3;
                                                    if ((b & 8) == 0) {
                                                        i7++;
                                                    }
                                                    if (!z10) {
                                                        z12 = z10;
                                                    } else {
                                                        if (i9 > 127) {
                                                        }
                                                        if (i9 > 159) {
                                                            i8++;
                                                        }
                                                        z12 = z10;
                                                    }
                                                    if (z4) {
                                                        z13 = z12;
                                                    } else if (i4 > 0) {
                                                        z13 = z12;
                                                        if (i9 >= 64) {
                                                            z4 = false;
                                                        } else {
                                                            z4 = false;
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                        if (i9 != 128) {
                                                            z4 = false;
                                                        } else {
                                                            z4 = false;
                                                        }
                                                    }
                                                    i2++;
                                                    z = z13;
                                                    charset2 = charset3;
                                                }
                                            }
                                            i3 = i10;
                                        }
                                    }
                                }
                                z5 = false;
                                if (!z10) {
                                    z12 = z10;
                                } else {
                                    if (i9 > 127) {
                                    }
                                    if (i9 > 159) {
                                        i8++;
                                    }
                                    z12 = z10;
                                }
                                if (z4) {
                                    z13 = z12;
                                } else if (i4 > 0) {
                                    z13 = z12;
                                    if (i9 >= 64) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                } else {
                                    z13 = z12;
                                    if (i9 != 128) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                }
                                i2++;
                                z = z13;
                                charset2 = charset3;
                            } else {
                                z11 = z5;
                            }
                            z5 = z11;
                            if (!z10) {
                                z12 = z10;
                            } else {
                                if (i9 > 127) {
                                }
                                if (i9 > 159) {
                                    i8++;
                                }
                                z12 = z10;
                            }
                            if (z4) {
                                z13 = z12;
                            } else if (i4 > 0) {
                                z13 = z12;
                                if (i9 >= 64) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                            } else {
                                z13 = z12;
                                if (i9 != 128) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                            }
                            i2++;
                            z = z13;
                            charset2 = charset3;
                        }
                        z6 = z;
                        charset = charset2;
                        z7 = z5;
                        if (z7 || i3 <= 0) {
                            z8 = z7;
                        } else {
                            z8 = false;
                        }
                        if (z4 || i4 <= 0) {
                            z9 = z4;
                        } else {
                            z9 = false;
                        }
                        if (!z8 && (z3 || i5 + i6 + i7 > 0)) {
                            charsetForName = StandardCharsets.UTF_8;
                        } else if (!z9 && (oob.d || i11 >= 3 || i13 >= 3)) {
                            charsetForName = charset;
                        } else if (z6 || !z9) {
                            if (z6) {
                                charsetForName = StandardCharsets.ISO_8859_1;
                            } else if (z9) {
                                charsetForName = charset;
                            } else if (z8) {
                                charsetForName = StandardCharsets.UTF_8;
                            } else {
                                charsetForName = oob.a;
                            }
                        } else if (!(i11 == 2 && i14 == 2) && i8 * 10 < i) {
                            charsetForName = StandardCharsets.ISO_8859_1;
                        } else {
                            charsetForName = charset;
                        }
                    } else {
                        charsetForName = StandardCharsets.UTF_16;
                    }
                }
            } else {
                z = true;
                if (i > 2) {
                    if (charset2 != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i <= 3) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    int i19 = 0;
                    int i110 = 0;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    i6 = 0;
                    i7 = 0;
                    i8 = 0;
                    int i111 = 0;
                    int i112 = 0;
                    z4 = z2;
                    z5 = true;
                    while (i2 < i) {
                        z10 = z;
                        b = bArr[i2];
                        Charset charset4 = charset2;
                        i9 = b & 255;
                        if (z5) {
                            if (i3 > 0) {
                                if ((b & 128) != 0) {
                                    i3--;
                                }
                                if (!z10) {
                                    z12 = z10;
                                } else {
                                    if (i9 > 127) {
                                    }
                                    if (i9 > 159) {
                                        i8++;
                                    }
                                    z12 = z10;
                                }
                                if (z4) {
                                    z13 = z12;
                                } else if (i4 > 0) {
                                    z13 = z12;
                                    if (i9 >= 64) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                } else {
                                    z13 = z12;
                                    if (i9 != 128) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                }
                                i2++;
                                z = z13;
                                charset2 = charset4;
                            } else {
                                z11 = z5;
                                if ((b & 128) != 0) {
                                    if ((b & 64) != 0) {
                                        i10 = i3 + 1;
                                        if ((b & 32) == 0) {
                                            i5++;
                                        } else {
                                            i10 = i3 + 2;
                                            if ((b & 16) == 0) {
                                                i6++;
                                            } else {
                                                i3 += 3;
                                                if ((b & 8) == 0) {
                                                    i7++;
                                                }
                                                if (!z10) {
                                                    z12 = z10;
                                                } else {
                                                    if (i9 > 127) {
                                                    }
                                                    if (i9 > 159) {
                                                        i8++;
                                                    }
                                                    z12 = z10;
                                                }
                                                if (z4) {
                                                    z13 = z12;
                                                } else if (i4 > 0) {
                                                    z13 = z12;
                                                    if (i9 >= 64) {
                                                        z4 = false;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                } else {
                                                    z13 = z12;
                                                    if (i9 != 128) {
                                                        z4 = false;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                i2++;
                                                z = z13;
                                                charset2 = charset4;
                                            }
                                        }
                                        i3 = i10;
                                    }
                                }
                            }
                            z5 = false;
                            if (!z10) {
                                z12 = z10;
                            } else {
                                if (i9 > 127) {
                                }
                                if (i9 > 159) {
                                    i8++;
                                }
                                z12 = z10;
                            }
                            if (z4) {
                                z13 = z12;
                            } else if (i4 > 0) {
                                z13 = z12;
                                if (i9 >= 64) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                            } else {
                                z13 = z12;
                                if (i9 != 128) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                            }
                            i2++;
                            z = z13;
                            charset2 = charset4;
                        } else {
                            z11 = z5;
                        }
                        z5 = z11;
                        if (!z10) {
                            z12 = z10;
                        } else {
                            if (i9 > 127) {
                            }
                            if (i9 > 159) {
                                i8++;
                            }
                            z12 = z10;
                        }
                        if (z4) {
                            z13 = z12;
                        } else if (i4 > 0) {
                            z13 = z12;
                            if (i9 >= 64) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                        } else {
                            z13 = z12;
                            if (i9 != 128) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                        }
                        i2++;
                        z = z13;
                        charset2 = charset4;
                    }
                    z6 = z;
                    charset = charset2;
                    z7 = z5;
                    if (z7) {
                        z8 = z7;
                    } else {
                        z8 = z7;
                    }
                    if (z4) {
                        z9 = z4;
                    } else {
                        z9 = z4;
                    }
                    if (!z8) {
                        if (!z9) {
                            if (z6) {
                                if (z6) {
                                    charsetForName = StandardCharsets.ISO_8859_1;
                                } else if (z9) {
                                    charsetForName = charset;
                                } else if (z8) {
                                    charsetForName = StandardCharsets.UTF_8;
                                } else {
                                    charsetForName = oob.a;
                                }
                            } else if (z6) {
                                charsetForName = StandardCharsets.ISO_8859_1;
                            } else if (z9) {
                                charsetForName = charset;
                            } else if (z8) {
                                charsetForName = StandardCharsets.UTF_8;
                            } else {
                                charsetForName = oob.a;
                            }
                        } else if (z6) {
                            if (z6) {
                                charsetForName = StandardCharsets.ISO_8859_1;
                            } else if (z9) {
                                charsetForName = charset;
                            } else if (z8) {
                                charsetForName = StandardCharsets.UTF_8;
                            } else {
                                charsetForName = oob.a;
                            }
                        } else if (z6) {
                            charsetForName = StandardCharsets.ISO_8859_1;
                        } else if (z9) {
                            charsetForName = charset;
                        } else if (z8) {
                            charsetForName = StandardCharsets.UTF_8;
                        } else {
                            charsetForName = oob.a;
                        }
                    } else if (!z9) {
                        if (z6) {
                            if (z6) {
                                charsetForName = StandardCharsets.ISO_8859_1;
                            } else if (z9) {
                                charsetForName = charset;
                            } else if (z8) {
                                charsetForName = StandardCharsets.UTF_8;
                            } else {
                                charsetForName = oob.a;
                            }
                        } else if (z6) {
                            charsetForName = StandardCharsets.ISO_8859_1;
                        } else if (z9) {
                            charsetForName = charset;
                        } else if (z8) {
                            charsetForName = StandardCharsets.UTF_8;
                        } else {
                            charsetForName = oob.a;
                        }
                    } else if (z6) {
                        if (z6) {
                            charsetForName = StandardCharsets.ISO_8859_1;
                        } else if (z9) {
                            charsetForName = charset;
                        } else if (z8) {
                            charsetForName = StandardCharsets.UTF_8;
                        } else {
                            charsetForName = oob.a;
                        }
                    } else if (z6) {
                        charsetForName = StandardCharsets.ISO_8859_1;
                    } else if (z9) {
                        charsetForName = charset;
                    } else if (z8) {
                        charsetForName = StandardCharsets.UTF_8;
                    } else {
                        charsetForName = oob.a;
                    }
                } else {
                    if (charset2 != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i <= 3) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    int i113 = 0;
                    int i114 = 0;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    i6 = 0;
                    i7 = 0;
                    i8 = 0;
                    int i115 = 0;
                    int i116 = 0;
                    z4 = z2;
                    z5 = true;
                    while (i2 < i) {
                        z10 = z;
                        b = bArr[i2];
                        Charset charset5 = charset2;
                        i9 = b & 255;
                        if (z5) {
                            if (i3 > 0) {
                                if ((b & 128) != 0) {
                                    i3--;
                                }
                                if (!z10) {
                                    z12 = z10;
                                } else {
                                    if (i9 > 127) {
                                    }
                                    if (i9 > 159) {
                                        i8++;
                                    }
                                    z12 = z10;
                                }
                                if (z4) {
                                    z13 = z12;
                                } else if (i4 > 0) {
                                    z13 = z12;
                                    if (i9 >= 64) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                } else {
                                    z13 = z12;
                                    if (i9 != 128) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                }
                                i2++;
                                z = z13;
                                charset2 = charset5;
                            } else {
                                z11 = z5;
                                if ((b & 128) != 0) {
                                    if ((b & 64) != 0) {
                                        i10 = i3 + 1;
                                        if ((b & 32) == 0) {
                                            i5++;
                                        } else {
                                            i10 = i3 + 2;
                                            if ((b & 16) == 0) {
                                                i6++;
                                            } else {
                                                i3 += 3;
                                                if ((b & 8) == 0) {
                                                    i7++;
                                                }
                                                if (!z10) {
                                                    z12 = z10;
                                                } else {
                                                    if (i9 > 127) {
                                                    }
                                                    if (i9 > 159) {
                                                        i8++;
                                                    }
                                                    z12 = z10;
                                                }
                                                if (z4) {
                                                    z13 = z12;
                                                } else if (i4 > 0) {
                                                    z13 = z12;
                                                    if (i9 >= 64) {
                                                        z4 = false;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                } else {
                                                    z13 = z12;
                                                    if (i9 != 128) {
                                                        z4 = false;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                i2++;
                                                z = z13;
                                                charset2 = charset5;
                                            }
                                        }
                                        i3 = i10;
                                    }
                                }
                            }
                            z5 = false;
                            if (!z10) {
                                z12 = z10;
                            } else {
                                if (i9 > 127) {
                                }
                                if (i9 > 159) {
                                    i8++;
                                }
                                z12 = z10;
                            }
                            if (z4) {
                                z13 = z12;
                            } else if (i4 > 0) {
                                z13 = z12;
                                if (i9 >= 64) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                            } else {
                                z13 = z12;
                                if (i9 != 128) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                            }
                            i2++;
                            z = z13;
                            charset2 = charset5;
                        } else {
                            z11 = z5;
                        }
                        z5 = z11;
                        if (!z10) {
                            z12 = z10;
                        } else {
                            if (i9 > 127) {
                            }
                            if (i9 > 159) {
                                i8++;
                            }
                            z12 = z10;
                        }
                        if (z4) {
                            z13 = z12;
                        } else if (i4 > 0) {
                            z13 = z12;
                            if (i9 >= 64) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                        } else {
                            z13 = z12;
                            if (i9 != 128) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                        }
                        i2++;
                        z = z13;
                        charset2 = charset5;
                    }
                    z6 = z;
                    charset = charset2;
                    z7 = z5;
                    if (z7) {
                        z8 = z7;
                    } else {
                        z8 = z7;
                    }
                    if (z4) {
                        z9 = z4;
                    } else {
                        z9 = z4;
                    }
                    if (!z8) {
                        if (!z9) {
                            if (z6) {
                                if (z6) {
                                    charsetForName = StandardCharsets.ISO_8859_1;
                                } else if (z9) {
                                    charsetForName = charset;
                                } else if (z8) {
                                    charsetForName = StandardCharsets.UTF_8;
                                } else {
                                    charsetForName = oob.a;
                                }
                            } else if (z6) {
                                charsetForName = StandardCharsets.ISO_8859_1;
                            } else if (z9) {
                                charsetForName = charset;
                            } else if (z8) {
                                charsetForName = StandardCharsets.UTF_8;
                            } else {
                                charsetForName = oob.a;
                            }
                        } else if (z6) {
                            if (z6) {
                                charsetForName = StandardCharsets.ISO_8859_1;
                            } else if (z9) {
                                charsetForName = charset;
                            } else if (z8) {
                                charsetForName = StandardCharsets.UTF_8;
                            } else {
                                charsetForName = oob.a;
                            }
                        } else if (z6) {
                            charsetForName = StandardCharsets.ISO_8859_1;
                        } else if (z9) {
                            charsetForName = charset;
                        } else if (z8) {
                            charsetForName = StandardCharsets.UTF_8;
                        } else {
                            charsetForName = oob.a;
                        }
                    } else if (!z9) {
                        if (z6) {
                            if (z6) {
                                charsetForName = StandardCharsets.ISO_8859_1;
                            } else if (z9) {
                                charsetForName = charset;
                            } else if (z8) {
                                charsetForName = StandardCharsets.UTF_8;
                            } else {
                                charsetForName = oob.a;
                            }
                        } else if (z6) {
                            charsetForName = StandardCharsets.ISO_8859_1;
                        } else if (z9) {
                            charsetForName = charset;
                        } else if (z8) {
                            charsetForName = StandardCharsets.UTF_8;
                        } else {
                            charsetForName = oob.a;
                        }
                    } else if (z6) {
                        if (z6) {
                            charsetForName = StandardCharsets.ISO_8859_1;
                        } else if (z9) {
                            charsetForName = charset;
                        } else if (z8) {
                            charsetForName = StandardCharsets.UTF_8;
                        } else {
                            charsetForName = oob.a;
                        }
                    } else if (z6) {
                        charsetForName = StandardCharsets.ISO_8859_1;
                    } else if (z9) {
                        charsetForName = charset;
                    } else if (z8) {
                        charsetForName = StandardCharsets.UTF_8;
                    } else {
                        charsetForName = oob.a;
                    }
                }
            }
        } else {
            charsetForName = Charset.forName(oq1Var.name());
        }
        sb.append(new String(bArr, charsetForName));
        arrayList.add(bArr);
    }

    public static void e(unc uncVar, StringBuilder sb, int i) throws FormatException {
        if (oob.c == null) {
            throw FormatException.a();
        }
        if (i * 13 > uncVar.b()) {
            throw FormatException.a();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int iC = uncVar.c(13);
            int i3 = (iC % 96) | ((iC / 96) << 8);
            int i4 = i3 + (i3 < 2560 ? 41377 : 42657);
            bArr[i2] = (byte) ((i4 >> 8) & 255);
            bArr[i2 + 1] = (byte) (i4 & 255);
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, oob.c));
    }

    public static void f(unc uncVar, StringBuilder sb, int i) throws FormatException {
        if (oob.b == null) {
            throw FormatException.a();
        }
        if (i * 13 > uncVar.b()) {
            throw FormatException.a();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int iC = uncVar.c(13);
            int i3 = (iC % 192) | ((iC / 192) << 8);
            int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
            bArr[i2] = (byte) (i4 >> 8);
            bArr[i2 + 1] = (byte) i4;
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, oob.b));
    }

    public static void g(unc uncVar, StringBuilder sb, int i) throws FormatException {
        while (i >= 3) {
            if (uncVar.b() < 10) {
                throw FormatException.a();
            }
            int iC = uncVar.c(10);
            if (iC >= 1000) {
                throw FormatException.a();
            }
            sb.append(o(iC / 100));
            sb.append(o((iC / 10) % 10));
            sb.append(o(iC % 10));
            i -= 3;
        }
        if (i == 2) {
            if (uncVar.b() < 7) {
                throw FormatException.a();
            }
            int iC2 = uncVar.c(7);
            if (iC2 >= 100) {
                throw FormatException.a();
            }
            sb.append(o(iC2 / 10));
            sb.append(o(iC2 % 10));
            return;
        }
        if (i == 1) {
            if (uncVar.b() < 4) {
                throw FormatException.a();
            }
            int iC3 = uncVar.c(4);
            if (iC3 >= 10) {
                throw FormatException.a();
            }
            sb.append(o(iC3));
        }
    }

    public static void h(Exception exc) {
        System.err.println("Unexpected internal error  " + exc.getMessage());
        exc.printStackTrace();
        throw new RuntimeException("Unexpected internal error  " + exc.getMessage(), exc);
    }

    public static final KSerializer i(vp6 vp6Var, ArrayList arrayList, ma5 ma5Var) {
        KSerializer k40Var;
        KSerializer vo9Var;
        KSerializer kecVar;
        if (vp6Var.equals(yo9.a(Collection.class)) || vp6Var.equals(yo9.a(List.class)) || vp6Var.equals(yo9.a(List.class)) || vp6Var.equals(yo9.a(ArrayList.class))) {
            k40Var = new k40((KSerializer) arrayList.get(0), 0);
        } else if (vp6Var.equals(yo9.a(HashSet.class))) {
            k40Var = new k40((KSerializer) arrayList.get(0), 1);
        } else if (vp6Var.equals(yo9.a(Set.class)) || vp6Var.equals(yo9.a(Set.class)) || vp6Var.equals(yo9.a(LinkedHashSet.class))) {
            k40Var = new k40((KSerializer) arrayList.get(0), 2);
        } else if (vp6Var.equals(yo9.a(HashMap.class))) {
            k40Var = new wl5((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1), 0);
        } else if (vp6Var.equals(yo9.a(Map.class)) || vp6Var.equals(yo9.a(Map.class)) || vp6Var.equals(yo9.a(LinkedHashMap.class))) {
            k40Var = new wl5((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1), 1);
        } else {
            if (vp6Var.equals(yo9.a(Map.Entry.class))) {
                KSerializer kSerializer = (KSerializer) arrayList.get(0);
                KSerializer kSerializer2 = (KSerializer) arrayList.get(1);
                kSerializer.getClass();
                kSerializer2.getClass();
                vo9Var = new ep7(kSerializer, kSerializer2, 0);
            } else {
                if (vp6Var.equals(yo9.a(lr8.class))) {
                    KSerializer kSerializer3 = (KSerializer) arrayList.get(0);
                    KSerializer kSerializer4 = (KSerializer) arrayList.get(1);
                    kSerializer3.getClass();
                    kSerializer4.getClass();
                    kecVar = new ep7(kSerializer3, kSerializer4, 1);
                } else if (vp6Var.equals(yo9.a(jec.class))) {
                    KSerializer kSerializer5 = (KSerializer) arrayList.get(0);
                    KSerializer kSerializer6 = (KSerializer) arrayList.get(1);
                    KSerializer kSerializer7 = (KSerializer) arrayList.get(2);
                    kSerializer5.getClass();
                    kSerializer6.getClass();
                    kSerializer7.getClass();
                    kecVar = new kec(kSerializer5, kSerializer6, kSerializer7);
                } else if (r0f.b(vp6Var).isArray()) {
                    Object objInvoke = ma5Var.invoke();
                    objInvoke.getClass();
                    KSerializer kSerializer8 = (KSerializer) arrayList.get(0);
                    kSerializer8.getClass();
                    vo9Var = new vo9((vp6) objInvoke, kSerializer8);
                } else {
                    k40Var = null;
                }
                k40Var = kecVar;
            }
            k40Var = vo9Var;
        }
        if (k40Var != null) {
            return k40Var;
        }
        KSerializer[] kSerializerArr = (KSerializer[]) arrayList.toArray(new KSerializer[0]);
        KSerializer[] kSerializerArr2 = (KSerializer[]) Arrays.copyOf(kSerializerArr, kSerializerArr.length);
        return wpf.a(r0f.b(vp6Var), (KSerializer[]) Arrays.copyOf(kSerializerArr2, kSerializerArr2.length));
    }

    public static final KSerializer j(vp6 vp6Var) {
        vp6Var.getClass();
        KSerializer kSerializerM = m(vp6Var);
        if (kSerializerM != null) {
            return kSerializerM;
        }
        throw new SerializationException(qcf.e(vp6Var));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c8 A[RETURN] */
    public static final KSerializer k(z71 z71Var, gq6 gq6Var, boolean z) {
        KSerializer kSerializerD;
        KSerializer kSerializerB;
        KSerializer o59Var;
        vp6 vp6VarD = qcf.d(gq6Var);
        boolean zA = gq6Var.a();
        List listC = gq6Var.c();
        ArrayList arrayList = new ArrayList(kv2.d(listC, 10));
        Iterator it = listC.iterator();
        if (it.hasNext()) {
            ((hq6) it.next()).getClass();
            oq3.n("Star projections in type arguments are not allowed, but had null");
            return null;
        }
        boolean zIsEmpty = arrayList.isEmpty();
        List list = bn4.a;
        if (zIsEmpty) {
            if (!r0f.b(vp6VarD).isInterface() || z71Var.b(vp6VarD, list) == null) {
                pz0 pz0Var = sva.a;
                if (zA) {
                    kSerializerD = sva.b.d(vp6VarD);
                } else {
                    kSerializerD = sva.a.d(vp6VarD);
                    if (kSerializerD == null) {
                        kSerializerD = null;
                    }
                }
            } else {
                kSerializerD = null;
            }
        } else if (z71Var.b) {
            kSerializerD = null;
        } else {
            pz0 pz0Var2 = sva.a;
            Object objE = !zA ? sva.c.e(vp6VarD, arrayList) : sva.d.e(vp6VarD, arrayList);
            if (objE instanceof ev9) {
                objE = null;
            }
            kSerializerD = (KSerializer) objE;
        }
        if (kSerializerD != null) {
            return kSerializerD;
        }
        if (arrayList.isEmpty()) {
            kSerializerB = m(vp6VarD);
            if (kSerializerB == null && (kSerializerB = z71Var.b(vp6VarD, list)) == null) {
                if (r0f.b(vp6VarD).isInterface()) {
                    o59Var = new o59(vp6VarD);
                    kSerializerB = o59Var;
                } else {
                    kSerializerB = null;
                }
            }
            if (kSerializerB != null) {
                if (zA) {
                    return zye.g(kSerializerB);
                }
                return kSerializerB;
            }
        } else {
            ArrayList arrayListN = n(z71Var, arrayList, z);
            if (arrayListN != null) {
                KSerializer kSerializerI = i(vp6VarD, arrayListN, new ul1(4, arrayList));
                if (kSerializerI == null) {
                    kSerializerB = z71Var.b(vp6VarD, arrayListN);
                    if (kSerializerB == null) {
                        if (r0f.b(vp6VarD).isInterface()) {
                            o59Var = new o59(vp6VarD);
                            kSerializerB = o59Var;
                        } else {
                            kSerializerB = null;
                        }
                    }
                } else {
                    kSerializerB = kSerializerI;
                }
                if (kSerializerB != null) {
                    if (zA) {
                        return zye.g(kSerializerB);
                    }
                    return kSerializerB;
                }
            }
        }
        return null;
    }

    public static final KSerializer l(z71 z71Var, gq6 gq6Var) {
        z71Var.getClass();
        gq6Var.getClass();
        return k(z71Var, gq6Var, false);
    }

    public static final KSerializer m(vp6 vp6Var) {
        vp6Var.getClass();
        KSerializer kSerializerA = wpf.a(r0f.b(vp6Var), (KSerializer[]) Arrays.copyOf(new KSerializer[0], 0));
        return kSerializerA == null ? (KSerializer) aa9.a.get(vp6Var) : kSerializerA;
    }

    public static final ArrayList n(z71 z71Var, List list, boolean z) {
        z71Var.getClass();
        if (!z) {
            ArrayList arrayList = new ArrayList(kv2.d(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                KSerializer kSerializerL = l(z71Var, (gq6) it.next());
                if (kSerializerL == null) {
                    return null;
                }
                arrayList.add(kSerializerL);
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(kv2.d(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            gq6 gq6Var = (gq6) it2.next();
            gq6Var.getClass();
            KSerializer kSerializerK = k(z71Var, gq6Var, true);
            if (kSerializerK == null) {
                throw new SerializationException(qcf.e(qcf.d(gq6Var)));
            }
            arrayList2.add(kSerializerK);
        }
        return arrayList2;
    }

    public static char o(int i) throws FormatException {
        if (i < 45) {
            return a[i];
        }
        throw FormatException.a();
    }
}
