package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hp5 extends rd5 {
    public static final boolean e = Boolean.getBoolean("android.gov.nist.core.STRIP_ADDR_SCOPES");
    public final String c;
    public final int d;

    public hp5(String str) {
        int iIndexOf;
        if (str.indexOf(58) != -1) {
            this.d = 3;
        } else {
            this.d = 2;
        }
        String strTrim = str.trim();
        this.c = strTrim;
        if (this.d == 1) {
            strTrim = strTrim.toLowerCase();
            this.c = strTrim;
        }
        if (this.d == 3 && e && (iIndexOf = strTrim.indexOf(37)) != -1) {
            String strSubstring = this.c.substring(0, iIndexOf);
            this.c = strSubstring;
            if (!strSubstring.startsWith("[") || this.c.endsWith("]")) {
                return;
            }
            this.c = px3.l(new StringBuilder(), this.c, ']');
        }
    }

    public static boolean e(String str) {
        return str.charAt(0) == '[' && str.charAt(str.length() - 1) == ']';
    }

    @Override // defpackage.rd5
    public final String b() {
        StringBuilder sb = new StringBuilder();
        d(sb);
        return sb.toString();
    }

    @Override // defpackage.rd5
    public final StringBuilder d(StringBuilder sb) {
        int i = this.d;
        String str = this.c;
        if (i != 3 || e(str)) {
            sb.append(str);
            return sb;
        }
        sb.append('[');
        sb.append(str);
        sb.append(']');
        return sb;
    }

    public final boolean equals(Object obj) {
        if (obj != null && hp5.class.equals(obj.getClass())) {
            return ((hp5) obj).c.equals(this.c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }
}
