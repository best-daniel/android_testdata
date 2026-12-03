package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class Membership implements Parcelable {
    private final MembershipDetails details;
    private final MemberData member;
    private final String type;
    public static final Parcelable.Creator<Membership> CREATOR = new Creator();
    public static final int $stable = 8;

    public Membership(String str, MembershipDetails membershipDetails, MemberData memberData) {
        str.getClass();
        this.type = str;
        this.details = membershipDetails;
        this.member = memberData;
    }

    public static /* synthetic */ Membership copy$default(Membership membership, String str, MembershipDetails membershipDetails, MemberData memberData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = membership.type;
        }
        if ((i & 2) != 0) {
            membershipDetails = membership.details;
        }
        if ((i & 4) != 0) {
            memberData = membership.member;
        }
        return membership.copy(str, membershipDetails, memberData);
    }

    public final String component1() {
        return this.type;
    }

    public final MembershipDetails component2() {
        return this.details;
    }

    public final MemberData component3() {
        return this.member;
    }

    public final Membership copy(String str, MembershipDetails membershipDetails, MemberData memberData) {
        str.getClass();
        return new Membership(str, membershipDetails, memberData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Membership)) {
            return false;
        }
        Membership membership = (Membership) obj;
        return rg6.d(this.type, membership.type) && rg6.d(this.details, membership.details) && rg6.d(this.member, membership.member);
    }

    public final MembershipDetails getDetails() {
        return this.details;
    }

    public final MemberData getMember() {
        return this.member;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        MembershipDetails membershipDetails = this.details;
        int iHashCode2 = (iHashCode + (membershipDetails == null ? 0 : membershipDetails.hashCode())) * 31;
        MemberData memberData = this.member;
        return iHashCode2 + (memberData != null ? memberData.hashCode() : 0);
    }

    public String toString() {
        return "Membership(type=" + this.type + ", details=" + this.details + ", member=" + this.member + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.type);
        MembershipDetails membershipDetails = this.details;
        if (membershipDetails == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            membershipDetails.writeToParcel(parcel, i);
        }
        MemberData memberData = this.member;
        if (memberData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            memberData.writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<Membership> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Membership createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Membership(parcel.readString(), parcel.readInt() == 0 ? null : MembershipDetails.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? MemberData.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Membership[] newArray(int i) {
            return new Membership[i];
        }
    }
}
