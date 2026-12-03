package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kva
public final class a9 {
    public static final x8 Companion = new x8();
    public static final ex6[] e = {tob.c(d17.a, new t6(1)), null, null, null};
    public final z8 a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ a9(int i, z8 z8Var, String str, String str2, String str3) {
        if (7 != (i & 7)) {
            zpf.b(i, 7, w8.a.getDescriptor());
            throw null;
        }
        this.a = z8Var;
        this.b = str;
        this.c = str2;
        if ((i & 8) == 0) {
            this.d = ch0.e();
        } else {
            this.d = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a9)) {
            return false;
        }
        a9 a9Var = (a9) obj;
        return this.a == a9Var.a && rg6.d(this.b, a9Var.b) && rg6.d(this.c, a9Var.c) && rg6.d(this.d, a9Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ksb.h(ksb.h(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccountSubmission(kind=");
        sb.append(this.a);
        sb.append(", value=");
        sb.append(this.b);
        sb.append(", target=");
        return qq6.j(sb, this.c, ", id=", this.d, ")");
    }

    public a9(z8 z8Var, String str, String str2) {
        String strE = ch0.e();
        this.a = z8Var;
        this.b = str;
        this.c = str2;
        this.d = strE;
    }
}
