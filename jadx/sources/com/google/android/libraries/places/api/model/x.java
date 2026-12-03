package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class x implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return new zzdb((Place.BooleanPlaceAttributeValue) parcel.readParcelable(AccessibilityOptions.class.getClassLoader()), (Place.BooleanPlaceAttributeValue) parcel.readParcelable(AccessibilityOptions.class.getClassLoader()), (Place.BooleanPlaceAttributeValue) parcel.readParcelable(AccessibilityOptions.class.getClassLoader()), (Place.BooleanPlaceAttributeValue) parcel.readParcelable(AccessibilityOptions.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzdb[i];
    }
}
