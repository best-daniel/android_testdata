package com.stytch.sdk.ui.b2b.screens.totpEntry;

import com.stytch.sdk.b2b.network.models.MfaMethod;
import com.stytch.sdk.ui.b2b.BaseViewModel;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.MFAPrimaryInfoState;
import com.stytch.sdk.ui.b2b.data.MFATOTPState;
import com.stytch.sdk.ui.b2b.data.SetNextRoute;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import com.stytch.sdk.ui.b2b.navigation.Routes;
import com.stytch.sdk.ui.b2b.usecases.UseTOTPAuthenticate;
import defpackage.anf;
import defpackage.bb5;
import defpackage.clb;
import defpackage.fv3;
import defpackage.gv9;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.nof;
import defpackage.oq3;
import defpackage.q84;
import defpackage.qj1;
import defpackage.st2;
import defpackage.ut3;
import defpackage.utb;
import defpackage.wye;
import defpackage.x21;
import defpackage.xh3;
import defpackage.z68;
import defpackage.zh3;
import defpackage.zkb;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class TOTPEntryScreenViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final z68 _totpEntryState;
    private final zkb state;
    private final zkb totpEntryState;
    private final UseTOTPAuthenticate useTOTPAuthenticate;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.screens.totpEntry.TOTPEntryScreenViewModel$validateCode$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.screens.totpEntry.TOTPEntryScreenViewModel$validateCode$1", f = "TOTPEntryScreenViewModel.kt", l = {45}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ String $code;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$code = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return TOTPEntryScreenViewModel.this.new AnonymousClass1(this.$code, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Object objM91invokegIAlus;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                UseTOTPAuthenticate useTOTPAuthenticate = TOTPEntryScreenViewModel.this.useTOTPAuthenticate;
                String str = this.$code;
                this.label = 1;
                objM91invokegIAlus = useTOTPAuthenticate.m91invokegIAlus(str, this);
                zh3 zh3Var = zh3.a;
                if (objM91invokegIAlus == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                objM91invokegIAlus = ((gv9) obj).a;
            }
            TOTPEntryScreenViewModel tOTPEntryScreenViewModel = TOTPEntryScreenViewModel.this;
            if (gv9.a(objM91invokegIAlus) != null) {
                tOTPEntryScreenViewModel._totpEntryState.setValue(TOTPEntryScreenState.copy$default((TOTPEntryScreenState) tOTPEntryScreenViewModel._totpEntryState.getValue(), false, false, true, 3, null));
            }
            return iic.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TOTPEntryScreenViewModel(zkb zkbVar, bb5 bb5Var, StytchB2BProductConfig stytchB2BProductConfig) {
        super(zkbVar, bb5Var);
        zkbVar.getClass();
        bb5Var.getClass();
        stytchB2BProductConfig.getClass();
        this.state = zkbVar;
        MFATOTPState mfaTOTPState = ((B2BUIState) zkbVar.getValue()).getMfaTOTPState();
        boolean z = false;
        if (mfaTOTPState != null && mfaTOTPState.isEnrolling()) {
            z = true;
        }
        clb clbVarA = anf.a(new TOTPEntryScreenState(z, isSmsOtpAvailable(((B2BUIState) zkbVar.getValue()).getMfaPrimaryInfoState()), false, 4, null));
        this._totpEntryState = clbVarA;
        this.totpEntryState = qj1.c(clbVarA);
        this.useTOTPAuthenticate = new UseTOTPAuthenticate(zkbVar, stytchB2BProductConfig, new TOTPEntryScreenViewModel$useTOTPAuthenticate$1(this));
    }

    private final boolean isSmsOtpAvailable(MFAPrimaryInfoState mFAPrimaryInfoState) {
        MFATOTPState mfaTOTPState;
        if (mFAPrimaryInfoState == null || (mfaTOTPState = ((B2BUIState) this.state.getValue()).getMfaTOTPState()) == null || mfaTOTPState.isEnrolling()) {
            return false;
        }
        List<MfaMethod> enrolledMfaMethods = mFAPrimaryInfoState.getEnrolledMfaMethods();
        MfaMethod mfaMethod = MfaMethod.SMS;
        return enrolledMfaMethods.contains(mfaMethod) && mFAPrimaryInfoState.getOrganizationMfaOptionsSupported().contains(mfaMethod);
    }

    private final void validateCode(String str) {
        st2 st2VarC = nof.c(this);
        fv3 fv3Var = q84.a;
        wye.e(st2VarC, ut3.c, null, new AnonymousClass1(str, null), 2);
    }

    public final zkb getState$sdk_release() {
        return this.state;
    }

    public final zkb getTotpEntryState() {
        return this.totpEntryState;
    }

    public final void handle(TOTPEntryScreenAction tOTPEntryScreenAction) {
        tOTPEntryScreenAction.getClass();
        if (tOTPEntryScreenAction.equals(TOTPEntryScreenAction.GoToTOTPEnrollment.INSTANCE)) {
            dispatch$sdk_release(new SetNextRoute(Routes.TOTPEnrollment.INSTANCE));
            return;
        }
        if (tOTPEntryScreenAction.equals(TOTPEntryScreenAction.TextMeACode.INSTANCE)) {
            dispatch$sdk_release(new SetNextRoute(Routes.SMSOTPEntry.INSTANCE));
            return;
        }
        if (tOTPEntryScreenAction.equals(TOTPEntryScreenAction.UseRecoveryCode.INSTANCE)) {
            dispatch$sdk_release(new SetNextRoute(Routes.RecoveryCodeEntry.INSTANCE));
        } else if (tOTPEntryScreenAction instanceof TOTPEntryScreenAction.ValidateCode) {
            validateCode(((TOTPEntryScreenAction.ValidateCode) tOTPEntryScreenAction).getCode());
        } else {
            x21.d();
        }
    }
}
