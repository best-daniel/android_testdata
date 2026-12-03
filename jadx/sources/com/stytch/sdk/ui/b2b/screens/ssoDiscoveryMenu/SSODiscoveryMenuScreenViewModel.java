package com.stytch.sdk.ui.b2b.screens.ssoDiscoveryMenu;

import com.stytch.sdk.ui.b2b.BaseViewModel;
import com.stytch.sdk.ui.b2b.data.ResetEverything;
import com.stytch.sdk.ui.b2b.usecases.UseSSOStart;
import defpackage.bb5;
import defpackage.x21;
import defpackage.zkb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SSODiscoveryMenuScreenViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final zkb state;
    private final UseSSOStart useSSOStart;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SSODiscoveryMenuScreenViewModel(zkb zkbVar, bb5 bb5Var) {
        super(zkbVar, bb5Var);
        zkbVar.getClass();
        bb5Var.getClass();
        this.state = zkbVar;
        this.useSSOStart = new UseSSOStart();
    }

    public final zkb getState$sdk_release() {
        return this.state;
    }

    public final void handle(SSODiscoveryMenuScreenAction sSODiscoveryMenuScreenAction) {
        sSODiscoveryMenuScreenAction.getClass();
        if (sSODiscoveryMenuScreenAction.equals(SSODiscoveryMenuScreenAction.ResetEverything.INSTANCE)) {
            dispatch$sdk_release(ResetEverything.INSTANCE);
        } else if (!(sSODiscoveryMenuScreenAction instanceof SSODiscoveryMenuScreenAction.SSOStart)) {
            x21.d();
        } else {
            SSODiscoveryMenuScreenAction.SSOStart sSOStart = (SSODiscoveryMenuScreenAction.SSOStart) sSODiscoveryMenuScreenAction;
            this.useSSOStart.invoke(sSOStart.getActivity(), sSOStart.getConnectionId());
        }
    }
}
