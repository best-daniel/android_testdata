package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class NoResponseData implements Parcelable {
    public static final Parcelable.Creator<NoResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(1);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<NoResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NoResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            parcel.readInt();
            return new NoResponseData();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NoResponseData[] newArray(int i) {
            return new NoResponseData[i];
        }
    }
}
