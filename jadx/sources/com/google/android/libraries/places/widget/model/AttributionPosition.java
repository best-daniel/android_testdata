package com.google.android.libraries.places.widget.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.kzd;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class AttributionPosition implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    AttributionPosition EF5;
    public static final /* synthetic */ AttributionPosition[] a = {new AttributionPosition("TOP", 0), new AttributionPosition("BOTTOM", 1)};
    public static final Parcelable.Creator<AttributionPosition> CREATOR = new kzd(24);

    public static AttributionPosition valueOf(String str) {
        return (AttributionPosition) Enum.valueOf(AttributionPosition.class, str);
    }

    public static AttributionPosition[] values() {
        return (AttributionPosition[]) a.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(name());
    }
}
