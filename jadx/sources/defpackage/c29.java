package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c29 {
    public final String a;
    public final String b;
    public final String c;

    public c29(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c29)) {
            return false;
        }
        c29 c29Var = (c29) obj;
        return this.a.equals(c29Var.a) && this.b.equals(c29Var.b) && this.c.equals(c29Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ksb.h(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return ch0.l(ch0.o("OwnedProductPrice(productId=", this.a, ", displayPrice=", this.b, ", periodUnit="), this.c, ")");
    }
}
