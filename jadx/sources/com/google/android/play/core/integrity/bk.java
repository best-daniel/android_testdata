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
final class bk extends br {
    final /* synthetic */ int a;
    final /* synthetic */ long b;
    final /* synthetic */ TaskCompletionSource c;
    final /* synthetic */ bs d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(bs bsVar, TaskCompletionSource taskCompletionSource, int i, long j, TaskCompletionSource taskCompletionSource2) {
        super(bsVar, taskCompletionSource);
        this.a = i;
        this.b = j;
        this.c = taskCompletionSource2;
        Objects.requireNonNull(bsVar);
        this.d = bsVar;
    }

    @Override // defpackage.x6d
    public final void b() {
        bs bsVar = this.d;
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
            Bundle bundleB = bs.b(bsVar, this.b, i);
            bq bqVar = new bq(bsVar, this.c);
            n6d n6dVar = (n6d) p6dVar;
            n6dVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(n6dVar.c);
            int i2 = l6d.a;
            parcelObtain.writeInt(1);
            bundleB.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(bqVar);
            n6dVar.b(parcelObtain, 2);
        } catch (RemoteException e) {
            this.d.b.b(e, "warmUpIntegrityToken(%s)", Long.valueOf(this.b));
            this.c.trySetException(new StandardIntegrityException(-100, false, e));
        }
    }
}
