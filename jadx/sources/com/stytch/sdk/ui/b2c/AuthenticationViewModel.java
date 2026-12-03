package com.stytch.sdk.ui.b2c;

import android.content.Intent;
import android.net.Uri;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.shared.data.SessionOptions;
import defpackage.bb5;
import defpackage.c4b;
import defpackage.e31;
import defpackage.etc;
import defpackage.hmf;
import defpackage.iic;
import defpackage.ijf;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.ktc;
import defpackage.kz;
import defpackage.l9a;
import defpackage.nof;
import defpackage.qj1;
import defpackage.si3;
import defpackage.utb;
import defpackage.v68;
import defpackage.wye;
import defpackage.xh3;
import defpackage.yo9;
import defpackage.z3b;
import defpackage.zkb;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class AuthenticationViewModel extends etc {
    private static final ktc Factory;
    private final v68 _eventFlow;
    private final z3b eventFlow;
    private final l9a savedStateHandle;
    private final StytchClient stytchClient;
    private final zkb uiState;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.AuthenticationViewModel$authenticateThirdPartyOAuth$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.AuthenticationViewModel$authenticateThirdPartyOAuth$1", f = "AuthenticationViewModel.kt", l = {51, 53, 60}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ Intent $intent;
        final /* synthetic */ int $resultCode;
        final /* synthetic */ SessionOptions $sessionOptions;
        Object L$0;
        int label;
        final /* synthetic */ AuthenticationViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Intent intent, AuthenticationViewModel authenticationViewModel, SessionOptions sessionOptions, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$resultCode = i;
            this.$intent = intent;
            this.this$0 = authenticationViewModel;
            this.$sessionOptions = sessionOptions;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass1(this.$resultCode, this.$intent, this.this$0, this.$sessionOptions, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0050  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x006b, code lost:
        
            if (r0.emit(r2, r7) == r5) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0099, code lost:
        
            if (r0.emit(r1, r7) == r5) goto L30;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                int r0 = r7.label
                r1 = 0
                r2 = 3
                r3 = 2
                r4 = 1
                zh3 r5 = defpackage.zh3.a
                if (r0 == 0) goto L24
                if (r0 == r4) goto L1c
                if (r0 == r3) goto L17
                if (r0 != r2) goto L11
                goto L17
            L11:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.oq3.j(r7)
                return r1
            L17:
                defpackage.mwc.g(r8)
                goto L9c
            L1c:
                java.lang.Object r0 = r7.L$0
                com.stytch.sdk.ui.b2c.AuthenticationViewModel r0 = (com.stytch.sdk.ui.b2c.AuthenticationViewModel) r0
                defpackage.mwc.g(r8)
                goto L4a
            L24:
                defpackage.mwc.g(r8)
                int r8 = r7.$resultCode
                android.content.Intent r0 = r7.$intent
                r6 = -1
                if (r8 != r6) goto L6e
                android.net.Uri r8 = r0.getData()
                if (r8 == 0) goto L9c
                com.stytch.sdk.ui.b2c.AuthenticationViewModel r0 = r7.this$0
                com.stytch.sdk.ui.shared.data.SessionOptions r2 = r7.$sessionOptions
                com.stytch.sdk.ui.b2c.AuthenticationViewModel.access$getStytchClient$p(r0)
                int r2 = r2.getSessionDurationMinutes()
                r7.L$0 = r0
                r7.label = r4
                java.lang.Object r8 = com.stytch.sdk.consumer.StytchClient.handle(r8, r2, r7)
                if (r8 != r5) goto L4a
                goto L9b
            L4a:
                com.stytch.sdk.common.DeeplinkHandledStatus r8 = (com.stytch.sdk.common.DeeplinkHandledStatus) r8
                boolean r2 = r8 instanceof com.stytch.sdk.common.DeeplinkHandledStatus.Handled
                if (r2 == 0) goto L9c
                v68 r0 = com.stytch.sdk.ui.b2c.AuthenticationViewModel.access$get_eventFlow$p(r0)
                com.stytch.sdk.ui.b2c.data.EventState$Authenticated r2 = new com.stytch.sdk.ui.b2c.data.EventState$Authenticated
                com.stytch.sdk.common.DeeplinkHandledStatus$Handled r8 = (com.stytch.sdk.common.DeeplinkHandledStatus.Handled) r8
                com.stytch.sdk.common.DeeplinkResponse r8 = r8.getResponse()
                com.stytch.sdk.common.StytchResult r8 = r8.getResult()
                r2.<init>(r8)
                r7.L$0 = r1
                r7.label = r3
                java.lang.Object r7 = r0.emit(r2, r7)
                if (r7 != r5) goto L9c
                goto L9b
            L6e:
                android.os.Bundle r8 = r0.getExtras()
                if (r8 == 0) goto L9c
                java.lang.String r0 = "com.stytch.sdk.common.sso.SSOError"
                java.io.Serializable r8 = r8.getSerializable(r0)
                if (r8 == 0) goto L9c
                com.stytch.sdk.ui.b2c.AuthenticationViewModel r0 = r7.this$0
                v68 r0 = com.stytch.sdk.ui.b2c.AuthenticationViewModel.access$get_eventFlow$p(r0)
                com.stytch.sdk.ui.b2c.data.EventState$Authenticated r1 = new com.stytch.sdk.ui.b2c.data.EventState$Authenticated
                com.stytch.sdk.common.StytchResult$Error r3 = new com.stytch.sdk.common.StytchResult$Error
                com.stytch.sdk.common.errors.StytchSSOError r4 = new com.stytch.sdk.common.errors.StytchSSOError
                com.stytch.sdk.common.sso.SSOError r8 = (com.stytch.sdk.common.sso.SSOError) r8
                r4.<init>(r8)
                r3.<init>(r4)
                r1.<init>(r3)
                r7.label = r2
                java.lang.Object r7 = r0.emit(r1, r7)
                if (r7 != r5) goto L9c
            L9b:
                return r5
            L9c:
                iic r7 = defpackage.iic.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.AuthenticationViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.AuthenticationViewModel$handleDeepLink$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.AuthenticationViewModel$handleDeepLink$1", f = "AuthenticationViewModel.kt", l = {76, 82, 85, 88}, m = "invokeSuspend")
    public static final class C02161 extends utb implements bb5 {
        final /* synthetic */ SessionOptions $sessionOptions;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02161(Uri uri, SessionOptions sessionOptions, jf3<? super C02161> jf3Var) {
            super(2, jf3Var);
            this.$uri = uri;
            this.$sessionOptions = sessionOptions;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return AuthenticationViewModel.this.new C02161(this.$uri, this.$sessionOptions, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02161) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
        
            if (r0.emit(r1, r7) == r6) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
        
            if (r8.emit(r0, r7) == r6) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0095, code lost:
        
            if (r0.emit(r1, r7) == r6) goto L30;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                int r0 = r7.label
                r1 = 0
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                zh3 r6 = defpackage.zh3.a
                if (r0 == 0) goto L23
                if (r0 == r5) goto L1f
                if (r0 == r4) goto L1a
                if (r0 == r3) goto L1a
                if (r0 != r2) goto L14
                goto L1a
            L14:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.oq3.j(r7)
                return r1
            L1a:
                defpackage.mwc.g(r8)
                goto L98
            L1f:
                defpackage.mwc.g(r8)
                goto L3c
            L23:
                defpackage.mwc.g(r8)
                com.stytch.sdk.ui.b2c.AuthenticationViewModel r8 = com.stytch.sdk.ui.b2c.AuthenticationViewModel.this
                com.stytch.sdk.ui.b2c.AuthenticationViewModel.access$getStytchClient$p(r8)
                android.net.Uri r8 = r7.$uri
                com.stytch.sdk.ui.shared.data.SessionOptions r0 = r7.$sessionOptions
                int r0 = r0.getSessionDurationMinutes()
                r7.label = r5
                java.lang.Object r8 = com.stytch.sdk.consumer.StytchClient.handle(r8, r0, r7)
                if (r8 != r6) goto L3c
                goto L97
            L3c:
                com.stytch.sdk.common.DeeplinkHandledStatus r8 = (com.stytch.sdk.common.DeeplinkHandledStatus) r8
                boolean r0 = r8 instanceof com.stytch.sdk.common.DeeplinkHandledStatus.Handled
                if (r0 == 0) goto L60
                com.stytch.sdk.ui.b2c.AuthenticationViewModel r0 = com.stytch.sdk.ui.b2c.AuthenticationViewModel.this
                v68 r0 = com.stytch.sdk.ui.b2c.AuthenticationViewModel.access$get_eventFlow$p(r0)
                com.stytch.sdk.ui.b2c.data.EventState$Authenticated r1 = new com.stytch.sdk.ui.b2c.data.EventState$Authenticated
                com.stytch.sdk.common.DeeplinkHandledStatus$Handled r8 = (com.stytch.sdk.common.DeeplinkHandledStatus.Handled) r8
                com.stytch.sdk.common.DeeplinkResponse r8 = r8.getResponse()
                com.stytch.sdk.common.StytchResult r8 = r8.getResult()
                r1.<init>(r8)
                r7.label = r4
                java.lang.Object r7 = r0.emit(r1, r7)
                if (r7 != r6) goto L98
                goto L97
            L60:
                boolean r0 = r8 instanceof com.stytch.sdk.common.DeeplinkHandledStatus.NotHandled
                if (r0 == 0) goto L75
                com.stytch.sdk.ui.b2c.AuthenticationViewModel r8 = com.stytch.sdk.ui.b2c.AuthenticationViewModel.this
                v68 r8 = com.stytch.sdk.ui.b2c.AuthenticationViewModel.access$get_eventFlow$p(r8)
                com.stytch.sdk.ui.b2c.data.EventState$Exit r0 = com.stytch.sdk.ui.b2c.data.EventState.Exit.INSTANCE
                r7.label = r3
                java.lang.Object r7 = r8.emit(r0, r7)
                if (r7 != r6) goto L98
                goto L97
            L75:
                boolean r0 = r8 instanceof com.stytch.sdk.common.DeeplinkHandledStatus.ManualHandlingRequired
                if (r0 == 0) goto L9b
                com.stytch.sdk.ui.b2c.AuthenticationViewModel r0 = com.stytch.sdk.ui.b2c.AuthenticationViewModel.this
                v68 r0 = com.stytch.sdk.ui.b2c.AuthenticationViewModel.access$get_eventFlow$p(r0)
                com.stytch.sdk.ui.b2c.data.EventState$NavigationRequested r1 = new com.stytch.sdk.ui.b2c.data.EventState$NavigationRequested
                com.stytch.sdk.ui.b2c.data.NavigationRoute$SetNewPassword r3 = new com.stytch.sdk.ui.b2c.data.NavigationRoute$SetNewPassword
                com.stytch.sdk.common.DeeplinkHandledStatus$ManualHandlingRequired r8 = (com.stytch.sdk.common.DeeplinkHandledStatus.ManualHandlingRequired) r8
                java.lang.String r8 = r8.getToken()
                r3.<init>(r8)
                r1.<init>(r3)
                r7.label = r2
                java.lang.Object r7 = r0.emit(r1, r7)
                if (r7 != r6) goto L98
            L97:
                return r6
            L98:
                iic r7 = defpackage.iic.a
                return r7
            L9b:
                defpackage.x21.d()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.AuthenticationViewModel.C02161.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        e31 e31Var = new e31(2);
        e31Var.b(yo9.a(AuthenticationViewModel.class), new kz(26));
        Factory = e31Var.c();
    }

    public AuthenticationViewModel(StytchClient stytchClient, l9a l9aVar) {
        stytchClient.getClass();
        l9aVar.getClass();
        this.stytchClient = stytchClient;
        this.savedStateHandle = l9aVar;
        c4b c4bVarB = hmf.b(0, 0, null, 7);
        this._eventFlow = c4bVarB;
        this.eventFlow = qj1.b(c4bVarB);
        this.uiState = l9aVar.a(ApplicationUIState.SAVED_STATE_KEY, new ApplicationUIState(null, null, null, null, false, false, null, false, 255, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AuthenticationViewModel Factory$lambda$1$lambda$0(si3 si3Var) {
        si3Var.getClass();
        return new AuthenticationViewModel(StytchClient.INSTANCE, ijf.c(si3Var));
    }

    public static /* synthetic */ void authenticateThirdPartyOAuth$default(AuthenticationViewModel authenticationViewModel, int i, Intent intent, SessionOptions sessionOptions, xh3 xh3Var, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            xh3Var = nof.c(authenticationViewModel);
        }
        authenticationViewModel.authenticateThirdPartyOAuth(i, intent, sessionOptions, xh3Var);
    }

    public static /* synthetic */ void handleDeepLink$default(AuthenticationViewModel authenticationViewModel, Uri uri, SessionOptions sessionOptions, xh3 xh3Var, int i, Object obj) {
        if ((i & 4) != 0) {
            xh3Var = nof.c(authenticationViewModel);
        }
        authenticationViewModel.handleDeepLink(uri, sessionOptions, xh3Var);
    }

    public final void authenticateThirdPartyOAuth(int i, Intent intent, SessionOptions sessionOptions, xh3 xh3Var) {
        intent.getClass();
        sessionOptions.getClass();
        xh3Var.getClass();
        wye.e(xh3Var, null, null, new AnonymousClass1(i, intent, this, sessionOptions, null), 3);
    }

    public final void enableBiometricRegistrationOnAuthentication(boolean z) {
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, null, null, false, false, null, z, 127, null), ApplicationUIState.SAVED_STATE_KEY);
    }

    public final z3b getEventFlow() {
        return this.eventFlow;
    }

    public final l9a getSavedStateHandle() {
        return this.savedStateHandle;
    }

    public final zkb getUiState() {
        return this.uiState;
    }

    public final void handleDeepLink(Uri uri, SessionOptions sessionOptions, xh3 xh3Var) {
        uri.getClass();
        sessionOptions.getClass();
        xh3Var.getClass();
        wye.e(xh3Var, null, null, new C02161(uri, sessionOptions, null), 3);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ktc getFactory() {
            return AuthenticationViewModel.Factory;
        }

        private Companion() {
        }
    }
}
