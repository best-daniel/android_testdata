package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class goe {
    public static final goe b;
    public static final goe c;
    public final Throwable a;

    static {
        if (qhf.d) {
            c = null;
            b = null;
        } else {
            c = new goe(null);
            b = new goe(null);
        }
    }

    public goe(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
