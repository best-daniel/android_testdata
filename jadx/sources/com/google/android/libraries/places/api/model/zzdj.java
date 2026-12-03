package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzdj extends zzi {
    public static final Parcelable.Creator<zzdj> CREATOR = new y(3);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        String str2 = this.a;
        if (str2 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str2);
        }
        String str3 = this.b;
        if (str3 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str3);
        }
        String str4 = this.c;
        if (str4 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str4);
        }
        String str5 = this.d;
        if (str5 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str5);
        }
        int i2 = this.e;
        if (i2 == 0) {
            parcel.writeInt(1);
            return;
        }
        parcel.writeInt(0);
        if (i2 == 1) {
            str = "CONTAINMENT_UNSPECIFIED";
        } else if (i2 == 2) {
            str = "WITHIN";
        } else if (i2 == 3) {
            str = "OUTSKIRTS";
        } else {
            if (i2 != 4) {
                throw null;
            }
            str = "NEAR";
        }
        parcel.writeString(str);
    }
}
