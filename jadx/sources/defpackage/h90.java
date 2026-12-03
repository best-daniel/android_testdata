package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h90 {
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(h90.class, "a");
    public volatile long a;

    public final String toString() {
        return String.valueOf(this.a);
    }
}
