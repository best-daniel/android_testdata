package com.google.android.libraries.places.widget.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.snf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class MediaSize implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    MediaSize EF5;
    public static final /* synthetic */ MediaSize[] a = {new MediaSize("SMALL", 0), new MediaSize("MEDIUM", 1), new MediaSize("LARGE", 2)};
    public static final Parcelable.Creator<MediaSize> CREATOR = new snf(5);

    public static MediaSize valueOf(String str) {
        return (MediaSize) Enum.valueOf(MediaSize.class, str);
    }

    public static MediaSize[] values() {
        return (MediaSize[]) a.clone();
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
