package com.stytch.sdk.ui.b2c.screens;

import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.events.Events;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.passwords.Passwords;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.data.EmailMagicLinksOptions;
import com.stytch.sdk.ui.b2c.data.GenericErrorDetails;
import com.stytch.sdk.ui.b2c.data.OTPOptions;
import com.stytch.sdk.ui.shared.data.EventTypes;
import com.stytch.sdk.ui.shared.utils.StringExtensionsKt;
import defpackage.bb5;
import defpackage.c4b;
import defpackage.e31;
import defpackage.etc;
import defpackage.hmf;
import defpackage.iic;
import defpackage.jf3;
import defpackage.jq7;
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
public final class PasswordResetSentScreenViewModel extends etc {
    private final v68 _eventFlow;
    private final z3b eventFlow;
    private final l9a savedStateHandle;
    private final StytchClient stytchClient;
    private final zkb uiState;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.PasswordResetSentScreenViewModel$onResendPasswordResetStart$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.PasswordResetSentScreenViewModel$onResendPasswordResetStart$1", f = "PasswordResetSentScreenViewModel.kt", l = {51}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ Passwords.ResetByEmailStartParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Passwords.ResetByEmailStartParameters resetByEmailStartParameters, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$parameters = resetByEmailStartParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return PasswordResetSentScreenViewModel.this.new AnonymousClass1(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchClient unused = PasswordResetSentScreenViewModel.this.stytchClient;
                Passwords passwords = StytchClient.getPasswords();
                Passwords.ResetByEmailStartParameters resetByEmailStartParameters = this.$parameters;
                this.label = 1;
                obj = passwords.resetByEmailStart(resetByEmailStartParameters, this);
                zh3 zh3Var = zh3.a;
                if (obj == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            StytchResult stytchResult = (StytchResult) obj;
            if (stytchResult instanceof StytchResult.Success) {
                Events.DefaultImpls.logEvent$default(PasswordResetSentScreenViewModel.this.stytchClient.getEvents$sdk_release(), EventTypes.EMAIL_SENT, jq7.g(new lr8("email", this.$parameters.getEmail()), new lr8("type", EventTypes.RESET_PASSWORD)), null, 4, null);
            } else {
                if (!(stytchResult instanceof StytchResult.Error)) {
                    x21.d();
                    return null;
                }
                StytchResult.Error error = (StytchResult.Error) stytchResult;
                PasswordResetSentScreenViewModel.this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) PasswordResetSentScreenViewModel.this.getUiState().getValue(), null, null, null, new GenericErrorDetails(error.getException().getMessage(), StringExtensionsKt.getUserFacingErrorMessageId(error.getException()), null, 4, null), false, false, null, false, 247, null), ApplicationUIState.SAVED_STATE_KEY);
            }
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.PasswordResetSentScreenViewModel$sendEML$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.PasswordResetSentScreenViewModel$sendEML$1", f = "PasswordResetSentScreenViewModel.kt", l = {94, 105}, m = "invokeSuspend")
    public static final class C02311 extends utb implements bb5 {
        final /* synthetic */ String $emailAddress;
        final /* synthetic */ EmailMagicLinksOptions $emailMagicLinksOptions;
        final /* synthetic */ Locale $locale;
        Object L$0;
        int label;
        final /* synthetic */ PasswordResetSentScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02311(EmailMagicLinksOptions emailMagicLinksOptions, String str, PasswordResetSentScreenViewModel passwordResetSentScreenViewModel, Locale locale, jf3<? super C02311> jf3Var) {
            super(2, jf3Var);
            this.$emailMagicLinksOptions = emailMagicLinksOptions;
            this.$emailAddress = str;
            this.this$0 = passwordResetSentScreenViewModel;
            this.$locale = locale;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C02311(this.$emailMagicLinksOptions, this.$emailAddress, this.this$0, this.$locale, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02311) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x00d2, code lost:
        
            if (r6.emit(r7, r20) == r5) goto L17;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 290
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.PasswordResetSentScreenViewModel.C02311.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.PasswordResetSentScreenViewModel$sendEmailOTP$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.PasswordResetSentScreenViewModel$sendEmailOTP$1", f = "PasswordResetSentScreenViewModel.kt", l = {141, 152}, m = "invokeSuspend")
    public static final class C02321 extends utb implements bb5 {
        final /* synthetic */ String $emailAddress;
        final /* synthetic */ Locale $locale;
        final /* synthetic */ OTPOptions $otpOptions;
        Object L$0;
        int label;
        final /* synthetic */ PasswordResetSentScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02321(OTPOptions oTPOptions, String str, Locale locale, PasswordResetSentScreenViewModel passwordResetSentScreenViewModel, jf3<? super C02321> jf3Var) {
            super(2, jf3Var);
            this.$otpOptions = oTPOptions;
            this.$emailAddress = str;
            this.$locale = locale;
            this.this$0 = passwordResetSentScreenViewModel;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C02321(this.$otpOptions, this.$emailAddress, this.$locale, this.this$0, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02321) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x00d1, code lost:
        
            if (r6.emit(r7, r20) == r5) goto L17;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 288
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.PasswordResetSentScreenViewModel.C02321.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public PasswordResetSentScreenViewModel(l9a l9aVar, StytchClient stytchClient) {
        l9aVar.getClass();
        stytchClient.getClass();
        this.savedStateHandle = l9aVar;
        this.stytchClient = stytchClient;
        this.uiState = l9aVar.a(ApplicationUIState.SAVED_STATE_KEY, new ApplicationUIState(null, null, null, null, false, false, null, false, 255, null));
        c4b c4bVarB = hmf.b(0, 0, null, 7);
        this._eventFlow = c4bVarB;
        this.eventFlow = qj1.b(c4bVarB);
    }

    public static /* synthetic */ void onResendPasswordResetStart$default(PasswordResetSentScreenViewModel passwordResetSentScreenViewModel, Passwords.ResetByEmailStartParameters resetByEmailStartParameters, xh3 xh3Var, int i, Object obj) {
        if ((i & 2) != 0) {
            xh3Var = nof.c(passwordResetSentScreenViewModel);
        }
        passwordResetSentScreenViewModel.onResendPasswordResetStart(resetByEmailStartParameters, xh3Var);
    }

    public static /* synthetic */ void sendEML$default(PasswordResetSentScreenViewModel passwordResetSentScreenViewModel, String str, EmailMagicLinksOptions emailMagicLinksOptions, Locale locale, xh3 xh3Var, int i, Object obj) {
        if ((i & 8) != 0) {
            xh3Var = nof.c(passwordResetSentScreenViewModel);
        }
        passwordResetSentScreenViewModel.sendEML(str, emailMagicLinksOptions, locale, xh3Var);
    }

    public static /* synthetic */ void sendEmailOTP$default(PasswordResetSentScreenViewModel passwordResetSentScreenViewModel, String str, OTPOptions oTPOptions, Locale locale, xh3 xh3Var, int i, Object obj) {
        if ((i & 8) != 0) {
            xh3Var = nof.c(passwordResetSentScreenViewModel);
        }
        passwordResetSentScreenViewModel.sendEmailOTP(str, oTPOptions, locale, xh3Var);
    }

    public final z3b getEventFlow() {
        return this.eventFlow;
    }

    public final zkb getUiState() {
        return this.uiState;
    }

    public final void onDialogDismiss() {
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, null, null, false, false, null, false, 223, null), ApplicationUIState.SAVED_STATE_KEY);
    }

    public final void onResendPasswordResetStart(Passwords.ResetByEmailStartParameters resetByEmailStartParameters, xh3 xh3Var) {
        resetByEmailStartParameters.getClass();
        xh3Var.getClass();
        onDialogDismiss();
        wye.e(xh3Var, null, null, new AnonymousClass1(resetByEmailStartParameters, null), 3);
    }

    public final void onShowResendDialog() {
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, null, null, false, true, null, false, 223, null), ApplicationUIState.SAVED_STATE_KEY);
    }

    public final void sendEML(String str, EmailMagicLinksOptions emailMagicLinksOptions, Locale locale, xh3 xh3Var) {
        str.getClass();
        emailMagicLinksOptions.getClass();
        locale.getClass();
        xh3Var.getClass();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, null, null, true, false, null, false, 231, null), ApplicationUIState.SAVED_STATE_KEY);
        wye.e(xh3Var, null, null, new C02311(emailMagicLinksOptions, str, this, locale, null), 3);
    }

    public final void sendEmailOTP(String str, OTPOptions oTPOptions, Locale locale, xh3 xh3Var) {
        str.getClass();
        oTPOptions.getClass();
        locale.getClass();
        xh3Var.getClass();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, null, null, true, false, null, false, 231, null), ApplicationUIState.SAVED_STATE_KEY);
        wye.e(xh3Var, null, null, new C02321(oTPOptions, str, locale, this, null), 3);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final PasswordResetSentScreenViewModel factory$lambda$1$lambda$0(l9a l9aVar, si3 si3Var) {
            si3Var.getClass();
            return new PasswordResetSentScreenViewModel(l9aVar, StytchClient.INSTANCE);
        }

        public final ktc factory(l9a l9aVar) {
            l9aVar.getClass();
            e31 e31Var = new e31(2);
            e31Var.b(yo9.a(PasswordResetSentScreenViewModel.class), new rt0(l9aVar, 5));
            return e31Var.c();
        }

        private Companion() {
        }
    }
}
