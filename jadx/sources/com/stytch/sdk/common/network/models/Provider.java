package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class Provider implements Parcelable {
    private final String profilePictureUrl;
    private final String providerSubject;
    private final String providerType;
    public static final Parcelable.Creator<Provider> CREATOR = new Creator();
    public static final int $stable = 8;

    public Provider(@zm6(name = "provider_subject") String str, @zm6(name = "provider_type") String str2, @zm6(name = "profile_picture_url") String str3) {
        str.getClass();
        str2.getClass();
        this.providerSubject = str;
        this.providerType = str2;
        this.profilePictureUrl = str3;
    }

    public static /* synthetic */ Provider copy$default(Provider provider, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = provider.providerSubject;
        }
        if ((i & 2) != 0) {
            str2 = provider.providerType;
        }
        if ((i & 4) != 0) {
            str3 = provider.profilePictureUrl;
        }
        return provider.copy(str, str2, str3);
    }

    public final String component1() {
        return this.providerSubject;
    }

    public final String component2() {
        return this.providerType;
    }

    public final String component3() {
        return this.profilePictureUrl;
    }

    public final Provider copy(@zm6(name = "provider_subject") String str, @zm6(name = "provider_type") String str2, @zm6(name = "profile_picture_url") String str3) {
        str.getClass();
        str2.getClass();
        return new Provider(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Provider)) {
            return false;
        }
        Provider provider = (Provider) obj;
        return rg6.d(this.providerSubject, provider.providerSubject) && rg6.d(this.providerType, provider.providerType) && rg6.d(this.profilePictureUrl, provider.profilePictureUrl);
    }

    public final String getProfilePictureUrl() {
        return this.profilePictureUrl;
    }

    public final String getProviderSubject() {
        return this.providerSubject;
    }

    public final String getProviderType() {
        return this.providerType;
    }

    public int hashCode() {
        int iH = ksb.h(this.providerSubject.hashCode() * 31, 31, this.providerType);
        String str = this.profilePictureUrl;
        return iH + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.providerSubject;
        String str2 = this.providerType;
        return ch0.l(ch0.o("Provider(providerSubject=", str, ", providerType=", str2, ", profilePictureUrl="), this.profilePictureUrl, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.providerSubject);
        parcel.writeString(this.providerType);
        parcel.writeString(this.profilePictureUrl);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<Provider> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Provider createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Provider(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Provider[] newArray(int i) {
            return new Provider[i];
        }
    }

    public /* synthetic */ Provider(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3);
    }
}
