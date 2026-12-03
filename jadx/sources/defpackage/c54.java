package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c54 {
    public int c;
    public long d;
    public float e;
    public int f;
    public long g;
    public long h;
    public b54 j;
    public final Object a = new Object();
    public ArrayList b = new ArrayList();
    public long i = -1;

    public final void a(float f, long j) {
        this.b.add(Float.valueOf(f));
        if (this.b.size() > 256) {
            ArrayList arrayList = this.b;
            arrayList.subList(0, arrayList.size() - 256).clear();
        }
        this.c++;
        this.d = j;
        this.h++;
    }

    public final void b(short[] sArr, int i, int i2) {
        float fSqrt;
        if (i <= 0) {
            return;
        }
        if (i <= 0) {
            fSqrt = 0.0f;
        } else {
            double d = 0.0d;
            for (int i3 = 0; i3 < i; i3++) {
                double d2 = ((double) sArr[i3]) / 32768.0d;
                d += d2 * d2;
            }
            fSqrt = (float) Math.sqrt(d / ((double) i));
        }
        int iMax = Math.max(1, (int) (((double) i2) * 0.05d));
        long jNanoTime = System.nanoTime();
        synchronized (this.a) {
            this.e = Math.max(this.e, fSqrt);
            this.f += i;
            while (true) {
                int i4 = this.f;
                if (i4 >= iMax) {
                    this.f = i4 - iMax;
                    float f = this.e;
                    a(f <= 0.0f ? 0.0f : pj1.c(((((float) Math.log10(f)) * 20.0f) - (-45.0f)) / 35.0f, 0.0f, 1.0f), jNanoTime);
                    this.e = 0.0f;
                }
            }
        }
    }
}
