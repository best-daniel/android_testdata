package com.stytch.sdk.ui.b2b.screens.emailOTPEntry;

import com.stytch.sdk.R;
import com.stytch.sdk.common.errors.StytchError;
import com.stytch.sdk.ui.b2b.BaseViewModel;
import com.stytch.sdk.ui.b2b.data.AuthFlowType;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import com.stytch.sdk.ui.b2b.usecases.UseEmailOTPAuthenticate;
import com.stytch.sdk.ui.b2b.usecases.UseEmailOTPDiscoveryAuthenticate;
import com.stytch.sdk.ui.b2b.usecases.UseEmailOTPDiscoverySend;
import com.stytch.sdk.ui.b2b.usecases.UseEmailOTPLoginOrSignup;
import com.stytch.sdk.ui.shared.utils.StringExtensionsKt;
import defpackage.anf;
import defpackage.b3b;
import defpackage.bb5;
import defpackage.ch0;
import defpackage.clb;
import defpackage.g2c;
import defpackage.iic;
import defpackage.jf3;
import defpackage.jhb;
import defpackage.kq3;
import defpackage.mq0;
import defpackage.nof;
import defpackage.qg7;
import defpackage.qj1;
import defpackage.s65;
import defpackage.t65;
import defpackage.tu;
import defpackage.utb;
import defpackage.w3c;
import defpackage.w55;
import defpackage.w65;
import defpackage.wye;
import defpackage.x21;
import defpackage.xh3;
import defpackage.z68;
import defpackage.zkb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class EmailOTPEntryScreenViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final z68 _emailOtpEntryState;
    private final zkb emailOtpEntryState;
    private final zkb state;
    private final UseEmailOTPAuthenticate useEmailOTPAuthenticate;
    private final UseEmailOTPDiscoveryAuthenticate useEmailOTPDiscoveryAuthenticate;
    private final UseEmailOTPDiscoverySend useEmailOTPDiscoverySend;
    private final UseEmailOTPLoginOrSignup useEmailOTPLoginOrSignup;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel$handleSubmit$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel$handleSubmit$1", f = "EmailOTPEntryScreenViewModel.kt", l = {55, 59}, m = "invokeSuspend")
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
            return EmailOTPEntryScreenViewModel.this.new AnonymousClass1(this.$code, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
        
            if (r6 == r4) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
        
            if (r6 == r4) goto L20;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                int r0 = r5.label
                r1 = 2
                r2 = 1
                if (r0 == 0) goto L21
                if (r0 == r2) goto L19
                if (r0 != r1) goto L12
                defpackage.mwc.g(r6)
                gv9 r6 = (defpackage.gv9) r6
                java.lang.Object r6 = r6.a
                goto L66
            L12:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.oq3.j(r5)
                r5 = 0
                return r5
            L19:
                defpackage.mwc.g(r6)
                gv9 r6 = (defpackage.gv9) r6
                java.lang.Object r6 = r6.a
                goto L4b
            L21:
                defpackage.mwc.g(r6)
                com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel r6 = com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel.this
                zkb r6 = r6.getState$sdk_release()
                java.lang.Object r6 = r6.getValue()
                com.stytch.sdk.ui.b2b.data.B2BUIState r6 = (com.stytch.sdk.ui.b2b.data.B2BUIState) r6
                com.stytch.sdk.ui.b2b.data.AuthFlowType r6 = r6.getAuthFlowType()
                com.stytch.sdk.ui.b2b.data.AuthFlowType r0 = com.stytch.sdk.ui.b2b.data.AuthFlowType.ORGANIZATION
                com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel r3 = com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel.this
                zh3 r4 = defpackage.zh3.a
                if (r6 != r0) goto L57
                com.stytch.sdk.ui.b2b.usecases.UseEmailOTPAuthenticate r6 = com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel.access$getUseEmailOTPAuthenticate$p(r3)
                java.lang.String r0 = r5.$code
                r5.label = r2
                java.lang.Object r6 = r6.m88invokegIAlus(r0, r5)
                if (r6 != r4) goto L4b
                goto L65
            L4b:
                com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel r5 = com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel.this
                java.lang.Throwable r6 = defpackage.gv9.a(r6)
                if (r6 == 0) goto L90
                com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel.access$handleFailure(r5, r6)
                goto L90
            L57:
                com.stytch.sdk.ui.b2b.usecases.UseEmailOTPDiscoveryAuthenticate r6 = com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel.access$getUseEmailOTPDiscoveryAuthenticate$p(r3)
                java.lang.String r0 = r5.$code
                r5.label = r1
                java.lang.Object r6 = r6.m89invokegIAlus(r0, r5)
                if (r6 != r4) goto L66
            L65:
                return r4
            L66:
                com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel r0 = com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel.this
                boolean r1 = r6 instanceof defpackage.ev9
                if (r1 != 0) goto L85
                r1 = r6
                com.stytch.sdk.b2b.network.models.B2BDiscoveryOTPEmailAuthenticateResponseData r1 = (com.stytch.sdk.b2b.network.models.B2BDiscoveryOTPEmailAuthenticateResponseData) r1
                com.stytch.sdk.ui.b2b.data.SetDiscoveredOrganizations r2 = new com.stytch.sdk.ui.b2b.data.SetDiscoveredOrganizations
                java.util.List r1 = r1.getDiscoveredOrganizations()
                r2.<init>(r1)
                r0.dispatch$sdk_release(r2)
                com.stytch.sdk.ui.b2b.data.SetNextRoute r1 = new com.stytch.sdk.ui.b2b.data.SetNextRoute
                com.stytch.sdk.ui.b2b.navigation.Routes$Discovery r2 = com.stytch.sdk.ui.b2b.navigation.Routes.Discovery.INSTANCE
                r1.<init>(r2)
                r0.dispatch$sdk_release(r1)
            L85:
                com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel r5 = com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel.this
                java.lang.Throwable r6 = defpackage.gv9.a(r6)
                if (r6 == 0) goto L90
                com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel.access$handleFailure(r5, r6)
            L90:
                iic r5 = defpackage.iic.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2b.screens.emailOTPEntry.EmailOTPEntryScreenViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailOTPEntryScreenViewModel(zkb zkbVar, bb5 bb5Var, StytchB2BProductConfig stytchB2BProductConfig) {
        super(zkbVar, bb5Var);
        zkbVar.getClass();
        bb5Var.getClass();
        stytchB2BProductConfig.getClass();
        this.state = zkbVar;
        clb clbVarA = anf.a(new EmailOTPEntryScreenState(tu.a(ch0.i(" ", ((B2BUIState) zkbVar.getValue()).getEmailState().getEmailAddress()), new jhb(0L, 0L, w65.e, (s65) null, (t65) null, (w55) null, (String) null, 0L, (mq0) null, (w3c) null, (qg7) null, 0L, (g2c) null, (b3b) null, 65531)), null, 2, null));
        this._emailOtpEntryState = clbVarA;
        this.emailOtpEntryState = qj1.c(clbVarA);
        this.useEmailOTPLoginOrSignup = new UseEmailOTPLoginOrSignup(nof.c(this), zkbVar, new EmailOTPEntryScreenViewModel$useEmailOTPLoginOrSignup$1(this), stytchB2BProductConfig, new EmailOTPEntryScreenViewModel$useEmailOTPLoginOrSignup$2(this));
        this.useEmailOTPDiscoverySend = new UseEmailOTPDiscoverySend(nof.c(this), zkbVar, new EmailOTPEntryScreenViewModel$useEmailOTPDiscoverySend$1(this), stytchB2BProductConfig, new EmailOTPEntryScreenViewModel$useEmailOTPDiscoverySend$2(this));
        this.useEmailOTPAuthenticate = new UseEmailOTPAuthenticate(stytchB2BProductConfig, zkbVar, new EmailOTPEntryScreenViewModel$useEmailOTPAuthenticate$1(this));
        this.useEmailOTPDiscoveryAuthenticate = new UseEmailOTPDiscoveryAuthenticate(zkbVar, new EmailOTPEntryScreenViewModel$useEmailOTPDiscoveryAuthenticate$1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleFailure(Throwable th) {
        Integer userFacingErrorMessageId;
        z68 z68Var = this._emailOtpEntryState;
        EmailOTPEntryScreenState emailOTPEntryScreenState = (EmailOTPEntryScreenState) z68Var.getValue();
        StytchError stytchError = th instanceof StytchError ? (StytchError) th : null;
        z68Var.setValue(EmailOTPEntryScreenState.copy$default(emailOTPEntryScreenState, null, Integer.valueOf((stytchError == null || (userFacingErrorMessageId = StringExtensionsKt.getUserFacingErrorMessageId(stytchError)) == null) ? R.string.stytch_b2b_error_invalid_passcode : userFacingErrorMessageId.intValue()), 1, null));
    }

    private final void handleResend() {
        if (((B2BUIState) this.state.getValue()).getAuthFlowType() == AuthFlowType.ORGANIZATION) {
            this.useEmailOTPLoginOrSignup.invoke();
        } else {
            this.useEmailOTPDiscoverySend.invoke();
        }
    }

    private final void handleSubmit(String str) {
        wye.e(nof.c(this), null, null, new AnonymousClass1(str, null), 3);
    }

    public final zkb getEmailOtpEntryState() {
        return this.emailOtpEntryState;
    }

    public final zkb getState$sdk_release() {
        return this.state;
    }

    public final void handle(EmailOTPEntryScreenAction emailOTPEntryScreenAction) {
        emailOTPEntryScreenAction.getClass();
        if (emailOTPEntryScreenAction.equals(EmailOTPEntryScreenAction.Resend.INSTANCE)) {
            handleResend();
        } else if (emailOTPEntryScreenAction instanceof EmailOTPEntryScreenAction.Submit) {
            handleSubmit(((EmailOTPEntryScreenAction.Submit) emailOTPEntryScreenAction).getCode());
        } else {
            x21.d();
        }
    }
}
