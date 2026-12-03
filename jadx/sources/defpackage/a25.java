package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a25 {
    public static final List b = kv2.n(new a25(0), new a25(1), new a25(2));
    public final int a;

    public /* synthetic */ a25(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a25) {
            return this.a == ((a25) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return ksb.m(')', this.a, "FlashMode(value=");
    }
}
