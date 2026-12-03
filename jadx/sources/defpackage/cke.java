package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cke {
    public static final cke d = new cke();
    public final Runnable a;
    public final Executor b;
    public cke c;

    public cke() {
        this.a = null;
        this.b = null;
    }

    public cke(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
