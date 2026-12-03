package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hc2 {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final Double f;
    public final Double g;
    public final Double h;
    public final rc2 i;
    public final List j;

    public hc2(String str, String str2, String str3, boolean z, boolean z2, Double d, Double d2, Double d3, rc2 rc2Var, List list) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = z2;
        this.f = d;
        this.g = d2;
        this.h = d3;
        this.i = rc2Var;
        this.j = list;
    }

    public static hc2 a(hc2 hc2Var, List list) {
        return new hc2(hc2Var.a, hc2Var.b, hc2Var.c, hc2Var.d, hc2Var.e, hc2Var.f, hc2Var.g, hc2Var.h, hc2Var.i, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hc2)) {
            return false;
        }
        hc2 hc2Var = (hc2) obj;
        return this.a.equals(hc2Var.a) && this.b.equals(hc2Var.b) && this.c.equals(hc2Var.c) && this.d == hc2Var.d && this.e == hc2Var.e && rg6.d(this.f, hc2Var.f) && rg6.d(this.g, hc2Var.g) && rg6.d(this.h, hc2Var.h) && this.i == hc2Var.i && this.j.equals(hc2Var.j);
    }

    public final int hashCode() {
        int i = ksb.i(ksb.i(ksb.h(ksb.h(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        Double d = this.f;
        int iHashCode = (i + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.g;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.h;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        rc2 rc2Var = this.i;
        return this.j.hashCode() + ((iHashCode3 + (rc2Var != null ? rc2Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = ch0.o("ChatPhoneCall(callId=", this.a, ", title=", this.b, ", counterpartLabel=");
        sbO.append(this.c);
        sbO.append(", live=");
        sbO.append(this.d);
        sbO.append(", hangupRequested=");
        sbO.append(this.e);
        sbO.append(", startedAtEpochMs=");
        sbO.append(this.f);
        sbO.append(", answeredAtEpochMs=");
        sbO.append(this.g);
        sbO.append(", endedAtEpochMs=");
        sbO.append(this.h);
        sbO.append(", outcome=");
        sbO.append(this.i);
        sbO.append(", lines=");
        sbO.append(this.j);
        sbO.append(")");
        return sbO.toString();
    }
}
