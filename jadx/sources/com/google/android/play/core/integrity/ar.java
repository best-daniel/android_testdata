package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import defpackage.a7d;
import defpackage.anf;
import defpackage.m6d;
import defpackage.r6d;
import defpackage.s6d;
import defpackage.t6d;
import defpackage.w6d;
import defpackage.y5d;
import defpackage.z5d;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class ar {
    final y5d a;
    private final w6d b;
    private final String c;
    private final Context d;
    private final ay e;
    private final t f;

    public ar(Context context, w6d w6dVar, ay ayVar, t tVar) {
        this.c = context.getPackageName();
        this.b = w6dVar;
        this.e = ayVar;
        this.f = tVar;
        this.d = context;
        w6d w6dVar2 = z5d.a;
        try {
            if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
                try {
                    if (z5d.b(context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures)) {
                        this.a = new y5d(context, w6dVar, "IntegrityService", as.a, new a7d() { // from class: com.google.android.play.core.integrity.am
                            @Override // defpackage.a7d
                            public final Object a(IBinder iBinder) {
                                int i = s6d.i;
                                if (iBinder == null) {
                                    return null;
                                }
                                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IIntegrityService");
                                return iInterfaceQueryLocalInterface instanceof t6d ? (t6d) iInterfaceQueryLocalInterface : new r6d(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService", 0);
                            }
                        });
                        return;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    w6dVar2.d("Play Store package is not found.", new Object[0]);
                }
            } else {
                w6dVar2.d("Play Store package is disabled.", new Object[0]);
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            w6dVar2.d("Play Store package is not found.", new Object[0]);
        }
        Object[] objArr = new Object[0];
        w6dVar.getClass();
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", w6d.e(w6dVar.a, "Phonesky is not installed.", objArr));
        }
        this.a = null;
    }

    public static Bundle a(ar arVar, byte[] bArr, Long l) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", arVar.c);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 6);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l != null) {
            bundle.putLong("cloud.prj", l.longValue());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new m6d(3, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(anf.b(arrayList)));
        return bundle;
    }

    public final Task b(Activity activity, Bundle bundle) {
        y5d y5dVar = this.a;
        if (y5dVar == null) {
            return Tasks.forException(new IntegrityServiceException(-2, false, null));
        }
        int i = bundle.getInt("dialog.intent.type");
        this.b.c("requestAndShowDialog(%s, %s)", this.c, Integer.valueOf(i));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        y5dVar.c(new ao(this, taskCompletionSource, bundle, activity, taskCompletionSource, i), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task c(IntegrityTokenRequest integrityTokenRequest) {
        if (this.a == null) {
            return Tasks.forException(new IntegrityServiceException(-2, false, null));
        }
        if (z5d.a(this.d) < 82380000) {
            return Tasks.forException(new IntegrityServiceException(-14, false, null));
        }
        try {
            byte[] bArrDecode = Base64.decode(integrityTokenRequest.nonce(), 10);
            Long lCloudProjectNumber = integrityTokenRequest.cloudProjectNumber();
            this.b.c("requestIntegrityToken(%s)", integrityTokenRequest);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.a.c(new an(this, taskCompletionSource, bArrDecode, lCloudProjectNumber, taskCompletionSource, integrityTokenRequest), taskCompletionSource);
            return taskCompletionSource.getTask();
        } catch (IllegalArgumentException e) {
            return Tasks.forException(new IntegrityServiceException(-13, false, e));
        }
    }

    public final Task d(IntegrityDialogRequest integrityDialogRequest) {
        if (!integrityDialogRequest.integrityResponse().c(integrityDialogRequest.typeCode())) {
            return Tasks.forResult(0);
        }
        integrityDialogRequest.integrityResponse().b(true);
        this.b.a("checkAndShowDialog(%s)", Integer.valueOf(integrityDialogRequest.typeCode()));
        Activity activity = integrityDialogRequest.activity();
        Bundle bundle = new Bundle();
        bundle.putInt("dialog.intent.type", integrityDialogRequest.typeCode());
        bundle.putString("package.name", this.c);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 6);
        bundle.putInt("playcore.integrity.version.patch", 0);
        IntegrityDialogRequest.IntegrityResponse integrityResponse = integrityDialogRequest.integrityResponse();
        if (integrityResponse instanceof IntegrityDialogRequest.IntegrityResponse.TokenResponse) {
            IntegrityTokenResponse integrityTokenResponseA = ((IntegrityDialogRequest.IntegrityResponse.TokenResponse) integrityResponse).a();
            if (integrityTokenResponseA instanceof av) {
                bundle.putLong("request.token.sid", ((av) integrityTokenResponseA).a());
            }
        }
        IntegrityDialogRequest.IntegrityResponse integrityResponse2 = integrityDialogRequest.integrityResponse();
        if (integrityResponse2 instanceof IntegrityDialogRequest.IntegrityResponse.ExceptionDetails) {
            bundle.putInt("error.to.remediate", ((IntegrityDialogRequest.IntegrityResponse.ExceptionDetails) integrityResponse2).a().getErrorCode());
        }
        return b(activity, bundle);
    }
}
