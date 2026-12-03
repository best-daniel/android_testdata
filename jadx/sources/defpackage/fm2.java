package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fm2 {
    public final double a;
    public final double b;
    public final Set c;
    public final Set d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final String h;
    public final boolean i;
    public final Set j;
    public final boolean k;
    public final boolean l;
    public final boolean m;

    public fm2(double d, double d2, Set set, Set set2, boolean z, boolean z2, boolean z3, String str, boolean z4, Set set3, boolean z5, boolean z6, boolean z7) {
        set.getClass();
        set2.getClass();
        str.getClass();
        set3.getClass();
        this.a = d;
        this.b = d2;
        this.c = set;
        this.d = set2;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = str;
        this.i = z4;
        this.j = set3;
        this.k = z5;
        this.l = z6;
        this.m = z7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fm2)) {
            return false;
        }
        fm2 fm2Var = (fm2) obj;
        return Double.compare(this.a, fm2Var.a) == 0 && Double.compare(this.b, fm2Var.b) == 0 && rg6.d(this.c, fm2Var.c) && rg6.d(this.d, fm2Var.d) && this.e == fm2Var.e && this.f == fm2Var.f && this.g == fm2Var.g && rg6.d(this.h, fm2Var.h) && this.i == fm2Var.i && rg6.d(this.j, fm2Var.j) && this.k == fm2Var.k && this.l == fm2Var.l && this.m == fm2Var.m;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.m) + ksb.i(ksb.i((this.j.hashCode() + ksb.i(ksb.h(ksb.i(ksb.i(ksb.i((this.d.hashCode() + ((this.c.hashCode() + ksb.g(Double.hashCode(this.a) * 31, 31, this.b)) * 31)) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i)) * 31, 31, this.k), 31, this.l);
    }

    public final String toString() {
        StringBuilder sbP = hh3.p(this.a, "Context(cardGap=", ", elevatedCardGap=");
        sbP.append(this.b);
        sbP.append(", blockedUserIds=");
        sbP.append(this.c);
        sbP.append(", expandedBlockedIds=");
        sbP.append(this.d);
        sbP.append(", directRoom=");
        sbP.append(this.e);
        sbP.append(", pairRoomMember=");
        sbP.append(this.f);
        sbP.append(", characterPairRoom=");
        sbP.append(this.g);
        sbP.append(", characterName=");
        sbP.append(this.h);
        sbP.append(", offersFileDelete=");
        sbP.append(this.i);
        sbP.append(", elevatedCardKinds=");
        sbP.append(this.j);
        sbP.append(", acceptsCardInput=");
        sbP.append(this.k);
        sbP.append(", elevatesMarkdownCards=");
        sbP.append(this.l);
        sbP.append(", elevatesBundleCards=");
        sbP.append(this.m);
        sbP.append(")");
        return sbP.toString();
    }
}
