package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.oe9;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class MemberOptions implements Parcelable {
    private final String mfaPhoneNumber;
    public static final Parcelable.Creator<MemberOptions> CREATOR = new Creator();
    public static final int $stable = 8;

    public MemberOptions(@zm6(name = "mfa_phone_number") String str) {
        str.getClass();
        this.mfaPhoneNumber = str;
    }

    public static /* synthetic */ MemberOptions copy$default(MemberOptions memberOptions, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = memberOptions.mfaPhoneNumber;
        }
        return memberOptions.copy(str);
    }

    public final String component1() {
        return this.mfaPhoneNumber;
    }

    public final MemberOptions copy(@zm6(name = "mfa_phone_number") String str) {
        str.getClass();
        return new MemberOptions(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MemberOptions) && rg6.d(this.mfaPhoneNumber, ((MemberOptions) obj).mfaPhoneNumber);
    }

    public final String getMfaPhoneNumber() {
        return this.mfaPhoneNumber;
    }

    public int hashCode() {
        return this.mfaPhoneNumber.hashCode();
    }

    public String toString() {
        return oe9.m("MemberOptions(mfaPhoneNumber=", this.mfaPhoneNumber, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.mfaPhoneNumber);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<MemberOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MemberOptions createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new MemberOptions(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MemberOptions[] newArray(int i) {
            return new MemberOptions[i];
        }
    }
}
