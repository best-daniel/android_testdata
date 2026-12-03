package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class B2BSearchMemberResponseData implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<B2BSearchMemberResponseData> CREATOR = new Creator();
    private final InternalMemberData member;

    public /* synthetic */ B2BSearchMemberResponseData(InternalMemberData internalMemberData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : internalMemberData);
    }

    public static /* synthetic */ B2BSearchMemberResponseData copy$default(B2BSearchMemberResponseData b2BSearchMemberResponseData, InternalMemberData internalMemberData, int i, Object obj) {
        if ((i & 1) != 0) {
            internalMemberData = b2BSearchMemberResponseData.member;
        }
        return b2BSearchMemberResponseData.copy(internalMemberData);
    }

    public final InternalMemberData component1() {
        return this.member;
    }

    public final B2BSearchMemberResponseData copy(InternalMemberData internalMemberData) {
        return new B2BSearchMemberResponseData(internalMemberData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B2BSearchMemberResponseData) && rg6.d(this.member, ((B2BSearchMemberResponseData) obj).member);
    }

    public final InternalMemberData getMember() {
        return this.member;
    }

    public int hashCode() {
        InternalMemberData internalMemberData = this.member;
        if (internalMemberData == null) {
            return 0;
        }
        return internalMemberData.hashCode();
    }

    public String toString() {
        return "B2BSearchMemberResponseData(member=" + this.member + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        InternalMemberData internalMemberData = this.member;
        if (internalMemberData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            internalMemberData.writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BSearchMemberResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSearchMemberResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new B2BSearchMemberResponseData(parcel.readInt() == 0 ? null : InternalMemberData.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BSearchMemberResponseData[] newArray(int i) {
            return new B2BSearchMemberResponseData[i];
        }
    }

    public B2BSearchMemberResponseData(InternalMemberData internalMemberData) {
        this.member = internalMemberData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public B2BSearchMemberResponseData() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
