package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.in6;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class DeviceAttributeDetails implements Parcelable {
    private final String firstSeenAt;
    private final boolean isNew;
    private final String lastSeenAt;
    public static final Parcelable.Creator<DeviceAttributeDetails> CREATOR = new Creator();
    public static final int $stable = 8;

    public DeviceAttributeDetails(@zm6(name = "is_new") boolean z, @zm6(name = "first_seen_at") String str, @zm6(name = "last_seen_at") String str2) {
        this.isNew = z;
        this.firstSeenAt = str;
        this.lastSeenAt = str2;
    }

    public static /* synthetic */ DeviceAttributeDetails copy$default(DeviceAttributeDetails deviceAttributeDetails, boolean z, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = deviceAttributeDetails.isNew;
        }
        if ((i & 2) != 0) {
            str = deviceAttributeDetails.firstSeenAt;
        }
        if ((i & 4) != 0) {
            str2 = deviceAttributeDetails.lastSeenAt;
        }
        return deviceAttributeDetails.copy(z, str, str2);
    }

    public final boolean component1() {
        return this.isNew;
    }

    public final String component2() {
        return this.firstSeenAt;
    }

    public final String component3() {
        return this.lastSeenAt;
    }

    public final DeviceAttributeDetails copy(@zm6(name = "is_new") boolean z, @zm6(name = "first_seen_at") String str, @zm6(name = "last_seen_at") String str2) {
        return new DeviceAttributeDetails(z, str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceAttributeDetails)) {
            return false;
        }
        DeviceAttributeDetails deviceAttributeDetails = (DeviceAttributeDetails) obj;
        return this.isNew == deviceAttributeDetails.isNew && rg6.d(this.firstSeenAt, deviceAttributeDetails.firstSeenAt) && rg6.d(this.lastSeenAt, deviceAttributeDetails.lastSeenAt);
    }

    public final String getFirstSeenAt() {
        return this.firstSeenAt;
    }

    public final String getLastSeenAt() {
        return this.lastSeenAt;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isNew) * 31;
        String str = this.firstSeenAt;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lastSeenAt;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isNew() {
        return this.isNew;
    }

    public String toString() {
        boolean z = this.isNew;
        String str = this.firstSeenAt;
        String str2 = this.lastSeenAt;
        StringBuilder sb = new StringBuilder("DeviceAttributeDetails(isNew=");
        sb.append(z);
        sb.append(", firstSeenAt=");
        sb.append(str);
        sb.append(", lastSeenAt=");
        return ch0.l(sb, str2, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.isNew ? 1 : 0);
        parcel.writeString(this.firstSeenAt);
        parcel.writeString(this.lastSeenAt);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<DeviceAttributeDetails> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeviceAttributeDetails createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DeviceAttributeDetails(parcel.readInt() != 0, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeviceAttributeDetails[] newArray(int i) {
            return new DeviceAttributeDetails[i];
        }
    }
}
