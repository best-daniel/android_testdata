package com.stytch.sdk.ui.b2b.screens.totpEnrollment;

import com.stytch.sdk.ui.b2b.BaseViewModel;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.SetNextRoute;
import com.stytch.sdk.ui.b2b.data.SetPostAuthScreen;
import com.stytch.sdk.ui.b2b.navigation.Routes;
import com.stytch.sdk.ui.b2b.usecases.UseTOTPCreate;
import defpackage.anf;
import defpackage.bb5;
import defpackage.clb;
import defpackage.nof;
import defpackage.qj1;
import defpackage.x21;
import defpackage.z68;
import defpackage.zkb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class TOTPEnrollmentScreenViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final z68 _totpState;
    private final zkb state;
    private final zkb totpState;
    private final UseTOTPCreate useTOTPCreate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TOTPEnrollmentScreenViewModel(zkb zkbVar, bb5 bb5Var) {
        super(zkbVar, bb5Var);
        zkbVar.getClass();
        bb5Var.getClass();
        this.state = zkbVar;
        clb clbVarA = anf.a(((B2BUIState) zkbVar.getValue()).getMfaTOTPState());
        this._totpState = clbVarA;
        this.totpState = qj1.c(clbVarA);
        this.useTOTPCreate = new UseTOTPCreate(nof.c(this), zkbVar, new TOTPEnrollmentScreenViewModel$useTOTPCreate$1(this), new TOTPEnrollmentScreenViewModel$useTOTPCreate$2(this));
    }

    public final zkb getState$sdk_release() {
        return this.state;
    }

    public final zkb getTotpState() {
        return this.totpState;
    }

    public final void handle(TOTPEnrollmentScreenAction tOTPEnrollmentScreenAction) {
        tOTPEnrollmentScreenAction.getClass();
        if (tOTPEnrollmentScreenAction.equals(TOTPEnrollmentScreenAction.GoToCodeEntry.INSTANCE)) {
            dispatch$sdk_release(new SetNextRoute(Routes.TOTPEntry.INSTANCE));
        } else if (tOTPEnrollmentScreenAction.equals(TOTPEnrollmentScreenAction.GoToMFAEnrollment.INSTANCE)) {
            dispatch$sdk_release(new SetNextRoute(Routes.MFAEnrollmentSelection.INSTANCE));
        } else {
            x21.d();
        }
    }

    public final void onScreenLoad() {
        dispatch$sdk_release(new SetPostAuthScreen(Routes.RecoveryCodeSave.INSTANCE));
        if (((B2BUIState) this.state.getValue()).getMfaTOTPState() == null) {
            this.useTOTPCreate.invoke();
        }
    }
}
