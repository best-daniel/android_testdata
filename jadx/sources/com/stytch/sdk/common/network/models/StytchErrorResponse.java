package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class StytchErrorResponse implements Parcelable {
    private final String errorMessage;
    private final String errorType;
    private final String errorUrl;
    private final String requestId;
    private final int statusCode;
    public static final Parcelable.Creator<StytchErrorResponse> CREATOR = new Creator();
    public static final int $stable = 8;

    public StytchErrorResponse(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "error_type") String str2, @zm6(name = "error_message") String str3, @zm6(name = "error_url") String str4) {
        str2.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.errorType = str2;
        this.errorMessage = str3;
        this.errorUrl = str4;
    }

    public static /* synthetic */ StytchErrorResponse copy$default(StytchErrorResponse stytchErrorResponse, int i, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = stytchErrorResponse.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = stytchErrorResponse.requestId;
        }
        if ((i2 & 4) != 0) {
            str2 = stytchErrorResponse.errorType;
        }
        if ((i2 & 8) != 0) {
            str3 = stytchErrorResponse.errorMessage;
        }
        if ((i2 & 16) != 0) {
            str4 = stytchErrorResponse.errorUrl;
        }
        String str5 = str4;
        String str6 = str2;
        return stytchErrorResponse.copy(i, str, str6, str3, str5);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final String component3() {
        return this.errorType;
    }

    public final String component4() {
        return this.errorMessage;
    }

    public final String component5() {
        return this.errorUrl;
    }

    public final StytchErrorResponse copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "error_type") String str2, @zm6(name = "error_message") String str3, @zm6(name = "error_url") String str4) {
        str2.getClass();
        return new StytchErrorResponse(i, str, str2, str3, str4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StytchErrorResponse)) {
            return false;
        }
        StytchErrorResponse stytchErrorResponse = (StytchErrorResponse) obj;
        return this.statusCode == stytchErrorResponse.statusCode && rg6.d(this.requestId, stytchErrorResponse.requestId) && rg6.d(this.errorType, stytchErrorResponse.errorType) && rg6.d(this.errorMessage, stytchErrorResponse.errorMessage) && rg6.d(this.errorUrl, stytchErrorResponse.errorUrl);
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getErrorType() {
        return this.errorType;
    }

    public final String getErrorUrl() {
        return this.errorUrl;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.statusCode) * 31;
        String str = this.requestId;
        int iH = ksb.h((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.errorType);
        String str2 = this.errorMessage;
        int iHashCode2 = (iH + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorUrl;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        String str2 = this.errorType;
        String str3 = this.errorMessage;
        String str4 = this.errorUrl;
        StringBuilder sbQ = hh3.q(i, "StytchErrorResponse(statusCode=", ", requestId=", str, ", errorType=");
        qq6.o(sbQ, str2, ", errorMessage=", str3, ", errorUrl=");
        return ch0.l(sbQ, str4, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        parcel.writeString(this.errorType);
        parcel.writeString(this.errorMessage);
        parcel.writeString(this.errorUrl);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<StytchErrorResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StytchErrorResponse createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new StytchErrorResponse(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StytchErrorResponse[] newArray(int i) {
            return new StytchErrorResponse[i];
        }
    }

    public /* synthetic */ StytchErrorResponse(int i, String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : str, str2, str3, (i2 & 16) != 0 ? null : str4);
    }
}
