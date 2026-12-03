package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gta {
    public static final ju a = new ju(Float.NaN, Float.NaN);
    public static final xec b = new xec(new foa(6), new foa(7));
    public static final long c;
    public static final rib d;

    static {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.01f)) << 32) | (((long) Float.floatToRawIntBits(0.01f)) & 4294967295L);
        c = jFloatToRawIntBits;
        d = new rib(new nh8(jFloatToRawIntBits), 3);
    }
}
