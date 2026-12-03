package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class Password implements Parcelable {
    private final String passwordId;
    private final boolean requiresReset;
    public static final Parcelable.Creator<Password> CREATOR = new Creator();
    public static final int $stable = 8;

    public Password(@zm6(name = "password_id") String str, @zm6(name = "requires_reset") boolean z) {
        str.getClass();
        this.passwordId = str;
        this.requiresReset = z;
    }

    public static /* synthetic */ Password copy$default(Password password, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = password.passwordId;
        }
        if ((i & 2) != 0) {
            z = password.requiresReset;
        }
        return password.copy(str, z);
    }

    public final String component1() {
        return this.passwordId;
    }

    public final boolean component2() {
        return this.requiresReset;
    }

    public final Password copy(@zm6(name = "password_id") String str, @zm6(name = "requires_reset") boolean z) {
        str.getClass();
        return new Password(str, z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Password)) {
            return false;
        }
        Password password = (Password) obj;
        return rg6.d(this.passwordId, password.passwordId) && this.requiresReset == password.requiresReset;
    }

    public final String getPasswordId() {
        return this.passwordId;
    }

    public final boolean getRequiresReset() {
        return this.requiresReset;
    }

    public int hashCode() {
        return Boolean.hashCode(this.requiresReset) + (this.passwordId.hashCode() * 31);
    }

    public String toString() {
        return "Password(passwordId=" + this.passwordId + ", requiresReset=" + this.requiresReset + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.passwordId);
        parcel.writeInt(this.requiresReset ? 1 : 0);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<Password> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Password createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Password(parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Password[] newArray(int i) {
            return new Password[i];
        }
    }
}
