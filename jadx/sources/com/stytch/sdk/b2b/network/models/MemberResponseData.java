package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class MemberResponseData implements Parcelable {
    private final MemberData member;
    private final String requestId;
    private final int statusCode;
    public static final Parcelable.Creator<MemberResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public MemberResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, MemberData memberData) {
        str.getClass();
        memberData.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.member = memberData;
    }

    public static /* synthetic */ MemberResponseData copy$default(MemberResponseData memberResponseData, int i, String str, MemberData memberData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = memberResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = memberResponseData.requestId;
        }
        if ((i2 & 4) != 0) {
            memberData = memberResponseData.member;
        }
        return memberResponseData.copy(i, str, memberData);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final MemberData component3() {
        return this.member;
    }

    public final MemberResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, MemberData memberData) {
        str.getClass();
        memberData.getClass();
        return new MemberResponseData(i, str, memberData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberResponseData)) {
            return false;
        }
        MemberResponseData memberResponseData = (MemberResponseData) obj;
        return this.statusCode == memberResponseData.statusCode && rg6.d(this.requestId, memberResponseData.requestId) && rg6.d(this.member, memberResponseData.member);
    }

    public final MemberData getMember() {
        return this.member;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        return this.member.hashCode() + ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        MemberData memberData = this.member;
        StringBuilder sbQ = hh3.q(i, "MemberResponseData(statusCode=", ", requestId=", str, ", member=");
        sbQ.append(memberData);
        sbQ.append(")");
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        this.member.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<MemberResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MemberResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new MemberResponseData(parcel.readInt(), parcel.readString(), MemberData.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MemberResponseData[] newArray(int i) {
            return new MemberResponseData[i];
        }
    }
}
