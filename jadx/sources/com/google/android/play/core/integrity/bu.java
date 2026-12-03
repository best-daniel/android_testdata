package com.google.android.play.core.integrity;

import android.content.Context;
import defpackage.h6d;
import defpackage.i6d;
import defpackage.w6d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bu implements h6d {
    private final i6d a;
    private final i6d b;
    private final i6d c;

    private bu(i6d i6dVar, i6d i6dVar2, i6d i6dVar3, i6d i6dVar4) {
        this.a = i6dVar;
        this.b = i6dVar2;
        this.c = i6dVar3;
    }

    public static bu b(i6d i6dVar, i6d i6dVar2, i6d i6dVar3, i6d i6dVar4) {
        return new bu(i6dVar, i6dVar2, i6dVar3, i6dVar4);
    }

    @Override // defpackage.k6d
    public final /* bridge */ /* synthetic */ Object a() {
        return new bs((Context) this.a.a(), (w6d) this.b.a(), ((az) this.c).a(), new s());
    }
}
