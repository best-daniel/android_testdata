package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.l6d;
import defpackage.n6d;
import defpackage.p6d;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class bl extends br {
    final /* synthetic */ int a;
    final /* synthetic */ StandardIntegrityManager.StandardIntegrityTokenRequest b;
    final /* synthetic */ long c;
    final /* synthetic */ long d;
    final /* synthetic */ TaskCompletionSource e;
    final /* synthetic */ bs f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl(bs bsVar, TaskCompletionSource taskCompletionSource, int i, StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest, long j, long j2, TaskCompletionSource taskCompletionSource2) {
        super(bsVar, taskCompletionSource);
        this.a = i;
        this.b = standardIntegrityTokenRequest;
        this.c = j;
        this.d = j2;
        this.e = taskCompletionSource2;
        Objects.requireNonNull(bsVar);
        this.f = bsVar;
    }

    @Override // defpackage.x6d
    public final void b() {
        bs bsVar = this.f;
        if (bs.m(bsVar)) {
            a(new StandardIntegrityException(-2, false, null));
            return;
        }
        int i = this.a;
        if (bs.l(bsVar, i)) {
            a(new StandardIntegrityException(-14, false, null));
            return;
        }
        try {
            p6d p6dVar = (p6d) bsVar.a.n;
            StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest = this.b;
            long j = this.c;
            Bundle bundleA = bs.a(bsVar, standardIntegrityTokenRequest, j, this.d, i);
            bp bpVar = new bp(bsVar, this.e, j);
            n6d n6dVar = (n6d) p6dVar;
            n6dVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(n6dVar.c);
            int i2 = l6d.a;
            parcelObtain.writeInt(1);
            bundleA.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(bpVar);
            n6dVar.b(parcelObtain, 3);
        } catch (RemoteException e) {
            bs bsVar2 = this.f;
            StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest2 = this.b;
            bsVar2.b.b(e, "requestExpressIntegrityToken(%s, %s, %s)", standardIntegrityTokenRequest2.requestHash(), standardIntegrityTokenRequest2.verdictOptOut(), Long.valueOf(this.c));
            this.e.trySetException(new StandardIntegrityException(-100, false, e));
        }
    }
}
