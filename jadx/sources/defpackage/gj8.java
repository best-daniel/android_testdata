package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gj8 {
    public final String a;
    public final boolean b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final String h;
    public final String i;
    public final boolean j;
    public final String k;
    public final String l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final List r;
    public final boolean s;
    public final boolean t;
    public final String u;
    public final List v;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ gj8(String str, boolean z, String str2, String str3, boolean z2, boolean z3, String str4, String str5, String str6, boolean z4, String str7, String str8, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, String str9, ArrayList arrayList, int i) {
        String str10 = (i & 1) != 0 ? "" : str;
        boolean z12 = (i & 2) != 0 ? false : z;
        String str11 = (i & 4) != 0 ? "" : str2;
        String str12 = (i & 8) != 0 ? "" : str3;
        boolean z13 = (i & 16) != 0 ? false : z2;
        boolean z14 = (i & 32) != 0 ? false : z3;
        String str13 = (i & 64) != 0 ? "" : str4;
        String str14 = (i & 128) != 0 ? "" : str5;
        String str15 = (i & 256) != 0 ? "" : str6;
        boolean z15 = (i & 512) != 0 ? false : z4;
        String str16 = (i & 1024) != 0 ? "" : str7;
        String str17 = (i & 2048) != 0 ? "" : str8;
        boolean z16 = (i & 4096) != 0 ? false : z5;
        boolean z17 = (i & 8192) != 0 ? false : z6;
        boolean z18 = (i & 16384) != 0 ? false : z7;
        boolean z19 = (32768 & i) != 0 ? false : z8;
        boolean z20 = (65536 & i) != 0 ? false : z9;
        boolean z21 = (262144 & i) != 0 ? false : z10;
        boolean z22 = (524288 & i) != 0 ? false : z11;
        String str18 = (1048576 & i) != 0 ? "" : str9;
        int i2 = i & 2097152;
        bn4 bn4Var = bn4.a;
        this(str10, z12, str11, str12, z13, z14, str13, str14, str15, z15, str16, str17, z16, z17, z18, z19, z20, bn4Var, z21, z22, str18, i2 != 0 ? bn4Var : arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gj8)) {
            return false;
        }
        gj8 gj8Var = (gj8) obj;
        return rg6.d(this.a, gj8Var.a) && this.b == gj8Var.b && rg6.d(this.c, gj8Var.c) && rg6.d(this.d, gj8Var.d) && this.e == gj8Var.e && this.f == gj8Var.f && rg6.d(this.g, gj8Var.g) && rg6.d(this.h, gj8Var.h) && rg6.d(this.i, gj8Var.i) && this.j == gj8Var.j && rg6.d(this.k, gj8Var.k) && rg6.d(this.l, gj8Var.l) && this.m == gj8Var.m && this.n == gj8Var.n && this.o == gj8Var.o && this.p == gj8Var.p && this.q == gj8Var.q && rg6.d(this.r, gj8Var.r) && this.s == gj8Var.s && this.t == gj8Var.t && rg6.d(this.u, gj8Var.u) && rg6.d(this.v, gj8Var.v);
    }

    public final int hashCode() {
        return this.v.hashCode() + ksb.h(ksb.i(ksb.i(ch0.b(ksb.i(ksb.i(ksb.i(ksb.i(ksb.i(ksb.h(ksb.h(ksb.i(ksb.h(ksb.h(ksb.h(ksb.i(ksb.i(ksb.h(ksb.h(ksb.i(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r), 31, this.s), 31, this.t), 31, this.u);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OnboardingFacts(regionName=");
        sb.append(this.a);
        sb.append(", regionWaitlistJoined=");
        sb.append(this.b);
        sb.append(", regionWaitlistPhone=");
        qq6.o(sb, this.c, ", regionWaitlistPlace=", this.d, ", inviteWaitlistJoined=");
        oe9.s(sb, this.e, ", characterNamed=", this.f, ", characterName=");
        qq6.o(sb, this.g, ", displayName=", this.h, ", bio=");
        sb.append(this.i);
        sb.append(", profileAvatarPresent=");
        sb.append(this.j);
        sb.append(", suspensionReason=");
        qq6.o(sb, this.k, ", birthday=", this.l, ", consented=");
        oe9.s(sb, this.m, ", consentMarketing=", this.n, ", consentScreenRecorded=");
        oe9.s(sb, this.o, ", locationTermsConsented=", this.p, ", locationTermsWithdrawn=");
        sb.append(this.q);
        sb.append(", reconsentRequiredKinds=");
        sb.append(this.r);
        sb.append(", modelTrainingConsented=");
        oe9.s(sb, this.s, ", modelTrainingConsentRecorded=", this.t, ", jaumGlyph=");
        sb.append(this.u);
        sb.append(", nameSuggestions=");
        sb.append(this.v);
        sb.append(")");
        return sb.toString();
    }

    public gj8(String str, boolean z, String str2, String str3, boolean z2, boolean z3, String str4, String str5, String str6, boolean z4, String str7, String str8, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, List list, boolean z10, boolean z11, String str9, List list2) {
        ih1.t(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        list2.getClass();
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = str3;
        this.e = z2;
        this.f = z3;
        this.g = str4;
        this.h = str5;
        this.i = str6;
        this.j = z4;
        this.k = str7;
        this.l = str8;
        this.m = z5;
        this.n = z6;
        this.o = z7;
        this.p = z8;
        this.q = z9;
        this.r = list;
        this.s = z10;
        this.t = z11;
        this.u = str9;
        this.v = list2;
    }
}
