package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class anb {
    public final String a;
    public final String b;
    public final String c;

    public anb(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final Map a() {
        return jq7.g(new lr8("outcome", tn6.c(this.a)), new lr8("code", tn6.c(this.b)), new lr8("plan", tn6.c(this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof anb)) {
            return false;
        }
        anb anbVar = (anb) obj;
        return this.a.equals(anbVar.a) && this.b.equals(anbVar.b) && this.c.equals(anbVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ksb.h(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return ch0.l(ch0.o("PurchaseResult(outcome=", this.a, ", code=", this.b, ", plan="), this.c, ")");
    }
}
