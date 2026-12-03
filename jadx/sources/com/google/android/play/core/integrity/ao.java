package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.l6d;
import defpackage.r6d;
import defpackage.t6d;
import defpackage.x6d;
import defpackage.y5d;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class ao extends x6d {
    final /* synthetic */ Bundle a;
    final /* synthetic */ Activity b;
    final /* synthetic */ TaskCompletionSource c;
    final /* synthetic */ int d;
    final /* synthetic */ ar e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao(ar arVar, TaskCompletionSource taskCompletionSource, Bundle bundle, Activity activity, TaskCompletionSource taskCompletionSource2, int i) {
        super(taskCompletionSource);
        this.a = bundle;
        this.b = activity;
        this.c = taskCompletionSource2;
        this.d = i;
        Objects.requireNonNull(arVar);
        this.e = arVar;
    }

    @Override // defpackage.x6d
    public final void b() {
        try {
            ar arVar = this.e;
            y5d y5dVar = arVar.a;
            t6d t6dVar = (t6d) y5dVar.n;
            Bundle bundle = this.a;
            ax axVarA = arVar.e.a(this.b, this.c, y5dVar);
            r6d r6dVar = (r6d) t6dVar;
            r6dVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(r6dVar.c);
            int i = l6d.a;
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(axVarA);
            r6dVar.b(parcelObtain, 3);
        } catch (RemoteException e) {
            this.e.b.b(e, "requestAndShowDialog(%s)", Integer.valueOf(this.d));
            this.c.trySetException(new IntegrityServiceException(-100, false, e));
        }
    }
}
