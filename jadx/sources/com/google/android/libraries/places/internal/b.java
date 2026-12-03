package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.widget.model.AutocompleteUiCustomization;
import defpackage.b66;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return new zzsa((zzto) parcel.readParcelable(zzse.class.getClassLoader()), (LatLng) parcel.readParcelable(zzse.class.getClassLoader()), parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, (LocationBias) parcel.readParcelable(zzse.class.getClassLoader()), (LocationRestriction) parcel.readParcelable(zzse.class.getClassLoader()), b66.q(parcel.readArrayList(String.class.getClassLoader())), b66.q(parcel.readArrayList(String.class.getClassLoader())), parcel.readInt() == 0 ? parcel.readString() : null, (AutocompleteUiCustomization) parcel.readParcelable(zzse.class.getClassLoader()), parcel.readInt() == 1, (AutocompleteSessionToken) parcel.readParcelable(zzse.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzsa[i];
    }
}
