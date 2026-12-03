package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kva
public final class hb9 {
    public static final gb9 Companion = new gb9();
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ hb9(int i, String str, String str2, String str3, String str4) {
        if (15 != (i & 15)) {
            zpf.b(i, 15, fb9.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final hp6 a() {
        return new hp6(jq7.g(new lr8("kind", new ip6(this.a)), new lr8("label", new ip6(this.b)), new lr8("value", new ip6(this.c)), new lr8("url", new ip6(this.d))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hb9)) {
            return false;
        }
        hb9 hb9Var = (hb9) obj;
        return rg6.d(this.a, hb9Var.a) && rg6.d(this.b, hb9Var.b) && rg6.d(this.c, hb9Var.c) && rg6.d(this.d, hb9Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ksb.h(ksb.h(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return qq6.j(ch0.o("ProfileLink(kind=", this.a, ", label=", this.b, ", value="), this.c, ", url=", this.d, ")");
    }

    public hb9(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }
}
