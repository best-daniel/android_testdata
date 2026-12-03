package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.q6d;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
class bn extends q6d {
    final TaskCompletionSource a;
    final /* synthetic */ bs b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(bs bsVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        Objects.requireNonNull(bsVar);
        this.b = bsVar;
        this.a = taskCompletionSource;
    }

    @Override // defpackage.q6d
    public final void b(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // defpackage.q6d
    public void c(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // defpackage.q6d
    public final void d(Bundle bundle) {
        this.b.a.d(this.a);
    }

    @Override // defpackage.q6d
    public void e(Bundle bundle) {
        this.b.a.d(this.a);
    }
}
