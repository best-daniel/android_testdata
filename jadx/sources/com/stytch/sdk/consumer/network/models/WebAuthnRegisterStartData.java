package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.px3;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class WebAuthnRegisterStartData implements Parcelable {
    private final String publicKeyCredentialCreationOptions;
    private final String userId;
    public static final Parcelable.Creator<WebAuthnRegisterStartData> CREATOR = new Creator();
    public static final int $stable = 8;

    public WebAuthnRegisterStartData(@zm6(name = "user_id") String str, @zm6(name = "public_key_credential_creation_options") String str2) {
        str.getClass();
        str2.getClass();
        this.userId = str;
        this.publicKeyCredentialCreationOptions = str2;
    }

    public static /* synthetic */ WebAuthnRegisterStartData copy$default(WebAuthnRegisterStartData webAuthnRegisterStartData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = webAuthnRegisterStartData.userId;
        }
        if ((i & 2) != 0) {
            str2 = webAuthnRegisterStartData.publicKeyCredentialCreationOptions;
        }
        return webAuthnRegisterStartData.copy(str, str2);
    }

    public final String component1() {
        return this.userId;
    }

    public final String component2() {
        return this.publicKeyCredentialCreationOptions;
    }

    public final WebAuthnRegisterStartData copy(@zm6(name = "user_id") String str, @zm6(name = "public_key_credential_creation_options") String str2) {
        str.getClass();
        str2.getClass();
        return new WebAuthnRegisterStartData(str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebAuthnRegisterStartData)) {
            return false;
        }
        WebAuthnRegisterStartData webAuthnRegisterStartData = (WebAuthnRegisterStartData) obj;
        return rg6.d(this.userId, webAuthnRegisterStartData.userId) && rg6.d(this.publicKeyCredentialCreationOptions, webAuthnRegisterStartData.publicKeyCredentialCreationOptions);
    }

    public final String getPublicKeyCredentialCreationOptions() {
        return this.publicKeyCredentialCreationOptions;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return this.publicKeyCredentialCreationOptions.hashCode() + (this.userId.hashCode() * 31);
    }

    public String toString() {
        return px3.j("WebAuthnRegisterStartData(userId=", this.userId, ", publicKeyCredentialCreationOptions=", this.publicKeyCredentialCreationOptions, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.userId);
        parcel.writeString(this.publicKeyCredentialCreationOptions);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<WebAuthnRegisterStartData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WebAuthnRegisterStartData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new WebAuthnRegisterStartData(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WebAuthnRegisterStartData[] newArray(int i) {
            return new WebAuthnRegisterStartData[i];
        }
    }
}
