package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i2 {
    public static final i2 c;
    public static final i2 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (s2.d) {
            d = null;
            c = null;
        } else {
            d = new i2(null, false);
            c = new i2(null, true);
        }
    }

    public i2(Throwable th, boolean z) {
        this.a = z;
        this.b = th;
    }
}
