package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.k6d;
import defpackage.y5d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class ay {
    private final k6d a;
    private final k6d b;

    public ay(k6d k6dVar, k6d k6dVar2) {
        this.a = k6dVar;
        this.b = k6dVar2;
    }

    public final ax a(Activity activity, TaskCompletionSource taskCompletionSource, y5d y5dVar) {
        Context context = (Context) this.a.a();
        context.getClass();
        t tVar = (t) this.b.a();
        tVar.getClass();
        activity.getClass();
        y5dVar.getClass();
        return new ax(context, tVar, activity, taskCompletionSource, y5dVar);
    }
}
