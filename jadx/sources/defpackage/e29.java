package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e29 {
    public final String a;
    public final String b;
    public final String c;

    public e29(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e29)) {
            return false;
        }
        e29 e29Var = (e29) obj;
        return this.a.equals(e29Var.a) && this.b.equals(e29Var.b) && this.c.equals(e29Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ksb.h(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return ch0.l(ch0.o("PurchaseResult(outcome=", this.a, ", code=", this.b, ", plan="), this.c, ")");
    }
}
