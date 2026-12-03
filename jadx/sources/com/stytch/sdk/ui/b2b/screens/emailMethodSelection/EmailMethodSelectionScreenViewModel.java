package com.stytch.sdk.ui.b2b.screens.emailMethodSelection;

import com.stytch.sdk.b2b.network.models.AllowedAuthMethods;
import com.stytch.sdk.ui.b2b.BaseViewModel;
import com.stytch.sdk.ui.b2b.data.AuthFlowType;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import com.stytch.sdk.ui.b2b.usecases.UseEmailOTPDiscoverySend;
import com.stytch.sdk.ui.b2b.usecases.UseEmailOTPLoginOrSignup;
import com.stytch.sdk.ui.b2b.usecases.UseMagicLinksDiscoverySend;
import com.stytch.sdk.ui.b2b.usecases.UseMagicLinksEmailLoginOrSignup;
import defpackage.bb5;
import defpackage.nof;
import defpackage.zkb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class EmailMethodSelectionScreenViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final zkb state;
    private final UseEmailOTPDiscoverySend useEmailOTPDiscoverySend;
    private final UseEmailOTPLoginOrSignup useEmailOTPLoginOrSignup;
    private final UseMagicLinksDiscoverySend useMagicLinksDiscoverySend;
    private final UseMagicLinksEmailLoginOrSignup useMagicLinksEmailLoginOrSignup;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailMethodSelectionScreenViewModel(zkb zkbVar, bb5 bb5Var, StytchB2BProductConfig stytchB2BProductConfig) {
        super(zkbVar, bb5Var);
        zkbVar.getClass();
        bb5Var.getClass();
        stytchB2BProductConfig.getClass();
        this.state = zkbVar;
        this.useMagicLinksEmailLoginOrSignup = new UseMagicLinksEmailLoginOrSignup(nof.c(this), zkbVar, new EmailMethodSelectionScreenViewModel$useMagicLinksEmailLoginOrSignup$1(this), stytchB2BProductConfig, new EmailMethodSelectionScreenViewModel$useMagicLinksEmailLoginOrSignup$2(this));
        this.useMagicLinksDiscoverySend = new UseMagicLinksDiscoverySend(nof.c(this), stytchB2BProductConfig, zkbVar, new EmailMethodSelectionScreenViewModel$useMagicLinksDiscoverySend$1(this), new EmailMethodSelectionScreenViewModel$useMagicLinksDiscoverySend$2(this));
        this.useEmailOTPLoginOrSignup = new UseEmailOTPLoginOrSignup(nof.c(this), zkbVar, new EmailMethodSelectionScreenViewModel$useEmailOTPLoginOrSignup$1(this), stytchB2BProductConfig, new EmailMethodSelectionScreenViewModel$useEmailOTPLoginOrSignup$2(this));
        this.useEmailOTPDiscoverySend = new UseEmailOTPDiscoverySend(nof.c(this), zkbVar, new EmailMethodSelectionScreenViewModel$useEmailOTPDiscoverySend$1(this), stytchB2BProductConfig, new EmailMethodSelectionScreenViewModel$useEmailOTPDiscoverySend$2(this));
    }

    public final zkb getState$sdk_release() {
        return this.state;
    }

    public final void selectMethod(AllowedAuthMethods allowedAuthMethods) {
        allowedAuthMethods.getClass();
        if (allowedAuthMethods == AllowedAuthMethods.MAGIC_LINK) {
            if (((B2BUIState) this.state.getValue()).getAuthFlowType() == AuthFlowType.ORGANIZATION) {
                this.useMagicLinksEmailLoginOrSignup.invoke();
                return;
            } else {
                this.useMagicLinksDiscoverySend.invoke();
                return;
            }
        }
        if (allowedAuthMethods == AllowedAuthMethods.EMAIL_OTP) {
            if (((B2BUIState) this.state.getValue()).getAuthFlowType() == AuthFlowType.ORGANIZATION) {
                this.useEmailOTPLoginOrSignup.invoke();
            } else {
                this.useEmailOTPDiscoverySend.invoke();
            }
        }
    }
}
