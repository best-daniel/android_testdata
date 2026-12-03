package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fwb implements wwb {
    public final String a;
    public final String b;

    public fwb(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.wwb
    public final String a() {
        return "profile_phone_verify";
    }

    @Override // defpackage.wwb
    public final Map b() {
        return jq7.g(new lr8("code", new ip6(this.a)), new lr8("phone", new ip6(this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fwb)) {
            return false;
        }
        fwb fwbVar = (fwb) obj;
        return this.a.equals(fwbVar.a) && this.b.equals(fwbVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return px3.j("ProfilePhoneVerify(code=", this.a, ", phone=", this.b, ")");
    }
}
