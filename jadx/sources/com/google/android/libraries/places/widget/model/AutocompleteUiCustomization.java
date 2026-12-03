package com.google.android.libraries.places.widget.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.p8f;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class AutocompleteUiCustomization implements Parcelable {
    public static final Parcelable.Creator<AutocompleteUiCustomization> CREATOR = new p8f(17);
    public final AutocompleteListDensity a;
    public final String b;
    public final AutocompleteUiIcon c;
    public final String d;
    public final Integer e;

    public /* synthetic */ AutocompleteUiCustomization(AutocompleteListDensity autocompleteListDensity, String str, AutocompleteUiIcon autocompleteUiIcon, String str2, Integer num) {
        this.a = autocompleteListDensity;
        this.b = str;
        this.c = autocompleteUiIcon;
        this.d = str2;
        this.e = num;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AutocompleteUiCustomization)) {
            return false;
        }
        AutocompleteListDensity autocompleteListDensity = this.a;
        String strName = autocompleteListDensity != null ? autocompleteListDensity.name() : null;
        AutocompleteUiCustomization autocompleteUiCustomization = (AutocompleteUiCustomization) obj;
        AutocompleteListDensity autocompleteListDensity2 = autocompleteUiCustomization.a;
        if (rg6.d(strName, autocompleteListDensity2 != null ? autocompleteListDensity2.name() : null) && rg6.d(this.b, autocompleteUiCustomization.b)) {
            AutocompleteUiIcon autocompleteUiIcon = this.c;
            Integer numValueOf = autocompleteUiIcon != null ? Integer.valueOf(autocompleteUiIcon.a) : null;
            AutocompleteUiIcon autocompleteUiIcon2 = autocompleteUiCustomization.c;
            if (rg6.d(numValueOf, autocompleteUiIcon2 != null ? Integer.valueOf(autocompleteUiIcon2.a) : null) && rg6.d(this.d, autocompleteUiCustomization.d) && rg6.d(this.e, autocompleteUiCustomization.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String strName;
        AutocompleteListDensity autocompleteListDensity = this.a;
        int iHashCode = (autocompleteListDensity == null || (strName = autocompleteListDensity.name()) == null) ? 0 : strName.hashCode();
        String str = this.b;
        int iHashCode2 = str != null ? str.hashCode() : 0;
        int i = iHashCode * 31;
        AutocompleteUiIcon autocompleteUiIcon = this.c;
        int iHashCode3 = (((i + iHashCode2) * 31) + (autocompleteUiIcon != null ? Integer.hashCode(autocompleteUiIcon.a) : 0)) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.e;
        return iHashCode4 + (num != null ? Integer.hashCode(num.intValue()) : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        AutocompleteListDensity autocompleteListDensity = this.a;
        if (autocompleteListDensity == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            autocompleteListDensity.writeToParcel(parcel, i);
        }
        parcel.writeString(this.b);
        AutocompleteUiIcon autocompleteUiIcon = this.c;
        if (autocompleteUiIcon == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(autocompleteUiIcon.a);
        }
        parcel.writeString(this.d);
        Integer num = this.e;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
    }
}
