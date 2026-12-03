package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class DeleteAuthenticationFactorData implements Parcelable {
    private final String requestId;
    private final int statusCode;
    private final UserData user;
    public static final Parcelable.Creator<DeleteAuthenticationFactorData> CREATOR = new Creator();
    public static final int $stable = 8;

    public DeleteAuthenticationFactorData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, UserData userData) {
        str.getClass();
        userData.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.user = userData;
    }

    public static /* synthetic */ DeleteAuthenticationFactorData copy$default(DeleteAuthenticationFactorData deleteAuthenticationFactorData, int i, String str, UserData userData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = deleteAuthenticationFactorData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = deleteAuthenticationFactorData.requestId;
        }
        if ((i2 & 4) != 0) {
            userData = deleteAuthenticationFactorData.user;
        }
        return deleteAuthenticationFactorData.copy(i, str, userData);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final UserData component3() {
        return this.user;
    }

    public final DeleteAuthenticationFactorData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, UserData userData) {
        str.getClass();
        userData.getClass();
        return new DeleteAuthenticationFactorData(i, str, userData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeleteAuthenticationFactorData)) {
            return false;
        }
        DeleteAuthenticationFactorData deleteAuthenticationFactorData = (DeleteAuthenticationFactorData) obj;
        return this.statusCode == deleteAuthenticationFactorData.statusCode && rg6.d(this.requestId, deleteAuthenticationFactorData.requestId) && rg6.d(this.user, deleteAuthenticationFactorData.user);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final UserData getUser() {
        return this.user;
    }

    public int hashCode() {
        return this.user.hashCode() + ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        UserData userData = this.user;
        StringBuilder sbQ = hh3.q(i, "DeleteAuthenticationFactorData(statusCode=", ", requestId=", str, ", user=");
        sbQ.append(userData);
        sbQ.append(")");
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        this.user.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<DeleteAuthenticationFactorData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeleteAuthenticationFactorData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DeleteAuthenticationFactorData(parcel.readInt(), parcel.readString(), UserData.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeleteAuthenticationFactorData[] newArray(int i) {
            return new DeleteAuthenticationFactorData[i];
        }
    }
}
