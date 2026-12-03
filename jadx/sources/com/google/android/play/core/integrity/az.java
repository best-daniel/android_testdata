package com.google.android.play.core.integrity;

import defpackage.h6d;
import defpackage.i6d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class az implements h6d {
    private final i6d a;
    private final i6d b;

    private az(i6d i6dVar, i6d i6dVar2) {
        this.a = i6dVar;
        this.b = i6dVar2;
    }

    public static az c(i6d i6dVar, i6d i6dVar2) {
        return new az(i6dVar, i6dVar2);
    }

    @Override // defpackage.k6d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ay a() {
        return new ay(this.a, this.b);
    }
}
