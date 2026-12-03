package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g12 implements m12 {
    public final Integer a;
    public final String b;
    public final String c;
    public final double d;
    public final String e;
    public final List f;
    public final List g;
    public final List h;
    public final List i;
    public final mh2 j;

    public g12(Integer num, String str, String str2, double d, String str3, List list, List list2, List list3, ArrayList arrayList, mh2 mh2Var) {
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = d;
        this.e = str3;
        this.f = list;
        this.g = list2;
        this.h = list3;
        this.i = arrayList;
        this.j = mh2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g12)) {
            return false;
        }
        g12 g12Var = (g12) obj;
        return rg6.d(this.a, g12Var.a) && this.b.equals(g12Var.b) && this.c.equals(g12Var.c) && Double.compare(this.d, g12Var.d) == 0 && rg6.d(this.e, g12Var.e) && this.f.equals(g12Var.f) && this.g.equals(g12Var.g) && this.h.equals(g12Var.h) && rg6.d(this.i, g12Var.i) && rg6.d(this.j, g12Var.j);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iG = ksb.g(ksb.h(ksb.h((num == null ? 0 : num.hashCode()) * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iB = ch0.b(ch0.b(ch0.b((iG + (str == null ? 0 : str.hashCode())) * 31, 31, this.f), 31, this.g), 31, this.h);
        List list = this.i;
        int iHashCode = (iB + (list == null ? 0 : list.hashCode())) * 31;
        mh2 mh2Var = this.j;
        return iHashCode + (mh2Var != null ? mh2Var.hashCode() : 0);
    }

    public final String toString() {
        return "Assistant(seg=" + this.a + ", id=" + this.b + ", text=" + this.c + ", at=" + this.d + ", channel=" + this.e + ", attachments=" + this.f + ", files=" + this.g + ", pages=" + this.h + ", parts=" + this.i + ", replyTo=" + this.j + ")";
    }
}
