package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b4 {
    public static final b4 c;
    public static final b4 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (g4.d) {
            d = null;
            c = null;
        } else {
            d = new b4(null, false);
            c = new b4(null, true);
        }
    }

    public b4(Throwable th, boolean z) {
        this.a = z;
        this.b = th;
    }
}
