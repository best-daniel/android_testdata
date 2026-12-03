package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.b66;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzsa extends zzry {
    public static final Parcelable.Creator<zzsa> CREATOR = new b();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeParcelable(this.b, i);
        String str = this.c;
        if (str == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str);
        }
        String str2 = this.d;
        if (str2 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str2);
        }
        parcel.writeParcelable(this.e, i);
        parcel.writeParcelable(this.f, i);
        b66 b66Var = this.g;
        b66Var.getClass();
        parcel.writeList(b66Var);
        b66 b66Var2 = this.X;
        b66Var2.getClass();
        parcel.writeList(b66Var2);
        String str3 = this.Y;
        if (str3 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str3);
        }
        parcel.writeParcelable(this.Z, i);
        parcel.writeInt(this.y1 ? 1 : 0);
        parcel.writeParcelable(this.z1, i);
    }
}
