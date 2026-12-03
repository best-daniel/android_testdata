package com.stytch.sdk.ui.b2b.screens.emailConfirmation;

import com.stytch.sdk.ui.b2b.BaseViewModel;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.ResetEverything;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import com.stytch.sdk.ui.b2b.usecases.UseSendCorrectPasswordReset;
import defpackage.anf;
import defpackage.bb5;
import defpackage.clb;
import defpackage.nof;
import defpackage.qj1;
import defpackage.rg6;
import defpackage.z68;
import defpackage.zkb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class EmailConfirmationScreenViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private z68 _emailConfirmationScreenState;
    private final zkb emailConfirmationScreenState;
    private EmailConfirmationScreenRoute route;
    private final zkb state;
    private final UseSendCorrectPasswordReset useSendCorrectPasswordReset;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailConfirmationScreenViewModel(zkb zkbVar, bb5 bb5Var, StytchB2BProductConfig stytchB2BProductConfig) {
        super(zkbVar, bb5Var);
        zkbVar.getClass();
        bb5Var.getClass();
        stytchB2BProductConfig.getClass();
        this.state = zkbVar;
        this.useSendCorrectPasswordReset = new UseSendCorrectPasswordReset(nof.c(this), zkbVar, new EmailConfirmationScreenViewModel$useSendCorrectPasswordReset$1(this), stytchB2BProductConfig, new EmailConfirmationScreenViewModel$useSendCorrectPasswordReset$2(this), new EmailConfirmationScreenViewModel$useSendCorrectPasswordReset$3(this));
        clb clbVarA = anf.a(EmailConfirmationScreenState.Loading.INSTANCE);
        this._emailConfirmationScreenState = clbVarA;
        this.emailConfirmationScreenState = qj1.c(clbVarA);
    }

    private final void emitState() {
        EmailConfirmationScreenRoute emailConfirmationScreenRoute = this.route;
        if (emailConfirmationScreenRoute != null) {
            this._emailConfirmationScreenState.setValue(emailConfirmationScreenRoute.toState(((B2BUIState) this.state.getValue()).getEmailState().getEmailAddress()));
        }
    }

    private final void resendPasswordResetEmail() {
        this.useSendCorrectPasswordReset.invoke();
    }

    private final void resetEverything() {
        dispatch$sdk_release(ResetEverything.INSTANCE);
    }

    public final zkb getEmailConfirmationScreenState() {
        return this.emailConfirmationScreenState;
    }

    public final EmailConfirmationScreenRoute getRoute$sdk_release() {
        return this.route;
    }

    public final zkb getState$sdk_release() {
        return this.state;
    }

    public final void onBottomTextClicked() {
        EmailConfirmationScreenRoute emailConfirmationScreenRoute = this.route;
        if (rg6.d(emailConfirmationScreenRoute, EmailConfirmationScreenRoute.EmailConfirmation.INSTANCE)) {
            resetEverything();
        } else if (rg6.d(emailConfirmationScreenRoute, EmailConfirmationScreenRoute.PasswordSetNewConfirmation.INSTANCE) || rg6.d(emailConfirmationScreenRoute, EmailConfirmationScreenRoute.PasswordResetVerifyConfirmation.INSTANCE)) {
            resendPasswordResetEmail();
        }
    }

    public final void setRoute$sdk_release(EmailConfirmationScreenRoute emailConfirmationScreenRoute) {
        this.route = emailConfirmationScreenRoute;
        emitState();
    }
}
