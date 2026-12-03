package com.stytch.sdk.ui.b2b.extensions;

import com.stytch.sdk.b2b.network.models.EmailJitProvisioning;
import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import defpackage.bn4;
import defpackage.jv2;
import defpackage.sob;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class InternalOrganizationDataExtKt {
    public static final boolean emailEligibleForJITProvisioning(InternalOrganizationData internalOrganizationData, String str) {
        internalOrganizationData.getClass();
        str.getClass();
        String str2 = (String) jv2.W(sob.Y(str, new String[]{"@"}, 6));
        boolean z = internalOrganizationData.getEmailJitProvisioning() == EmailJitProvisioning.NOT_ALLOWED;
        boolean z2 = internalOrganizationData.getEmailJitProvisioning() == EmailJitProvisioning.RESTRICTED;
        List<String> emailAllowedDomains = internalOrganizationData.getEmailAllowedDomains();
        if (emailAllowedDomains == null) {
            emailAllowedDomains = bn4.a;
        }
        return z || (z2 && emailAllowedDomains.contains(str2));
    }
}
