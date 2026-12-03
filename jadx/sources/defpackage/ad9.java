package defpackage;

import androidx.media3.common.b;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ad9 implements y8a {
    public final int a;
    public final boolean b;
    public final /* synthetic */ cd9 c;

    public ad9(cd9 cd9Var, int i, boolean z) {
        this.c = cd9Var;
        this.a = i;
        this.b = z;
    }

    @Override // defpackage.y8a
    public final int b() {
        return this.b ? 4 : 0;
    }

    @Override // defpackage.y8a
    public final void i() throws IOException {
        int i = this.a;
        cd9 cd9Var = this.c;
        x8a x8aVar = cd9Var.I1[i];
        vz9 vz9Var = x8aVar.h;
        if (vz9Var != null && vz9Var.y() == 1) {
            DrmSession$DrmSessionException drmSession$DrmSessionExceptionU = x8aVar.h.u();
            drmSession$DrmSessionExceptionU.getClass();
            throw drmSession$DrmSessionExceptionU;
        }
        b20 b20Var = cd9Var.z1;
        int iO = cd9Var.d.o(cd9Var.S1);
        IOException iOException = (IOException) b20Var.c;
        if (iOException != null) {
            throw iOException;
        }
        zd7 zd7Var = (zd7) b20Var.b;
        if (zd7Var != null) {
            if (iO == Integer.MIN_VALUE) {
                iO = zd7Var.a;
            }
            IOException iOException2 = zd7Var.e;
            if (iOException2 != null && zd7Var.f > iO) {
                throw iOException2;
            }
        }
    }

    @Override // defpackage.y8a
    public final boolean isReady() {
        cd9 cd9Var = this.c;
        return !cd9Var.E() && cd9Var.I1[this.a].m(cd9Var.f2);
    }

    @Override // defpackage.y8a
    public final int j(long j) {
        int iJ;
        cd9 cd9Var = this.c;
        int i = this.a;
        boolean z = false;
        if (cd9Var.E()) {
            return 0;
        }
        cd9Var.w(i);
        x8a x8aVar = cd9Var.I1[i];
        boolean z2 = cd9Var.f2;
        synchronized (x8aVar) {
            int iK = x8aVar.k(x8aVar.s);
            int i2 = x8aVar.s;
            int i3 = x8aVar.p;
            if ((i2 != i3) && j >= x8aVar.n[iK]) {
                if (j <= x8aVar.w || !z2) {
                    iJ = x8aVar.j(iK, i3 - i2, j, true);
                    if (iJ == -1) {
                    }
                } else {
                    iJ = i3 - i2;
                }
            }
            iJ = 0;
        }
        synchronized (x8aVar) {
            if (iJ >= 0) {
                try {
                    if (x8aVar.s + iJ <= x8aVar.p) {
                        z = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            crf.f(z);
            x8aVar.s += iJ;
        }
        if (iJ == 0) {
            cd9Var.x(i);
        }
        return iJ;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    @Override // defpackage.y8a
    public final int m(hs3 hs3Var, gr3 gr3Var, int i) {
        b bVar;
        int i2;
        int i3;
        cd9 cd9Var = this.c;
        int i4 = this.a;
        if (cd9Var.E()) {
            return -3;
        }
        cd9Var.w(i4);
        x8a x8aVar = cd9Var.I1[i4];
        boolean z = cd9Var.f2;
        x8aVar.getClass();
        boolean z2 = (i & 2) != 0;
        jg1 jg1Var = x8aVar.b;
        synchronized (x8aVar) {
            try {
                gr3Var.f = false;
                int i5 = x8aVar.q;
                int i6 = x8aVar.s;
                int i7 = i5 + i6;
                int i8 = x8aVar.x;
                boolean z3 = i8 != -1 && i7 >= i8;
                if (i6 != x8aVar.p) {
                    if ((i8 == -1 && (i3 = x8aVar.y) != -1 && i5 + i6 >= i3) || z3) {
                        if (!z) {
                            bVar = x8aVar.C;
                            if (bVar != null) {
                            }
                            i2 = -3;
                        }
                        gr3Var.b = 4;
                        gr3Var.g = Long.MIN_VALUE;
                        i2 = -4;
                    } else {
                        b bVar2 = ((w8a) x8aVar.c.n(i7)).a;
                        if (!z2 && bVar2 == x8aVar.g) {
                            int iK = x8aVar.k(x8aVar.s);
                            if (x8aVar.n(iK)) {
                                gr3Var.b = x8aVar.m[iK];
                                if (x8aVar.s == x8aVar.p - 1 && (z || x8aVar.z)) {
                                    gr3Var.d(536870912);
                                }
                                gr3Var.g = x8aVar.n[iK];
                                jg1Var.a = x8aVar.l[iK];
                                jg1Var.b = x8aVar.k[iK];
                                jg1Var.c = x8aVar.o[iK];
                                i2 = -4;
                            } else {
                                gr3Var.f = true;
                                i2 = -3;
                            }
                        }
                        x8aVar.o(bVar2, hs3Var);
                        i2 = -5;
                    }
                } else {
                    if (!z && !x8aVar.z && !z3) {
                        bVar = x8aVar.C;
                        if (bVar != null || (!z2 && bVar == x8aVar.g)) {
                            i2 = -3;
                        } else {
                            x8aVar.o(bVar, hs3Var);
                            i2 = -5;
                        }
                    }
                    gr3Var.b = 4;
                    gr3Var.g = Long.MIN_VALUE;
                    i2 = -4;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i2 == -4 && !gr3Var.g(4)) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                pt4 pt4Var = x8aVar.a;
                jg1 jg1Var2 = x8aVar.b;
                sy0 sy0Var = (sy0) pt4Var.f;
                if (z4) {
                    pt4.g(sy0Var, gr3Var, jg1Var2, (os8) pt4Var.d);
                } else {
                    pt4Var.f = pt4.g(sy0Var, gr3Var, jg1Var2, (os8) pt4Var.d);
                }
            }
            if (!z4) {
                x8aVar.s++;
            }
        }
        if (i2 == -3) {
            cd9Var.x(i4);
        }
        return i2;
    }
}
