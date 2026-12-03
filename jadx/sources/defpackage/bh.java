package defpackage;

import java.util.List;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kva(with = ch.class)
public final class bh {
    public static final ah Companion = new ah();
    public static final ex6[] u;
    public final String a;
    public final String b;
    public final List c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final List j;
    public final String k;
    public final String l;
    public final List m;
    public final Integer n;
    public final Boolean o;
    public final Boolean p;
    public final String q;
    public final List r;
    public final String s;
    public final c t;

    static {
        t6 t6Var = new t6(5);
        d17 d17Var = d17.a;
        u = new ex6[]{null, null, tob.c(d17Var, t6Var), null, null, null, null, null, null, tob.c(d17Var, new t6(6)), null, null, tob.c(d17Var, new t6(7)), null, null, null, null, tob.c(d17Var, new t6(8)), null};
    }

    public /* synthetic */ bh(int i, String str, String str2, List list, String str3, String str4, String str5, String str6, String str7, String str8, List list2, String str9, String str10, List list3, Integer num, Boolean bool, Boolean bool2, String str11, List list4, String str12) {
        if (1 != (i & 1)) {
            zpf.b(i, 1, zg.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str6;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str7;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str8;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = list2;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str9;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str10;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = list3;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = num;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = bool;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = bool2;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = str11;
        }
        if ((131072 & i) == 0) {
            this.r = null;
        } else {
            this.r = list4;
        }
        if ((i & 262144) == 0) {
            this.s = null;
        } else {
            this.s = str12;
        }
        this.t = new c(cn4.a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:133:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:135:0x01bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:136:0x01c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x018c, code lost:
    
        if (r5.equals("payment_card") == false) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0195, code lost:
    
        return defpackage.ju7.c.b(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0129, code lost:
    
        if (r5.equals("card") == false) goto L133;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(defpackage.bh r17, java.lang.String r18) {
        /*
            Method dump skipped, instruction units count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh.a(bh, java.lang.String):java.lang.String");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bh)) {
            return false;
        }
        bh bhVar = (bh) obj;
        return rg6.d(this.a, bhVar.a) && rg6.d(this.b, bhVar.b) && rg6.d(this.c, bhVar.c) && rg6.d(this.d, bhVar.d) && rg6.d(this.e, bhVar.e) && rg6.d(this.f, bhVar.f) && rg6.d(this.g, bhVar.g) && rg6.d(this.h, bhVar.h) && rg6.d(this.i, bhVar.i) && rg6.d(this.j, bhVar.j) && rg6.d(this.k, bhVar.k) && rg6.d(this.l, bhVar.l) && rg6.d(this.m, bhVar.m) && rg6.d(this.n, bhVar.n) && rg6.d(this.o, bhVar.o) && rg6.d(this.p, bhVar.p) && rg6.d(this.q, bhVar.q) && rg6.d(this.r, bhVar.r) && rg6.d(this.s, bhVar.s) && this.t.equals(bhVar.t);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.c;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.i;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List list2 = this.j;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str8 = this.k;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.l;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List list3 = this.m;
        int iHashCode13 = (iHashCode12 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num = this.n;
        int iHashCode14 = (iHashCode13 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.o;
        int iHashCode15 = (iHashCode14 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.p;
        int iHashCode16 = (iHashCode15 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str10 = this.q;
        int iHashCode17 = (iHashCode16 + (str10 == null ? 0 : str10.hashCode())) * 31;
        List list4 = this.r;
        int iHashCode18 = (iHashCode17 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str11 = this.s;
        return this.t.a.hashCode() + ((iHashCode18 + (str11 != null ? str11.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = ch0.o("AgentRequestContent(kind=", this.a, ", question=", this.b, ", options=");
        sbO.append(this.c);
        sbO.append(", site=");
        sbO.append(this.d);
        sbO.append(", service=");
        qq6.o(sbO, this.e, ", source=", this.f, ", label=");
        qq6.o(sbO, this.g, ", iconAsset=", this.h, ", authKind=");
        sbO.append(this.i);
        sbO.append(", attachments=");
        sbO.append(this.j);
        sbO.append(", screenshot=");
        qq6.o(sbO, this.k, ", iconImage=", this.l, ", images=");
        sbO.append(this.m);
        sbO.append(", recommended=");
        sbO.append(this.n);
        sbO.append(", multiple=");
        sbO.append(this.o);
        sbO.append(", password=");
        sbO.append(this.p);
        sbO.append(", username=");
        sbO.append(this.q);
        sbO.append(", sources=");
        sbO.append(this.r);
        sbO.append(", labelKo=");
        sbO.append(this.s);
        sbO.append(", extra=");
        sbO.append(this.t);
        sbO.append(")");
        return sbO.toString();
    }

    public bh(String str, String str2, List list, String str3, String str4, String str5, String str6, String str7, String str8, List list2, String str9, String str10, List list3, Integer num, Boolean bool, Boolean bool2, String str11, List list4, String str12, c cVar) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = list2;
        this.k = str9;
        this.l = str10;
        this.m = list3;
        this.n = num;
        this.o = bool;
        this.p = bool2;
        this.q = str11;
        this.r = list4;
        this.s = str12;
        this.t = cVar;
    }
}
