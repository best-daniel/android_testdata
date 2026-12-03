package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i74 implements k74 {
    public final int a;

    public /* synthetic */ i74(int i) {
        this.a = i;
    }

    public static void a(int i) {
        if (i > 0) {
            return;
        }
        oq3.n("px must be > 0.");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i74) {
            return this.a == ((i74) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return qq6.f(this.a, "Pixels(px=", ")");
    }
}
