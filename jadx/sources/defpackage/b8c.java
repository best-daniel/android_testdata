package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b8c {
    public static final y7c a = new y7c();

    static {
        mmc.C(0);
        mmc.C(1);
        mmc.C(2);
    }

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i, z7c z7cVar, a8c a8cVar, int i2, boolean z) {
        int i3 = f(i, z7cVar, false).c;
        if (m(i3, a8cVar, 0L).m != i) {
            return i + 1;
        }
        int iE = e(i3, i2, z);
        if (iE == -1) {
            return -1;
        }
        return m(iE, a8cVar, 0L).l;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == c(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == c(z) ? a(z) : i + 1;
        }
        g8a.p();
        return 0;
    }

    public boolean equals(Object obj) {
        int iC;
        if (this != obj) {
            if (obj instanceof b8c) {
                b8c b8cVar = (b8c) obj;
                if (b8cVar.o() == o() && b8cVar.h() == h()) {
                    a8c a8cVar = new a8c();
                    z7c z7cVar = new z7c();
                    a8c a8cVar2 = new a8c();
                    z7c z7cVar2 = new z7c();
                    for (int i = 0; i < o(); i++) {
                        if (m(i, a8cVar, 0L).equals(b8cVar.m(i, a8cVar2, 0L))) {
                        }
                    }
                    for (int i2 = 0; i2 < h(); i2++) {
                        if (f(i2, z7cVar, true).equals(b8cVar.f(i2, z7cVar2, true))) {
                        }
                    }
                    int iA = a(true);
                    if (iA == b8cVar.a(true) && (iC = c(true)) == b8cVar.c(true)) {
                        while (iA != iC) {
                            int iE = e(iA, 0, true);
                            if (iE == b8cVar.e(iA, 0, true)) {
                                iA = iE;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public abstract z7c f(int i, z7c z7cVar, boolean z);

    public z7c g(Object obj, z7c z7cVar) {
        return f(b(obj), z7cVar, true);
    }

    public abstract int h();

    public int hashCode() {
        a8c a8cVar = new a8c();
        z7c z7cVar = new z7c();
        int iO = o() + 217;
        for (int i = 0; i < o(); i++) {
            iO = (iO * 31) + m(i, a8cVar, 0L).hashCode();
        }
        int iH = h() + (iO * 31);
        for (int i2 = 0; i2 < h(); i2++) {
            iH = (iH * 31) + f(i2, z7cVar, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            iH = (iH * 31) + iA;
            iA = e(iA, 0, true);
        }
        return iH;
    }

    public final Pair i(a8c a8cVar, z7c z7cVar, int i, long j) {
        Pair pairJ = j(a8cVar, z7cVar, i, j, 0L);
        pairJ.getClass();
        return pairJ;
    }

    public final Pair j(a8c a8cVar, z7c z7cVar, int i, long j, long j2) {
        crf.j(i, o());
        m(i, a8cVar, j2);
        if (j == -9223372036854775807L) {
            j = a8cVar.j;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = a8cVar.l;
        f(i2, z7cVar, false);
        while (i2 < a8cVar.m && z7cVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, z7cVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, z7cVar, true);
        long jMin = j - z7cVar.e;
        long j3 = z7cVar.d;
        if (j3 != -9223372036854775807L) {
            jMin = Math.min(jMin, j3 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = z7cVar.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public int k(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == a(z)) {
                return -1;
            }
            return i - 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == a(z) ? c(z) : i - 1;
        }
        g8a.p();
        return 0;
    }

    public abstract Object l(int i);

    public abstract a8c m(int i, a8c a8cVar, long j);

    public final void n(int i, a8c a8cVar) {
        m(i, a8cVar, 0L);
    }

    public abstract int o();

    public final boolean p() {
        return o() == 0;
    }
}
