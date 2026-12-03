package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d59 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final float f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final long j;
    public final float k;
    public final long l;
    public final long m;

    public d59(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, ArrayList arrayList, long j5, float f2, long j6, long j7) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = z;
        this.f = f;
        this.g = i;
        this.h = z2;
        this.i = arrayList;
        this.j = j5;
        this.k = f2;
        this.l = j6;
        this.m = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d59)) {
            return false;
        }
        d59 d59Var = (d59) obj;
        return a59.b(this.a, d59Var.a) && this.b == d59Var.b && nh8.c(this.c, d59Var.c) && nh8.c(this.d, d59Var.d) && this.e == d59Var.e && Float.compare(this.f, d59Var.f) == 0 && this.g == d59Var.g && this.h == d59Var.h && this.i.equals(d59Var.i) && nh8.c(this.j, d59Var.j) && Float.compare(this.k, d59Var.k) == 0 && nh8.c(this.l, d59Var.l) && nh8.c(this.m, d59Var.m);
    }

    public final int hashCode() {
        return Long.hashCode(this.m) + hh3.e(ksb.f(hh3.e(px3.e(this.i, ksb.i(px3.c(this.g, ksb.f(ksb.i(hh3.e(hh3.e(hh3.e(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), 31, this.e), this.f, 31), 31), 31, this.h), 31), this.j, 31), this.k, 31), this.l, 31);
    }

    public final String toString() {
        return "PointerInputEventData(id=" + ((Object) a59.c(this.a)) + ", uptime=" + this.b + ", positionOnScreen=" + ((Object) nh8.i(this.c)) + ", position=" + ((Object) nh8.i(this.d)) + ", down=" + this.e + ", pressure=" + this.f + ", type=" + ((Object) k59.a(this.g)) + ", activeHover=" + this.h + ", historical=" + this.i + ", scrollDelta=" + ((Object) nh8.i(this.j)) + ", scaleGestureFactor=" + this.k + ", panGestureOffset=" + ((Object) nh8.i(this.l)) + ", originalEventPosition=" + ((Object) nh8.i(this.m)) + ')';
    }
}
