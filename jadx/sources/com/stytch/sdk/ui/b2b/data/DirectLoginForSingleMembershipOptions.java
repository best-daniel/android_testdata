package com.stytch.sdk.ui.b2b.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
@in6(generateAdapter = true)
public final class DirectLoginForSingleMembershipOptions implements Parcelable {
    private final boolean ignoreInvites;
    private final boolean ignoreJitProvisioning;
    private final boolean status;
    public static final Parcelable.Creator<DirectLoginForSingleMembershipOptions> CREATOR = new Creator();
    public static final int $stable = 8;

    public DirectLoginForSingleMembershipOptions(boolean z, boolean z2, boolean z3) {
        this.status = z;
        this.ignoreInvites = z2;
        this.ignoreJitProvisioning = z3;
    }

    public static /* synthetic */ DirectLoginForSingleMembershipOptions copy$default(DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptions, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = directLoginForSingleMembershipOptions.status;
        }
        if ((i & 2) != 0) {
            z2 = directLoginForSingleMembershipOptions.ignoreInvites;
        }
        if ((i & 4) != 0) {
            z3 = directLoginForSingleMembershipOptions.ignoreJitProvisioning;
        }
        return directLoginForSingleMembershipOptions.copy(z, z2, z3);
    }

    public final boolean component1() {
        return this.status;
    }

    public final boolean component2() {
        return this.ignoreInvites;
    }

    public final boolean component3() {
        return this.ignoreJitProvisioning;
    }

    public final DirectLoginForSingleMembershipOptions copy(boolean z, boolean z2, boolean z3) {
        return new DirectLoginForSingleMembershipOptions(z, z2, z3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DirectLoginForSingleMembershipOptions)) {
            return false;
        }
        DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptions = (DirectLoginForSingleMembershipOptions) obj;
        return this.status == directLoginForSingleMembershipOptions.status && this.ignoreInvites == directLoginForSingleMembershipOptions.ignoreInvites && this.ignoreJitProvisioning == directLoginForSingleMembershipOptions.ignoreJitProvisioning;
    }

    public final boolean getIgnoreInvites() {
        return this.ignoreInvites;
    }

    public final boolean getIgnoreJitProvisioning() {
        return this.ignoreJitProvisioning;
    }

    public final boolean getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Boolean.hashCode(this.ignoreJitProvisioning) + ksb.i(Boolean.hashCode(this.status) * 31, 31, this.ignoreInvites);
    }

    public String toString() {
        boolean z = this.status;
        boolean z2 = this.ignoreInvites;
        boolean z3 = this.ignoreJitProvisioning;
        StringBuilder sb = new StringBuilder("DirectLoginForSingleMembershipOptions(status=");
        sb.append(z);
        sb.append(", ignoreInvites=");
        sb.append(z2);
        sb.append(", ignoreJitProvisioning=");
        return hh3.m(sb, z3, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.status ? 1 : 0);
        parcel.writeInt(this.ignoreInvites ? 1 : 0);
        parcel.writeInt(this.ignoreJitProvisioning ? 1 : 0);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<DirectLoginForSingleMembershipOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DirectLoginForSingleMembershipOptions createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DirectLoginForSingleMembershipOptions(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DirectLoginForSingleMembershipOptions[] newArray(int i) {
            return new DirectLoginForSingleMembershipOptions[i];
        }
    }
}
