package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.bn4;
import defpackage.ch0;
import defpackage.in6;
import defpackage.rg6;
import defpackage.zm6;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class OAuthProviderValues implements Parcelable {
    private final String accessToken;
    private final String idToken;
    private final String refreshToken;
    private final List<String> scopes;
    public static final Parcelable.Creator<OAuthProviderValues> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ OAuthProviderValues(String str, String str2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? bn4.a : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OAuthProviderValues copy$default(OAuthProviderValues oAuthProviderValues, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oAuthProviderValues.accessToken;
        }
        if ((i & 2) != 0) {
            str2 = oAuthProviderValues.idToken;
        }
        if ((i & 4) != 0) {
            str3 = oAuthProviderValues.refreshToken;
        }
        if ((i & 8) != 0) {
            list = oAuthProviderValues.scopes;
        }
        return oAuthProviderValues.copy(str, str2, str3, list);
    }

    public final String component1() {
        return this.accessToken;
    }

    public final String component2() {
        return this.idToken;
    }

    public final String component3() {
        return this.refreshToken;
    }

    public final List<String> component4() {
        return this.scopes;
    }

    public final OAuthProviderValues copy(@zm6(name = "access_token") String str, @zm6(name = "id_token") String str2, @zm6(name = "refresh_token") String str3, List<String> list) {
        str.getClass();
        list.getClass();
        return new OAuthProviderValues(str, str2, str3, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OAuthProviderValues)) {
            return false;
        }
        OAuthProviderValues oAuthProviderValues = (OAuthProviderValues) obj;
        return rg6.d(this.accessToken, oAuthProviderValues.accessToken) && rg6.d(this.idToken, oAuthProviderValues.idToken) && rg6.d(this.refreshToken, oAuthProviderValues.refreshToken) && rg6.d(this.scopes, oAuthProviderValues.scopes);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getIdToken() {
        return this.idToken;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final List<String> getScopes() {
        return this.scopes;
    }

    public int hashCode() {
        int iHashCode = this.accessToken.hashCode() * 31;
        String str = this.idToken;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.refreshToken;
        return this.scopes.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.accessToken;
        String str2 = this.idToken;
        String str3 = this.refreshToken;
        List<String> list = this.scopes;
        StringBuilder sbO = ch0.o("OAuthProviderValues(accessToken=", str, ", idToken=", str2, ", refreshToken=");
        sbO.append(str3);
        sbO.append(", scopes=");
        sbO.append(list);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.accessToken);
        parcel.writeString(this.idToken);
        parcel.writeString(this.refreshToken);
        parcel.writeStringList(this.scopes);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<OAuthProviderValues> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OAuthProviderValues createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new OAuthProviderValues(parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OAuthProviderValues[] newArray(int i) {
            return new OAuthProviderValues[i];
        }
    }

    public OAuthProviderValues(@zm6(name = "access_token") String str, @zm6(name = "id_token") String str2, @zm6(name = "refresh_token") String str3, List<String> list) {
        str.getClass();
        list.getClass();
        this.accessToken = str;
        this.idToken = str2;
        this.refreshToken = str3;
        this.scopes = list;
    }
}
