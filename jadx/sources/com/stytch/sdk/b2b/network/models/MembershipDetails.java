package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.oe9;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class MembershipDetails implements Parcelable {
    private final String domain;
    public static final Parcelable.Creator<MembershipDetails> CREATOR = new Creator();
    public static final int $stable = 8;

    public MembershipDetails(String str) {
        str.getClass();
        this.domain = str;
    }

    public static /* synthetic */ MembershipDetails copy$default(MembershipDetails membershipDetails, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = membershipDetails.domain;
        }
        return membershipDetails.copy(str);
    }

    public final String component1() {
        return this.domain;
    }

    public final MembershipDetails copy(String str) {
        str.getClass();
        return new MembershipDetails(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MembershipDetails) && rg6.d(this.domain, ((MembershipDetails) obj).domain);
    }

    public final String getDomain() {
        return this.domain;
    }

    public int hashCode() {
        return this.domain.hashCode();
    }

    public String toString() {
        return oe9.m("MembershipDetails(domain=", this.domain, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.domain);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<MembershipDetails> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MembershipDetails createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new MembershipDetails(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MembershipDetails[] newArray(int i) {
            return new MembershipDetails[i];
        }
    }
}
