package com.google.android.play.core.integrity;

import defpackage.h6d;
import defpackage.i6d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bz implements h6d {
    private final i6d a;

    private bz(i6d i6dVar) {
        this.a = i6dVar;
    }

    public static bz b(i6d i6dVar) {
        return new bz(i6dVar);
    }

    @Override // defpackage.k6d
    public final /* bridge */ /* synthetic */ Object a() {
        return new by((bs) this.a.a());
    }
}
