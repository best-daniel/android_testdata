package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bvb implements wwb {
    public final String a;
    public final String b;
    public final jp6 c;

    public bvb(String str, String str2, jp6 jp6Var) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = jp6Var;
    }

    @Override // defpackage.wwb
    public final String a() {
        return "apply_control";
    }

    @Override // defpackage.wwb
    public final Map b() {
        return jq7.g(new lr8("path", new ip6(this.a)), new lr8("item_id", new ip6(this.b)), new lr8("new_value", this.c));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bvb)) {
            return false;
        }
        bvb bvbVar = (bvb) obj;
        return rg6.d(this.a, bvbVar.a) && rg6.d(this.b, bvbVar.b) && this.c.equals(bvbVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ksb.h(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbO = ch0.o("ApplyControl(path=", this.a, ", itemId=", this.b, ", newValue=");
        sbO.append(this.c);
        sbO.append(")");
        return sbO.toString();
    }
}
