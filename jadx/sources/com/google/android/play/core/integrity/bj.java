package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.x6d;
import defpackage.z5d;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class bj extends x6d {
    final /* synthetic */ Context a;
    final /* synthetic */ bs b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj(bs bsVar, TaskCompletionSource taskCompletionSource, Context context) {
        super(taskCompletionSource);
        this.a = context;
        Objects.requireNonNull(bsVar);
        this.b = bsVar;
    }

    @Override // defpackage.x6d
    public final void b() {
        this.b.d.trySetResult(Integer.valueOf(z5d.a(this.a)));
    }
}
