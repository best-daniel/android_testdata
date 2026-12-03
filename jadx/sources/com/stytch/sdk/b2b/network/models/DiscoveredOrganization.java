package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class DiscoveredOrganization implements Parcelable {
    private final boolean memberAuthenticated;
    private final Membership membership;
    private final MFARequired mfaRequired;
    private final OrganizationData organization;
    private final PrimaryRequired primaryRequired;
    public static final Parcelable.Creator<DiscoveredOrganization> CREATOR = new Creator();
    public static final int $stable = 8;

    public DiscoveredOrganization(OrganizationData organizationData, Membership membership, @zm6(name = "member_authenticated") boolean z, @zm6(name = "primary_required") PrimaryRequired primaryRequired, @zm6(name = "mfa_required") MFARequired mFARequired) {
        organizationData.getClass();
        membership.getClass();
        this.organization = organizationData;
        this.membership = membership;
        this.memberAuthenticated = z;
        this.primaryRequired = primaryRequired;
        this.mfaRequired = mFARequired;
    }

    public static /* synthetic */ DiscoveredOrganization copy$default(DiscoveredOrganization discoveredOrganization, OrganizationData organizationData, Membership membership, boolean z, PrimaryRequired primaryRequired, MFARequired mFARequired, int i, Object obj) {
        if ((i & 1) != 0) {
            organizationData = discoveredOrganization.organization;
        }
        if ((i & 2) != 0) {
            membership = discoveredOrganization.membership;
        }
        if ((i & 4) != 0) {
            z = discoveredOrganization.memberAuthenticated;
        }
        if ((i & 8) != 0) {
            primaryRequired = discoveredOrganization.primaryRequired;
        }
        if ((i & 16) != 0) {
            mFARequired = discoveredOrganization.mfaRequired;
        }
        MFARequired mFARequired2 = mFARequired;
        boolean z2 = z;
        return discoveredOrganization.copy(organizationData, membership, z2, primaryRequired, mFARequired2);
    }

    public final OrganizationData component1() {
        return this.organization;
    }

    public final Membership component2() {
        return this.membership;
    }

    public final boolean component3() {
        return this.memberAuthenticated;
    }

    public final PrimaryRequired component4() {
        return this.primaryRequired;
    }

    public final MFARequired component5() {
        return this.mfaRequired;
    }

    public final DiscoveredOrganization copy(OrganizationData organizationData, Membership membership, @zm6(name = "member_authenticated") boolean z, @zm6(name = "primary_required") PrimaryRequired primaryRequired, @zm6(name = "mfa_required") MFARequired mFARequired) {
        organizationData.getClass();
        membership.getClass();
        return new DiscoveredOrganization(organizationData, membership, z, primaryRequired, mFARequired);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiscoveredOrganization)) {
            return false;
        }
        DiscoveredOrganization discoveredOrganization = (DiscoveredOrganization) obj;
        return rg6.d(this.organization, discoveredOrganization.organization) && rg6.d(this.membership, discoveredOrganization.membership) && this.memberAuthenticated == discoveredOrganization.memberAuthenticated && rg6.d(this.primaryRequired, discoveredOrganization.primaryRequired) && rg6.d(this.mfaRequired, discoveredOrganization.mfaRequired);
    }

    public final boolean getMemberAuthenticated() {
        return this.memberAuthenticated;
    }

    public final Membership getMembership() {
        return this.membership;
    }

    public final MFARequired getMfaRequired() {
        return this.mfaRequired;
    }

    public final OrganizationData getOrganization() {
        return this.organization;
    }

    public final PrimaryRequired getPrimaryRequired() {
        return this.primaryRequired;
    }

    public int hashCode() {
        int i = ksb.i((this.membership.hashCode() + (this.organization.hashCode() * 31)) * 31, 31, this.memberAuthenticated);
        PrimaryRequired primaryRequired = this.primaryRequired;
        int iHashCode = (i + (primaryRequired == null ? 0 : primaryRequired.hashCode())) * 31;
        MFARequired mFARequired = this.mfaRequired;
        return iHashCode + (mFARequired != null ? mFARequired.hashCode() : 0);
    }

    public String toString() {
        return "DiscoveredOrganization(organization=" + this.organization + ", membership=" + this.membership + ", memberAuthenticated=" + this.memberAuthenticated + ", primaryRequired=" + this.primaryRequired + ", mfaRequired=" + this.mfaRequired + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.organization.writeToParcel(parcel, i);
        this.membership.writeToParcel(parcel, i);
        parcel.writeInt(this.memberAuthenticated ? 1 : 0);
        PrimaryRequired primaryRequired = this.primaryRequired;
        if (primaryRequired == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            primaryRequired.writeToParcel(parcel, i);
        }
        MFARequired mFARequired = this.mfaRequired;
        if (mFARequired == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mFARequired.writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<DiscoveredOrganization> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DiscoveredOrganization createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DiscoveredOrganization(OrganizationData.CREATOR.createFromParcel(parcel), Membership.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readInt() == 0 ? null : PrimaryRequired.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? MFARequired.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DiscoveredOrganization[] newArray(int i) {
            return new DiscoveredOrganization[i];
        }
    }
}
