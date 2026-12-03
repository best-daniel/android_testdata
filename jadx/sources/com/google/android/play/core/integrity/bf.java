package com.google.android.play.core.integrity;

import defpackage.h6d;
import defpackage.i6d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bf implements h6d {
    private final i6d a;
    private final i6d b;

    private bf(i6d i6dVar, i6d i6dVar2) {
        this.a = i6dVar;
        this.b = i6dVar2;
    }

    public static bf b(i6d i6dVar, i6d i6dVar2) {
        return new bf(i6dVar, i6dVar2);
    }

    @Override // defpackage.k6d
    public final /* bridge */ /* synthetic */ Object a() {
        i6d i6dVar = this.b;
        return new be((bs) this.a.a(), (by) i6dVar.a());
    }
}
