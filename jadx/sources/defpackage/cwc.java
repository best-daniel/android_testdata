package defpackage;

import androidx.media3.common.ParserException;
import androidx.media3.common.b;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cwc implements bwc {
    public final kw4 a;
    public final ibc b;
    public final sv2 c;
    public final b d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public cwc(kw4 kw4Var, ibc ibcVar, sv2 sv2Var, String str, int i) throws ParserException {
        this.a = kw4Var;
        this.b = ibcVar;
        this.c = sv2Var;
        int i2 = sv2Var.a;
        int i3 = sv2Var.b;
        int i4 = (sv2Var.d * i2) / 8;
        int i5 = sv2Var.c;
        if (i5 != i4) {
            throw ParserException.a(null, "Expected block size: " + i4 + "; got: " + i5);
        }
        int i6 = i3 * i4;
        int i7 = i6 * 8;
        int iMax = Math.max(i4, i6 / 10);
        this.e = iMax;
        e75 e75Var = new e75();
        e75Var.n = vy7.l("audio/wav");
        e75Var.o = vy7.l(str);
        e75Var.i = i7;
        e75Var.j = i7;
        e75Var.p = iMax;
        e75Var.I = i2;
        int i8 = sv2Var.f;
        e75Var.J = i8 == 0 ? -1 : i8 << 2;
        e75Var.K = i3;
        e75Var.L = i;
        this.d = new b(e75Var);
    }

    @Override // defpackage.bwc
    public final void a(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // defpackage.bwc
    public final boolean b(jw4 jw4Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int iC = this.b.c(jw4Var, (int) Math.min(i2 - i, j2), true);
            if (iC == -1) {
                j2 = 0;
            } else {
                this.g += iC;
                j2 -= (long) iC;
            }
        }
        sv2 sv2Var = this.c;
        int i3 = sv2Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = sv2Var.b;
            String str = mmc.a;
            long jP = j3 + mmc.P(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.a(jP, 1, i5, i6, null);
            this.h += (long) i4;
            this.g = i6;
        }
        return j2 <= 0;
    }

    @Override // defpackage.bwc
    public final void c(int i, long j) {
        ewc ewcVar = new ewc(this.c, 1, i, j);
        this.a.y(ewcVar);
        b bVar = this.d;
        ibc ibcVar = this.b;
        ibcVar.g(bVar);
        ibcVar.d(ewcVar.e);
    }
}
