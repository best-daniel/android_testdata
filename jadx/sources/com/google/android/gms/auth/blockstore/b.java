package com.google.android.gms.auth.blockstore;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.dmd;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iD = dmd.D(parcel);
        Bundle bundleD = null;
        ArrayList arrayListM = null;
        while (parcel.dataPosition() < iD) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                bundleD = dmd.d(parcel, i);
            } else if (c != 2) {
                dmd.B(parcel, i);
            } else {
                arrayListM = dmd.m(parcel, i, RetrieveBytesResponse.BlockstoreData.CREATOR);
            }
        }
        dmd.n(parcel, iD);
        return new RetrieveBytesResponse(bundleD, arrayListM);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new RetrieveBytesResponse[i];
    }
}
