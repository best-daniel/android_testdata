package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.dmd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iD = dmd.D(parcel);
        PinConfig.Glyph glyph = null;
        int iW = 0;
        int iW2 = 0;
        while (parcel.dataPosition() < iD) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 2) {
                iW = dmd.w(parcel, i);
            } else if (c == 3) {
                iW2 = dmd.w(parcel, i);
            } else if (c != 4) {
                dmd.B(parcel, i);
            } else {
                glyph = (PinConfig.Glyph) dmd.h(parcel, i, PinConfig.Glyph.CREATOR);
            }
        }
        dmd.n(parcel, iD);
        return new PinConfig(iW, iW2, glyph);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new PinConfig[i];
    }
}
