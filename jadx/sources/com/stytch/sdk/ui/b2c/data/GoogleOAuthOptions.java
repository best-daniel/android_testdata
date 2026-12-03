package com.stytch.sdk.ui.b2c.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.in6;
import defpackage.oe9;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
@in6(generateAdapter = true)
public final class GoogleOAuthOptions implements Parcelable {
    private final String clientId;
    public static final Parcelable.Creator<GoogleOAuthOptions> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ GoogleOAuthOptions(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    public static /* synthetic */ GoogleOAuthOptions copy$default(GoogleOAuthOptions googleOAuthOptions, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = googleOAuthOptions.clientId;
        }
        return googleOAuthOptions.copy(str);
    }

    public final String component1() {
        return this.clientId;
    }

    public final GoogleOAuthOptions copy(String str) {
        return new GoogleOAuthOptions(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GoogleOAuthOptions) && rg6.d(this.clientId, ((GoogleOAuthOptions) obj).clientId);
    }

    public final String getClientId() {
        return this.clientId;
    }

    public int hashCode() {
        String str = this.clientId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return oe9.m("GoogleOAuthOptions(clientId=", this.clientId, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.clientId);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<GoogleOAuthOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GoogleOAuthOptions createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new GoogleOAuthOptions(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GoogleOAuthOptions[] newArray(int i) {
            return new GoogleOAuthOptions[i];
        }
    }

    public GoogleOAuthOptions(String str) {
        this.clientId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GoogleOAuthOptions() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
