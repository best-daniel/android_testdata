package com.stytch.sdk.ui.b2b.extensions;

import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import com.stytch.sdk.b2b.network.models.OrganizationData;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class OrganizationDataExtKt {
    public static final InternalOrganizationData toInternalOrganizationData(OrganizationData organizationData) {
        organizationData.getClass();
        return new InternalOrganizationData(organizationData.getOrganizationId(), organizationData.getOrganizationName(), organizationData.getOrganizationLogoUrl(), organizationData.getOrganizationSlug(), organizationData.getSsoActiveConnections(), organizationData.getSsoDefaultConnectionId(), organizationData.getEmailAllowedDomains(), organizationData.getEmailJitProvisioning(), organizationData.getEmailInvites(), organizationData.getAuthMethods(), organizationData.getAllowedAuthMethods());
    }
}
