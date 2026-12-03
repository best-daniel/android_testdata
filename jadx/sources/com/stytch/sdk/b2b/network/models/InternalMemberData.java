package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class InternalMemberData implements Parcelable {
    private final String memberPasswordId;
    private final String name;
    private final String status;
    public static final Parcelable.Creator<InternalMemberData> CREATOR = new Creator();
    public static final int $stable = 8;

    public InternalMemberData(String str, String str2, @zm6(name = "member_password_id") String str3) {
        ih1.x(str, str2, str3);
        this.status = str;
        this.name = str2;
        this.memberPasswordId = str3;
    }

    public static /* synthetic */ InternalMemberData copy$default(InternalMemberData internalMemberData, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = internalMemberData.status;
        }
        if ((i & 2) != 0) {
            str2 = internalMemberData.name;
        }
        if ((i & 4) != 0) {
            str3 = internalMemberData.memberPasswordId;
        }
        return internalMemberData.copy(str, str2, str3);
    }

    public final String component1() {
        return this.status;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.memberPasswordId;
    }

    public final InternalMemberData copy(String str, String str2, @zm6(name = "member_password_id") String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new InternalMemberData(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InternalMemberData)) {
            return false;
        }
        InternalMemberData internalMemberData = (InternalMemberData) obj;
        return rg6.d(this.status, internalMemberData.status) && rg6.d(this.name, internalMemberData.name) && rg6.d(this.memberPasswordId, internalMemberData.memberPasswordId);
    }

    public final String getMemberPasswordId() {
        return this.memberPasswordId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.memberPasswordId.hashCode() + ksb.h(this.status.hashCode() * 31, 31, this.name);
    }

    public String toString() {
        String str = this.status;
        String str2 = this.name;
        return ch0.l(ch0.o("InternalMemberData(status=", str, ", name=", str2, ", memberPasswordId="), this.memberPasswordId, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.status);
        parcel.writeString(this.name);
        parcel.writeString(this.memberPasswordId);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<InternalMemberData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InternalMemberData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new InternalMemberData(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InternalMemberData[] newArray(int i) {
            return new InternalMemberData[i];
        }
    }
}
