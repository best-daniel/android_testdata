package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class ic3 implements jqa {
    public final long a;
    public final long b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;
    public final boolean g;
    public final boolean h;

    public ic3(long j, long j2, int i, int i2, boolean z, boolean z2) {
        this.a = j;
        this.b = j2;
        this.c = i2 == -1 ? 1 : i2;
        this.e = i;
        this.g = z;
        this.h = z2;
        if (j == -1) {
            this.d = -1L;
            this.f = -9223372036854775807L;
        } else {
            long j3 = j - j2;
            this.d = j3;
            this.f = (Math.max(0L, j3) * 8000000) / ((long) i);
        }
    }

    @Override // defpackage.jqa
    public final boolean b() {
        return this.d != -1 || this.g;
    }

    @Override // defpackage.jqa
    public final boolean d() {
        return this.h;
    }

    @Override // defpackage.jqa
    public iqa e(long j) {
        long j2 = this.d;
        long j3 = this.b;
        if (j2 == -1 && !this.g) {
            lqa lqaVar = new lqa(0L, j3);
            return new iqa(lqaVar, lqaVar);
        }
        int i = this.e;
        long j4 = this.c;
        long jMin = (((((long) i) * j) / 8000000) / j4) * j4;
        if (j2 != -1) {
            jMin = Math.min(jMin, j2 - j4);
        }
        long jMax = Math.max(jMin, 0L) + j3;
        long jMax2 = (Math.max(0L, jMax - j3) * 8000000) / ((long) i);
        lqa lqaVar2 = new lqa(jMax2, jMax);
        if (j2 != -1 && jMax2 < j) {
            long j5 = jMax + j4;
            if (j5 < this.a) {
                return new iqa(lqaVar2, new lqa((Math.max(0L, j5 - j3) * 8000000) / ((long) i), j5));
            }
        }
        return new iqa(lqaVar2, lqaVar2);
    }

    @Override // defpackage.jqa
    public long g() {
        return this.f;
    }
}
