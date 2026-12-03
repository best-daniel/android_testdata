package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kva
public final class i22 {
    public static final h22 Companion = new h22();
    public static final ex6[] k;
    public final int a;
    public final List b;
    public final List c;
    public final List d;
    public final int e;
    public final boolean f;
    public final int g;
    public final String h;
    public final int i;
    public final Integer j;

    static {
        bm1 bm1Var = new bm1(17);
        d17 d17Var = d17.a;
        k = new ex6[]{null, tob.c(d17Var, bm1Var), tob.c(d17Var, new bm1(18)), tob.c(d17Var, new bm1(19)), null, null, null, null, null, null};
    }

    public /* synthetic */ i22(int i, int i2, List list, List list2, List list3, int i3, boolean z, int i4, String str, int i5, Integer num) {
        if (383 != (i & 383)) {
            zpf.b(i, 383, g22.a.getDescriptor());
            throw null;
        }
        this.a = i2;
        this.b = list;
        this.c = list2;
        this.d = list3;
        this.e = i3;
        this.f = z;
        this.g = i4;
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str;
        }
        this.i = i5;
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i22)) {
            return false;
        }
        i22 i22Var = (i22) obj;
        return this.a == i22Var.a && rg6.d(this.b, i22Var.b) && rg6.d(this.c, i22Var.c) && rg6.d(this.d, i22Var.d) && this.e == i22Var.e && this.f == i22Var.f && this.g == i22Var.g && rg6.d(this.h, i22Var.h) && this.i == i22Var.i && rg6.d(this.j, i22Var.j);
    }

    public final int hashCode() {
        int iC = px3.c(this.g, ksb.i(px3.c(this.e, ch0.b(ch0.b(ch0.b(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31), 31, this.f), 31);
        String str = this.h;
        int iC2 = px3.c(this.i, (iC + (str == null ? 0 : str.hashCode())) * 31, 31);
        Integer num = this.j;
        return iC2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "ChatHistoryDelta(v=" + this.a + ", items=" + this.b + ", reactions=" + this.c + ", cardStates=" + this.d + ", nextAfter=" + this.e + ", hasMore=" + this.f + ", headSeq=" + this.g + ", logEpoch=" + this.h + ", projectionVersion=" + this.i + ", readSeq=" + this.j + ")";
    }
}
