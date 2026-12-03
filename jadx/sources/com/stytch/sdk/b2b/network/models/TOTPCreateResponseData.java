package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.hh3;
import defpackage.ih1;
import defpackage.in6;
import defpackage.ksb;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class TOTPCreateResponseData implements Parcelable {
    private final String qrCode;
    private final List<String> recoveryCodes;
    private final String requestId;
    private final String secret;
    private final int statusCode;
    public static final Parcelable.Creator<TOTPCreateResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public TOTPCreateResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, String str2, @zm6(name = "qr_code") String str3, @zm6(name = "recovery_codes") List<String> list) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.secret = str2;
        this.qrCode = str3;
        this.recoveryCodes = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TOTPCreateResponseData copy$default(TOTPCreateResponseData tOTPCreateResponseData, int i, String str, String str2, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tOTPCreateResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = tOTPCreateResponseData.requestId;
        }
        if ((i2 & 4) != 0) {
            str2 = tOTPCreateResponseData.secret;
        }
        if ((i2 & 8) != 0) {
            str3 = tOTPCreateResponseData.qrCode;
        }
        if ((i2 & 16) != 0) {
            list = tOTPCreateResponseData.recoveryCodes;
        }
        List list2 = list;
        String str4 = str2;
        return tOTPCreateResponseData.copy(i, str, str4, str3, list2);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final String component3() {
        return this.secret;
    }

    public final String component4() {
        return this.qrCode;
    }

    public final List<String> component5() {
        return this.recoveryCodes;
    }

    public final TOTPCreateResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, String str2, @zm6(name = "qr_code") String str3, @zm6(name = "recovery_codes") List<String> list) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        return new TOTPCreateResponseData(i, str, str2, str3, list);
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
        return this.statusCode == tOTPCreateResponseData.statusCode && rg6.d(this.requestId, tOTPCreateResponseData.requestId) && rg6.d(this.secret, tOTPCreateResponseData.secret) && rg6.d(this.qrCode, tOTPCreateResponseData.qrCode) && rg6.d(this.recoveryCodes, tOTPCreateResponseData.recoveryCodes);
    }

    public final String getQrCode() {
        return this.qrCode;
    }

    public final List<String> getRecoveryCodes() {
        return this.recoveryCodes;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getSecret() {
        return this.secret;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        return this.recoveryCodes.hashCode() + ksb.h(ksb.h(ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId), 31, this.secret), 31, this.qrCode);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        String str2 = this.secret;
        String str3 = this.qrCode;
        List<String> list = this.recoveryCodes;
        StringBuilder sbQ = hh3.q(i, "TOTPCreateResponseData(statusCode=", ", requestId=", str, ", secret=");
        qq6.o(sbQ, str2, ", qrCode=", str3, ", recoveryCodes=");
        return ih1.k(sbQ, list, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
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
            return new TOTPCreateResponseData(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TOTPCreateResponseData[] newArray(int i) {
            return new TOTPCreateResponseData[i];
        }
    }
}
