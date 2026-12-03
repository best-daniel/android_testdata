package com.stytch.sdk.ui.b2b.screens.discovery;

import com.stytch.sdk.ui.b2b.data.B2BUIState;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class DiscoveryScreenViewModelKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final DiscoveryScreenState discoveryScreenStateMapper(boolean z, boolean z2, B2BUIState b2BUIState) {
        return new DiscoveryScreenState(z, z2, b2BUIState.getDiscoveredOrganizations(), b2BUIState.getEmailState());
    }
}
