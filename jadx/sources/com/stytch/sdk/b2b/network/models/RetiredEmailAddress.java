package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.px3;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class RetiredEmailAddress implements Parcelable {
    private final String emailAddress;
    private final String emailId;
    public static final Parcelable.Creator<RetiredEmailAddress> CREATOR = new Creator();
    public static final int $stable = 8;

    public RetiredEmailAddress(@zm6(name = "email_id") String str, @zm6(name = "email_address") String str2) {
        this.emailId = str;
        this.emailAddress = str2;
    }

    public static /* synthetic */ RetiredEmailAddress copy$default(RetiredEmailAddress retiredEmailAddress, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = retiredEmailAddress.emailId;
        }
        if ((i & 2) != 0) {
            str2 = retiredEmailAddress.emailAddress;
        }
        return retiredEmailAddress.copy(str, str2);
    }

    public final String component1() {
        return this.emailId;
    }

    public final String component2() {
        return this.emailAddress;
    }

    public final RetiredEmailAddress copy(@zm6(name = "email_id") String str, @zm6(name = "email_address") String str2) {
        return new RetiredEmailAddress(str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RetiredEmailAddress)) {
            return false;
        }
        RetiredEmailAddress retiredEmailAddress = (RetiredEmailAddress) obj;
        return rg6.d(this.emailId, retiredEmailAddress.emailId) && rg6.d(this.emailAddress, retiredEmailAddress.emailAddress);
    }

    public final String getEmailAddress() {
        return this.emailAddress;
    }

    public final String getEmailId() {
        return this.emailId;
    }

    public int hashCode() {
        String str = this.emailId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.emailAddress;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return px3.j("RetiredEmailAddress(emailId=", this.emailId, ", emailAddress=", this.emailAddress, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.emailId);
        parcel.writeString(this.emailAddress);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<RetiredEmailAddress> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RetiredEmailAddress createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new RetiredEmailAddress(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RetiredEmailAddress[] newArray(int i) {
            return new RetiredEmailAddress[i];
        }
    }
}
