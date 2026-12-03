package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class BiometricRegistrations implements Parcelable {
    private final String id;
    private final boolean verified;
    public static final Parcelable.Creator<BiometricRegistrations> CREATOR = new Creator();
    public static final int $stable = 8;

    public BiometricRegistrations(@zm6(name = "biometric_registration_id") String str, boolean z) {
        str.getClass();
        this.id = str;
        this.verified = z;
    }

    public static /* synthetic */ BiometricRegistrations copy$default(BiometricRegistrations biometricRegistrations, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = biometricRegistrations.id;
        }
        if ((i & 2) != 0) {
            z = biometricRegistrations.verified;
        }
        return biometricRegistrations.copy(str, z);
    }

    public final String component1() {
        return this.id;
    }

    public final boolean component2() {
        return this.verified;
    }

    public final BiometricRegistrations copy(@zm6(name = "biometric_registration_id") String str, boolean z) {
        str.getClass();
        return new BiometricRegistrations(str, z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BiometricRegistrations)) {
            return false;
        }
        BiometricRegistrations biometricRegistrations = (BiometricRegistrations) obj;
        return rg6.d(this.id, biometricRegistrations.id) && this.verified == biometricRegistrations.verified;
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

    public String toString() {
        return "BiometricRegistrations(id=" + this.id + ", verified=" + this.verified + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.id);
        parcel.writeInt(this.verified ? 1 : 0);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<BiometricRegistrations> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BiometricRegistrations createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new BiometricRegistrations(parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BiometricRegistrations[] newArray(int i) {
            return new BiometricRegistrations[i];
        }
    }
}
