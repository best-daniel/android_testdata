package defpackage;

import io.jsonwebtoken.JwtParser;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bz7 {
    public final f08 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ i46 e;

    public bz7(i46 i46Var, f08 f08Var, int i, int i2, int i3) {
        this.e = i46Var;
        this.a = f08Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        f08 f08Var = this.a;
        f08 f08Var2 = f08.BYTE;
        int i = this.d;
        if (f08Var != f08Var2) {
            return i;
        }
        m30 m30Var = (m30) this.e.b;
        zg4 zg4Var = (zg4) m30Var.d;
        String str = (String) m30Var.c;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(zg4Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        f08 f08Var = this.a;
        sb.append(f08Var);
        sb.append('(');
        m30 m30Var = (m30) this.e.b;
        if (f08Var == f08.ECI) {
            zg4 zg4Var = (zg4) m30Var.d;
            sb.append(zg4Var.a[this.c].charset().displayName());
        } else {
            String str = (String) m30Var.c;
            int i = this.d;
            int i2 = this.b;
            String strSubstring = str.substring(i2, i + i2);
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = 0; i3 < strSubstring.length(); i3++) {
                if (strSubstring.charAt(i3) < ' ' || strSubstring.charAt(i3) > '~') {
                    sb2.append(JwtParser.SEPARATOR_CHAR);
                } else {
                    sb2.append(strSubstring.charAt(i3));
                }
            }
            sb.append(sb2.toString());
        }
        sb.append(')');
        return sb.toString();
    }
}
