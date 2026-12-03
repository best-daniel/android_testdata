package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class exc {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final os8 a = new os8();
    public final StringBuilder b = new StringBuilder();

    public static String a(os8 os8Var, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int i = os8Var.b;
        int i2 = os8Var.c;
        while (i < i2 && !z) {
            char c2 = (char) os8Var.a[i];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                i++;
                sb.append(c2);
            }
        }
        os8Var.N(i - os8Var.b);
        return sb.toString();
    }

    public static String b(os8 os8Var, StringBuilder sb) {
        c(os8Var);
        if (os8Var.a() == 0) {
            return null;
        }
        String strA = a(os8Var, sb);
        if (!strA.isEmpty()) {
            return strA;
        }
        return "" + ((char) os8Var.z());
    }

    public static void c(os8 os8Var) {
        while (true) {
            for (boolean z = true; os8Var.a() > 0 && z; z = false) {
                int i = os8Var.b;
                byte[] bArr = os8Var.a;
                byte b = bArr[i];
                char c2 = (char) b;
                if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
                    os8Var.N(1);
                } else {
                    int i2 = os8Var.c;
                    int i3 = i + 2;
                    if (i3 <= i2) {
                        int i4 = i + 1;
                        if (b == 47 && bArr[i4] == 42) {
                            while (true) {
                                int i5 = i3 + 1;
                                if (i5 >= i2) {
                                    break;
                                }
                                if (((char) bArr[i3]) == '*' && ((char) bArr[i5]) == '/') {
                                    i3 += 2;
                                    i2 = i3;
                                } else {
                                    i3 = i5;
                                }
                            }
                            os8Var.N(i2 - os8Var.b);
                        }
                    }
                }
            }
            return;
        }
    }
}
