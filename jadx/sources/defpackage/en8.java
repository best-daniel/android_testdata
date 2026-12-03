package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class en8 extends s3a {
    public String X;
    public String c;
    public String d;
    public String e;
    public hp5 f;
    public String g;

    @Override // defpackage.rd5
    public final String b() {
        String strB;
        hp5 hp5Var = this.f;
        if (hp5Var != null) {
            strB = hp5Var.b();
            if (hp5.e(strB)) {
                strB = strB.substring(1, strB.length() - 1);
            }
        } else {
            strB = null;
        }
        StringBuilder sb = new StringBuilder("o=");
        sb.append(this.c);
        sb.append(" ");
        sb.append(this.g);
        sb.append(" ");
        sb.append(this.X);
        sb.append(" ");
        sb.append(this.d);
        sb.append(" ");
        return qq6.j(sb, this.e, " ", strB, "\r\n");
    }

    @Override // defpackage.rd5
    public final Object clone() {
        en8 en8Var = (en8) super.clone();
        hp5 hp5Var = this.f;
        if (hp5Var != null) {
            en8Var.f = (hp5) hp5Var.clone();
        }
        return en8Var;
    }
}
