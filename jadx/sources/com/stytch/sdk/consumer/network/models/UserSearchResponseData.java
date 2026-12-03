package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class UserSearchResponseData implements Parcelable {
    private final UserType userType;
    public static final Parcelable.Creator<UserSearchResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public UserSearchResponseData(UserType userType) {
        userType.getClass();
        this.userType = userType;
    }

    public static /* synthetic */ UserSearchResponseData copy$default(UserSearchResponseData userSearchResponseData, UserType userType, int i, Object obj) {
        if ((i & 1) != 0) {
            userType = userSearchResponseData.userType;
        }
        return userSearchResponseData.copy(userType);
    }

    public final UserType component1() {
        return this.userType;
    }

    public final UserSearchResponseData copy(UserType userType) {
        userType.getClass();
        return new UserSearchResponseData(userType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UserSearchResponseData) && this.userType == ((UserSearchResponseData) obj).userType;
    }

    public final UserType getUserType() {
        return this.userType;
    }

    public int hashCode() {
        return this.userType.hashCode();
    }

    public String toString() {
        return "UserSearchResponseData(userType=" + this.userType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.userType.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<UserSearchResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserSearchResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new UserSearchResponseData(UserType.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserSearchResponseData[] newArray(int i) {
            return new UserSearchResponseData[i];
        }
    }
}
