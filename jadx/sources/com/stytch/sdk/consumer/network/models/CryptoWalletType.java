package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.BuildConfig;
import com.stytch.sdk.common.utils.IEnumValue;
import defpackage.in6;
import defpackage.iqf;
import defpackage.pq4;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = BuildConfig.DEBUG)
public enum CryptoWalletType implements IEnumValue, Parcelable {
    ETHEREUM("ethereum"),
    SOLANA("solana");

    private final String jsonName;
    private static final /* synthetic */ pq4 $ENTRIES = iqf.b(values());
    public static final Parcelable.Creator<CryptoWalletType> CREATOR = new Parcelable.Creator<CryptoWalletType>() { // from class: com.stytch.sdk.consumer.network.models.CryptoWalletType.Creator
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CryptoWalletType createFromParcel(Parcel parcel) {
            parcel.getClass();
            return CryptoWalletType.valueOf(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CryptoWalletType[] newArray(int i) {
            return new CryptoWalletType[i];
        }
    };

    CryptoWalletType(String str) {
        this.jsonName = str;
    }

    public static pq4 getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.stytch.sdk.common.utils.IEnumValue
    public String getJsonName() {
        return this.jsonName;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(name());
    }
}
