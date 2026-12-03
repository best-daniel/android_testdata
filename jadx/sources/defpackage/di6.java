package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class di6 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public di6(x23 x23Var) {
        this.a = (String) x23Var.a;
        this.b = (String) x23Var.b;
        this.c = (String) x23Var.c;
        this.d = (String) x23Var.d;
        this.e = (String) x23Var.e;
        this.f = (String) x23Var.f;
        this.g = (String) x23Var.g;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JWK{keyType='");
        sb.append(this.a);
        sb.append("', algorithm='");
        sb.append(this.b);
        sb.append("', use='");
        sb.append(this.c);
        sb.append("', keyId='");
        sb.append(this.d);
        sb.append("', curve='");
        sb.append(this.e);
        sb.append("', x='");
        sb.append(this.f);
        sb.append("', y='");
        return ch0.l(sb, this.g, "'}");
    }
}
