package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a8c {
    public static final Object o = new Object();
    public static final xt7 p;
    public Object a = o;
    public xt7 b = p;
    public long c;
    public long d;
    public long e;
    public boolean f;
    public boolean g;
    public tt7 h;
    public boolean i;
    public long j;
    public long k;
    public int l;
    public int m;
    public long n;

    static {
        pt7 pt7Var = new pt7();
        new sm6();
        List list = Collections.EMPTY_LIST;
        f45 f45Var = b66.b;
        up9 up9Var = up9.e;
        st7 st7Var = new st7();
        vt7 vt7Var = vt7.a;
        Uri uri = Uri.EMPTY;
        p = new xt7("androidx.media3.common.Timeline", new rt7(pt7Var), uri != null ? new ut7(uri, null, null, list, up9Var, -9223372036854775807L) : null, new tt7(st7Var), au7.C, vt7Var);
        hh3.t(1, 2, 3, 4, 5);
        hh3.t(6, 7, 8, 9, 10);
        mmc.C(11);
        mmc.C(12);
        mmc.C(13);
        mmc.C(14);
    }

    public final boolean a() {
        return this.h != null;
    }

    public final void b(xt7 xt7Var, boolean z, boolean z2, tt7 tt7Var, long j, long j2) {
        this.a = o;
        this.b = xt7Var != null ? xt7Var : p;
        if (xt7Var != null) {
            ut7 ut7Var = xt7Var.b;
        }
        this.c = -9223372036854775807L;
        this.d = -9223372036854775807L;
        this.e = -9223372036854775807L;
        this.f = z;
        this.g = z2;
        this.h = tt7Var;
        this.j = j;
        this.k = j2;
        this.l = 0;
        this.m = 0;
        this.n = 0L;
        this.i = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !a8c.class.equals(obj.getClass())) {
            return false;
        }
        a8c a8cVar = (a8c) obj;
        return Objects.equals(this.a, a8cVar.a) && Objects.equals(this.b, a8cVar.b) && Objects.equals(this.h, a8cVar.h) && this.c == a8cVar.c && this.d == a8cVar.d && this.e == a8cVar.e && this.f == a8cVar.f && this.g == a8cVar.g && this.i == a8cVar.i && this.j == a8cVar.j && this.k == a8cVar.k && this.l == a8cVar.l && this.m == a8cVar.m && this.n == a8cVar.n;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + ((this.a.hashCode() + 217) * 31)) * 961;
        tt7 tt7Var = this.h;
        int iHashCode2 = tt7Var == null ? 0 : tt7Var.hashCode();
        long j = this.c;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.e;
        int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31;
        long j4 = this.j;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.k;
        int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.l) * 31) + this.m) * 31;
        long j6 = this.n;
        return i5 + ((int) (j6 ^ (j6 >>> 32)));
    }
}
