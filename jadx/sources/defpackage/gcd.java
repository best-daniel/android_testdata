package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gcd {
    public static final i66 a = i66.o(4, "http", "https", "mailto", "ftp");
    public static final i66 b = i66.t("audio/3gpp2", "audio/3gpp", "audio/aac", "audio/midi", "audio/mp3", "audio/mp4", "audio/mpeg", "audio/oga", "audio/ogg", "audio/opus", "audio/x-m4a", "audio/x-matroska", "audio/x-wav", "audio/wav", "audio/webm", "image/bmp", "image/gif", "image/jpeg", "image/jpg", "image/png", "image/svg+xml", "image/tiff", "image/webp", "image/x-icon", "video/mpeg", "video/mp4", "video/ogg", "video/webm", "video/x-matroska", "font/ttf");
    public static final bq9 c = bq9.Z;

    public static fcd a(String str, fcd fcdVar) {
        t2 t2Var;
        char cCharAt;
        int i;
        char cCharAt2;
        char cCharAt3;
        String strH = fsd.h(str);
        oic it = a.iterator();
        while (it.hasNext()) {
            if (strH.startsWith(String.valueOf((String) it.next()).concat(":"))) {
                return new fcd(str);
            }
        }
        if (!strH.startsWith("data:")) {
            oic it2 = c.iterator();
            do {
                t2Var = (t2) it2;
                if (!t2Var.hasNext()) {
                    for (int i2 = 0; i2 < str.length() && (cCharAt = str.charAt(i2)) != '#' && cCharAt != '/'; i2++) {
                        if (cCharAt == ':') {
                            return fcdVar;
                        }
                        if (cCharAt == '?') {
                            break;
                        }
                    }
                    break;
                }
            } while (!strH.startsWith(String.valueOf(fsd.h(((ccd) t2Var.next()).name()).replace('_', '-')).concat(":")));
            return new fcd(str);
        }
        String strH2 = fsd.h(str);
        if (strH2.startsWith("data:") && strH2.length() > 5) {
            int i3 = 5;
            while (i3 < strH2.length() && (cCharAt3 = strH2.charAt(i3)) != ';' && cCharAt3 != ',') {
                i3++;
            }
            if (b.contains(strH2.substring(5, i3)) && strH2.startsWith(";base64,", i3) && (i = i3 + 8) < strH2.length()) {
                while (i < strH2.length() && (cCharAt2 = strH2.charAt(i)) != '=') {
                    if ((cCharAt2 >= 'a' && cCharAt2 <= 'z') || ((cCharAt2 >= '0' && cCharAt2 <= '9') || cCharAt2 == '+' || cCharAt2 == '/')) {
                        i++;
                    }
                }
                while (i < strH2.length()) {
                    if (strH2.charAt(i) == '=') {
                        i++;
                    }
                }
                return new fcd(str);
            }
        }
        return fcdVar;
    }
}
