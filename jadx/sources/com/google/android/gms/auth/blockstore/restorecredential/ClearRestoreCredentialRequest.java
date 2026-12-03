package com.google.android.gms.auth.blockstore.restorecredential;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.aof;
import defpackage.tmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ClearRestoreCredentialRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ClearRestoreCredentialRequest> CREATOR = new aof(5);
    public final Bundle a;

    public ClearRestoreCredentialRequest(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iS = tmd.s(parcel, 20293);
        tmd.b(parcel, 1, this.a);
        tmd.t(parcel, iS);
    }
}
