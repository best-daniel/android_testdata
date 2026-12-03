package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a50 implements o25 {
    public float a;
    public float b;

    public a50(int i) {
        switch (i) {
            case 4:
                float fLog = ((float) Math.log(0.9900000095367432d)) * (-1000.0f);
                this.a = fLog;
                this.b = fLog * 0.1f;
                break;
        }
    }

    public c25 a(float f) {
        double dB = b(f);
        double d = d25.a;
        double d2 = d - 1.0d;
        return new c25(f, (float) (Math.exp((d / d2) * dB) * ((double) (this.a * this.b))), (long) (Math.exp(dB / d2) * 1000.0d));
    }

    public double b(float f) {
        float[] fArr = wm.a;
        return Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) (this.a * this.b)));
    }

    @Override // defpackage.o25
    public float i() {
        return this.b;
    }

    @Override // defpackage.o25
    public float k(float f, long j) {
        return f * ((float) Math.exp(((-this.a) * j) / 1.0E9f));
    }

    @Override // defpackage.o25
    public float m(float f, float f2, long j) {
        float f3 = this.a;
        return hh3.c(1.0f, (float) Math.exp(((-f3) * j) / 1.0E9f), f2 / f3, f);
    }

    @Override // defpackage.o25
    public long p(float f) {
        float fAbs = Math.abs(f);
        float f2 = this.b;
        if (fAbs <= f2) {
            return 0L;
        }
        return (long) ((((float) Math.log(Math.abs(f) / f2)) / this.a) * 1.0E9f);
    }

    @Override // defpackage.o25
    public float q(float f, float f2) {
        return (f2 / this.a) + f;
    }
}
