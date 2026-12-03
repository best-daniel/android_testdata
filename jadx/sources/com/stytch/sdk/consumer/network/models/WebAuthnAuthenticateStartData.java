package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.oe9;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class WebAuthnAuthenticateStartData implements Parcelable {
    private final String publicKeyCredentialRequestOptions;
    public static final Parcelable.Creator<WebAuthnAuthenticateStartData> CREATOR = new Creator();
    public static final int $stable = 8;

    public WebAuthnAuthenticateStartData(@zm6(name = "public_key_credential_request_options") String str) {
        str.getClass();
        this.publicKeyCredentialRequestOptions = str;
    }

    public static /* synthetic */ WebAuthnAuthenticateStartData copy$default(WebAuthnAuthenticateStartData webAuthnAuthenticateStartData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = webAuthnAuthenticateStartData.publicKeyCredentialRequestOptions;
        }
        return webAuthnAuthenticateStartData.copy(str);
    }

    public final String component1() {
        return this.publicKeyCredentialRequestOptions;
    }

    public final WebAuthnAuthenticateStartData copy(@zm6(name = "public_key_credential_request_options") String str) {
        str.getClass();
        return new WebAuthnAuthenticateStartData(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WebAuthnAuthenticateStartData) && rg6.d(this.publicKeyCredentialRequestOptions, ((WebAuthnAuthenticateStartData) obj).publicKeyCredentialRequestOptions);
    }

    public final String getPublicKeyCredentialRequestOptions() {
        return this.publicKeyCredentialRequestOptions;
    }

    public int hashCode() {
        return this.publicKeyCredentialRequestOptions.hashCode();
    }

    public String toString() {
        return oe9.m("WebAuthnAuthenticateStartData(publicKeyCredentialRequestOptions=", this.publicKeyCredentialRequestOptions, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.publicKeyCredentialRequestOptions);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<WebAuthnAuthenticateStartData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WebAuthnAuthenticateStartData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new WebAuthnAuthenticateStartData(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WebAuthnAuthenticateStartData[] newArray(int i) {
            return new WebAuthnAuthenticateStartData[i];
        }
    }
}
