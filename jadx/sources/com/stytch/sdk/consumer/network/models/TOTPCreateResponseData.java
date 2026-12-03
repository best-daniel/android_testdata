package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class TOTPCreateResponseData implements Parcelable {
    private final String qrCode;
    private final List<String> recoveryCodes;
    private final String secret;
    private final String totpId;
    public static final Parcelable.Creator<TOTPCreateResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public TOTPCreateResponseData(@zm6(name = "totp_id") String str, String str2, @zm6(name = "qr_code") String str3, @zm6(name = "recovery_codes") List<String> list) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        this.totpId = str;
        this.secret = str2;
        this.qrCode = str3;
        this.recoveryCodes = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TOTPCreateResponseData copy$default(TOTPCreateResponseData tOTPCreateResponseData, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tOTPCreateResponseData.totpId;
        }
        if ((i & 2) != 0) {
            str2 = tOTPCreateResponseData.secret;
        }
        if ((i & 4) != 0) {
            str3 = tOTPCreateResponseData.qrCode;
        }
        if ((i & 8) != 0) {
            list = tOTPCreateResponseData.recoveryCodes;
        }
        return tOTPCreateResponseData.copy(str, str2, str3, list);
    }

    public final String component1() {
        return this.totpId;
    }

    public final String component2() {
        return this.secret;
    }

    public final String component3() {
        return this.qrCode;
    }

    public final List<String> component4() {
        return this.recoveryCodes;
    }

    public final TOTPCreateResponseData copy(@zm6(name = "totp_id") String str, String str2, @zm6(name = "qr_code") String str3, @zm6(name = "recovery_codes") List<String> list) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        return new TOTPCreateResponseData(str, str2, str3, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TOTPCreateResponseData)) {
            return false;
        }
        TOTPCreateResponseData tOTPCreateResponseData = (TOTPCreateResponseData) obj;
        return rg6.d(this.totpId, tOTPCreateResponseData.totpId) && rg6.d(this.secret, tOTPCreateResponseData.secret) && rg6.d(this.qrCode, tOTPCreateResponseData.qrCode) && rg6.d(this.recoveryCodes, tOTPCreateResponseData.recoveryCodes);
    }

    public final String getQrCode() {
        return this.qrCode;
    }

    public final List<String> getRecoveryCodes() {
        return this.recoveryCodes;
    }

    public final String getSecret() {
        return this.secret;
    }

    public final String getTotpId() {
        return this.totpId;
    }

    public int hashCode() {
        return this.recoveryCodes.hashCode() + ksb.h(ksb.h(this.totpId.hashCode() * 31, 31, this.secret), 31, this.qrCode);
    }

    public String toString() {
        String str = this.totpId;
        String str2 = this.secret;
        String str3 = this.qrCode;
        List<String> list = this.recoveryCodes;
        StringBuilder sbO = ch0.o("TOTPCreateResponseData(totpId=", str, ", secret=", str2, ", qrCode=");
        sbO.append(str3);
        sbO.append(", recoveryCodes=");
        sbO.append(list);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.totpId);
        parcel.writeString(this.secret);
        parcel.writeString(this.qrCode);
        parcel.writeStringList(this.recoveryCodes);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<TOTPCreateResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TOTPCreateResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new TOTPCreateResponseData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TOTPCreateResponseData[] newArray(int i) {
            return new TOTPCreateResponseData[i];
        }
    }
}
