package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class SSOActiveConnection implements Parcelable {
    private final String connectionId;
    private final String displayName;
    private final String identityProvider;
    public static final Parcelable.Creator<SSOActiveConnection> CREATOR = new Creator();
    public static final int $stable = 8;

    public SSOActiveConnection(@zm6(name = "connection_id") String str, @zm6(name = "display_name") String str2, @zm6(name = "identity_provider") String str3) {
        str.getClass();
        str2.getClass();
        this.connectionId = str;
        this.displayName = str2;
        this.identityProvider = str3;
    }

    public static /* synthetic */ SSOActiveConnection copy$default(SSOActiveConnection sSOActiveConnection, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sSOActiveConnection.connectionId;
        }
        if ((i & 2) != 0) {
            str2 = sSOActiveConnection.displayName;
        }
        if ((i & 4) != 0) {
            str3 = sSOActiveConnection.identityProvider;
        }
        return sSOActiveConnection.copy(str, str2, str3);
    }

    public final String component1() {
        return this.connectionId;
    }

    public final String component2() {
        return this.displayName;
    }

    public final String component3() {
        return this.identityProvider;
    }

    public final SSOActiveConnection copy(@zm6(name = "connection_id") String str, @zm6(name = "display_name") String str2, @zm6(name = "identity_provider") String str3) {
        str.getClass();
        str2.getClass();
        return new SSOActiveConnection(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SSOActiveConnection)) {
            return false;
        }
        SSOActiveConnection sSOActiveConnection = (SSOActiveConnection) obj;
        return rg6.d(this.connectionId, sSOActiveConnection.connectionId) && rg6.d(this.displayName, sSOActiveConnection.displayName) && rg6.d(this.identityProvider, sSOActiveConnection.identityProvider);
    }

    public final String getConnectionId() {
        return this.connectionId;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getIdentityProvider() {
        return this.identityProvider;
    }

    public int hashCode() {
        int iH = ksb.h(this.connectionId.hashCode() * 31, 31, this.displayName);
        String str = this.identityProvider;
        return iH + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.connectionId;
        String str2 = this.displayName;
        return ch0.l(ch0.o("SSOActiveConnection(connectionId=", str, ", displayName=", str2, ", identityProvider="), this.identityProvider, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.connectionId);
        parcel.writeString(this.displayName);
        parcel.writeString(this.identityProvider);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<SSOActiveConnection> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SSOActiveConnection createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new SSOActiveConnection(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SSOActiveConnection[] newArray(int i) {
            return new SSOActiveConnection[i];
        }
    }
}
