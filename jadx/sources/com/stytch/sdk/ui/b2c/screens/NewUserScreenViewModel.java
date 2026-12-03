package com.stytch.sdk.ui.b2c.screens;

import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.magicLinks.MagicLinks;
import com.stytch.sdk.consumer.network.models.StrengthCheckResponse;
import com.stytch.sdk.consumer.passwords.Passwords;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.data.EmailMagicLinksOptions;
import com.stytch.sdk.ui.b2c.data.OTPOptions;
import com.stytch.sdk.ui.shared.data.EmailState;
import com.stytch.sdk.ui.shared.data.PasswordState;
import com.stytch.sdk.ui.shared.utils.StringExtensionsKt;
import defpackage.bb5;
import defpackage.c4b;
import defpackage.e31;
import defpackage.etc;
import defpackage.hmf;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.ktc;
import defpackage.l9a;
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
public final class NewUserScreenViewModel extends etc {
    private final v68 _eventFlow;
    private final z3b eventFlow;
    private final l9a savedStateHandle;
    private final StytchClient stytchClient;
    private final zkb uiState;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.NewUserScreenViewModel$createAccountWithPassword$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.NewUserScreenViewModel$createAccountWithPassword$1", f = "NewUserScreenViewModel.kt", l = {200, 210}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ EmailState $emailState;
        final /* synthetic */ PasswordState $passwordState;
        final /* synthetic */ int $sessionDurationMinutes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EmailState emailState, PasswordState passwordState, int i, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$emailState = emailState;
            this.$passwordState = passwordState;
            this.$sessionDurationMinutes = i;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return NewUserScreenViewModel.this.new AnonymousClass1(this.$emailState, this.$passwordState, this.$sessionDurationMinutes, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0087, code lost:
        
            if (r2.emit(r4, r19) == r5) goto L17;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 232
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.NewUserScreenViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.NewUserScreenViewModel$onPasswordChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.NewUserScreenViewModel$onPasswordChanged$1", f = "NewUserScreenViewModel.kt", l = {155}, m = "invokeSuspend")
    public static final class C02251 extends utb implements bb5 {
        final /* synthetic */ String $password;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02251(String str, jf3<? super C02251> jf3Var) {
            super(2, jf3Var);
            this.$password = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return NewUserScreenViewModel.this.new C02251(this.$password, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02251) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Object objStrengthCheck;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchClient unused = NewUserScreenViewModel.this.stytchClient;
                Passwords passwords = StytchClient.getPasswords();
                Passwords.StrengthCheckParameters strengthCheckParameters = new Passwords.StrengthCheckParameters(((ApplicationUIState) NewUserScreenViewModel.this.getUiState().getValue()).getEmailState().getEmailAddress(), this.$password);
                this.label = 1;
                objStrengthCheck = passwords.strengthCheck(strengthCheckParameters, this);
                zh3 zh3Var = zh3.a;
                if (objStrengthCheck == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                objStrengthCheck = obj;
            }
            StytchResult stytchResult = (StytchResult) objStrengthCheck;
            if (stytchResult instanceof StytchResult.Success) {
                StytchResult.Success success = (StytchResult.Success) stytchResult;
                NewUserScreenViewModel.this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) NewUserScreenViewModel.this.getUiState().getValue(), null, PasswordState.copy$default(((ApplicationUIState) NewUserScreenViewModel.this.getUiState().getValue()).getPasswordState(), ((StrengthCheckResponse) success.getValue()).getStrengthPolicy(), null, ((StrengthCheckResponse) success.getValue()).getBreachedPassword(), ((StrengthCheckResponse) success.getValue()).getFeedback(), ((StrengthCheckResponse) success.getValue()).getScore(), ((StrengthCheckResponse) success.getValue()).getValidPassword(), null, null, 194, null), null, null, false, false, null, false, 253, null), ApplicationUIState.SAVED_STATE_KEY);
            } else {
                if (!(stytchResult instanceof StytchResult.Error)) {
                    x21.d();
                    return null;
                }
                StytchResult.Error error = (StytchResult.Error) stytchResult;
                NewUserScreenViewModel.this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) NewUserScreenViewModel.this.getUiState().getValue(), null, PasswordState.copy$default(((ApplicationUIState) NewUserScreenViewModel.this.getUiState().getValue()).getPasswordState(), null, null, false, null, 0, false, error.getException().getMessage(), StringExtensionsKt.getUserFacingErrorMessageId(error.getException()), 63, null), null, null, false, false, null, false, 253, null), ApplicationUIState.SAVED_STATE_KEY);
            }
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.NewUserScreenViewModel$sendEmailMagicLink$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.NewUserScreenViewModel$sendEmailMagicLink$1", f = "NewUserScreenViewModel.kt", l = {51, 62}, m = "invokeSuspend")
    public static final class C02261 extends utb implements bb5 {
        final /* synthetic */ EmailState $emailState;
        final /* synthetic */ MagicLinks.EmailMagicLinks.Parameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02261(MagicLinks.EmailMagicLinks.Parameters parameters, EmailState emailState, jf3<? super C02261> jf3Var) {
            super(2, jf3Var);
            this.$parameters = parameters;
            this.$emailState = emailState;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return NewUserScreenViewModel.this.new C02261(this.$parameters, this.$emailState, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02261) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x00b7, code lost:
        
            if (r1.emit(r2, r18) == r5) goto L17;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 261
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.NewUserScreenViewModel.C02261.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.NewUserScreenViewModel$sendEmailOTP$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.NewUserScreenViewModel$sendEmailOTP$1", f = "NewUserScreenViewModel.kt", l = {92, 103}, m = "invokeSuspend")
    public static final class C02271 extends utb implements bb5 {
        final /* synthetic */ EmailState $emailState;
        final /* synthetic */ Locale $locale;
        final /* synthetic */ OTPOptions $otpOptions;
        Object L$0;
        int label;
        final /* synthetic */ NewUserScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02271(OTPOptions oTPOptions, EmailState emailState, Locale locale, NewUserScreenViewModel newUserScreenViewModel, jf3<? super C02271> jf3Var) {
            super(2, jf3Var);
            this.$otpOptions = oTPOptions;
            this.$emailState = emailState;
            this.$locale = locale;
            this.this$0 = newUserScreenViewModel;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C02271(this.$otpOptions, this.$emailState, this.$locale, this.this$0, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02271) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x00d5, code lost:
        
            if (r6.emit(r7, r20) == r5) goto L17;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 292
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.NewUserScreenViewModel.C02271.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public NewUserScreenViewModel(l9a l9aVar, StytchClient stytchClient) {
        l9aVar.getClass();
        stytchClient.getClass();
        this.savedStateHandle = l9aVar;
        this.stytchClient = stytchClient;
        this.uiState = l9aVar.a(ApplicationUIState.SAVED_STATE_KEY, new ApplicationUIState(null, null, null, null, false, false, null, false, 255, null));
        c4b c4bVarB = hmf.b(0, 0, null, 7);
        this._eventFlow = c4bVarB;
        this.eventFlow = qj1.b(c4bVarB);
    }

    public static /* synthetic */ void createAccountWithPassword$default(NewUserScreenViewModel newUserScreenViewModel, int i, xh3 xh3Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            xh3Var = nof.c(newUserScreenViewModel);
        }
        newUserScreenViewModel.createAccountWithPassword(i, xh3Var);
    }

    public static /* synthetic */ void onPasswordChanged$default(NewUserScreenViewModel newUserScreenViewModel, String str, xh3 xh3Var, int i, Object obj) {
        if ((i & 2) != 0) {
            xh3Var = nof.c(newUserScreenViewModel);
        }
        newUserScreenViewModel.onPasswordChanged(str, xh3Var);
    }

    public static /* synthetic */ void sendEmailMagicLink$default(NewUserScreenViewModel newUserScreenViewModel, EmailMagicLinksOptions emailMagicLinksOptions, Locale locale, xh3 xh3Var, int i, Object obj) {
        if ((i & 4) != 0) {
            xh3Var = nof.c(newUserScreenViewModel);
        }
        newUserScreenViewModel.sendEmailMagicLink(emailMagicLinksOptions, locale, xh3Var);
    }

    public static /* synthetic */ void sendEmailOTP$default(NewUserScreenViewModel newUserScreenViewModel, OTPOptions oTPOptions, Locale locale, xh3 xh3Var, int i, Object obj) {
        if ((i & 4) != 0) {
            xh3Var = nof.c(newUserScreenViewModel);
        }
        newUserScreenViewModel.sendEmailOTP(oTPOptions, locale, xh3Var);
    }

    public final void createAccountWithPassword(int i, xh3 xh3Var) {
        xh3Var.getClass();
        EmailState emailState = ((ApplicationUIState) this.uiState.getValue()).getEmailState();
        PasswordState passwordState = ((ApplicationUIState) this.uiState.getValue()).getPasswordState();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, null, null, true, false, null, false, 239, null), ApplicationUIState.SAVED_STATE_KEY);
        wye.e(xh3Var, null, null, new AnonymousClass1(emailState, passwordState, i, null), 3);
    }

    public final z3b getEventFlow() {
        return this.eventFlow;
    }

    public final zkb getUiState() {
        return this.uiState;
    }

    public final void onEmailAddressChanged(String str) {
        str.getClass();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), EmailState.copy$default(((ApplicationUIState) this.uiState.getValue()).getEmailState(), str, null, Boolean.valueOf(StringExtensionsKt.isValidEmailAddress(str)), null, null, false, false, 122, null), null, null, null, false, false, null, false, 254, null), ApplicationUIState.SAVED_STATE_KEY);
    }

    public final void onPasswordChanged(String str, xh3 xh3Var) {
        str.getClass();
        xh3Var.getClass();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, PasswordState.copy$default(((ApplicationUIState) this.uiState.getValue()).getPasswordState(), null, str, false, null, 0, false, null, null, 253, null), null, null, false, false, null, false, 253, null), ApplicationUIState.SAVED_STATE_KEY);
        wye.e(xh3Var, null, null, new C02251(str, null), 3);
    }

    public final void sendEmailMagicLink(EmailMagicLinksOptions emailMagicLinksOptions, Locale locale, xh3 xh3Var) {
        emailMagicLinksOptions.getClass();
        locale.getClass();
        xh3Var.getClass();
        EmailState emailState = ((ApplicationUIState) this.uiState.getValue()).getEmailState();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, null, null, true, false, null, false, 239, null), ApplicationUIState.SAVED_STATE_KEY);
        wye.e(xh3Var, null, null, new C02261(emailMagicLinksOptions.toParameters$sdk_release(emailState.getEmailAddress(), this.stytchClient.getConfigurationManager$sdk_release().getPublicToken$sdk_release(), locale), emailState, null), 3);
    }

    public final void sendEmailOTP(OTPOptions oTPOptions, Locale locale, xh3 xh3Var) {
        oTPOptions.getClass();
        locale.getClass();
        xh3Var.getClass();
        EmailState emailState = ((ApplicationUIState) this.uiState.getValue()).getEmailState();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, null, null, true, false, null, false, 239, null), ApplicationUIState.SAVED_STATE_KEY);
        wye.e(xh3Var, null, null, new C02271(oTPOptions, emailState, locale, this, null), 3);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final NewUserScreenViewModel factory$lambda$1$lambda$0(l9a l9aVar, si3 si3Var) {
            si3Var.getClass();
            return new NewUserScreenViewModel(l9aVar, StytchClient.INSTANCE);
        }

        public final ktc factory(l9a l9aVar) {
            l9aVar.getClass();
            e31 e31Var = new e31(2);
            e31Var.b(yo9.a(NewUserScreenViewModel.class), new rt0(l9aVar, 3));
            return e31Var.c();
        }

        private Companion() {
        }
    }
}
