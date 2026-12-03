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
public final class UpdateMemberResponseData implements Parcelable {
    private final MemberData member;
    private final String requestId;
    private final int statusCode;
    public static final Parcelable.Creator<UpdateMemberResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public UpdateMemberResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, MemberData memberData) {
        str.getClass();
        memberData.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.member = memberData;
    }

    public static /* synthetic */ UpdateMemberResponseData copy$default(UpdateMemberResponseData updateMemberResponseData, int i, String str, MemberData memberData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = updateMemberResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = updateMemberResponseData.requestId;
        }
        if ((i2 & 4) != 0) {
            memberData = updateMemberResponseData.member;
        }
        return updateMemberResponseData.copy(i, str, memberData);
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

    public final UpdateMemberResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, MemberData memberData) {
        str.getClass();
        memberData.getClass();
        return new UpdateMemberResponseData(i, str, memberData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateMemberResponseData)) {
            return false;
        }
        UpdateMemberResponseData updateMemberResponseData = (UpdateMemberResponseData) obj;
        return this.statusCode == updateMemberResponseData.statusCode && rg6.d(this.requestId, updateMemberResponseData.requestId) && rg6.d(this.member, updateMemberResponseData.member);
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
        StringBuilder sbQ = hh3.q(i, "UpdateMemberResponseData(statusCode=", ", requestId=", str, ", member=");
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
    public static final class Creator implements Parcelable.Creator<UpdateMemberResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UpdateMemberResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new UpdateMemberResponseData(parcel.readInt(), parcel.readString(), MemberData.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UpdateMemberResponseData[] newArray(int i) {
            return new UpdateMemberResponseData[i];
        }
    }
}
