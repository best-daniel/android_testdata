package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ev2 {
    public static final bv2 t = new bv2();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final at0 h;
    public final String i;
    public final String j;
    public final String k;
    public final Integer l;
    public final dv2 m;
    public final at0 n;
    public final List o;
    public final cv2 p;
    public final mf3 q;
    public final vyb r;
    public final List s;

    public ev2(String str, String str2, String str3, String str4, String str5, String str6, String str7, at0 at0Var, String str8, String str9, String str10, Integer num, dv2 dv2Var, at0 at0Var2, List list, cv2 cv2Var, mf3 mf3Var, vyb vybVar, List list2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = at0Var;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = num;
        this.m = dv2Var;
        this.n = at0Var2;
        this.o = list;
        this.p = cv2Var;
        this.q = mf3Var;
        this.r = vybVar;
        this.s = list2;
    }

    public static ev2 a(ev2 ev2Var, mf3 mf3Var, int i) {
        return new ev2((i & 1) != 0 ? ev2Var.a : null, ev2Var.b, ev2Var.c, ev2Var.d, ev2Var.e, ev2Var.f, ev2Var.g, ev2Var.h, ev2Var.i, ev2Var.j, ev2Var.k, ev2Var.l, ev2Var.m, ev2Var.n, ev2Var.o, ev2Var.p, (i & 65536) != 0 ? ev2Var.q : mf3Var, ev2Var.r, ev2Var.s);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ev2)) {
            return false;
        }
        ev2 ev2Var = (ev2) obj;
        return rg6.d(this.a, ev2Var.a) && rg6.d(this.b, ev2Var.b) && rg6.d(this.c, ev2Var.c) && rg6.d(this.d, ev2Var.d) && rg6.d(this.e, ev2Var.e) && rg6.d(this.f, ev2Var.f) && rg6.d(this.g, ev2Var.g) && rg6.d(this.h, ev2Var.h) && rg6.d(this.i, ev2Var.i) && rg6.d(this.j, ev2Var.j) && rg6.d(this.k, ev2Var.k) && rg6.d(this.l, ev2Var.l) && this.m == ev2Var.m && rg6.d(this.n, ev2Var.n) && rg6.d(this.o, ev2Var.o) && this.p == ev2Var.p && rg6.d(this.q, ev2Var.q) && rg6.d(this.r, ev2Var.r) && rg6.d(this.s, ev2Var.s);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.g;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        at0 at0Var = this.h;
        int iHashCode8 = (iHashCode7 + (at0Var == null ? 0 : at0Var.hashCode())) * 31;
        String str8 = this.i;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.j;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.k;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num = this.l;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        dv2 dv2Var = this.m;
        int iHashCode13 = (iHashCode12 + (dv2Var == null ? 0 : dv2Var.hashCode())) * 31;
        at0 at0Var2 = this.n;
        int iHashCode14 = (iHashCode13 + (at0Var2 == null ? 0 : at0Var2.hashCode())) * 31;
        List list = this.o;
        int iHashCode15 = (iHashCode14 + (list == null ? 0 : list.hashCode())) * 31;
        cv2 cv2Var = this.p;
        int iHashCode16 = (iHashCode15 + (cv2Var == null ? 0 : cv2Var.hashCode())) * 31;
        mf3 mf3Var = this.q;
        int iHashCode17 = (iHashCode16 + (mf3Var == null ? 0 : mf3Var.hashCode())) * 31;
        vyb vybVar = this.r;
        int iHashCode18 = (iHashCode17 + (vybVar == null ? 0 : vybVar.a.hashCode())) * 31;
        List list2 = this.s;
        return iHashCode18 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = ch0.o("CollectionItem(id=", this.a, ", media=", this.b, ", icon=");
        qq6.o(sbO, this.c, ", overline=", this.d, ", title=");
        qq6.o(sbO, this.e, ", subtitle=", this.f, ", text=");
        sbO.append(this.g);
        sbO.append(", value=");
        sbO.append(this.h);
        sbO.append(", unit=");
        qq6.o(sbO, this.i, ", meta=", this.j, ", badge=");
        sbO.append(this.k);
        sbO.append(", rank=");
        sbO.append(this.l);
        sbO.append(", status=");
        sbO.append(this.m);
        sbO.append(", percent=");
        sbO.append(this.n);
        sbO.append(", scales=");
        sbO.append(this.o);
        sbO.append(", emphasis=");
        sbO.append(this.p);
        sbO.append(", control=");
        sbO.append(this.q);
        sbO.append(", tap=");
        sbO.append(this.r);
        sbO.append(", buttons=");
        return ih1.k(sbO, this.s, ")");
    }
}
