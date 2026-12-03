package defpackage;

import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gae {
    public final Random a = new Random();
    public final long b = 120000000000L;
    public long c = 1000000000;

    public final long a() {
        long j = this.c;
        double d = j;
        this.c = Math.min((long) (1.6d * d), this.b);
        double d2 = 0.2d * d;
        double d3 = d * (-0.2d);
        crf.f(d2 >= d3);
        return j + ((long) ((this.a.nextDouble() * (d2 - d3)) + d3));
    }
}
