package defpackage;

import androidx.media3.common.b;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ck5 implements mk4 {
    public final ura a;
    public String b;
    public ibc c;
    public bk5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final hu4 g = new hu4(32);
    public final hu4 h = new hu4(33);
    public final hu4 i = new hu4(34);
    public final hu4 j = new hu4(39);
    public final hu4 k = new hu4(40);
    public long m = -9223372036854775807L;
    public final os8 n = new os8();

    public ck5(ura uraVar) {
        this.a = uraVar;
    }

    @Override // defpackage.mk4
    public final void a(os8 os8Var) {
        int i;
        this.c.getClass();
        String str = mmc.a;
        while (os8Var.a() > 0) {
            int i2 = os8Var.b;
            int i3 = os8Var.c;
            byte[] bArr = os8Var.a;
            this.l += (long) os8Var.a();
            this.c.e(os8Var.a(), os8Var);
            while (i2 < i3) {
                int iK = u9f.k(bArr, i2, i3, this.f);
                if (iK == i3) {
                    h(bArr, i2, i3);
                    return;
                }
                int i4 = (bArr[iK + 3] & 126) >> 1;
                if (iK <= 0 || bArr[iK - 1] != 0) {
                    i = 3;
                } else {
                    iK--;
                    i = 4;
                }
                int i5 = iK;
                int i6 = i;
                int i7 = i5 - i2;
                if (i7 > 0) {
                    h(bArr, i2, i5);
                }
                int i8 = i3 - i5;
                long j = this.l - ((long) i8);
                g(i8, i7 < 0 ? -i7 : 0, j, this.m);
                i(i8, i4, j, this.m);
                i2 = i5 + i6;
            }
        }
    }

    @Override // defpackage.mk4
    public final void b() {
        this.l = 0L;
        this.m = -9223372036854775807L;
        u9f.h(this.f);
        this.g.f();
        this.h.f();
        this.i.f();
        this.j.f();
        this.k.f();
        this.a.d.v(0);
        bk5 bk5Var = this.d;
        if (bk5Var != null) {
            bk5Var.f = false;
            bk5Var.g = false;
            bk5Var.h = false;
            bk5Var.i = false;
            bk5Var.j = false;
        }
    }

    @Override // defpackage.mk4
    public final void c(kw4 kw4Var, i3a i3aVar) {
        i3aVar.a();
        i3aVar.b();
        this.b = (String) i3aVar.e;
        i3aVar.b();
        ibc ibcVarV = kw4Var.v(i3aVar.c, 2);
        this.c = ibcVarV;
        this.d = new bk5(ibcVarV);
        this.a.b(kw4Var, i3aVar);
    }

    @Override // defpackage.mk4
    public final void e() {
        this.c.getClass();
        String str = mmc.a;
        this.a.d.v(0);
        g(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override // defpackage.mk4
    public final void f(int i, long j) {
        this.m = j;
    }

    public final void g(int i, int i2, long j, long j2) {
        qc qcVar = this.a.d;
        bk5 bk5Var = this.d;
        boolean z = this.e;
        if (bk5Var.j && bk5Var.g) {
            bk5Var.m = bk5Var.c;
            bk5Var.j = false;
        } else if (bk5Var.h || bk5Var.g) {
            if (z && bk5Var.i) {
                bk5Var.a(i + ((int) (j - bk5Var.b)));
            }
            bk5Var.k = bk5Var.b;
            bk5Var.l = bk5Var.e;
            bk5Var.m = bk5Var.c;
            bk5Var.i = true;
        }
        if (!this.e) {
            hu4 hu4Var = this.g;
            hu4Var.d(i2);
            hu4 hu4Var2 = this.h;
            hu4Var2.d(i2);
            hu4 hu4Var3 = this.i;
            hu4Var3.d(i2);
            if (hu4Var.e && hu4Var2.e && hu4Var3.e) {
                String str = this.b;
                int i3 = hu4Var.c;
                byte[] bArr = new byte[hu4Var2.c + i3 + hu4Var3.c];
                System.arraycopy((byte[]) hu4Var.f, 0, bArr, 0, i3);
                System.arraycopy((byte[]) hu4Var2.f, 0, bArr, hu4Var.c, hu4Var2.c);
                System.arraycopy((byte[]) hu4Var3.f, 0, bArr, hu4Var.c + hu4Var2.c, hu4Var3.c);
                p88 p88VarS = u9f.s((byte[]) hu4Var2.f, 3, hu4Var2.c, null);
                m88 m88Var = p88VarS.b;
                String strA = m88Var != null ? bu2.a(m88Var.a, m88Var.b, m88Var.c, m88Var.d, m88Var.e, m88Var.f) : null;
                e75 e75Var = new e75();
                e75Var.a = str;
                e75Var.n = vy7.l("video/mp2t");
                e75Var.o = vy7.l("video/hevc");
                e75Var.k = strA;
                e75Var.v = p88VarS.f;
                e75Var.w = p88VarS.g;
                e75Var.y = p88VarS.h;
                e75Var.z = p88VarS.i;
                e75Var.G = new tv2(p88VarS.l, p88VarS.m, p88VarS.n, null, p88VarS.d + 8, p88VarS.e + 8);
                e75Var.D = p88VarS.j;
                e75Var.q = p88VarS.k;
                e75Var.H = p88VarS.a + 1;
                e75Var.r = Collections.singletonList(bArr);
                b bVar = new b(e75Var);
                this.c.g(bVar);
                int i4 = bVar.r;
                crf.q(i4 != -1);
                qcVar.I(i4);
                this.e = true;
            }
        }
        hu4 hu4Var4 = this.j;
        boolean zD = hu4Var4.d(i2);
        os8 os8Var = this.n;
        if (zD) {
            os8Var.K((byte[]) hu4Var4.f, u9f.w((byte[]) hu4Var4.f, hu4Var4.c));
            os8Var.N(5);
            qcVar.a(j2, os8Var);
        }
        hu4 hu4Var5 = this.k;
        if (hu4Var5.d(i2)) {
            os8Var.K((byte[]) hu4Var5.f, u9f.w((byte[]) hu4Var5.f, hu4Var5.c));
            os8Var.N(5);
            qcVar.a(j2, os8Var);
        }
    }

    public final void h(byte[] bArr, int i, int i2) {
        bk5 bk5Var = this.d;
        if (bk5Var.f) {
            int i3 = bk5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                bk5Var.g = (bArr[i4] & 128) != 0;
                bk5Var.f = false;
            } else {
                bk5Var.d = (i2 - i) + i3;
            }
        }
        if (!this.e) {
            this.g.a(bArr, i, i2);
            this.h.a(bArr, i, i2);
            this.i.a(bArr, i, i2);
        }
        this.j.a(bArr, i, i2);
        this.k.a(bArr, i, i2);
    }

    public final void i(int i, int i2, long j, long j2) {
        bk5 bk5Var = this.d;
        boolean z = this.e;
        bk5Var.g = false;
        bk5Var.h = false;
        bk5Var.e = j2;
        bk5Var.d = 0;
        bk5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (bk5Var.i && !bk5Var.j) {
                if (z) {
                    bk5Var.a(i);
                }
                bk5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                bk5Var.h = !bk5Var.j;
                bk5Var.j = true;
            }
        }
        boolean z2 = i2 >= 16 && i2 <= 21;
        bk5Var.c = z2;
        bk5Var.f = z2 || i2 <= 9;
        if (!this.e) {
            this.g.g(i2);
            this.h.g(i2);
            this.i.g(i2);
        }
        this.j.g(i2);
        this.k.g(i2);
    }
}
