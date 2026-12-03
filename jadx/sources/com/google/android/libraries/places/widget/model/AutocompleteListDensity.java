package com.google.android.libraries.places.widget.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.p8f;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class AutocompleteListDensity implements Parcelable {
    public static final Parcelable.Creator<AutocompleteListDensity> CREATOR;
    public static final AutocompleteListDensity a;
    public static final /* synthetic */ AutocompleteListDensity[] b;

    /* JADX INFO: Fake field, exist only in values array */
    AutocompleteListDensity EF0;

    static {
        AutocompleteListDensity autocompleteListDensity = new AutocompleteListDensity("TWO_LINE", 0);
        AutocompleteListDensity autocompleteListDensity2 = new AutocompleteListDensity("MULTI_LINE", 1);
        a = autocompleteListDensity2;
        b = new AutocompleteListDensity[]{autocompleteListDensity, autocompleteListDensity2};
        CREATOR = new p8f(12);
    }

    public static AutocompleteListDensity valueOf(String str) {
        return (AutocompleteListDensity) Enum.valueOf(AutocompleteListDensity.class, str);
    }

    public static AutocompleteListDensity[] values() {
        return (AutocompleteListDensity[]) b.clone();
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
