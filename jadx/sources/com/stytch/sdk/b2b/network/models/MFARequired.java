package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.rg6;
import defpackage.zm6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class MFARequired implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<MFARequired> CREATOR = new Creator();
    private final MemberOptions memberOptions;
    private final String secondaryAuthInitiated;

    public /* synthetic */ MFARequired(MemberOptions memberOptions, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : memberOptions, (i & 2) != 0 ? null : str);
    }

    public static /* synthetic */ MFARequired copy$default(MFARequired mFARequired, MemberOptions memberOptions, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            memberOptions = mFARequired.memberOptions;
        }
        if ((i & 2) != 0) {
            str = mFARequired.secondaryAuthInitiated;
        }
        return mFARequired.copy(memberOptions, str);
    }

    public final MemberOptions component1() {
        return this.memberOptions;
    }

    public final String component2() {
        return this.secondaryAuthInitiated;
    }

    public final MFARequired copy(@zm6(name = "member_options") MemberOptions memberOptions, @zm6(name = "secondary_auth_initiated") String str) {
        return new MFARequired(memberOptions, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MFARequired)) {
            return false;
        }
        MFARequired mFARequired = (MFARequired) obj;
        return rg6.d(this.memberOptions, mFARequired.memberOptions) && rg6.d(this.secondaryAuthInitiated, mFARequired.secondaryAuthInitiated);
    }

    public final MemberOptions getMemberOptions() {
        return this.memberOptions;
    }

    public final String getSecondaryAuthInitiated() {
        return this.secondaryAuthInitiated;
    }

    public int hashCode() {
        MemberOptions memberOptions = this.memberOptions;
        int iHashCode = (memberOptions == null ? 0 : memberOptions.hashCode()) * 31;
        String str = this.secondaryAuthInitiated;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "MFARequired(memberOptions=" + this.memberOptions + ", secondaryAuthInitiated=" + this.secondaryAuthInitiated + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        MemberOptions memberOptions = this.memberOptions;
        if (memberOptions == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            memberOptions.writeToParcel(parcel, i);
        }
        parcel.writeString(this.secondaryAuthInitiated);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<MFARequired> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MFARequired createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new MFARequired(parcel.readInt() == 0 ? null : MemberOptions.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MFARequired[] newArray(int i) {
            return new MFARequired[i];
        }
    }

    public MFARequired(@zm6(name = "member_options") MemberOptions memberOptions, @zm6(name = "secondary_auth_initiated") String str) {
        this.memberOptions = memberOptions;
        this.secondaryAuthInitiated = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MFARequired() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
