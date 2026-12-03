package defpackage;

import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bcd {
    public static final the a;

    static {
        gr9 gr9Var = new gr9(3);
        HashMap map = gr9Var.a;
        map.put('\"', "&quot;");
        map.put('\'', "&#39;");
        map.put('&', "&amp;");
        map.put('<', "&lt;");
        map.put('>', "&gt;");
        a = new the(gr9Var, map);
    }

    public static String a(String str) {
        int i;
        char[] cArr;
        the theVar = a;
        theVar.getClass();
        char[][] cArr2 = (char[][]) theVar.c;
        int i2 = theVar.b;
        str.getClass();
        int i3 = 0;
        while (i3 < str.length()) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < i2 && cArr2[cCharAt] != null) {
                int length = str.length();
                char[] cArr3 = (char[]) nad.a.get();
                Objects.requireNonNull(cArr3);
                int length2 = cArr3.length;
                int i4 = 0;
                int i5 = 0;
                while (i3 < length) {
                    int i6 = i3 + 1;
                    char cCharAt2 = str.charAt(i3);
                    if (cCharAt2 >= i2 || (cArr = cArr2[cCharAt2]) == null) {
                        cArr = null;
                    }
                    if (cArr != null) {
                        int i7 = i3 - i4;
                        int i8 = i5 + i7;
                        int length3 = cArr.length;
                        int i9 = i8 + length3;
                        if (length2 < i9) {
                            int i10 = length - i3;
                            length2 = i10 + i10 + i9;
                            if (length2 < 0) {
                                oq3.h("Cannot increase internal buffer any further");
                                return null;
                            }
                            char[] cArr4 = new char[length2];
                            if (i5 > 0) {
                                System.arraycopy(cArr3, 0, cArr4, 0, i5);
                            }
                            cArr3 = cArr4;
                        }
                        if (i7 > 0) {
                            str.getChars(i4, i3, cArr3, i5);
                            i5 = i8;
                        }
                        if (length3 > 0) {
                            System.arraycopy(cArr, 0, cArr3, i5, length3);
                            i5 += length3;
                        }
                        i4 = i6;
                    }
                    i3 = i6;
                }
                int i11 = length - i4;
                if (i11 > 0) {
                    int i12 = i11 + i5;
                    if (length2 >= i12) {
                        i = 0;
                    } else {
                        if (i12 < 0) {
                            oq3.h("Cannot increase internal buffer any further");
                            return null;
                        }
                        char[] cArr5 = new char[i12];
                        if (i5 > 0) {
                            i = 0;
                            System.arraycopy(cArr3, 0, cArr5, 0, i5);
                        } else {
                            i = 0;
                        }
                        cArr3 = cArr5;
                    }
                    str.getChars(i4, length, cArr3, i5);
                    i5 = i12;
                } else {
                    i = 0;
                }
                return new String(cArr3, i, i5);
            }
            i3++;
        }
        return str;
    }
}
