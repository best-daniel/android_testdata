package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bx9 {
    public static final nf4 a = new nf4(0, new gd8(19));
    public static final dx9 b;
    public static final dx9 c;

    static {
        long j = qv2.j;
        b = new dx9(Float.NaN, j, true);
        c = new dx9(Float.NaN, j, false);
    }

    public static dx9 a(float f, int i, long j, boolean z) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            f = Float.NaN;
        }
        if ((i & 4) != 0) {
            j = qv2.j;
        }
        if (ja4.b(f, Float.NaN) && ngc.a(j, qv2.j)) {
            return z ? b : c;
        }
        return new dx9(f, j, z);
    }
}
