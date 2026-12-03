package defpackage;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class die implements HostnameVerifier {
    public static final die a = new die();
    public static final Pattern b = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    private die() {
    }

    public static List a(X509Certificate x509Certificate, int i) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.EMPTY_LIST;
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.EMPTY_LIST;
        }
    }

    public static final boolean b(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(".") && !str.endsWith("..") && str2 != null && str2.length() != 0 && !str2.startsWith(".") && !str2.endsWith("..")) {
            if (!str.endsWith(".")) {
                str = str.concat(".");
            }
            if (!str2.endsWith(".")) {
                str2 = str2.concat(".");
            }
            String strH = fsd.h(str2);
            if (!strH.contains("*")) {
                return str.equals(strH);
            }
            if (!strH.startsWith("*.") || strH.indexOf(42, 1) != -1 || str.length() < strH.length() || "*.".equals(strH)) {
                return false;
            }
            String strSubstring = strH.substring(1);
            if (!str.endsWith(strSubstring)) {
                return false;
            }
            int length = str.length() - strSubstring.length();
            return length <= 0 || str.lastIndexOf(46, length + (-1)) == -1;
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        String strA;
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) < 128) {
            i++;
        }
        int i2 = length;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 2048) {
                int length2 = str.length();
                int i3 = 0;
                while (i < length2) {
                    char cCharAt2 = str.charAt(i);
                    if (cCharAt2 < 2048) {
                        i3 += (127 - cCharAt2) >>> 31;
                    } else {
                        i3 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i) == cCharAt2) {
                                oq3.n(oe9.j(i, "Unpaired surrogate at index "));
                                return false;
                            }
                            i++;
                        }
                    }
                    i++;
                }
                i2 += i3;
                break;
            }
            i2 += (127 - cCharAt) >>> 31;
            i++;
        }
        if (i2 < length) {
            g8a.h(((long) i2) + 4294967296L);
            return false;
        }
        if (i2 == str.length()) {
            try {
                X509Certificate x509Certificate = (X509Certificate) sSLSession.getPeerCertificates()[0];
                if (b.matcher(str).matches()) {
                    List listA = a(x509Certificate, 7);
                    int size = listA.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        if (str.equalsIgnoreCase((String) listA.get(i4))) {
                            return true;
                        }
                    }
                } else {
                    String strH = fsd.h(str);
                    List listA2 = a(x509Certificate, 2);
                    int size2 = listA2.size();
                    int i5 = 0;
                    boolean z = false;
                    while (i5 < size2) {
                        if (b(strH, (String) listA2.get(i5))) {
                            return true;
                        }
                        i5++;
                        z = true;
                    }
                    if (!z && (strA = new gm7(x509Certificate.getSubjectX500Principal()).a()) != null) {
                        return b(strH, strA);
                    }
                }
            } catch (SSLException unused) {
            }
        }
        return false;
    }
}
