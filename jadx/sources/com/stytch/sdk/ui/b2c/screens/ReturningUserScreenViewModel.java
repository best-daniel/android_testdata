package com.stytch.sdk.ui.b2c.screens;

import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.events.Events;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.passwords.Passwords;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.data.EmailMagicLinksOptions;
import com.stytch.sdk.ui.b2c.data.EventState;
import com.stytch.sdk.ui.b2c.data.GenericErrorDetails;
import com.stytch.sdk.ui.b2c.data.NavigationRoute;
import com.stytch.sdk.ui.b2c.data.OTPOptions;
import com.stytch.sdk.ui.b2c.data.PasswordOptions;
import com.stytch.sdk.ui.b2c.data.PasswordResetDetails;
import com.stytch.sdk.ui.b2c.data.PasswordResetType;
import com.stytch.sdk.ui.shared.data.EmailState;
import com.stytch.sdk.ui.shared.data.EventTypes;
import com.stytch.sdk.ui.shared.data.PasswordState;
import com.stytch.sdk.ui.shared.data.SessionOptions;
import com.stytch.sdk.ui.shared.utils.StringExtensionsKt;
import defpackage.bb5;
import defpackage.c4b;
import defpackage.e31;
import defpackage.etc;
import defpackage.hmf;
import defpackage.iic;
import defpackage.jf3;
import defpackage.jq7;
import defpackage.kf3;
import defpackage.kq3;
import defpackage.ktc;
import defpackage.l9a;
import defpackage.lr8;
import defpackage.mwc;
import defpackage.nof;
import defpackage.oq3;
import defpackage.qj1;
import defpackage.rt0;
import defpackage.si3;
import defpackage.utb;
import defpackage.v68;
import defpackage.wye;
import defpackage.x21;
import defpackage.xh3;
import defpackage.yo9;
import defpackage.z3b;
import defpackage.zh3;
import defpackage.zkb;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ReturningUserScreenViewModel extends etc {
    private final v68 _eventFlow;
    private final z3b eventFlow;
    private final l9a savedStateHandle;
    private final StytchClient stytchClient;
    private final zkb uiState;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.ReturningUserScreenViewModel$authenticate$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.ReturningUserScreenViewModel$authenticate$1", f = "ReturningUserScreenViewModel.kt", l = {93, 96, 102}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ Locale $locale;
        final /* synthetic */ PasswordOptions $passwordOptions;
        final /* synthetic */ SessionOptions $sessionOptions;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SessionOptions sessionOptions, PasswordOptions passwordOptions, Locale locale, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$sessionOptions = sessionOptions;
            this.$passwordOptions = passwordOptions;
            this.$locale = locale;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return ReturningUserScreenViewModel.this.new AnonymousClass1(this.$sessionOptions, this.$passwordOptions, this.$locale, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x00ad, code lost:
        
            if (r2.emit(r3, r19) == r6) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00e6, code lost:
        
            if (r5.sendPasswordResetAndNavigateAppropriately(r1, r2, r4, r19) == r6) goto L28;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 367
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.ReturningUserScreenViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.ReturningUserScreenViewModel$onForgotPasswordClicked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.ReturningUserScreenViewModel$onForgotPasswordClicked$1", f = "ReturningUserScreenViewModel.kt", l = {298, 309}, m = "invokeSuspend")
    public static final class C02331 extends utb implements bb5 {
        final /* synthetic */ Locale $locale;
        final /* synthetic */ PasswordOptions $passwordOptions;
        Object L$0;
        int label;
        final /* synthetic */ ReturningUserScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02331(PasswordOptions passwordOptions, ReturningUserScreenViewModel returningUserScreenViewModel, Locale locale, jf3<? super C02331> jf3Var) {
            super(2, jf3Var);
            this.$passwordOptions = passwordOptions;
            this.this$0 = returningUserScreenViewModel;
            this.$locale = locale;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C02331(this.$passwordOptions, this.this$0, this.$locale, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02331) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x00e1, code lost:
        
            if (r4.emit(r6, r19) == r5) goto L17;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 304
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.ReturningUserScreenViewModel.C02331.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.ReturningUserScreenViewModel$sendEML$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.ReturningUserScreenViewModel$sendEML$1", f = "ReturningUserScreenViewModel.kt", l = {201, 212}, m = "invokeSuspend")
    public static final class C02341 extends utb implements bb5 {
        final /* synthetic */ EmailMagicLinksOptions $emailMagicLinksOptions;
        final /* synthetic */ Locale $locale;
        Object L$0;
        int label;
        final /* synthetic */ ReturningUserScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02341(EmailMagicLinksOptions emailMagicLinksOptions, ReturningUserScreenViewModel returningUserScreenViewModel, Locale locale, jf3<? super C02341> jf3Var) {
            super(2, jf3Var);
            this.$emailMagicLinksOptions = emailMagicLinksOptions;
            this.this$0 = returningUserScreenViewModel;
            this.$locale = locale;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C02341(this.$emailMagicLinksOptions, this.this$0, this.$locale, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02341) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x00e4, code lost:
        
            if (r6.emit(r7, r20) == r5) goto L17;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 308
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.ReturningUserScreenViewModel.C02341.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.ReturningUserScreenViewModel$sendEmailOTP$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.ReturningUserScreenViewModel$sendEmailOTP$1", f = "ReturningUserScreenViewModel.kt", l = {247, 258}, m = "invokeSuspend")
    public static final class C02351 extends utb implements bb5 {
        final /* synthetic */ Locale $locale;
        final /* synthetic */ OTPOptions $otpOptions;
        Object L$0;
        int label;
        final /* synthetic */ ReturningUserScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02351(OTPOptions oTPOptions, ReturningUserScreenViewModel returningUserScreenViewModel, Locale locale, jf3<? super C02351> jf3Var) {
            super(2, jf3Var);
            this.$otpOptions = oTPOptions;
            this.this$0 = returningUserScreenViewModel;
            this.$locale = locale;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C02351(this.$otpOptions, this.this$0, this.$locale, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02351) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x00e3, code lost:
        
            if (r6.emit(r7, r20) == r5) goto L17;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 306
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.ReturningUserScreenViewModel.C02351.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.ReturningUserScreenViewModel$sendPasswordResetAndNavigateAppropriately$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.ReturningUserScreenViewModel", f = "ReturningUserScreenViewModel.kt", l = {148, 158}, m = "sendPasswordResetAndNavigateAppropriately")
    public static final class C02361 extends kf3 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02361(jf3<? super C02361> jf3Var) {
            super(jf3Var);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReturningUserScreenViewModel.this.sendPasswordResetAndNavigateAppropriately(null, null, null, this);
        }
    }

    public ReturningUserScreenViewModel(l9a l9aVar, StytchClient stytchClient) {
        l9aVar.getClass();
        stytchClient.getClass();
        this.savedStateHandle = l9aVar;
        this.stytchClient = stytchClient;
        this.uiState = l9aVar.a(ApplicationUIState.SAVED_STATE_KEY, new ApplicationUIState(null, null, null, null, false, false, null, false, 255, null));
        c4b c4bVarB = hmf.b(0, 0, null, 7);
        this._eventFlow = c4bVarB;
        this.eventFlow = qj1.b(c4bVarB);
    }

    public static /* synthetic */ void authenticate$default(ReturningUserScreenViewModel returningUserScreenViewModel, SessionOptions sessionOptions, PasswordOptions passwordOptions, Locale locale, xh3 xh3Var, int i, Object obj) {
        if ((i & 8) != 0) {
            xh3Var = nof.c(returningUserScreenViewModel);
        }
        returningUserScreenViewModel.authenticate(sessionOptions, passwordOptions, locale, xh3Var);
    }

    public static /* synthetic */ void onForgotPasswordClicked$default(ReturningUserScreenViewModel returningUserScreenViewModel, PasswordOptions passwordOptions, Locale locale, xh3 xh3Var, int i, Object obj) {
        if ((i & 4) != 0) {
            xh3Var = nof.c(returningUserScreenViewModel);
        }
        returningUserScreenViewModel.onForgotPasswordClicked(passwordOptions, locale, xh3Var);
    }

    public static /* synthetic */ void sendEML$default(ReturningUserScreenViewModel returningUserScreenViewModel, EmailMagicLinksOptions emailMagicLinksOptions, Locale locale, xh3 xh3Var, int i, Object obj) {
        if ((i & 4) != 0) {
            xh3Var = nof.c(returningUserScreenViewModel);
        }
        returningUserScreenViewModel.sendEML(emailMagicLinksOptions, locale, xh3Var);
    }

    public static /* synthetic */ void sendEmailOTP$default(ReturningUserScreenViewModel returningUserScreenViewModel, OTPOptions oTPOptions, Locale locale, xh3 xh3Var, int i, Object obj) {
        if ((i & 4) != 0) {
            xh3Var = nof.c(returningUserScreenViewModel);
        }
        returningUserScreenViewModel.sendEmailOTP(oTPOptions, locale, xh3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object sendPasswordResetAndNavigateAppropriately(String str, PasswordOptions passwordOptions, Locale locale, jf3<? super iic> jf3Var) {
        C02361 c02361;
        Passwords.ResetByEmailStartParameters resetByEmailStartParameters$sdk_release;
        Object objResetByEmailStart;
        ReturningUserScreenViewModel returningUserScreenViewModel = this;
        if (jf3Var instanceof C02361) {
            c02361 = (C02361) jf3Var;
            int i = c02361.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02361.label = i - Integer.MIN_VALUE;
            } else {
                c02361 = returningUserScreenViewModel.new C02361(jf3Var);
            }
        } else {
            c02361 = returningUserScreenViewModel.new C02361(jf3Var);
        }
        Object obj = c02361.result;
        int i2 = c02361.label;
        iic iicVar = iic.a;
        zh3 zh3Var = zh3.a;
        if (i2 == 0) {
            mwc.g(obj);
            resetByEmailStartParameters$sdk_release = passwordOptions.toResetByEmailStartParameters$sdk_release(str, returningUserScreenViewModel.stytchClient.getConfigurationManager$sdk_release().getPublicToken$sdk_release(), locale);
            Passwords passwords = StytchClient.getPasswords();
            c02361.L$0 = returningUserScreenViewModel;
            c02361.L$1 = resetByEmailStartParameters$sdk_release;
            c02361.label = 1;
            objResetByEmailStart = passwords.resetByEmailStart(resetByEmailStartParameters$sdk_release, c02361);
            if (objResetByEmailStart != zh3Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                mwc.g(obj);
                return iicVar;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Passwords.ResetByEmailStartParameters resetByEmailStartParameters = (Passwords.ResetByEmailStartParameters) c02361.L$1;
        ReturningUserScreenViewModel returningUserScreenViewModel2 = (ReturningUserScreenViewModel) c02361.L$0;
        mwc.g(obj);
        resetByEmailStartParameters$sdk_release = resetByEmailStartParameters;
        returningUserScreenViewModel = returningUserScreenViewModel2;
        objResetByEmailStart = obj;
        StytchResult stytchResult = (StytchResult) objResetByEmailStart;
        if (!(stytchResult instanceof StytchResult.Success)) {
            if (!(stytchResult instanceof StytchResult.Error)) {
                x21.d();
                return null;
            }
            StytchResult.Error error = (StytchResult.Error) stytchResult;
            returningUserScreenViewModel.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) returningUserScreenViewModel.uiState.getValue(), null, null, null, new GenericErrorDetails(error.getException().getMessage(), StringExtensionsKt.getUserFacingErrorMessageId(error.getException()), null, 4, null), false, false, null, false, 231, null), ApplicationUIState.SAVED_STATE_KEY);
            return iicVar;
        }
        Events.DefaultImpls.logEvent$default(returningUserScreenViewModel.stytchClient.getEvents$sdk_release(), EventTypes.EMAIL_SENT, jq7.g(new lr8("email", resetByEmailStartParameters$sdk_release.getEmail()), new lr8("type", EventTypes.RESET_PASSWORD)), null, 4, null);
        v68 v68Var = returningUserScreenViewModel._eventFlow;
        EventState.NavigationRequested navigationRequested = new EventState.NavigationRequested(new NavigationRoute.PasswordResetSent(new PasswordResetDetails(resetByEmailStartParameters$sdk_release, PasswordResetType.DEDUPE)));
        c02361.L$0 = null;
        c02361.L$1 = null;
        c02361.label = 2;
        return v68Var.emit(navigationRequested, c02361) == zh3Var ? zh3Var : iicVar;
    }

    public final void authenticate(SessionOptions sessionOptions, PasswordOptions passwordOptions, Locale locale, xh3 xh3Var) {
        sessionOptions.getClass();
        passwordOptions.getClass();
        locale.getClass();
        xh3Var.getClass();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, null, null, true, false, null, false, 231, null), ApplicationUIState.SAVED_STATE_KEY);
        wye.e(xh3Var, null, null, new AnonymousClass1(sessionOptions, passwordOptions, locale, null), 3);
    }

    public final z3b getEventFlow() {
        return this.eventFlow;
    }

    public final zkb getUiState() {
        return this.uiState;
    }

    public final void initializeState(String str) {
        str.getClass();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), new EmailState(str, null, Boolean.TRUE, null, null, false, false, 122, null), null, null, null, false, false, null, false, 254, null), ApplicationUIState.SAVED_STATE_KEY);
    }

    public final void onEmailAddressChanged(String str) {
        str.getClass();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), EmailState.copy$default(((ApplicationUIState) this.uiState.getValue()).getEmailState(), str, null, Boolean.valueOf(StringExtensionsKt.isValidEmailAddress(str)), null, null, false, false, 122, null), null, null, null, false, false, null, false, 254, null), ApplicationUIState.SAVED_STATE_KEY);
    }

    public final void onForgotPasswordClicked(PasswordOptions passwordOptions, Locale locale, xh3 xh3Var) {
        passwordOptions.getClass();
        locale.getClass();
        xh3Var.getClass();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, null, null, true, false, null, false, 231, null), ApplicationUIState.SAVED_STATE_KEY);
        wye.e(xh3Var, null, null, new C02331(passwordOptions, this, locale, null), 3);
    }

    public final void onPasswordChanged(String str) {
        str.getClass();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, PasswordState.copy$default(((ApplicationUIState) this.uiState.getValue()).getPasswordState(), null, str, false, null, 0, true, null, null, 221, null), null, null, false, false, null, false, 253, null), ApplicationUIState.SAVED_STATE_KEY);
    }

    public final void sendEML(EmailMagicLinksOptions emailMagicLinksOptions, Locale locale, xh3 xh3Var) {
        emailMagicLinksOptions.getClass();
        locale.getClass();
        xh3Var.getClass();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, null, null, true, false, null, false, 231, null), ApplicationUIState.SAVED_STATE_KEY);
        wye.e(xh3Var, null, null, new C02341(emailMagicLinksOptions, this, locale, null), 3);
    }

    public final void sendEmailOTP(OTPOptions oTPOptions, Locale locale, xh3 xh3Var) {
        oTPOptions.getClass();
        locale.getClass();
        xh3Var.getClass();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, null, null, true, false, null, false, 231, null), ApplicationUIState.SAVED_STATE_KEY);
        wye.e(xh3Var, null, null, new C02351(oTPOptions, this, locale, null), 3);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ReturningUserScreenViewModel factory$lambda$1$lambda$0(l9a l9aVar, si3 si3Var) {
            si3Var.getClass();
            return new ReturningUserScreenViewModel(l9aVar, StytchClient.INSTANCE);
        }

        public final ktc factory(l9a l9aVar) {
            l9aVar.getClass();
            e31 e31Var = new e31(2);
            e31Var.b(yo9.a(ReturningUserScreenViewModel.class), new rt0(l9aVar, 6));
            return e31Var.c();
        }

        private Companion() {
        }
    }
}
