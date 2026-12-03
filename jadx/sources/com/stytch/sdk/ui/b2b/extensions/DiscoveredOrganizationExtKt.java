package com.stytch.sdk.ui.b2b.extensions;

import com.stytch.sdk.b2b.network.models.DiscoveredOrganization;
import com.stytch.sdk.ui.b2b.data.DirectLoginForSingleMembershipOptions;
import defpackage.kv2;
import defpackage.rg6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class DiscoveredOrganizationExtKt {
    private static final List<String> invitedTypes = kv2.n("pending_member", "invited_member");
    private static final List<String> jitEligible = kv2.n("eligible_to_join_by_email_domain", "eligible_to_join_by_oauth_tenant");

    public static final List<String> getInvitedTypes() {
        return invitedTypes;
    }

    public static final List<String> getJitEligible() {
        return jitEligible;
    }

    public static final DiscoveredOrganization shouldAllowDirectLoginToOrganization(List<DiscoveredOrganization> list, DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptions) {
        boolean z;
        list.getClass();
        if (directLoginForSingleMembershipOptions == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (rg6.d(((DiscoveredOrganization) obj).getMembership().getType(), "active_member")) {
                arrayList.add(obj);
            }
        }
        if (list.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    DiscoveredOrganization discoveredOrganization = (DiscoveredOrganization) it.next();
                    if ((invitedTypes.contains(discoveredOrganization.getMembership().getType()) && !directLoginForSingleMembershipOptions.getIgnoreInvites()) || (jitEligible.contains(discoveredOrganization.getMembership().getType()) && !directLoginForSingleMembershipOptions.getIgnoreJitProvisioning())) {
                        z = true;
                    }
                } else {
                    z = false;
                }
            }
        }
        if (arrayList.size() != 1 || z) {
            return null;
        }
        return (DiscoveredOrganization) arrayList.get(0);
    }

    public static /* synthetic */ DiscoveredOrganization shouldAllowDirectLoginToOrganization$default(List list, DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptions, int i, Object obj) {
        if ((i & 1) != 0) {
            directLoginForSingleMembershipOptions = null;
        }
        return shouldAllowDirectLoginToOrganization(list, directLoginForSingleMembershipOptions);
    }
}
