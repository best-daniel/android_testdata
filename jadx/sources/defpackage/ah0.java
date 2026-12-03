package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ah0 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof ah0) {
            return this.a == ((ah0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return ksb.m(')', this.a, "AutoClearFocusBehavior(value=");
    }
}
