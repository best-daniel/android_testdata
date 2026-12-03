package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ewb implements wwb {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public ewb(String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    @Override // defpackage.wwb
    public final String a() {
        return "profile_phone_request";
    }

    @Override // defpackage.wwb
    public final Map b() {
        go7 go7Var = new go7();
        go7Var.put("phone", new ip6(this.a));
        String str = this.b;
        if (str.length() > 0) {
            go7Var.put("carrier", new ip6(str));
        }
        String str2 = this.c;
        if (str2 != null) {
            go7Var.put("current_factor", new hp6(jq7.g(new lr8("method", new ip6(str2)), new lr8("challenge_id", new ip6(this.d)), new lr8("code", new ip6(this.e)))));
        }
        return go7Var.b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ewb)) {
            return false;
        }
        ewb ewbVar = (ewb) obj;
        return rg6.d(this.a, ewbVar.a) && rg6.d(this.b, ewbVar.b) && rg6.d(this.c, ewbVar.c) && rg6.d(this.d, ewbVar.d) && rg6.d(this.e, ewbVar.e);
    }

    public final int hashCode() {
        int iH = ksb.h(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return this.e.hashCode() + ksb.h((iH + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sbO = ch0.o("ProfilePhoneRequest(phone=", this.a, ", carrier=", this.b, ", currentMethod=");
        qq6.o(sbO, this.c, ", challengeId=", this.d, ", currentCode=");
        return ch0.l(sbO, this.e, ")");
    }
}
