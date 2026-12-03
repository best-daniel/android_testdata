package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class PhoneNumber implements Parcelable {
    private final String id;
    private final String phoneNumber;
    private final boolean verified;
    public static final Parcelable.Creator<PhoneNumber> CREATOR = new Creator();
    public static final int $stable = 8;

    public PhoneNumber(@zm6(name = "phone_number") String str, @zm6(name = "phone_id") String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.phoneNumber = str;
        this.id = str2;
        this.verified = z;
    }

    public static /* synthetic */ PhoneNumber copy$default(PhoneNumber phoneNumber, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = phoneNumber.phoneNumber;
        }
        if ((i & 2) != 0) {
            str2 = phoneNumber.id;
        }
        if ((i & 4) != 0) {
            z = phoneNumber.verified;
        }
        return phoneNumber.copy(str, str2, z);
    }

    public final String component1() {
        return this.phoneNumber;
    }

    public final String component2() {
        return this.id;
    }

    public final boolean component3() {
        return this.verified;
    }

    public final PhoneNumber copy(@zm6(name = "phone_number") String str, @zm6(name = "phone_id") String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return new PhoneNumber(str, str2, z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhoneNumber)) {
            return false;
        }
        PhoneNumber phoneNumber = (PhoneNumber) obj;
        return rg6.d(this.phoneNumber, phoneNumber.phoneNumber) && rg6.d(this.id, phoneNumber.id) && this.verified == phoneNumber.verified;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final boolean getVerified() {
        return this.verified;
    }

    public int hashCode() {
        return Boolean.hashCode(this.verified) + ksb.h(this.phoneNumber.hashCode() * 31, 31, this.id);
    }

    public String toString() {
        String str = this.phoneNumber;
        String str2 = this.id;
        return hh3.m(ch0.o("PhoneNumber(phoneNumber=", str, ", id=", str2, ", verified="), this.verified, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.phoneNumber);
        parcel.writeString(this.id);
        parcel.writeInt(this.verified ? 1 : 0);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<PhoneNumber> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PhoneNumber createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PhoneNumber(parcel.readString(), parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PhoneNumber[] newArray(int i) {
            return new PhoneNumber[i];
        }
    }
}
