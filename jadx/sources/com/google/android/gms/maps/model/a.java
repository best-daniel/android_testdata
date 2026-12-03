package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.dh8;
import defpackage.dmd;
import defpackage.yn7;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iD = dmd.D(parcel);
        int iW = 0;
        int iW2 = 0;
        String strI = null;
        IBinder iBinderV = null;
        while (parcel.dataPosition() < iD) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 2) {
                strI = dmd.i(parcel, i);
            } else if (c == 3) {
                iBinderV = dmd.v(parcel, i);
            } else if (c == 4) {
                iW = dmd.w(parcel, i);
            } else if (c != 5) {
                dmd.B(parcel, i);
            } else {
                iW2 = dmd.w(parcel, i);
            }
        }
        dmd.n(parcel, iD);
        PinConfig.Glyph glyph = new PinConfig.Glyph();
        glyph.c = -5041134;
        glyph.d = -16777216;
        glyph.a = strI;
        glyph.b = iBinderV != null ? new yn7(dh8.o(iBinderV)) : null;
        glyph.c = iW;
        glyph.d = iW2;
        return glyph;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new PinConfig.Glyph[i];
    }
}
