package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gs6 {
    public final String a;
    public final String b;
    public final fs6 c;
    public final String d;
    public final List e;

    public gs6(String str, String str2, fs6 fs6Var, String str3, List list) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = fs6Var;
        this.d = str3;
        this.e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gs6)) {
            return false;
        }
        gs6 gs6Var = (gs6) obj;
        return rg6.d(this.a, gs6Var.a) && rg6.d(this.b, gs6Var.b) && this.c == gs6Var.c && rg6.d(this.d, gs6Var.d) && this.e.equals(gs6Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.d;
        return this.e.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = ch0.o("KeyTransferCoverScreen(title=", this.a, ", body=", this.b, ", element=");
        sbO.append(this.c);
        sbO.append(", errorText=");
        sbO.append(this.d);
        sbO.append(", buttons=");
        return ih1.k(sbO, this.e, ")");
    }
}
