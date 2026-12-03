package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.e7d;
import defpackage.u1f;
import defpackage.unf;
import defpackage.wf;
import defpackage.wff;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends e7d {
    public final wf b;
    public final TaskCompletionSource c;
    public final /* synthetic */ u1f d;

    public c(u1f u1fVar, TaskCompletionSource taskCompletionSource) {
        wf wfVar = new wf("OnRequestInstallCallback", 5);
        this.d = u1fVar;
        super(8);
        attachInterface(this, "com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
        this.b = wfVar;
        this.c = taskCompletionSource;
    }

    public final void o(Bundle bundle) {
        unf unfVar = this.d.a;
        int i = 0;
        if (unfVar != null) {
            TaskCompletionSource taskCompletionSource = this.c;
            synchronized (unfVar.f) {
                unfVar.e.remove(taskCompletionSource);
            }
            unfVar.a().post(new wff(unfVar, i));
        }
        this.b.a("onGetLaunchReviewFlowInfo", new Object[0]);
        this.c.trySetResult(new zza((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
