package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class br1 {
    public final ar1 a;
    public final String b;
    public final String c;
    public final xu0 d;
    public final List e;
    public final List f;
    public final String g;
    public final List h;
    public final String i;
    public final String j;

    public br1(ar1 ar1Var, String str, String str2, xu0 xu0Var, ArrayList arrayList, List list, String str3, List list2, String str4, String str5) {
        this.a = ar1Var;
        this.b = str;
        this.c = str2;
        this.d = xu0Var;
        this.e = arrayList;
        this.f = list;
        this.g = str3;
        this.h = list2;
        this.i = str4;
        this.j = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof br1)) {
            return false;
        }
        br1 br1Var = (br1) obj;
        return this.a == br1Var.a && rg6.d(this.b, br1Var.b) && rg6.d(this.c, br1Var.c) && rg6.d(this.d, br1Var.d) && rg6.d(this.e, br1Var.e) && rg6.d(this.f, br1Var.f) && rg6.d(this.g, br1Var.g) && rg6.d(this.h, br1Var.h) && rg6.d(this.i, br1Var.i) && rg6.d(this.j, br1Var.j);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        xu0 xu0Var = this.d;
        int iHashCode4 = (iHashCode3 + (xu0Var == null ? 0 : xu0Var.hashCode())) * 31;
        List list = this.e;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List list3 = this.h;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str4 = this.i;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.j;
        return iHashCode9 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChartBlock(form=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", aside=");
        sb.append(this.c);
        sb.append(", action=");
        sb.append(this.d);
        sb.append(", labels=");
        sb.append(this.e);
        sb.append(", values=");
        sb.append(this.f);
        sb.append(", unit=");
        sb.append(this.g);
        sb.append(", points=");
        sb.append(this.h);
        sb.append(", xLabel=");
        return qq6.j(sb, this.i, ", yLabel=", this.j, ")");
    }
}
