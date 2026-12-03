package com.stytch.sdk.ui.b2c.screens;

import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.network.models.StrengthCheckResponse;
import com.stytch.sdk.consumer.passwords.Passwords;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.shared.data.EmailState;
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
public final class SetPasswordScreenViewModel extends etc {
    private final v68 _eventFlow;
    private final z3b eventFlow;
    private final l9a savedStateHandle;
    private final StytchClient stytchClient;
    private final zkb uiState;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.SetPasswordScreenViewModel$onPasswordChanged$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.SetPasswordScreenViewModel$onPasswordChanged$1", f = "SetPasswordScreenViewModel.kt", l = {67}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ String $password;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$password = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SetPasswordScreenViewModel.this.new AnonymousClass1(this.$password, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Object objStrengthCheck;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchClient unused = SetPasswordScreenViewModel.this.stytchClient;
                Passwords passwords = StytchClient.getPasswords();
                Passwords.StrengthCheckParameters strengthCheckParameters = new Passwords.StrengthCheckParameters(((ApplicationUIState) SetPasswordScreenViewModel.this.getUiState().getValue()).getEmailState().getEmailAddress(), this.$password);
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
                SetPasswordScreenViewModel.this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) SetPasswordScreenViewModel.this.getUiState().getValue(), null, PasswordState.copy$default(((ApplicationUIState) SetPasswordScreenViewModel.this.getUiState().getValue()).getPasswordState(), null, null, ((StrengthCheckResponse) success.getValue()).getBreachedPassword(), ((StrengthCheckResponse) success.getValue()).getFeedback(), ((StrengthCheckResponse) success.getValue()).getScore(), ((StrengthCheckResponse) success.getValue()).getValidPassword(), null, null, 195, null), null, null, false, false, null, false, 253, null), ApplicationUIState.SAVED_STATE_KEY);
            } else {
                if (!(stytchResult instanceof StytchResult.Error)) {
                    x21.d();
                    return null;
                }
                StytchResult.Error error = (StytchResult.Error) stytchResult;
                SetPasswordScreenViewModel.this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) SetPasswordScreenViewModel.this.getUiState().getValue(), null, PasswordState.copy$default(((ApplicationUIState) SetPasswordScreenViewModel.this.getUiState().getValue()).getPasswordState(), null, null, false, null, 0, false, error.getException().getMessage(), StringExtensionsKt.getUserFacingErrorMessageId(error.getException()), 63, null), null, null, false, false, null, false, 253, null), ApplicationUIState.SAVED_STATE_KEY);
            }
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.SetPasswordScreenViewModel$onSubmit$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.SetPasswordScreenViewModel$onSubmit$1", f = "SetPasswordScreenViewModel.kt", l = {114, 116}, m = "invokeSuspend")
    public static final class C02371 extends utb implements bb5 {
        final /* synthetic */ String $password;
        final /* synthetic */ SessionOptions $sessionOptions;
        final /* synthetic */ String $token;
        int label;
        final /* synthetic */ SetPasswordScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02371(String str, String str2, SessionOptions sessionOptions, SetPasswordScreenViewModel setPasswordScreenViewModel, jf3<? super C02371> jf3Var) {
            super(2, jf3Var);
            this.$token = str;
            this.$password = str2;
            this.$sessionOptions = sessionOptions;
            this.this$0 = setPasswordScreenViewModel;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C02371(this.$token, this.$password, this.$sessionOptions, this.this$0, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02371) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
        
            if (r0.emit(r1, r12) == r4) goto L17;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                int r0 = r12.label
                r1 = 0
                r2 = 2
                r3 = 1
                zh3 r4 = defpackage.zh3.a
                if (r0 == 0) goto L1c
                if (r0 == r3) goto L18
                if (r0 != r2) goto L12
                defpackage.mwc.g(r13)
                goto La3
            L12:
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.oq3.j(r12)
                return r1
            L18:
                defpackage.mwc.g(r13)
                goto L44
            L1c:
                defpackage.mwc.g(r13)
                com.stytch.sdk.consumer.passwords.Passwords$ResetByEmailParameters r5 = new com.stytch.sdk.consumer.passwords.Passwords$ResetByEmailParameters
                java.lang.String r6 = r12.$token
                java.lang.String r7 = r12.$password
                com.stytch.sdk.ui.shared.data.SessionOptions r13 = r12.$sessionOptions
                int r8 = r13.getSessionDurationMinutes()
                r10 = 8
                r11 = 0
                r9 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11)
                com.stytch.sdk.ui.b2c.screens.SetPasswordScreenViewModel r13 = r12.this$0
                com.stytch.sdk.ui.b2c.screens.SetPasswordScreenViewModel.access$getStytchClient$p(r13)
                com.stytch.sdk.consumer.passwords.Passwords r13 = com.stytch.sdk.consumer.StytchClient.getPasswords()
                r12.label = r3
                java.lang.Object r13 = r13.resetByEmail(r5, r12)
                if (r13 != r4) goto L44
                goto L5d
            L44:
                com.stytch.sdk.common.StytchResult r13 = (com.stytch.sdk.common.StytchResult) r13
                boolean r0 = r13 instanceof com.stytch.sdk.common.StytchResult.Success
                if (r0 == 0) goto L5e
                com.stytch.sdk.ui.b2c.screens.SetPasswordScreenViewModel r0 = r12.this$0
                v68 r0 = com.stytch.sdk.ui.b2c.screens.SetPasswordScreenViewModel.access$get_eventFlow$p(r0)
                com.stytch.sdk.ui.b2c.data.EventState$Authenticated r1 = new com.stytch.sdk.ui.b2c.data.EventState$Authenticated
                r1.<init>(r13)
                r12.label = r2
                java.lang.Object r12 = r0.emit(r1, r12)
                if (r12 != r4) goto La3
            L5d:
                return r4
            L5e:
                boolean r0 = r13 instanceof com.stytch.sdk.common.StytchResult.Error
                if (r0 == 0) goto La6
                com.stytch.sdk.ui.b2c.screens.SetPasswordScreenViewModel r0 = r12.this$0
                l9a r0 = com.stytch.sdk.ui.b2c.screens.SetPasswordScreenViewModel.access$getSavedStateHandle$p(r0)
                com.stytch.sdk.ui.b2c.screens.SetPasswordScreenViewModel r12 = r12.this$0
                zkb r12 = r12.getUiState()
                java.lang.Object r12 = r12.getValue()
                r1 = r12
                com.stytch.sdk.ui.b2c.data.ApplicationUIState r1 = (com.stytch.sdk.ui.b2c.data.ApplicationUIState) r1
                com.stytch.sdk.ui.b2c.data.GenericErrorDetails r2 = new com.stytch.sdk.ui.b2c.data.GenericErrorDetails
                com.stytch.sdk.common.StytchResult$Error r13 = (com.stytch.sdk.common.StytchResult.Error) r13
                com.stytch.sdk.common.errors.StytchError r12 = r13.getException()
                java.lang.String r3 = r12.getMessage()
                com.stytch.sdk.common.errors.StytchError r12 = r13.getException()
                java.lang.Integer r4 = com.stytch.sdk.ui.shared.utils.StringExtensionsKt.getUserFacingErrorMessageId(r12)
                r6 = 4
                r7 = 0
                r5 = 0
                r2.<init>(r3, r4, r5, r6, r7)
                r10 = 247(0xf7, float:3.46E-43)
                r11 = 0
                r5 = r2
                r2 = 0
                r3 = 0
                r4 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                com.stytch.sdk.ui.b2c.data.ApplicationUIState r12 = com.stytch.sdk.ui.b2c.data.ApplicationUIState.copy$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
                java.lang.String r13 = "StytchAuthApplicationUIState"
                r0.b(r12, r13)
            La3:
                iic r12 = defpackage.iic.a
                return r12
            La6:
                defpackage.x21.d()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.SetPasswordScreenViewModel.C02371.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public SetPasswordScreenViewModel(l9a l9aVar, StytchClient stytchClient) {
        l9aVar.getClass();
        stytchClient.getClass();
        this.savedStateHandle = l9aVar;
        this.stytchClient = stytchClient;
        this.uiState = l9aVar.a(ApplicationUIState.SAVED_STATE_KEY, new ApplicationUIState(null, null, null, null, false, false, null, false, 255, null));
        c4b c4bVarB = hmf.b(0, 0, null, 7);
        this._eventFlow = c4bVarB;
        this.eventFlow = qj1.b(c4bVarB);
    }

    public static /* synthetic */ void onPasswordChanged$default(SetPasswordScreenViewModel setPasswordScreenViewModel, String str, xh3 xh3Var, int i, Object obj) {
        if ((i & 2) != 0) {
            xh3Var = nof.c(setPasswordScreenViewModel);
        }
        setPasswordScreenViewModel.onPasswordChanged(str, xh3Var);
    }

    public static /* synthetic */ void onSubmit$default(SetPasswordScreenViewModel setPasswordScreenViewModel, String str, SessionOptions sessionOptions, xh3 xh3Var, int i, Object obj) {
        if ((i & 4) != 0) {
            xh3Var = nof.c(setPasswordScreenViewModel);
        }
        setPasswordScreenViewModel.onSubmit(str, sessionOptions, xh3Var);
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
        wye.e(xh3Var, null, null, new AnonymousClass1(str, null), 3);
    }

    public final void onSubmit(String str, SessionOptions sessionOptions, xh3 xh3Var) {
        str.getClass();
        sessionOptions.getClass();
        xh3Var.getClass();
        wye.e(xh3Var, null, null, new C02371(str, ((ApplicationUIState) this.uiState.getValue()).getPasswordState().getPassword(), sessionOptions, this, null), 3);
    }

    public final void setEmailReadOnly() {
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), EmailState.copy$default(((ApplicationUIState) this.uiState.getValue()).getEmailState(), null, null, null, null, null, true, false, 95, null), null, null, null, false, false, null, false, 254, null), ApplicationUIState.SAVED_STATE_KEY);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SetPasswordScreenViewModel factory$lambda$1$lambda$0(l9a l9aVar, si3 si3Var) {
            si3Var.getClass();
            return new SetPasswordScreenViewModel(l9aVar, StytchClient.INSTANCE);
        }

        public final ktc factory(l9a l9aVar) {
            l9aVar.getClass();
            e31 e31Var = new e31(2);
            e31Var.b(yo9.a(SetPasswordScreenViewModel.class), new rt0(l9aVar, 7));
            return e31Var.c();
        }

        private Companion() {
        }
    }
}
