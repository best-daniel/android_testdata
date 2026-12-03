package com.google.android.gms.internal.fido;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final Object a;

    public b(Object obj) {
        this.a = obj;
    }

    public final Object a() {
        if (a.b == null) {
            a.b = new zzag();
        }
        synchronized (a.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }
}
