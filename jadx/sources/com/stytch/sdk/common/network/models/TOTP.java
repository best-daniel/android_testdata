package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class TOTP implements Parcelable {
    private String id;
    private final boolean verified;
    public static final Parcelable.Creator<TOTP> CREATOR = new Creator();
    public static final int $stable = 8;

    public TOTP(@zm6(name = "totp_id") String str, boolean z) {
        str.getClass();
        this.id = str;
        this.verified = z;
    }

    public static /* synthetic */ TOTP copy$default(TOTP totp, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = totp.id;
        }
        if ((i & 2) != 0) {
            z = totp.verified;
        }
        return totp.copy(str, z);
    }

    public final String component1() {
        return this.id;
    }

    public final boolean component2() {
        return this.verified;
    }

    public final TOTP copy(@zm6(name = "totp_id") String str, boolean z) {
        str.getClass();
        return new TOTP(str, z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TOTP)) {
            return false;
        }
        TOTP totp = (TOTP) obj;
        return rg6.d(this.id, totp.id) && this.verified == totp.verified;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getVerified() {
        return this.verified;
    }

    public int hashCode() {
        return Boolean.hashCode(this.verified) + (this.id.hashCode() * 31);
    }

    public final void setId(String str) {
        str.getClass();
        this.id = str;
    }

    public String toString() {
        return "TOTP(id=" + this.id + ", verified=" + this.verified + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.id);
        parcel.writeInt(this.verified ? 1 : 0);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<TOTP> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TOTP createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new TOTP(parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TOTP[] newArray(int i) {
            return new TOTP[i];
        }
    }
}
