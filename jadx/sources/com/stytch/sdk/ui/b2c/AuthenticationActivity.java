package com.stytch.sdk.ui.b2c;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.runtime.Composer;
import androidx.fragment.app.g;
import com.stytch.sdk.common.InitializationStatus;
import com.stytch.sdk.common.StytchObjectInfo;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.errors.StytchUIInvalidConfiguration;
import com.stytch.sdk.common.events.Events;
import com.stytch.sdk.common.network.models.BootstrapData;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.biometrics.BiometricAvailability;
import com.stytch.sdk.consumer.biometrics.Biometrics;
import com.stytch.sdk.consumer.network.models.UserData;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.data.EventState;
import com.stytch.sdk.ui.b2c.data.StytchProductConfig;
import com.stytch.sdk.ui.b2c.data.StytchUIConfig;
import com.stytch.sdk.ui.b2c.screens.BiometricRegistrationScreen;
import com.stytch.sdk.ui.b2c.theme.StytchThemeProviderKt;
import defpackage.bb5;
import defpackage.ex6;
import defpackage.h23;
import defpackage.h27;
import defpackage.he9;
import defpackage.hp;
import defpackage.htc;
import defpackage.iic;
import defpackage.jf3;
import defpackage.jq7;
import defpackage.kq3;
import defpackage.ktc;
import defpackage.l9a;
import defpackage.lr8;
import defpackage.m7f;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.qc5;
import defpackage.rg6;
import defpackage.rr3;
import defpackage.s43;
import defpackage.t6;
import defpackage.utb;
import defpackage.wye;
import defpackage.x21;
import defpackage.x25;
import defpackage.xh3;
import defpackage.xse;
import defpackage.yo9;
import defpackage.z23;
import defpackage.zh3;
import defpackage.zkb;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class AuthenticationActivity extends g {
    public static final String STYTCH_RESULT_KEY = "STYTCH_RESULT";
    public static final int STYTCH_THIRD_PARTY_OAUTH_REQUEST_ID = 5552;
    public static final String STYTCH_UI_CONFIG_KEY = "STYTCH_UI_CONFIG";
    public l9a savedStateHandle;
    private StytchUIConfig uiConfig;
    private final ex6 viewModel$delegate = new htc(yo9.a(AuthenticationViewModel.class), new AuthenticationActivity$special$$inlined$viewModels$default$2(this), new t6(22), new AuthenticationActivity$special$$inlined$viewModels$default$3(null, this));
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthenticationViewModel getViewModel() {
        return (AuthenticationViewModel) this.viewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderApplicationAtScreen(final hp hpVar) {
        h23.a(this, new z23(new bb5() { // from class: com.stytch.sdk.ui.b2c.AuthenticationActivity.renderApplicationAtScreen.1
            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2) {
                    qc5 qc5Var = (qc5) composer;
                    if (qc5Var.G()) {
                        qc5Var.Y();
                        return;
                    }
                }
                StytchUIConfig stytchUIConfig = AuthenticationActivity.this.uiConfig;
                if (stytchUIConfig != null) {
                    StytchThemeProviderKt.StytchThemeProvider(false, stytchUIConfig, xse.k(-419296476, new C00331(AuthenticationActivity.this, hpVar), composer), composer, 384, 1);
                } else {
                    rg6.l("uiConfig");
                    throw null;
                }
            }

            @Override // defpackage.bb5
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return iic.a;
            }

            /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.AuthenticationActivity$renderApplicationAtScreen$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            public static final class C00331 implements bb5 {
                final /* synthetic */ hp $screen;
                final /* synthetic */ AuthenticationActivity this$0;

                public C00331(AuthenticationActivity authenticationActivity, hp hpVar) {
                    this.this$0 = authenticationActivity;
                    this.$screen = hpVar;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final iic invoke$lambda$1$lambda$0(AuthenticationActivity authenticationActivity, StytchUIInvalidConfiguration stytchUIInvalidConfiguration) {
                    stytchUIInvalidConfiguration.getClass();
                    AuthenticationActivity.returnAuthenticationResult$sdk_release$default(authenticationActivity, new StytchResult.Error(stytchUIInvalidConfiguration), false, 2, null);
                    return iic.a;
                }

                public final void invoke(Composer composer, int i) {
                    if ((i & 3) == 2) {
                        qc5 qc5Var = (qc5) composer;
                        if (qc5Var.G()) {
                            qc5Var.Y();
                            return;
                        }
                    }
                    StytchUIConfig stytchUIConfig = this.this$0.uiConfig;
                    if (stytchUIConfig == null) {
                        rg6.l("uiConfig");
                        throw null;
                    }
                    BootstrapData bootstrapData = stytchUIConfig.getBootstrapData();
                    StytchUIConfig stytchUIConfig2 = this.this$0.uiConfig;
                    if (stytchUIConfig2 == null) {
                        rg6.l("uiConfig");
                        throw null;
                    }
                    StytchProductConfig productConfig = stytchUIConfig2.getProductConfig();
                    hp hpVar = this.$screen;
                    qc5 qc5Var2 = (qc5) composer;
                    qc5Var2.e0(1828381159);
                    boolean zI = qc5Var2.i(this.this$0);
                    final AuthenticationActivity authenticationActivity = this.this$0;
                    Object objS = qc5Var2.S();
                    if (zI || objS == s43.a) {
                        objS = new Function1() { // from class: com.stytch.sdk.ui.b2c.a
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AuthenticationActivity.AnonymousClass1.C00331.invoke$lambda$1$lambda$0(authenticationActivity, (StytchUIInvalidConfiguration) obj);
                            }
                        };
                        qc5Var2.o0(objS);
                    }
                    qc5Var2.q(false);
                    StytchAuthenticationAppKt.StytchAuthenticationApp(null, bootstrapData, productConfig, hpVar, (Function1) objS, qc5Var2, hp.$stable << 9, 1);
                }

                @Override // defpackage.bb5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return iic.a;
                }
            }
        }, true, 1961582960));
    }

    public static /* synthetic */ void renderApplicationAtScreen$default(AuthenticationActivity authenticationActivity, hp hpVar, int i, Object obj) {
        if ((i & 1) != 0) {
            hpVar = null;
        }
        authenticationActivity.renderApplicationAtScreen(hpVar);
    }

    public static /* synthetic */ void returnAuthenticationResult$sdk_release$default(AuthenticationActivity authenticationActivity, StytchResult stytchResult, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        authenticationActivity.returnAuthenticationResult$sdk_release(stytchResult, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ktc viewModel_delegate$lambda$0() {
        return AuthenticationViewModel.Companion.getFactory();
    }

    public final void exitWithoutAuthenticating$sdk_release() {
        setResult(0);
        finish();
    }

    public final l9a getSavedStateHandle$sdk_release() {
        l9a l9aVar = this.savedStateHandle;
        if (l9aVar != null) {
            return l9aVar;
        }
        rg6.l("savedStateHandle");
        throw null;
    }

    @Override // androidx.fragment.app.g, defpackage.g23, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 5552 || intent == null) {
            return;
        }
        AuthenticationViewModel viewModel = getViewModel();
        StytchUIConfig stytchUIConfig = this.uiConfig;
        if (stytchUIConfig != null) {
            AuthenticationViewModel.authenticateThirdPartyOAuth$default(viewModel, i2, intent, stytchUIConfig.getProductConfig().getSessionOptions(), null, 8, null);
        } else {
            rg6.l("uiConfig");
            throw null;
        }
    }

    @Override // androidx.fragment.app.g, defpackage.g23, defpackage.f23, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        StytchUIConfig stytchUIConfig = (StytchUIConfig) getIntent().getParcelableExtra(STYTCH_UI_CONFIG_KEY);
        boolean z = false;
        if (stytchUIConfig == null) {
            stytchUIConfig = bundle != null ? (StytchUIConfig) bundle.getParcelable(STYTCH_UI_CONFIG_KEY) : null;
            if (stytchUIConfig == null) {
                returnAuthenticationResult$sdk_release$default(this, new StytchResult.Error(new StytchUIInvalidConfiguration("No UI Configuration Provided")), false, 2, null);
                return;
            }
        }
        this.uiConfig = stytchUIConfig;
        AuthenticationViewModel viewModel = getViewModel();
        StytchUIConfig stytchUIConfig2 = this.uiConfig;
        if (stytchUIConfig2 == null) {
            rg6.l("uiConfig");
            throw null;
        }
        if (stytchUIConfig2.getProductConfig().getBiometricsOptions().getShowBiometricRegistrationOnLogin() && rg6.d(Biometrics.DefaultImpls.areBiometricsAvailable$default(StytchClient.getBiometrics(), this, false, 2, null), BiometricAvailability.AvailableNoRegistrations.INSTANCE)) {
            z = true;
        }
        viewModel.enableBiometricRegistrationOnAuthentication(z);
        if (rg6.d(StytchClient.isInitialized().getValue(), InitializationStatus.Success.INSTANCE)) {
            Events events$sdk_release = StytchClient.INSTANCE.getEvents$sdk_release();
            StytchUIConfig stytchUIConfig3 = this.uiConfig;
            if (stytchUIConfig3 == null) {
                rg6.l("uiConfig");
                throw null;
            }
            lr8 lr8Var = new lr8("options", stytchUIConfig3.getProductConfig());
            StytchUIConfig stytchUIConfig4 = this.uiConfig;
            if (stytchUIConfig4 == null) {
                rg6.l("uiConfig");
                throw null;
            }
            Events.DefaultImpls.logEvent$default(events$sdk_release, "render_login_screen", jq7.g(lr8Var, new lr8("bootstrap", stytchUIConfig4.getBootstrapData())), null, 4, null);
        }
        wye.e(m7f.b(this), null, null, new AnonymousClass2(null), 3);
        setSavedStateHandle$sdk_release(getViewModel().getSavedStateHandle());
        renderApplicationAtScreen$default(this, null, 1, null);
    }

    @Override // defpackage.g23, android.app.Activity
    public void onNewIntent(Intent intent) {
        Uri data;
        intent.getClass();
        super.onNewIntent(intent);
        if (!rg6.d(intent.getAction(), "android.intent.action.VIEW") || (data = intent.getData()) == null) {
            return;
        }
        AuthenticationViewModel viewModel = getViewModel();
        StytchUIConfig stytchUIConfig = this.uiConfig;
        if (stytchUIConfig != null) {
            AuthenticationViewModel.handleDeepLink$default(viewModel, data, stytchUIConfig.getProductConfig().getSessionOptions(), null, 4, null);
        } else {
            rg6.l("uiConfig");
            throw null;
        }
    }

    @Override // defpackage.g23, defpackage.f23, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        StytchUIConfig stytchUIConfig = this.uiConfig;
        if (stytchUIConfig == null) {
            rg6.l("uiConfig");
            throw null;
        }
        bundle.putParcelable(STYTCH_UI_CONFIG_KEY, stytchUIConfig);
        super.onSaveInstanceState(bundle);
    }

    public final void returnAuthenticationResult$sdk_release(StytchResult<?> stytchResult, boolean z) {
        stytchResult.getClass();
        if (z && ((ApplicationUIState) getViewModel().getUiState().getValue()).getShowBiometricRegistrationOnLogin() && rg6.d(Biometrics.DefaultImpls.areBiometricsAvailable$default(StytchClient.getBiometrics(), this, false, 2, null), BiometricAvailability.AvailableNoRegistrations.INSTANCE) && (stytchResult instanceof StytchResult.Success)) {
            renderApplicationAtScreen(new BiometricRegistrationScreen(stytchResult));
            return;
        }
        if (rg6.d(StytchClient.isInitialized().getValue(), InitializationStatus.Success.INSTANCE)) {
            if (stytchResult instanceof StytchResult.Success) {
                Events.DefaultImpls.logEvent$default(StytchClient.INSTANCE.getEvents$sdk_release(), "ui_authentication_success", null, null, 6, null);
            } else {
                if (!(stytchResult instanceof StytchResult.Error)) {
                    x21.d();
                    return;
                }
                StytchClient.INSTANCE.getEvents$sdk_release().logEvent("ui_authentication_failure", null, ((StytchResult.Error) stytchResult).getException());
            }
        }
        Intent intent = new Intent();
        intent.putExtra("STYTCH_RESULT", stytchResult);
        setResult(-1, intent);
        finish();
    }

    public final void setSavedStateHandle$sdk_release(l9a l9aVar) {
        l9aVar.getClass();
        this.savedStateHandle = l9aVar;
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent$sdk_release(Context context, StytchUIConfig stytchUIConfig) {
            context.getClass();
            stytchUIConfig.getClass();
            Intent intent = new Intent(context, (Class<?>) AuthenticationActivity.class);
            intent.putExtra(AuthenticationActivity.STYTCH_UI_CONFIG_KEY, stytchUIConfig);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.AuthenticationActivity$onCreate$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.AuthenticationActivity$onCreate$2", f = "AuthenticationActivity.kt", l = {57}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        int label;

        public AnonymousClass2(jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return AuthenticationActivity.this.new AnonymousClass2(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            iic iicVar = iic.a;
            if (i == 0) {
                mwc.g(obj);
                AuthenticationActivity authenticationActivity = AuthenticationActivity.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(authenticationActivity, null);
                this.label = 1;
                Object objD = he9.d(authenticationActivity.getLifecycle(), h27.d, anonymousClass1, this);
                zh3 zh3Var = zh3.a;
                if (objD != zh3Var) {
                    objD = iicVar;
                }
                if (objD == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            return iicVar;
        }

        /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.AuthenticationActivity$onCreate$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @kq3(c = "com.stytch.sdk.ui.b2c.AuthenticationActivity$onCreate$2$1", f = "AuthenticationActivity.kt", l = {58}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends utb implements bb5 {
            int label;
            final /* synthetic */ AuthenticationActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AuthenticationActivity authenticationActivity, jf3<? super AnonymousClass1> jf3Var) {
                super(2, jf3Var);
                this.this$0 = authenticationActivity;
            }

            @Override // defpackage.rp0
            public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
                return new AnonymousClass1(this.this$0, jf3Var);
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
                    zkb onChange = StytchClient.getUser().getOnChange();
                    final AuthenticationActivity authenticationActivity = this.this$0;
                    x25 x25Var = new x25() { // from class: com.stytch.sdk.ui.b2c.AuthenticationActivity.onCreate.2.1.1
                        public final Object emit(StytchObjectInfo<UserData> stytchObjectInfo, jf3<? super iic> jf3Var) {
                            if (stytchObjectInfo instanceof StytchObjectInfo.Available) {
                                AuthenticationActivity.returnAuthenticationResult$sdk_release$default(authenticationActivity, new StytchResult.Success(((StytchObjectInfo.Available) stytchObjectInfo).getValue()), false, 2, null);
                            }
                            return iic.a;
                        }

                        @Override // defpackage.x25
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, jf3 jf3Var) {
                            return emit((StytchObjectInfo<UserData>) obj2, (jf3<? super iic>) jf3Var);
                        }
                    };
                    this.label = 1;
                    Object objCollect = onChange.collect(x25Var, this);
                    zh3 zh3Var = zh3.a;
                    if (objCollect == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                rr3.d();
                return null;
            }

            /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.AuthenticationActivity$onCreate$2$1$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            public static final class C00322<T> implements x25 {
                final /* synthetic */ AuthenticationActivity this$0;

                public C00322(AuthenticationActivity authenticationActivity) {
                    this.this$0 = authenticationActivity;
                }

                public final Object emit(EventState eventState, jf3<? super iic> jf3Var) {
                    if (eventState instanceof EventState.Authenticated) {
                        AuthenticationActivity.returnAuthenticationResult$sdk_release$default(this.this$0, ((EventState.Authenticated) eventState).getResult(), false, 2, null);
                    } else if (eventState instanceof EventState.Exit) {
                        this.this$0.exitWithoutAuthenticating$sdk_release();
                    } else {
                        if (!(eventState instanceof EventState.NavigationRequested)) {
                            x21.d();
                            return null;
                        }
                        this.this$0.renderApplicationAtScreen(((EventState.NavigationRequested) eventState).getNavigationRoute().getScreen());
                    }
                    return iic.a;
                }

                @Override // defpackage.x25
                public /* bridge */ /* synthetic */ Object emit(Object obj, jf3 jf3Var) {
                    return emit((EventState) obj, (jf3<? super iic>) jf3Var);
                }
            }
        }
    }
}
