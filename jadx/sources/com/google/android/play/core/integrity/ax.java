package com.google.android.play.core.integrity;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import defpackage.v6d;
import defpackage.w6d;
import defpackage.y5d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class ax extends v6d {
    final TaskCompletionSource a;
    final y5d b;
    private final w6d c;
    private final String d;
    private final t e;
    private final Activity f;

    public ax(Context context, t tVar, Activity activity, TaskCompletionSource taskCompletionSource, y5d y5dVar) {
        super("com.google.android.play.core.integrity.protocol.IRequestDialogCallback");
        this.c = new w6d("RequestDialogCallbackImpl");
        this.d = context.getPackageName();
        this.e = tVar;
        this.a = taskCompletionSource;
        this.f = activity;
        this.b = y5dVar;
    }

    @Override // defpackage.v6d
    public final void b(Bundle bundle) {
        y5d y5dVar = this.b;
        TaskCompletionSource taskCompletionSource = this.a;
        y5dVar.d(taskCompletionSource);
        String str = this.d;
        w6d w6dVar = this.c;
        w6dVar.c("onRequestDialog(%s)", str);
        ApiException apiExceptionA = this.e.a(bundle);
        if (apiExceptionA != null) {
            taskCompletionSource.trySetException(apiExceptionA);
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("dialog.intent");
        if (pendingIntent == null) {
            Object[] objArr = {str};
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", w6d.e(w6dVar.a, "onRequestDialog(%s): got null dialog intent", objArr));
            }
            taskCompletionSource.trySetResult(0);
            return;
        }
        Activity activity = this.f;
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", pendingIntent);
        intent.setFlags(536870912);
        intent.putExtra("result_receiver", new aw(this, y5dVar.a()));
        w6dVar.a("Starting dialog intent...", new Object[0]);
        activity.startActivityForResult(intent, 0);
    }
}
