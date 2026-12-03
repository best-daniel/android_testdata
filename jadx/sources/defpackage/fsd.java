package defpackage;

import java.util.Arrays;
import java.util.List;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fsd {
    public static final kq1 a = new kq1(0.418d, 0.687d);
    public static final kq1 b = new kq1(0.551d, 0.449d);
    public static final kq1 c = new kq1(0.0d, 1.0d);

    public static lr8 a(jq1 jq1Var, String str, String str2, String str3, String str4) {
        uj6 uj6VarE;
        int iOrdinal = jq1Var.ordinal();
        kq1 kq1Var = a;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return new lr8(str3, kq1Var);
            }
            if (iOrdinal == 2) {
                return new lr8(str4, kq1Var);
            }
            x21.d();
            return null;
        }
        if (str.length() == 0) {
            return null;
        }
        kj6.b.getClass();
        kj6 kj6VarX = i08.x(str2);
        if (kj6VarX != null) {
            uj6VarE = kj6VarX.a();
        } else {
            uj6.b.getClass();
            uj6VarE = j48.e(str);
        }
        h25 h25VarB = uj6VarE.b(wj6.Basic);
        String str5 = String.format("%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf(pj1.d(qr7.o(h25VarB.a * 255.0f), 0, 255)), Integer.valueOf(pj1.d(qr7.o(h25VarB.b * 255.0f), 0, 255)), Integer.valueOf(pj1.d(qr7.o(h25VarB.c * 255.0f), 0, 255))}, 3));
        switch (uj6VarE.ordinal()) {
            case 0:
            case 4:
            case 6:
            case 8:
            case 11:
                kq1Var = b;
                break;
            case 1:
            case 2:
            case 3:
            case 7:
            case 9:
            case 10:
            case 12:
            case 13:
                break;
            case 5:
                kq1Var = c;
                break;
            default:
                x21.d();
                return null;
        }
        return new lr8(str5, kq1Var);
    }

    public static boolean b(String str, String str2) {
        char c2;
        int length = str.length();
        if (str == str2) {
            return true;
        }
        if (length == str2.length()) {
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                char cCharAt2 = str2.charAt(i);
                if (cCharAt == cCharAt2 || ((c2 = (char) ((cCharAt | ' ') - 97)) < 26 && c2 == ((char) ((cCharAt2 | ' ') - 97)))) {
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean c(cy2 cy2Var) {
        cy2Var.getClass();
        a14 a14Var = (a14) cy2Var.d.get("drawer");
        return (a14Var != null ? a14Var.a : null) == z04.Embedded && cy2Var.c("drawer");
    }

    public static boolean d(char c2) {
        return c2 >= 'A' && c2 <= 'Z';
    }

    public static double e(double d) {
        double dB = pj1.b(d, 0.0d, 1.0d);
        return dB <= 0.0031308d ? dB * 12.92d : (Math.pow(dB, 0.4166666666666667d) * 1.055d) - 0.055d;
    }

    public static String f(String str, String str2, as5 as5Var) {
        List listN;
        if (rg6.d(as5Var, zr5.a)) {
            listN = kv2.n("page", str, str2);
        } else {
            if (!(as5Var instanceof yr5)) {
                x21.d();
                return null;
            }
            listN = kv2.n("file", str, str2, ((yr5) as5Var).a);
        }
        return jv2.V(listN, WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR, null, null, null, 62);
    }

    public static String g(String str, double d, double d2, double d3) {
        double[] dArr;
        char lowerCase;
        String strS = sob.S(str, "#");
        if (strS.length() != 6) {
            dArr = null;
            break;
        }
        int i = 0;
        while (true) {
            if (i >= strS.length()) {
                dArr = new double[3];
                for (int i2 = 0; i2 < 3; i2++) {
                    int i3 = i2 * 2;
                    String strSubstring = strS.substring(i3, i3 + 2);
                    g5f.b(16);
                    double d4 = ((double) Integer.parseInt(strSubstring, 16)) / 255.0d;
                    dArr[i2] = d4 <= 0.04045d ? d4 / 12.92d : Math.pow((d4 + 0.055d) / 1.055d, 2.4d);
                }
                break;
            }
            char cCharAt = strS.charAt(i);
            if (!Character.isDigit(cCharAt) && ('a' > (lowerCase = Character.toLowerCase(cCharAt)) || lowerCase >= 'g')) {
                dArr = null;
                break;
            }
            i++;
        }
        if (dArr == null) {
            return null;
        }
        double d5 = dArr[0];
        double d6 = dArr[1];
        double d7 = dArr[2];
        double dCbrt = Math.cbrt((0.0514459929d * d7) + (0.5363325363d * d6) + (0.4122214708d * d5));
        double dCbrt2 = Math.cbrt((0.1073969566d * d7) + (0.6806995451d * d6) + (0.2119034982d * d5));
        double dCbrt3 = Math.cbrt((d7 * 0.6299787005d) + (d6 * 0.2817188376d) + (d5 * 0.0883024619d));
        Double dValueOf = Double.valueOf(((0.793617785d * dCbrt2) + (0.2104542553d * dCbrt)) - (0.0040720468d * dCbrt3));
        Double dValueOf2 = Double.valueOf((0.4505937099d * dCbrt3) + ((1.9779984951d * dCbrt) - (2.428592205d * dCbrt2)));
        Double dValueOf3 = Double.valueOf(((dCbrt2 * 0.7827717662d) + (dCbrt * 0.0259040371d)) - (dCbrt3 * 0.808675766d));
        double dDoubleValue = dValueOf.doubleValue();
        double dDoubleValue2 = dValueOf2.doubleValue();
        double dDoubleValue3 = dValueOf3.doubleValue();
        double dE = ksb.e(d, dDoubleValue, d2, dDoubleValue);
        double d8 = dDoubleValue2 * d3;
        double d9 = dDoubleValue3 * d3;
        double d10 = (0.2158037573d * d9) + (0.3963377774d * d8) + dE;
        double d11 = d10 * d10 * d10;
        double d12 = (dE - (0.1055613458d * d8)) - (0.0638541728d * d9);
        double d13 = d12 * d12 * d12;
        double d14 = (dE - (d8 * 0.0894841775d)) - (d9 * 1.291485548d);
        double d15 = d14 * d14 * d14;
        double[] dArr2 = {(0.2309699292d * d15) + ((4.0767416621d * d11) - (3.3077115913d * d13)), ((2.6097574011d * d13) + ((-1.2684380046d) * d11)) - (0.3413193965d * d15), (d15 * 1.707614701d) + ((d11 * (-0.0041960863d)) - (d13 * 0.7034186147d))};
        return String.format("%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf(pj1.d(qr7.n(e(dArr2[0]) * 255.0d), 0, 255)), Integer.valueOf(pj1.d(qr7.n(e(dArr2[1]) * 255.0d), 0, 255)), Integer.valueOf(pj1.d(qr7.n(e(dArr2[2]) * 255.0d), 0, 255))}, 3));
    }

    public static String h(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (d(str.charAt(i))) {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c2 = charArray[i];
                    if (d(c2)) {
                        charArray[i] = (char) (c2 ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    public static String i(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c2 = charArray[i];
                    if (c2 >= 'a' && c2 <= 'z') {
                        charArray[i] = (char) (c2 ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }
}
