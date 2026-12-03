package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.dmd;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iD = dmd.D(parcel);
        boolean zP = false;
        boolean zP2 = false;
        boolean zP3 = false;
        String strI = null;
        String strI2 = null;
        String strI3 = null;
        ArrayList arrayListK = null;
        while (parcel.dataPosition() < iD) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    zP = dmd.p(parcel, i);
                    break;
                case 2:
                    strI = dmd.i(parcel, i);
                    break;
                case 3:
                    strI2 = dmd.i(parcel, i);
                    break;
                case 4:
                    zP2 = dmd.p(parcel, i);
                    break;
                case 5:
                    strI3 = dmd.i(parcel, i);
                    break;
                case 6:
                    arrayListK = dmd.k(parcel, i);
                    break;
                case 7:
                    zP3 = dmd.p(parcel, i);
                    break;
                default:
                    dmd.B(parcel, i);
                    break;
            }
        }
        dmd.n(parcel, iD);
        return new BeginSignInRequest.GoogleIdTokenRequestOptions(zP, strI, strI2, zP2, strI3, arrayListK, zP3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new BeginSignInRequest.GoogleIdTokenRequestOptions[i];
    }
}
