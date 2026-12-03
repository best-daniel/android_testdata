package com.stytch.sdk.ui.b2b;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.runtime.Composer;
import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import com.stytch.sdk.common.InitializationStatus;
import com.stytch.sdk.common.errors.StytchUIInvalidConfiguration;
import com.stytch.sdk.common.events.Events;
import com.stytch.sdk.ui.b2b.data.AuthFlowType;
import com.stytch.sdk.ui.b2b.data.AuthenticationResult;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.SetDeeplinkTokenPair;
import com.stytch.sdk.ui.b2b.data.StytchB2BUIConfig;
import com.stytch.sdk.ui.b2b.navigation.Route;
import com.stytch.sdk.ui.b2b.theme.StytchB2BThemeProviderKt;
import defpackage.b1;
import defpackage.bb5;
import defpackage.ex6;
import defpackage.g23;
import defpackage.h23;
import defpackage.htc;
import defpackage.iic;
import defpackage.j48;
import defpackage.jq7;
import defpackage.ktc;
import defpackage.lr8;
import defpackage.m0f;
import defpackage.qc5;
import defpackage.rg6;
import defpackage.s43;
import defpackage.x21;
import defpackage.xp6;
import defpackage.xse;
import defpackage.xze;
import defpackage.y68;
import defpackage.yo9;
import defpackage.z23;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BAuthenticationActivity extends g23 {
    public static final String STYTCH_RESULT_KEY = "STYTCH_RESULT";
    public static final String STYTCH_UI_CONFIG_KEY = "STYTCH_B2B_UI_CONFIG";
    private StytchB2BUIConfig uiConfig;
    private final ex6 viewModel$delegate = new htc(yo9.a(B2BAuthenticationViewModel.class), new B2BAuthenticationActivity$special$$inlined$viewModels$default$2(this), new b1(this, 15), new B2BAuthenticationActivity$special$$inlined$viewModels$default$3(null, this));
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public final B2BAuthenticationViewModel getViewModel() {
        return (B2BAuthenticationViewModel) this.viewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void render() {
        h23.a(this, new z23(new bb5() { // from class: com.stytch.sdk.ui.b2b.B2BAuthenticationActivity.render.1
            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2) {
                    qc5 qc5Var = (qc5) composer;
                    if (qc5Var.G()) {
                        qc5Var.Y();
                        return;
                    }
                }
                final y68 y68VarB = m0f.b(B2BAuthenticationActivity.this.getViewModel().getStateFlow(), composer, 0);
                Route currentRoute = ((B2BUIState) y68VarB.getValue()).getCurrentRoute();
                qc5 qc5Var2 = (qc5) composer;
                qc5Var2.e0(755887414);
                boolean zI = qc5Var2.i(currentRoute) | qc5Var2.i(B2BAuthenticationActivity.this);
                B2BAuthenticationActivity b2BAuthenticationActivity = B2BAuthenticationActivity.this;
                Object objS = qc5Var2.S();
                if (zI || objS == s43.a) {
                    objS = new B2BAuthenticationActivity$render$1$1$1(currentRoute, b2BAuthenticationActivity, null);
                    qc5Var2.o0(objS);
                }
                qc5Var2.q(false);
                xze.f((bb5) objS, qc5Var2, currentRoute);
                StytchB2BUIConfig stytchB2BUIConfig = B2BAuthenticationActivity.this.uiConfig;
                if (stytchB2BUIConfig == null) {
                    rg6.l("uiConfig");
                    throw null;
                }
                final B2BAuthenticationActivity b2BAuthenticationActivity2 = B2BAuthenticationActivity.this;
                StytchB2BThemeProviderKt.StytchB2BThemeProvider(false, stytchB2BUIConfig, xse.k(1792407357, new bb5() { // from class: com.stytch.sdk.ui.b2b.B2BAuthenticationActivity.render.1.2
                    public final void invoke(Composer composer2, int i2) {
                        if ((i2 & 3) == 2) {
                            qc5 qc5Var3 = (qc5) composer2;
                            if (qc5Var3.G()) {
                                qc5Var3.Y();
                                return;
                            }
                        }
                        B2BAuthenticationViewModel viewModel = b2BAuthenticationActivity2.getViewModel();
                        qc5 qc5Var4 = (qc5) composer2;
                        qc5Var4.e0(-278543778);
                        boolean zI2 = qc5Var4.i(viewModel);
                        Object objS2 = qc5Var4.S();
                        j48 j48Var = s43.a;
                        if (zI2 || objS2 == j48Var) {
                            objS2 = new B2BAuthenticationActivity$render$1$2$1$1(viewModel);
                            qc5Var4.o0(objS2);
                        }
                        xp6 xp6Var = (xp6) objS2;
                        qc5Var4.q(false);
                        B2BAuthenticationViewModel viewModel2 = b2BAuthenticationActivity2.getViewModel();
                        qc5Var4.e0(-278541883);
                        boolean zI3 = qc5Var4.i(viewModel2);
                        Object objS3 = qc5Var4.S();
                        if (zI3 || objS3 == j48Var) {
                            objS3 = new B2BAuthenticationActivity$render$1$2$2$1(viewModel2);
                            qc5Var4.o0(objS3);
                        }
                        qc5Var4.q(false);
                        StytchB2BAuthenticationAppKt.StytchB2BAuthenticationApp(null, (Function1) xp6Var, B2BAuthenticationActivityKt.toRootAppState((B2BUIState) y68VarB.getValue()), (Function1) ((xp6) objS3), qc5Var4, 0, 1);
                    }

                    @Override // defpackage.bb5
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return iic.a;
                    }
                }, qc5Var2), qc5Var2, 384, 1);
            }

            @Override // defpackage.bb5
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return iic.a;
            }
        }, true, 1019161173));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void returnAuthenticationResult(AuthenticationResult authenticationResult) {
        if (rg6.d(StytchB2BClient.isInitialized().getValue(), InitializationStatus.Success.INSTANCE)) {
            if (authenticationResult instanceof AuthenticationResult.Authenticated) {
                Events.DefaultImpls.logEvent$default(StytchB2BClient.INSTANCE.getEvents$sdk_release(), "ui_authentication_success", null, null, 6, null);
            } else {
                if (!(authenticationResult instanceof AuthenticationResult.Error)) {
                    x21.d();
                    return;
                }
                StytchB2BClient.INSTANCE.getEvents$sdk_release().logEvent("ui_authentication_failure", null, ((AuthenticationResult.Error) authenticationResult).getError());
            }
        }
        Intent intent = new Intent();
        intent.putExtra("STYTCH_RESULT", authenticationResult);
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ktc viewModel_delegate$lambda$0(B2BAuthenticationActivity b2BAuthenticationActivity) {
        B2BAuthenticationViewModel.Companion companion = B2BAuthenticationViewModel.Companion;
        StytchB2BUIConfig stytchB2BUIConfig = b2BAuthenticationActivity.uiConfig;
        if (stytchB2BUIConfig != null) {
            return companion.create(stytchB2BUIConfig.getProductConfig());
        }
        rg6.l("uiConfig");
        throw null;
    }

    public final void exitWithoutAuthenticating$sdk_release() {
        setResult(0);
        finish();
    }

    @Override // defpackage.g23, defpackage.f23, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        StytchB2BUIConfig stytchB2BUIConfig = (StytchB2BUIConfig) getIntent().getParcelableExtra(STYTCH_UI_CONFIG_KEY);
        if (stytchB2BUIConfig == null) {
            stytchB2BUIConfig = bundle != null ? (StytchB2BUIConfig) bundle.getParcelable(STYTCH_UI_CONFIG_KEY) : null;
            if (stytchB2BUIConfig == null) {
                returnAuthenticationResult(new AuthenticationResult.Error(new StytchUIInvalidConfiguration("No UI Configuration Provided")));
                return;
            }
        }
        this.uiConfig = stytchB2BUIConfig;
        if (rg6.d(StytchB2BClient.isInitialized().getValue(), InitializationStatus.Success.INSTANCE)) {
            Events events$sdk_release = StytchB2BClient.INSTANCE.getEvents$sdk_release();
            StytchB2BUIConfig stytchB2BUIConfig2 = this.uiConfig;
            if (stytchB2BUIConfig2 == null) {
                rg6.l("uiConfig");
                throw null;
            }
            lr8 lr8Var = new lr8("options", stytchB2BUIConfig2.getProductConfig());
            StytchB2BUIConfig stytchB2BUIConfig3 = this.uiConfig;
            if (stytchB2BUIConfig3 == null) {
                rg6.l("uiConfig");
                throw null;
            }
            Events.DefaultImpls.logEvent$default(events$sdk_release, "render_b2b_login_screen", jq7.g(lr8Var, new lr8("bootstrap", stytchB2BUIConfig3.getBootstrapData())), null, 4, null);
        }
        h23.a(this, new z23(new bb5() { // from class: com.stytch.sdk.ui.b2b.B2BAuthenticationActivity.onCreate.2
            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2) {
                    qc5 qc5Var = (qc5) composer;
                    if (qc5Var.G()) {
                        qc5Var.Y();
                        return;
                    }
                }
                y68 y68VarB = m0f.b(B2BAuthenticationActivity.this.getViewModel().getStateFlow(), composer, 0);
                StytchB2BUIConfig stytchB2BUIConfig4 = B2BAuthenticationActivity.this.uiConfig;
                if (stytchB2BUIConfig4 == null) {
                    rg6.l("uiConfig");
                    throw null;
                }
                String organizationSlug = stytchB2BUIConfig4.getProductConfig().getOrganizationSlug();
                InternalOrganizationData activeOrganization = ((B2BUIState) y68VarB.getValue()).getActiveOrganization();
                boolean zIsSearchingForOrganizationBySlug = ((B2BUIState) y68VarB.getValue()).isSearchingForOrganizationBySlug();
                AuthFlowType authFlowType = ((B2BUIState) y68VarB.getValue()).getAuthFlowType();
                Route currentRoute = ((B2BUIState) y68VarB.getValue()).getCurrentRoute();
                Object[] objArr = {organizationSlug, activeOrganization, Boolean.valueOf(zIsSearchingForOrganizationBySlug), authFlowType};
                qc5 qc5Var2 = (qc5) composer;
                qc5Var2.e0(1928942974);
                boolean zG = qc5Var2.g(authFlowType) | qc5Var2.i(activeOrganization) | qc5Var2.g(organizationSlug) | qc5Var2.h(zIsSearchingForOrganizationBySlug) | qc5Var2.i(B2BAuthenticationActivity.this) | qc5Var2.i(currentRoute);
                B2BAuthenticationActivity b2BAuthenticationActivity = B2BAuthenticationActivity.this;
                Object objS = qc5Var2.S();
                if (zG || objS == s43.a) {
                    B2BAuthenticationActivity$onCreate$2$1$1 b2BAuthenticationActivity$onCreate$2$1$1 = new B2BAuthenticationActivity$onCreate$2$1$1(authFlowType, activeOrganization, organizationSlug, zIsSearchingForOrganizationBySlug, b2BAuthenticationActivity, currentRoute, null);
                    qc5Var2.o0(b2BAuthenticationActivity$onCreate$2$1$1);
                    objS = b2BAuthenticationActivity$onCreate$2$1$1;
                }
                qc5Var2.q(false);
                xze.i(objArr, (bb5) objS, qc5Var2);
            }

            @Override // defpackage.bb5
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return iic.a;
            }
        }, true, 1730083736));
    }

    @Override // defpackage.g23, android.app.Activity
    public void onNewIntent(Intent intent) {
        Uri data;
        intent.getClass();
        super.onNewIntent(intent);
        if (!rg6.d(intent.getAction(), "android.intent.action.VIEW") || (data = intent.getData()) == null) {
            return;
        }
        getViewModel().dispatch$sdk_release(new SetDeeplinkTokenPair(StytchB2BClient.parseDeeplink(data)));
    }

    @Override // defpackage.g23, defpackage.f23, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        StytchB2BUIConfig stytchB2BUIConfig = this.uiConfig;
        if (stytchB2BUIConfig == null) {
            rg6.l("uiConfig");
            throw null;
        }
        bundle.putParcelable(STYTCH_UI_CONFIG_KEY, stytchB2BUIConfig);
        super.onSaveInstanceState(bundle);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent$sdk_release(Context context, StytchB2BUIConfig stytchB2BUIConfig) {
            context.getClass();
            stytchB2BUIConfig.getClass();
            Intent intent = new Intent(context, (Class<?>) B2BAuthenticationActivity.class);
            intent.putExtra(B2BAuthenticationActivity.STYTCH_UI_CONFIG_KEY, stytchB2BUIConfig);
            return intent;
        }

        private Companion() {
        }
    }
}
