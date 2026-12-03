package com.stytch.sdk.ui.b2b.data;

import com.stytch.sdk.b2b.network.models.DiscoveredOrganization;
import defpackage.ih1;
import defpackage.rg6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SetDiscoveredOrganizations implements B2BUIAction {
    public static final int $stable = 8;
    private final List<DiscoveredOrganization> discoveredOrganizations;

    public SetDiscoveredOrganizations(List<DiscoveredOrganization> list) {
        list.getClass();
        this.discoveredOrganizations = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SetDiscoveredOrganizations copy$default(SetDiscoveredOrganizations setDiscoveredOrganizations, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = setDiscoveredOrganizations.discoveredOrganizations;
        }
        return setDiscoveredOrganizations.copy(list);
    }

    public final List<DiscoveredOrganization> component1() {
        return this.discoveredOrganizations;
    }

    public final SetDiscoveredOrganizations copy(List<DiscoveredOrganization> list) {
        list.getClass();
        return new SetDiscoveredOrganizations(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SetDiscoveredOrganizations) && rg6.d(this.discoveredOrganizations, ((SetDiscoveredOrganizations) obj).discoveredOrganizations);
    }

    public final List<DiscoveredOrganization> getDiscoveredOrganizations() {
        return this.discoveredOrganizations;
    }

    public int hashCode() {
        return this.discoveredOrganizations.hashCode();
    }

    public String toString() {
        return ih1.i("SetDiscoveredOrganizations(discoveredOrganizations=", ")", this.discoveredOrganizations);
    }
}
