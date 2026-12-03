package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ake {
    public static final ake c;
    public static final ake d;
    public final boolean a;
    public final Throwable b;

    static {
        if (pke.f) {
            d = null;
            c = null;
        } else {
            d = new ake(null, false);
            c = new ake(null, true);
        }
    }

    public ake(Throwable th, boolean z) {
        this.a = z;
        this.b = th;
    }
}
