package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class CryptoWalletData implements Parcelable {
    private final String address;
    private final String id;
    private final boolean verified;
    private final String walletType;
    public static final Parcelable.Creator<CryptoWalletData> CREATOR = new Creator();
    public static final int $stable = 8;

    public CryptoWalletData(@zm6(name = "crypto_wallet_id") String str, @zm6(name = "crypto_wallet_address") String str2, @zm6(name = "crypto_wallet_type") String str3, boolean z) {
        ih1.x(str, str2, str3);
        this.id = str;
        this.address = str2;
        this.walletType = str3;
        this.verified = z;
    }

    public static /* synthetic */ CryptoWalletData copy$default(CryptoWalletData cryptoWalletData, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cryptoWalletData.id;
        }
        if ((i & 2) != 0) {
            str2 = cryptoWalletData.address;
        }
        if ((i & 4) != 0) {
            str3 = cryptoWalletData.walletType;
        }
        if ((i & 8) != 0) {
            z = cryptoWalletData.verified;
        }
        return cryptoWalletData.copy(str, str2, str3, z);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.address;
    }

    public final String component3() {
        return this.walletType;
    }

    public final boolean component4() {
        return this.verified;
    }

    public final CryptoWalletData copy(@zm6(name = "crypto_wallet_id") String str, @zm6(name = "crypto_wallet_address") String str2, @zm6(name = "crypto_wallet_type") String str3, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new CryptoWalletData(str, str2, str3, z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CryptoWalletData)) {
            return false;
        }
        CryptoWalletData cryptoWalletData = (CryptoWalletData) obj;
        return rg6.d(this.id, cryptoWalletData.id) && rg6.d(this.address, cryptoWalletData.address) && rg6.d(this.walletType, cryptoWalletData.walletType) && this.verified == cryptoWalletData.verified;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getVerified() {
        return this.verified;
    }

    public final String getWalletType() {
        return this.walletType;
    }

    public int hashCode() {
        return Boolean.hashCode(this.verified) + ksb.h(ksb.h(this.id.hashCode() * 31, 31, this.address), 31, this.walletType);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.address;
        String str3 = this.walletType;
        boolean z = this.verified;
        StringBuilder sbO = ch0.o("CryptoWalletData(id=", str, ", address=", str2, ", walletType=");
        sbO.append(str3);
        sbO.append(", verified=");
        sbO.append(z);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.id);
        parcel.writeString(this.address);
        parcel.writeString(this.walletType);
        parcel.writeInt(this.verified ? 1 : 0);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<CryptoWalletData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CryptoWalletData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CryptoWalletData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CryptoWalletData[] newArray(int i) {
            return new CryptoWalletData[i];
        }
    }
}
