package com.stytch.sdk.ui.b2c.screens;

import android.text.format.DateUtils;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.data.OTPDetails;
import com.stytch.sdk.ui.b2c.data.PasswordOptions;
import com.stytch.sdk.ui.shared.data.SessionOptions;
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
import defpackage.nof;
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
import defpackage.zkb;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class OTPConfirmationScreenViewModel extends etc {
    private final v68 _eventFlow;
    private long countdownSeconds;
    private final z3b eventFlow;
    private String methodId;
    private long resendCountdownSeconds;
    private final l9a savedStateHandle;
    private final StytchClient stytchClient;
    private final zkb uiState;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel$authenticateOTP$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel$authenticateOTP$1", f = "OTPConfirmationScreenViewModel.kt", l = {101, 115}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ SessionOptions $sessionOptions;
        final /* synthetic */ String $token;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, SessionOptions sessionOptions, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$token = str;
            this.$sessionOptions = sessionOptions;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OTPConfirmationScreenViewModel.this.new AnonymousClass1(this.$token, this.$sessionOptions, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0087, code lost:
        
            if (r2.emit(r4, r18) == r5) goto L17;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 213
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel$resendOTP$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel$resendOTP$1", f = "OTPConfirmationScreenViewModel.kt", l = {139, 141, 142}, m = "invokeSuspend")
    public static final class C02281 extends utb implements bb5 {
        final /* synthetic */ OTPDetails $resend;
        int label;
        final /* synthetic */ OTPConfirmationScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02281(OTPDetails oTPDetails, OTPConfirmationScreenViewModel oTPConfirmationScreenViewModel, jf3<? super C02281> jf3Var) {
            super(2, jf3Var);
            this.$resend = oTPDetails;
            this.this$0 = oTPConfirmationScreenViewModel;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C02281(this.$resend, this.this$0, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02281) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
        
            if (r15 == r5) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
        
            if (r15 == r5) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0091, code lost:
        
            if (r15 == r5) goto L28;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 358
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel.C02281.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel$sendResetPasswordEmail$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel$sendResetPasswordEmail$1", f = "OTPConfirmationScreenViewModel.kt", l = {194, 204}, m = "invokeSuspend")
    public static final class C02291 extends utb implements bb5 {
        final /* synthetic */ String $emailAddress;
        final /* synthetic */ Locale $locale;
        final /* synthetic */ PasswordOptions $passwordOptions;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ OTPConfirmationScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02291(String str, PasswordOptions passwordOptions, OTPConfirmationScreenViewModel oTPConfirmationScreenViewModel, Locale locale, jf3<? super C02291> jf3Var) {
            super(2, jf3Var);
            this.$emailAddress = str;
            this.$passwordOptions = passwordOptions;
            this.this$0 = oTPConfirmationScreenViewModel;
            this.$locale = locale;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            C02291 c02291 = new C02291(this.$emailAddress, this.$passwordOptions, this.this$0, this.$locale, jf3Var);
            c02291.L$0 = obj;
            return c02291;
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02291) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel.C02291.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel$setInitialState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel$setInitialState$1", f = "OTPConfirmationScreenViewModel.kt", l = {79}, m = "invokeSuspend")
    public static final class C02301 extends utb implements bb5 {
        int label;

        public C02301(jf3<? super C02301> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return OTPConfirmationScreenViewModel.this.new C02301(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02301) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0021  */
        /* JADX WARN: Code duplicated, block: B:13:0x002d A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002b -> B:14:0x002e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.rp0
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                int r0 = r6.label
                r1 = 1
                if (r0 == 0) goto L12
                if (r0 != r1) goto Lb
                defpackage.mwc.g(r7)
                goto L2e
            Lb:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.oq3.j(r6)
                r6 = 0
                return r6
            L12:
                defpackage.mwc.g(r7)
            L15:
                com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel r7 = com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel.this
                long r2 = r7.getCountdownSeconds$sdk_release()
                r4 = 0
                int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r7 <= 0) goto L3b
                r6.label = r1
                r2 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r7 = defpackage.zmf.d(r2, r6)
                zh3 r0 = defpackage.zh3.a
                if (r7 != r0) goto L2e
                return r0
            L2e:
                com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel r7 = com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel.this
                long r2 = r7.getCountdownSeconds$sdk_release()
                r4 = 1
                long r2 = r2 - r4
                r7.setCountdownSeconds$sdk_release(r2)
                goto L15
            L3b:
                iic r6 = defpackage.iic.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel.C02301.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public OTPConfirmationScreenViewModel(l9a l9aVar, StytchClient stytchClient) {
        l9aVar.getClass();
        stytchClient.getClass();
        this.savedStateHandle = l9aVar;
        this.stytchClient = stytchClient;
        this.uiState = l9aVar.a(ApplicationUIState.SAVED_STATE_KEY, new ApplicationUIState(null, null, null, null, false, false, null, false, 255, null));
        c4b c4bVarB = hmf.b(0, 0, null, 7);
        this._eventFlow = c4bVarB;
        this.eventFlow = qj1.b(c4bVarB);
        this.methodId = "";
    }

    public static /* synthetic */ void authenticateOTP$default(OTPConfirmationScreenViewModel oTPConfirmationScreenViewModel, String str, SessionOptions sessionOptions, xh3 xh3Var, int i, Object obj) {
        if ((i & 4) != 0) {
            xh3Var = nof.c(oTPConfirmationScreenViewModel);
        }
        oTPConfirmationScreenViewModel.authenticateOTP(str, sessionOptions, xh3Var);
    }

    public static /* synthetic */ void resendOTP$default(OTPConfirmationScreenViewModel oTPConfirmationScreenViewModel, OTPDetails oTPDetails, xh3 xh3Var, int i, Object obj) {
        if ((i & 2) != 0) {
            xh3Var = nof.c(oTPConfirmationScreenViewModel);
        }
        oTPConfirmationScreenViewModel.resendOTP(oTPDetails, xh3Var);
    }

    public static /* synthetic */ void sendResetPasswordEmail$default(OTPConfirmationScreenViewModel oTPConfirmationScreenViewModel, String str, PasswordOptions passwordOptions, Locale locale, xh3 xh3Var, int i, Object obj) {
        if ((i & 8) != 0) {
            xh3Var = nof.c(oTPConfirmationScreenViewModel);
        }
        oTPConfirmationScreenViewModel.sendResetPasswordEmail(str, passwordOptions, locale, xh3Var);
    }

    public static /* synthetic */ void setInitialState$default(OTPConfirmationScreenViewModel oTPConfirmationScreenViewModel, OTPDetails oTPDetails, xh3 xh3Var, int i, Object obj) {
        if ((i & 2) != 0) {
            xh3Var = nof.c(oTPConfirmationScreenViewModel);
        }
        oTPConfirmationScreenViewModel.setInitialState(oTPDetails, xh3Var);
    }

    public final void authenticateOTP(String str, SessionOptions sessionOptions, xh3 xh3Var) {
        str.getClass();
        sessionOptions.getClass();
        xh3Var.getClass();
        wye.e(xh3Var, null, null, new AnonymousClass1(str, sessionOptions, null), 3);
    }

    public final long getCountdownSeconds$sdk_release() {
        return this.countdownSeconds;
    }

    public final z3b getEventFlow() {
        return this.eventFlow;
    }

    public final String getMethodId$sdk_release() {
        return this.methodId;
    }

    public final long getResendCountdownSeconds$sdk_release() {
        return this.resendCountdownSeconds;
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

    public final void resendOTP(OTPDetails oTPDetails, xh3 xh3Var) {
        oTPDetails.getClass();
        xh3Var.getClass();
        wye.e(xh3Var, null, null, new C02281(oTPDetails, this, null), 3);
    }

    public final void sendResetPasswordEmail(String str, PasswordOptions passwordOptions, Locale locale, xh3 xh3Var) {
        passwordOptions.getClass();
        locale.getClass();
        xh3Var.getClass();
        wye.e(xh3Var, null, null, new C02291(str, passwordOptions, this, locale, null), 3);
    }

    public final void setCountdownSeconds$sdk_release(long j) {
        this.countdownSeconds = j;
        l9a l9aVar = this.savedStateHandle;
        ApplicationUIState applicationUIState = (ApplicationUIState) this.uiState.getValue();
        String elapsedTime = DateUtils.formatElapsedTime(j);
        elapsedTime.getClass();
        l9aVar.b(ApplicationUIState.copy$default(applicationUIState, null, null, null, null, false, false, elapsedTime, false, 191, null), ApplicationUIState.SAVED_STATE_KEY);
    }

    public final void setInitialState(OTPDetails oTPDetails, xh3 xh3Var) {
        String methodId;
        int expirationMinutes;
        oTPDetails.getClass();
        xh3Var.getClass();
        boolean z = oTPDetails instanceof OTPDetails.EmailOTP;
        if (z) {
            methodId = ((OTPDetails.EmailOTP) oTPDetails).getMethodId();
        } else if (oTPDetails instanceof OTPDetails.SmsOTP) {
            methodId = ((OTPDetails.SmsOTP) oTPDetails).getMethodId();
        } else {
            if (!(oTPDetails instanceof OTPDetails.WhatsAppOTP)) {
                x21.d();
                return;
            }
            methodId = ((OTPDetails.WhatsAppOTP) oTPDetails).getMethodId();
        }
        this.methodId = methodId;
        if (z) {
            expirationMinutes = ((OTPDetails.EmailOTP) oTPDetails).getParameters().getExpirationMinutes();
        } else if (oTPDetails instanceof OTPDetails.SmsOTP) {
            expirationMinutes = ((OTPDetails.SmsOTP) oTPDetails).getParameters().getExpirationMinutes();
        } else {
            if (!(oTPDetails instanceof OTPDetails.WhatsAppOTP)) {
                x21.d();
                return;
            }
            expirationMinutes = ((OTPDetails.WhatsAppOTP) oTPDetails).getParameters().getExpirationMinutes();
        }
        setCountdownSeconds$sdk_release(expirationMinutes * 60);
        this.resendCountdownSeconds = this.countdownSeconds;
        wye.e(xh3Var, null, null, new C02301(null), 3);
    }

    public final void setMethodId$sdk_release(String str) {
        str.getClass();
        this.methodId = str;
    }

    public final void setResendCountdownSeconds$sdk_release(long j) {
        this.resendCountdownSeconds = j;
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final OTPConfirmationScreenViewModel factory$lambda$1$lambda$0(l9a l9aVar, si3 si3Var) {
            si3Var.getClass();
            return new OTPConfirmationScreenViewModel(l9aVar, StytchClient.INSTANCE);
        }

        public final ktc factory(l9a l9aVar) {
            l9aVar.getClass();
            e31 e31Var = new e31(2);
            e31Var.b(yo9.a(OTPConfirmationScreenViewModel.class), new rt0(l9aVar, 4));
            return e31Var.c();
        }

        private Companion() {
        }
    }

    public static /* synthetic */ void getCountdownSeconds$sdk_release$annotations() {
    }

    public static /* synthetic */ void getMethodId$sdk_release$annotations() {
    }

    public static /* synthetic */ void getResendCountdownSeconds$sdk_release$annotations() {
    }
}
