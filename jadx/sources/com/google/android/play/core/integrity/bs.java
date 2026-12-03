package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import defpackage.a7d;
import defpackage.anf;
import defpackage.m6d;
import defpackage.n6d;
import defpackage.o6d;
import defpackage.p6d;
import defpackage.w6d;
import defpackage.y5d;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class bs {
    final y5d a;
    private final w6d b;
    private final String c;
    private final TaskCompletionSource d;
    private final ay e;
    private final t f;

    public bs(Context context, w6d w6dVar, ay ayVar, t tVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.d = taskCompletionSource;
        this.c = context.getPackageName();
        this.b = w6dVar;
        this.e = ayVar;
        this.f = tVar;
        y5d y5dVar = new y5d(context, w6dVar, "ExpressIntegrityService", bt.a, new a7d() { // from class: com.google.android.play.core.integrity.bi
            @Override // defpackage.a7d
            public final Object a(IBinder iBinder) {
                int i = o6d.i;
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
                return iInterfaceQueryLocalInterface instanceof p6d ? (p6d) iInterfaceQueryLocalInterface : new n6d(iBinder, "com.google.android.play.core.integrity.protocol.IExpressIntegrityService", 0);
            }
        });
        this.a = y5dVar;
        y5dVar.a().post(new bj(this, taskCompletionSource, context));
    }

    public static Bundle a(bs bsVar, StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest, long j, long j2, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", bsVar.c);
        bundle.putLong("cloud.prj", j);
        bundle.putString("nonce", standardIntegrityTokenRequest.requestHash());
        bundle.putLong("warm.up.sid", j2);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 6);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", i);
        bundle.putIntegerArrayList("request.verdict.opt.out", new ArrayList<>(standardIntegrityTokenRequest.verdictOptOut()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new m6d(5, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(anf.b(arrayList)));
        return bundle;
    }

    public static Bundle b(bs bsVar, long j, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", bsVar.c);
        bundle.putLong("cloud.prj", j);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 6);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", i);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new m6d(4, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(anf.b(arrayList)));
        return bundle;
    }

    public static /* bridge */ /* synthetic */ boolean l(bs bsVar, int i) {
        TaskCompletionSource taskCompletionSource = bsVar.d;
        if (taskCompletionSource.getTask().isSuccessful()) {
            return ((Integer) taskCompletionSource.getTask().getResult()).intValue() < (i == 0 ? 83420000 : 83830000);
        }
        return false;
    }

    public static /* bridge */ /* synthetic */ boolean m(bs bsVar) {
        TaskCompletionSource taskCompletionSource = bsVar.d;
        return taskCompletionSource.getTask().isSuccessful() && ((Integer) taskCompletionSource.getTask().getResult()).intValue() == 0;
    }

    public final Task c(Activity activity, Bundle bundle) {
        int i = bundle.getInt("dialog.intent.type");
        this.b.c("requestAndShowDialog(%s)", Integer.valueOf(i));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.a.c(new bm(this, taskCompletionSource, bundle, activity, taskCompletionSource, i), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task d(StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest, long j, long j2, int i) {
        this.b.c("requestExpressIntegrityToken(%s)", Long.valueOf(j2));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.a.c(new bl(this, taskCompletionSource, i, standardIntegrityTokenRequest, j, j2, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task e(StandardIntegrityManager.StandardIntegrityDialogRequest standardIntegrityDialogRequest) {
        if (!standardIntegrityDialogRequest.standardIntegrityResponse().b(standardIntegrityDialogRequest.typeCode())) {
            return Tasks.forResult(0);
        }
        standardIntegrityDialogRequest.standardIntegrityResponse().a(true);
        Activity activity = standardIntegrityDialogRequest.activity();
        Bundle bundle = new Bundle();
        bundle.putInt("dialog.intent.type", standardIntegrityDialogRequest.typeCode());
        bundle.putString("package.name", this.c);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 6);
        bundle.putInt("playcore.integrity.version.patch", 0);
        StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse standardIntegrityResponse = standardIntegrityDialogRequest.standardIntegrityResponse();
        if (standardIntegrityResponse instanceof StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse.TokenResponse) {
            StandardIntegrityManager.StandardIntegrityToken token = ((StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse.TokenResponse) standardIntegrityResponse).getToken();
            if (token instanceof bw) {
                bundle.putLong("request.token.sid", ((bw) token).a());
            }
        }
        StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse standardIntegrityResponse2 = standardIntegrityDialogRequest.standardIntegrityResponse();
        if (standardIntegrityResponse2 instanceof StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse.ExceptionDetails) {
            bundle.putInt("error.to.remediate", ((StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse.ExceptionDetails) standardIntegrityResponse2).getException().getErrorCode());
        }
        return c(activity, bundle);
    }

    public final Task f(long j, int i) {
        this.b.c("warmUpIntegrityToken(%s)", Long.valueOf(j));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.a.c(new bk(this, taskCompletionSource, i, j, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}
