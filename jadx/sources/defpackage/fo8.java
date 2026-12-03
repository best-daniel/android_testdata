package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fo8 {
    public final int a;

    public /* synthetic */ fo8(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fo8) {
            return this.a == ((fo8) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return oe9.j(this.a, "Output-");
    }
}
