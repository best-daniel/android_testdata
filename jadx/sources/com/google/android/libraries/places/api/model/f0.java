package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return new zzgv((LatLng) parcel.readParcelable(RoutingParameters.class.getClassLoader()), (RoutingParameters.TravelMode) parcel.readParcelable(RoutingParameters.class.getClassLoader()), (RouteModifiers) parcel.readParcelable(RoutingParameters.class.getClassLoader()), (RoutingParameters.RoutingPreference) parcel.readParcelable(RoutingParameters.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzgv[i];
    }
}
