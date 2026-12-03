package com.google.common.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final a b = new a(new AbstractFuture$Failure$1("Failure occurred while trying to finish a future."));
    public final Throwable a;

    public a(Throwable th) {
        th.getClass();
        this.a = th;
    }
}
