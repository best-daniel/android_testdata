package com.stytch.sdk.ui.b2b.data;

import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SetActiveOrganization implements B2BUIAction {
    public static final int $stable = 8;
    private final InternalOrganizationData organization;

    public SetActiveOrganization(InternalOrganizationData internalOrganizationData) {
        internalOrganizationData.getClass();
        this.organization = internalOrganizationData;
    }

    public static /* synthetic */ SetActiveOrganization copy$default(SetActiveOrganization setActiveOrganization, InternalOrganizationData internalOrganizationData, int i, Object obj) {
        if ((i & 1) != 0) {
            internalOrganizationData = setActiveOrganization.organization;
        }
        return setActiveOrganization.copy(internalOrganizationData);
    }

    public final InternalOrganizationData component1() {
        return this.organization;
    }

    public final SetActiveOrganization copy(InternalOrganizationData internalOrganizationData) {
        internalOrganizationData.getClass();
        return new SetActiveOrganization(internalOrganizationData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SetActiveOrganization) && rg6.d(this.organization, ((SetActiveOrganization) obj).organization);
    }

    public final InternalOrganizationData getOrganization() {
        return this.organization;
    }

    public int hashCode() {
        return this.organization.hashCode();
    }

    public String toString() {
        return "SetActiveOrganization(organization=" + this.organization + ")";
    }
}
