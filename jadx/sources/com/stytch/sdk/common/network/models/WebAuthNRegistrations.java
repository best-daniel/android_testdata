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
public final class WebAuthNRegistrations implements Parcelable {
    private final String domain;
    private final String id;
    private final String name;
    private final String userAgent;
    private final boolean verified;
    public static final Parcelable.Creator<WebAuthNRegistrations> CREATOR = new Creator();
    public static final int $stable = 8;

    public WebAuthNRegistrations(String str, String str2, boolean z, @zm6(name = "webauthn_registration_id") String str3, String str4) {
        str.getClass();
        str3.getClass();
        this.domain = str;
        this.userAgent = str2;
        this.verified = z;
        this.id = str3;
        this.name = str4;
    }

    public static /* synthetic */ WebAuthNRegistrations copy$default(WebAuthNRegistrations webAuthNRegistrations, String str, String str2, boolean z, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = webAuthNRegistrations.domain;
        }
        if ((i & 2) != 0) {
            str2 = webAuthNRegistrations.userAgent;
        }
        if ((i & 4) != 0) {
            z = webAuthNRegistrations.verified;
        }
        if ((i & 8) != 0) {
            str3 = webAuthNRegistrations.id;
        }
        if ((i & 16) != 0) {
            str4 = webAuthNRegistrations.name;
        }
        String str5 = str4;
        boolean z2 = z;
        return webAuthNRegistrations.copy(str, str2, z2, str3, str5);
    }

    public final String component1() {
        return this.domain;
    }

    public final String component2() {
        return this.userAgent;
    }

    public final boolean component3() {
        return this.verified;
    }

    public final String component4() {
        return this.id;
    }

    public final String component5() {
        return this.name;
    }

    public final WebAuthNRegistrations copy(String str, String str2, boolean z, @zm6(name = "webauthn_registration_id") String str3, String str4) {
        str.getClass();
        str3.getClass();
        return new WebAuthNRegistrations(str, str2, z, str3, str4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebAuthNRegistrations)) {
            return false;
        }
        WebAuthNRegistrations webAuthNRegistrations = (WebAuthNRegistrations) obj;
        return rg6.d(this.domain, webAuthNRegistrations.domain) && rg6.d(this.userAgent, webAuthNRegistrations.userAgent) && this.verified == webAuthNRegistrations.verified && rg6.d(this.id, webAuthNRegistrations.id) && rg6.d(this.name, webAuthNRegistrations.name);
    }

    public final String getDomain() {
        return this.domain;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUserAgent() {
        return this.userAgent;
    }

    public final boolean getVerified() {
        return this.verified;
    }

    public int hashCode() {
        int iHashCode = this.domain.hashCode() * 31;
        String str = this.userAgent;
        int iH = ksb.h(ksb.i((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.verified), 31, this.id);
        String str2 = this.name;
        return iH + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.domain;
        String str2 = this.userAgent;
        boolean z = this.verified;
        String str3 = this.id;
        String str4 = this.name;
        StringBuilder sbO = ch0.o("WebAuthNRegistrations(domain=", str, ", userAgent=", str2, ", verified=");
        sbO.append(z);
        sbO.append(", id=");
        sbO.append(str3);
        sbO.append(", name=");
        return ch0.l(sbO, str4, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.domain);
        parcel.writeString(this.userAgent);
        parcel.writeInt(this.verified ? 1 : 0);
        parcel.writeString(this.id);
        parcel.writeString(this.name);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<WebAuthNRegistrations> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WebAuthNRegistrations createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new WebAuthNRegistrations(parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WebAuthNRegistrations[] newArray(int i) {
            return new WebAuthNRegistrations[i];
        }
    }

    public /* synthetic */ WebAuthNRegistrations(String str, String str2, boolean z, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, z, str3, (i & 16) != 0 ? null : str4);
    }
}
