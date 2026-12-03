package com.stytch.sdk.ui.b2b;

import com.stytch.sdk.ui.b2b.data.B2BUIState;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BAuthenticationActivityKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final RootAppState toRootAppState(B2BUIState b2BUIState) {
        return new RootAppState(b2BUIState.getCurrentRoute(), b2BUIState.getDeeplinkTokenPair(), b2BUIState.isLoading(), b2BUIState.getErrorDetails());
    }
}
