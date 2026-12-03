package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.oe9;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class CryptoWalletAuthenticateStartResponseData implements Parcelable {
    private final String challenge;
    public static final Parcelable.Creator<CryptoWalletAuthenticateStartResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public CryptoWalletAuthenticateStartResponseData(String str) {
        str.getClass();
        this.challenge = str;
    }

    public static /* synthetic */ CryptoWalletAuthenticateStartResponseData copy$default(CryptoWalletAuthenticateStartResponseData cryptoWalletAuthenticateStartResponseData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cryptoWalletAuthenticateStartResponseData.challenge;
        }
        return cryptoWalletAuthenticateStartResponseData.copy(str);
    }

    public final String component1() {
        return this.challenge;
    }

    public final CryptoWalletAuthenticateStartResponseData copy(String str) {
        str.getClass();
        return new CryptoWalletAuthenticateStartResponseData(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CryptoWalletAuthenticateStartResponseData) && rg6.d(this.challenge, ((CryptoWalletAuthenticateStartResponseData) obj).challenge);
    }

    public final String getChallenge() {
        return this.challenge;
    }

    public int hashCode() {
        return this.challenge.hashCode();
    }

    public String toString() {
        return oe9.m("CryptoWalletAuthenticateStartResponseData(challenge=", this.challenge, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.challenge);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<CryptoWalletAuthenticateStartResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CryptoWalletAuthenticateStartResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CryptoWalletAuthenticateStartResponseData(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CryptoWalletAuthenticateStartResponseData[] newArray(int i) {
            return new CryptoWalletAuthenticateStartResponseData[i];
        }
    }
}
