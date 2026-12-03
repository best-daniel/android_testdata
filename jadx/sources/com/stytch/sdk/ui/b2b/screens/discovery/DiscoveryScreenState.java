package com.stytch.sdk.ui.b2b.screens.discovery;

import com.stytch.sdk.b2b.network.models.DiscoveredOrganization;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.ui.shared.data.EmailState;
import defpackage.ksb;
import defpackage.rg6;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class DiscoveryScreenState {
    public static final int $stable = 8;
    private final List<DiscoveredOrganization> discoveredOrganizations;
    private final EmailState emailState;
    private final boolean isCreating;
    private final boolean isExchanging;

    public /* synthetic */ DiscoveryScreenState(boolean z, boolean z2, List list, EmailState emailState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) == 0 ? z2 : false, (i & 4) != 0 ? null : list, (i & 8) != 0 ? new EmailState(null, null, null, null, null, false, false, 127, null) : emailState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DiscoveryScreenState copy$default(DiscoveryScreenState discoveryScreenState, boolean z, boolean z2, List list, EmailState emailState, int i, Object obj) {
        if ((i & 1) != 0) {
            z = discoveryScreenState.isCreating;
        }
        if ((i & 2) != 0) {
            z2 = discoveryScreenState.isExchanging;
        }
        if ((i & 4) != 0) {
            list = discoveryScreenState.discoveredOrganizations;
        }
        if ((i & 8) != 0) {
            emailState = discoveryScreenState.emailState;
        }
        return discoveryScreenState.copy(z, z2, list, emailState);
    }

    public final boolean component1() {
        return this.isCreating;
    }

    public final boolean component2() {
        return this.isExchanging;
    }

    public final List<DiscoveredOrganization> component3() {
        return this.discoveredOrganizations;
    }

    public final EmailState component4() {
        return this.emailState;
    }

    public final DiscoveryScreenState copy(boolean z, boolean z2, List<DiscoveredOrganization> list, EmailState emailState) {
        emailState.getClass();
        return new DiscoveryScreenState(z, z2, list, emailState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiscoveryScreenState)) {
            return false;
        }
        DiscoveryScreenState discoveryScreenState = (DiscoveryScreenState) obj;
        return this.isCreating == discoveryScreenState.isCreating && this.isExchanging == discoveryScreenState.isExchanging && rg6.d(this.discoveredOrganizations, discoveryScreenState.discoveredOrganizations) && rg6.d(this.emailState, discoveryScreenState.emailState);
    }

    public final List<DiscoveredOrganization> getDiscoveredOrganizations() {
        return this.discoveredOrganizations;
    }

    public final EmailState getEmailState() {
        return this.emailState;
    }

    public int hashCode() {
        int i = ksb.i(Boolean.hashCode(this.isCreating) * 31, 31, this.isExchanging);
        List<DiscoveredOrganization> list = this.discoveredOrganizations;
        return this.emailState.hashCode() + ((i + (list == null ? 0 : list.hashCode())) * 31);
    }

    public final boolean isCreating() {
        return this.isCreating;
    }

    public final boolean isExchanging() {
        return this.isExchanging;
    }

    public String toString() {
        return "DiscoveryScreenState(isCreating=" + this.isCreating + ", isExchanging=" + this.isExchanging + ", discoveredOrganizations=" + this.discoveredOrganizations + ", emailState=" + this.emailState + ")";
    }

    public DiscoveryScreenState(boolean z, boolean z2, List<DiscoveredOrganization> list, EmailState emailState) {
        emailState.getClass();
        this.isCreating = z;
        this.isExchanging = z2;
        this.discoveredOrganizations = list;
        this.emailState = emailState;
    }

    public DiscoveryScreenState() {
        this(false, false, null, null, 15, null);
    }
}
