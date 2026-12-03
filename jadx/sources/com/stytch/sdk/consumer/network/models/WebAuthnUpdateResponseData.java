package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.network.models.WebAuthNRegistrations;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class WebAuthnUpdateResponseData implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<WebAuthnUpdateResponseData> CREATOR = new Creator();
    private final String requestId;
    private final int statusCode;
    private final WebAuthNRegistrations webauthnRegistration;

    public WebAuthnUpdateResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "webauthn_registration") WebAuthNRegistrations webAuthNRegistrations) {
        str.getClass();
        webAuthNRegistrations.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.webauthnRegistration = webAuthNRegistrations;
    }

    public static /* synthetic */ WebAuthnUpdateResponseData copy$default(WebAuthnUpdateResponseData webAuthnUpdateResponseData, int i, String str, WebAuthNRegistrations webAuthNRegistrations, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = webAuthnUpdateResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = webAuthnUpdateResponseData.requestId;
        }
        if ((i2 & 4) != 0) {
            webAuthNRegistrations = webAuthnUpdateResponseData.webauthnRegistration;
        }
        return webAuthnUpdateResponseData.copy(i, str, webAuthNRegistrations);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final WebAuthNRegistrations component3() {
        return this.webauthnRegistration;
    }

    public final WebAuthnUpdateResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "webauthn_registration") WebAuthNRegistrations webAuthNRegistrations) {
        str.getClass();
        webAuthNRegistrations.getClass();
        return new WebAuthnUpdateResponseData(i, str, webAuthNRegistrations);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebAuthnUpdateResponseData)) {
            return false;
        }
        WebAuthnUpdateResponseData webAuthnUpdateResponseData = (WebAuthnUpdateResponseData) obj;
        return this.statusCode == webAuthnUpdateResponseData.statusCode && rg6.d(this.requestId, webAuthnUpdateResponseData.requestId) && rg6.d(this.webauthnRegistration, webAuthnUpdateResponseData.webauthnRegistration);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final WebAuthNRegistrations getWebauthnRegistration() {
        return this.webauthnRegistration;
    }

    public int hashCode() {
        return this.webauthnRegistration.hashCode() + ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        WebAuthNRegistrations webAuthNRegistrations = this.webauthnRegistration;
        StringBuilder sbQ = hh3.q(i, "WebAuthnUpdateResponseData(statusCode=", ", requestId=", str, ", webauthnRegistration=");
        sbQ.append(webAuthNRegistrations);
        sbQ.append(")");
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        this.webauthnRegistration.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<WebAuthnUpdateResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WebAuthnUpdateResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new WebAuthnUpdateResponseData(parcel.readInt(), parcel.readString(), WebAuthNRegistrations.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WebAuthnUpdateResponseData[] newArray(int i) {
            return new WebAuthnUpdateResponseData[i];
        }
    }
}
