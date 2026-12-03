package com.stytch.sdk.ui.b2c.screens;

import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.events.Events;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.magicLinks.MagicLinks;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.data.GenericErrorDetails;
import com.stytch.sdk.ui.b2c.data.PasswordOptions;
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
public final class EMLConfirmationScreenViewModel extends etc {
    private final v68 _eventFlow;
    private final z3b eventFlow;
    private final l9a savedStateHandle;
    private final StytchClient stytchClient;
    private final zkb uiState;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.EMLConfirmationScreenViewModel$resendEML$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.EMLConfirmationScreenViewModel$resendEML$1", f = "EMLConfirmationScreenViewModel.kt", l = {42}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ MagicLinks.EmailMagicLinks.Parameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MagicLinks.EmailMagicLinks.Parameters parameters, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$parameters = parameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return EMLConfirmationScreenViewModel.this.new AnonymousClass1(this.$parameters, jf3Var);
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
                StytchClient unused = EMLConfirmationScreenViewModel.this.stytchClient;
                MagicLinks.EmailMagicLinks email = StytchClient.getMagicLinks().getEmail();
                MagicLinks.EmailMagicLinks.Parameters parameters = this.$parameters;
                this.label = 1;
                obj = email.loginOrCreate(parameters, this);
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
                Events.DefaultImpls.logEvent$default(EMLConfirmationScreenViewModel.this.stytchClient.getEvents$sdk_release(), EventTypes.EMAIL_TRY_AGAIN_CLICKED, jq7.g(new lr8("email", this.$parameters.getEmail()), new lr8("type", EventTypes.LOGIN_OR_CREATE_EML)), null, 4, null);
                EMLConfirmationScreenViewModel.this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) EMLConfirmationScreenViewModel.this.getUiState().getValue(), null, null, null, null, false, false, null, false, 215, null), ApplicationUIState.SAVED_STATE_KEY);
            } else {
                if (!(stytchResult instanceof StytchResult.Error)) {
                    x21.d();
                    return null;
                }
                StytchResult.Error error = (StytchResult.Error) stytchResult;
                EMLConfirmationScreenViewModel.this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) EMLConfirmationScreenViewModel.this.getUiState().getValue(), null, null, null, new GenericErrorDetails(error.getException().getMessage(), StringExtensionsKt.getUserFacingErrorMessageId(error.getException()), null, 4, null), false, false, null, false, 215, null), ApplicationUIState.SAVED_STATE_KEY);
            }
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.EMLConfirmationScreenViewModel$sendResetPasswordEmail$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.EMLConfirmationScreenViewModel$sendResetPasswordEmail$1", f = "EMLConfirmationScreenViewModel.kt", l = {95, 105}, m = "invokeSuspend")
    public static final class C02171 extends utb implements bb5 {
        final /* synthetic */ String $emailAddress;
        final /* synthetic */ Locale $locale;
        final /* synthetic */ PasswordOptions $passwordOptions;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ EMLConfirmationScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02171(String str, PasswordOptions passwordOptions, EMLConfirmationScreenViewModel eMLConfirmationScreenViewModel, Locale locale, jf3<? super C02171> jf3Var) {
            super(2, jf3Var);
            this.$emailAddress = str;
            this.$passwordOptions = passwordOptions;
            this.this$0 = eMLConfirmationScreenViewModel;
            this.$locale = locale;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            C02171 c02171 = new C02171(this.$emailAddress, this.$passwordOptions, this.this$0, this.$locale, jf3Var);
            c02171.L$0 = obj;
            return c02171;
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02171) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x006d  */
        /* JADX WARN: Code duplicated, block: B:21:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:23:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:24:0x00fd  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x00ba, code lost:
        
            if (r14.emit(r1, r13) == r5) goto L20;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 310
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.EMLConfirmationScreenViewModel.C02171.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public EMLConfirmationScreenViewModel(l9a l9aVar, StytchClient stytchClient) {
        l9aVar.getClass();
        stytchClient.getClass();
        this.savedStateHandle = l9aVar;
        this.stytchClient = stytchClient;
        this.uiState = l9aVar.a(ApplicationUIState.SAVED_STATE_KEY, new ApplicationUIState(null, null, null, null, false, false, null, false, 255, null));
        c4b c4bVarB = hmf.b(0, 0, null, 7);
        this._eventFlow = c4bVarB;
        this.eventFlow = qj1.b(c4bVarB);
    }

    public static /* synthetic */ void resendEML$default(EMLConfirmationScreenViewModel eMLConfirmationScreenViewModel, MagicLinks.EmailMagicLinks.Parameters parameters, xh3 xh3Var, int i, Object obj) {
        if ((i & 2) != 0) {
            xh3Var = nof.c(eMLConfirmationScreenViewModel);
        }
        eMLConfirmationScreenViewModel.resendEML(parameters, xh3Var);
    }

    public static /* synthetic */ void sendResetPasswordEmail$default(EMLConfirmationScreenViewModel eMLConfirmationScreenViewModel, String str, PasswordOptions passwordOptions, Locale locale, xh3 xh3Var, int i, Object obj) {
        if ((i & 8) != 0) {
            xh3Var = nof.c(eMLConfirmationScreenViewModel);
        }
        eMLConfirmationScreenViewModel.sendResetPasswordEmail(str, passwordOptions, locale, xh3Var);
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

    public final void onShowResendDialog() {
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, null, null, false, true, null, false, 223, null), ApplicationUIState.SAVED_STATE_KEY);
    }

    public final void resendEML(MagicLinks.EmailMagicLinks.Parameters parameters, xh3 xh3Var) {
        parameters.getClass();
        xh3Var.getClass();
        wye.e(xh3Var, null, null, new AnonymousClass1(parameters, null), 3);
    }

    public final void sendResetPasswordEmail(String str, PasswordOptions passwordOptions, Locale locale, xh3 xh3Var) {
        passwordOptions.getClass();
        locale.getClass();
        xh3Var.getClass();
        wye.e(xh3Var, null, null, new C02171(str, passwordOptions, this, locale, null), 3);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final EMLConfirmationScreenViewModel factory$lambda$1$lambda$0(l9a l9aVar, si3 si3Var) {
            si3Var.getClass();
            return new EMLConfirmationScreenViewModel(l9aVar, StytchClient.INSTANCE);
        }

        public final ktc factory(l9a l9aVar) {
            l9aVar.getClass();
            e31 e31Var = new e31(2);
            e31Var.b(yo9.a(EMLConfirmationScreenViewModel.class), new rt0(l9aVar, 1));
            return e31Var.c();
        }

        private Companion() {
        }
    }
}
