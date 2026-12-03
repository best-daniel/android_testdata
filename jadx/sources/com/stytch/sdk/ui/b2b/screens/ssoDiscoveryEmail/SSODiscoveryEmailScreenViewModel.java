package com.stytch.sdk.ui.b2b.screens.ssoDiscoveryEmail;

import com.stytch.sdk.ui.b2b.BaseViewModel;
import com.stytch.sdk.ui.b2b.data.ResetEverything;
import com.stytch.sdk.ui.b2b.usecases.UseSSODiscoveryConnections;
import com.stytch.sdk.ui.b2b.usecases.UseUpdateMemberEmailAddress;
import com.stytch.sdk.ui.b2b.usecases.UseUpdateMemberEmailShouldBeValidated;
import defpackage.bb5;
import defpackage.nof;
import defpackage.x21;
import defpackage.zkb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SSODiscoveryEmailScreenViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final zkb state;
    private final UseSSODiscoveryConnections useSSODiscoveryConnections;
    private final UseUpdateMemberEmailAddress useUpdateMemberEmailAddress;
    private final UseUpdateMemberEmailShouldBeValidated useUpdateMemberEmailShouldBeValidated;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SSODiscoveryEmailScreenViewModel(zkb zkbVar, bb5 bb5Var) {
        super(zkbVar, bb5Var);
        zkbVar.getClass();
        bb5Var.getClass();
        this.state = zkbVar;
        this.useUpdateMemberEmailAddress = new UseUpdateMemberEmailAddress(zkbVar, new SSODiscoveryEmailScreenViewModel$useUpdateMemberEmailAddress$1(this));
        this.useUpdateMemberEmailShouldBeValidated = new UseUpdateMemberEmailShouldBeValidated(zkbVar, new SSODiscoveryEmailScreenViewModel$useUpdateMemberEmailShouldBeValidated$1(this));
        this.useSSODiscoveryConnections = new UseSSODiscoveryConnections(nof.c(this), zkbVar, new SSODiscoveryEmailScreenViewModel$useSSODiscoveryConnections$1(this), new SSODiscoveryEmailScreenViewModel$useSSODiscoveryConnections$2(this));
    }

    public final zkb getState$sdk_release() {
        return this.state;
    }

    public final void handle(SSODiscoveryEmailScreenAction sSODiscoveryEmailScreenAction) {
        sSODiscoveryEmailScreenAction.getClass();
        if (sSODiscoveryEmailScreenAction.equals(SSODiscoveryEmailScreenAction.ResetEverything.INSTANCE)) {
            dispatch$sdk_release(ResetEverything.INSTANCE);
            return;
        }
        if (sSODiscoveryEmailScreenAction.equals(SSODiscoveryEmailScreenAction.SetEmailShouldBeValidated.INSTANCE)) {
            this.useUpdateMemberEmailShouldBeValidated.invoke(true);
            return;
        }
        if (sSODiscoveryEmailScreenAction instanceof SSODiscoveryEmailScreenAction.UpdateMemberEmailAddress) {
            this.useUpdateMemberEmailAddress.invoke(((SSODiscoveryEmailScreenAction.UpdateMemberEmailAddress) sSODiscoveryEmailScreenAction).getEmailAddress());
        } else if (sSODiscoveryEmailScreenAction.equals(SSODiscoveryEmailScreenAction.UseSSODiscoveryConnections.INSTANCE)) {
            this.useSSODiscoveryConnections.invoke();
        } else {
            x21.d();
        }
    }
}
