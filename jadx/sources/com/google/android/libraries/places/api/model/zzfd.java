package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzfd extends zzav {
    public static final Parcelable.Creator<zzfd> CREATOR = new y(25);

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
        parcel.writeList(this.e);
        int i2 = this.f;
        if (i2 == 0) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            switch (i2) {
                case 1:
                    str = "NEAR";
                    break;
                case 2:
                    str = "WITHIN";
                    break;
                case 3:
                    str = "BESIDE";
                    break;
                case 4:
                    str = "ACROSS_THE_ROAD";
                    break;
                case 5:
                    str = "DOWN_THE_ROAD";
                    break;
                case 6:
                    str = "AROUND_THE_CORNER";
                    break;
                case 7:
                    str = "BEHIND";
                    break;
                default:
                    throw null;
            }
            parcel.writeString(str);
        }
        Double d = this.g;
        if (d == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeDouble(d.doubleValue());
        }
        Double d2 = this.X;
        if (d2 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeDouble(d2.doubleValue());
        }
    }
}
