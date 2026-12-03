package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cjf {
    public static final ep5 a = new ep5(3);

    public static sjc a(String str) {
        String str2 = du8.b;
        StringBuilder sb = new StringBuilder();
        sb.append("file");
        sb.append(':');
        if (str != null) {
            sb.append(str);
        }
        return new sjc(sb.toString(), str2, "file", null, str);
    }

    public static final int b(Composer composer) {
        composer.getClass();
        return Long.hashCode(((qc5) composer).T);
    }

    public static final long c(Composer composer) {
        return ((qc5) composer).T;
    }

    public static final String d(sjc sjcVar) {
        List listE = e(sjcVar);
        String str = sjcVar.b;
        if (listE.isEmpty()) {
            return null;
        }
        String str2 = sjcVar.e;
        str2.getClass();
        if (!zob.t(str2, str, false)) {
            str = "";
        }
        return jv2.V(listE, sjcVar.b, str, null, null, 60);
    }

    public static final List e(sjc sjcVar) {
        String str = sjcVar.e;
        if (str == null) {
            return bn4.a;
        }
        ArrayList arrayList = new ArrayList();
        int i = -1;
        while (i < str.length()) {
            int i2 = i + 1;
            int iH = sob.H(str, '/', i2, 4);
            if (iH == -1) {
                iH = str.length();
            }
            String strSubstring = str.substring(i2, iH);
            if (strSubstring.length() > 0) {
                arrayList.add(strSubstring);
            }
            i = iH;
        }
        return arrayList;
    }

    public static final void f() {
        throw new IllegalStateException("Invalid applier");
    }

    public static final String g(byte[] bArr, String str) {
        int length = str.length();
        int iMax = Math.max(0, length - 2);
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= iMax) {
                if (i == i2) {
                    return str;
                }
                if (i >= length) {
                    rsf.c(0, i2, bArr.length);
                    return new String(bArr, 0, i2, zq1.a);
                }
            } else if (str.charAt(i) == '%') {
                int i3 = i + 3;
                try {
                    String strSubstring = str.substring(i + 1, i3);
                    g5f.b(16);
                    bArr[i2] = (byte) Integer.parseInt(strSubstring, 16);
                    i2++;
                    i = i3;
                } catch (NumberFormatException unused) {
                    bArr[i2] = (byte) str.charAt(i);
                    i2++;
                    i++;
                }
            }
            bArr[i2] = (byte) str.charAt(i);
            i2++;
            i++;
        }
    }

    public static final c h(Composer composer) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.b0(206, a53.e);
        if (qc5Var.S) {
            aab.y(qc5Var.I);
        }
        Object objK = qc5Var.K();
        uc5 ew9Var = objK instanceof uc5 ? (uc5) objK : null;
        if (ew9Var == null) {
            ew9Var = new ew9(new oc5(new c(qc5Var, qc5Var.T, qc5Var.q, qc5Var.C, qc5Var.h.H1)), -1);
            qc5Var.p0(ew9Var);
        }
        c cVar = ((oc5) ew9Var.a).a;
        ((tbb) cVar.f).setValue(qc5Var.m());
        qc5Var.q(false);
        return cVar;
    }

    public static sjc i(String str) {
        String strSubstring;
        String strSubstring2;
        String str2 = du8.b;
        String strQ = !rg6.d(str2, "/") ? zob.q(str, str2, "/") : str;
        int i = 0;
        boolean z = true;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        while (i < strQ.length()) {
            char cCharAt = strQ.charAt(i);
            if (cCharAt != '#') {
                if (cCharAt != '/') {
                    if (cCharAt != ':') {
                        if (cCharAt == '?' && i4 == -1 && i2 == -1) {
                            i4 = i + 1;
                        }
                    } else if (z && i4 == -1 && i2 == -1) {
                        int i7 = i + 2;
                        if (i7 < str.length() && str.charAt(i + 1) == '/' && str.charAt(i7) == '/') {
                            i5 = i + 3;
                            z = false;
                            i6 = i;
                            i = i7;
                        } else if (strQ.equals(str)) {
                            i3 = i + 1;
                            i6 = i;
                            i = i3;
                            i5 = i;
                        }
                    }
                } else if (i3 == -1 && i4 == -1 && i2 == -1) {
                    i3 = i5 == -1 ? 0 : i;
                    z = false;
                }
            } else if (i2 == -1) {
                i2 = i + 1;
            }
            i++;
        }
        int iMin = Math.min(i2 == -1 ? Integer.MAX_VALUE : i2 - 1, strQ.length());
        int iMin2 = Math.min(i4 == -1 ? Integer.MAX_VALUE : i4 - 1, iMin);
        if (i5 != -1) {
            strSubstring2 = strQ.substring(0, i6);
            strSubstring = strQ.substring(i5, Math.min(i3 != -1 ? i3 : Integer.MAX_VALUE, iMin2));
        } else {
            strSubstring = null;
            strSubstring2 = null;
        }
        String strSubstring3 = i3 != -1 ? strQ.substring(i3, iMin2) : null;
        String strSubstring4 = i4 != -1 ? strQ.substring(i4, iMin) : null;
        String strSubstring5 = i2 != -1 ? strQ.substring(i2, strQ.length()) : null;
        byte[] bArr = new byte[Math.max(0, Math.max(strSubstring2 != null ? strSubstring2.length() : 0, Math.max(strSubstring != null ? strSubstring.length() : 0, Math.max(strSubstring3 != null ? strSubstring3.length() : 0, Math.max(strSubstring4 != null ? strSubstring4.length() : 0, strSubstring5 != null ? strSubstring5.length() : 0)))) - 2)];
        String strG = strSubstring2 != null ? g(bArr, strSubstring2) : null;
        String strG2 = strSubstring != null ? g(bArr, strSubstring) : null;
        String strG3 = strSubstring3 != null ? g(bArr, strSubstring3) : null;
        if (strSubstring4 != null) {
            g(bArr, strSubstring4);
        }
        if (strSubstring5 != null) {
            g(bArr, strSubstring5);
        }
        return new sjc(strQ, str2, strG, strG2, strG3);
    }
}
