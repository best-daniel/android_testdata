package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class al2 {
    public static final s42 a = new s42(0.32d, 0.85d);
    public static final x21 b = new x21(7);
    public static final List c;

    static {
        Float fValueOf = Float.valueOf(0.0f);
        c = kv2.n(new lr8(fValueOf, fValueOf), new lr8(Float.valueOf(0.13f), Float.valueOf(0.3f)), new lr8(Float.valueOf(0.51f), Float.valueOf(0.78f)), new lr8(Float.valueOf(0.87f), Float.valueOf(1.0f)));
    }

    public static double a(double d) {
        return Math.min(d - 54.0d, d > 600.0d ? 456.0d : 428.0d);
    }

    public static double b(Double d, double d2, boolean z) {
        double dMax = Math.max(28.0d, 8.0d + d2);
        if (d != null) {
            return Math.max(d.doubleValue() + 0.0d, dMax);
        }
        return z ? d2 : dMax;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    public static double c(String str) {
        double d;
        str.getClass();
        switch (str) {
            case "hidden":
                d = -42.0d;
                break;
            case "xlarge":
                d = 24.0d;
                break;
            case "large":
                d = 10.0d;
                break;
            case "small":
                d = -18.0d;
                break;
            default:
                d = 0.0d;
                break;
        }
        return d + 103.0d;
    }
}
