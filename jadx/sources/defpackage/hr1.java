package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hr1 {
    public final l5c a;
    public final p24 b;
    public final float c;

    public hr1(l5c l5cVar, p24 p24Var, float f) {
        l5cVar.getClass();
        p24Var.getClass();
        this.a = l5cVar;
        this.b = p24Var;
        this.c = f;
    }

    public static /* synthetic */ f5c c(hr1 hr1Var, String str, double d, long j, int i) {
        if ((i & 8) != 0) {
            j = yv0.y();
        }
        return hr1Var.b(str, d, 400.0d, j);
    }

    public final void a(pc4 pc4Var, f5c f5cVar, double d, double d2) {
        f5cVar.getClass();
        double d3 = this.c;
        long j = f5cVar.c;
        caf.c(pc4Var, f5cVar, (((long) Float.floatToRawIntBits((float) ((d2 * d3) - ((double) (((int) (j & 4294967295L)) / 2.0f))))) & 4294967295L) | (Float.floatToRawIntBits((float) ((d * d3) - ((double) (((int) (j >> 32)) / 2.0f)))) << 32));
    }

    public final f5c b(String str, double d, double d2, long j) {
        str.getClass();
        su suVar = new su(str);
        tz8 tz8Var = tz8.a;
        double d3 = 1.2d * d;
        double d4 = this.c;
        p24 p24Var = this.b;
        return l5c.b(this.a, suVar, new i6c(j, paf.d(((d * d4) / ((double) p24Var.c())) / ((double) p24Var.d0())), tz8.f(null, Double.valueOf(d2)), tz8.b(), null, paf.e(0), null, 0, paf.d(((d4 * d3) / ((double) p24Var.c())) / ((double) p24Var.d0())), new w19(), tz8.d(d, d3), 0, 15073112), 3, false, 1, 0L, null, null, null, 2016);
    }

    public final double d(f5c f5cVar) {
        return ((double) ((int) (f5cVar.c >> 32))) / ((double) this.c);
    }
}
