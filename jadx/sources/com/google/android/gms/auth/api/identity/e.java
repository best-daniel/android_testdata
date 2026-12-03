package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.dmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iD = dmd.D(parcel);
        byte[] bArrE = null;
        boolean zP = false;
        String strI = null;
        while (parcel.dataPosition() < iD) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                zP = dmd.p(parcel, i);
            } else if (c == 2) {
                bArrE = dmd.e(parcel, i);
            } else if (c != 3) {
                dmd.B(parcel, i);
            } else {
                strI = dmd.i(parcel, i);
            }
        }
        dmd.n(parcel, iD);
        return new BeginSignInRequest.PasskeysRequestOptions(strI, zP, bArrE);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new BeginSignInRequest.PasskeysRequestOptions[i];
    }
}
