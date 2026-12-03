package com.stytch.sdk.ui.b2b.screens.ssoDiscoveryFallback;

import android.app.Activity;
import com.stytch.sdk.R;
import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.B2BSearchOrganizationResponseData;
import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import com.stytch.sdk.b2b.network.models.SSOActiveConnection;
import com.stytch.sdk.b2b.searchManager.SearchManager;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.ui.b2b.BaseViewModel;
import com.stytch.sdk.ui.b2b.data.AuthFlowType;
import com.stytch.sdk.ui.b2b.data.ResetEverything;
import com.stytch.sdk.ui.b2b.data.SetActiveOrganization;
import com.stytch.sdk.ui.b2b.data.SetAuthFlowType;
import com.stytch.sdk.ui.b2b.data.SetGenericError;
import com.stytch.sdk.ui.b2b.data.SetNextRoute;
import com.stytch.sdk.ui.b2b.navigation.Routes;
import com.stytch.sdk.ui.b2b.usecases.UseSSOStart;
import com.stytch.sdk.ui.shared.utils.StringExtensionsKt;
import defpackage.anf;
import defpackage.bb5;
import defpackage.bn4;
import defpackage.clb;
import defpackage.fv3;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.nof;
import defpackage.oq3;
import defpackage.q84;
import defpackage.qj1;
import defpackage.st2;
import defpackage.ut3;
import defpackage.utb;
import defpackage.wye;
import defpackage.x21;
import defpackage.xh3;
import defpackage.z68;
import defpackage.zh3;
import defpackage.zkb;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SSODiscoveryFallbackScreenViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final z68 _uiState;
    private final zkb state;
    private final zkb uiState;
    private final UseSSOStart useSSOStart;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.screens.ssoDiscoveryFallback.SSODiscoveryFallbackScreenViewModel$handleSubmit$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.screens.ssoDiscoveryFallback.SSODiscoveryFallbackScreenViewModel$handleSubmit$1", f = "SSODiscoveryFallbackScreenViewModel.kt", l = {45}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ String $slug;
        int label;
        final /* synthetic */ SSODiscoveryFallbackScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, SSODiscoveryFallbackScreenViewModel sSODiscoveryFallbackScreenViewModel, Activity activity, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$slug = str;
            this.this$0 = sSODiscoveryFallbackScreenViewModel;
            this.$activity = activity;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass1(this.$slug, this.this$0, this.$activity, jf3Var);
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
                SearchManager searchManager = StytchB2BClient.getSearchManager();
                SearchManager.SearchOrganizationParameters searchOrganizationParameters = new SearchManager.SearchOrganizationParameters(this.$slug);
                this.label = 1;
                obj = searchManager.searchOrganization(searchOrganizationParameters, this);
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
            boolean z = stytchResult instanceof StytchResult.Success;
            iic iicVar = iic.a;
            if (!z) {
                if (!(stytchResult instanceof StytchResult.Error)) {
                    x21.d();
                    return null;
                }
                StytchResult.Error error = (StytchResult.Error) stytchResult;
                this.this$0.dispatch$sdk_release(new SetGenericError(error.getException().getMessage(), StringExtensionsKt.getUserFacingErrorMessageId(error.getException()), null, 4, null));
                return iicVar;
            }
            StytchResult.Success success = (StytchResult.Success) stytchResult;
            InternalOrganizationData organization = ((B2BSearchOrganizationResponseData) success.getValue()).getOrganization();
            SSODiscoveryFallbackScreenViewModel sSODiscoveryFallbackScreenViewModel = this.this$0;
            if (organization == null) {
                sSODiscoveryFallbackScreenViewModel._uiState.setValue(((SSODiscoveryFallbackScreenUIState) this.this$0._uiState.getValue()).copy(new Integer(R.string.stytch_b2b_error_sso_organization_not_found)));
                return iicVar;
            }
            sSODiscoveryFallbackScreenViewModel.dispatch$sdk_release(new SetAuthFlowType(AuthFlowType.ORGANIZATION));
            this.this$0.dispatch$sdk_release(new SetActiveOrganization(((B2BSearchOrganizationResponseData) success.getValue()).getOrganization()));
            List<SSOActiveConnection> ssoActiveConnections = ((B2BSearchOrganizationResponseData) success.getValue()).getOrganization().getSsoActiveConnections();
            if (ssoActiveConnections == null) {
                ssoActiveConnections = bn4.a;
            }
            int size = ssoActiveConnections.size();
            SSODiscoveryFallbackScreenViewModel sSODiscoveryFallbackScreenViewModel2 = this.this$0;
            if (size == 1) {
                sSODiscoveryFallbackScreenViewModel2.useSSOStart.invoke(this.$activity, ssoActiveConnections.get(0).getConnectionId());
                return iicVar;
            }
            sSODiscoveryFallbackScreenViewModel2.dispatch$sdk_release(new SetNextRoute(Routes.Main.INSTANCE));
            return iicVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SSODiscoveryFallbackScreenViewModel(zkb zkbVar, bb5 bb5Var) {
        super(zkbVar, bb5Var);
        zkbVar.getClass();
        bb5Var.getClass();
        this.state = zkbVar;
        this.useSSOStart = new UseSSOStart();
        clb clbVarA = anf.a(new SSODiscoveryFallbackScreenUIState(null, 1, null));
        this._uiState = clbVarA;
        this.uiState = qj1.c(clbVarA);
    }

    private final void handleSubmit(Activity activity, String str) {
        st2 st2VarC = nof.c(this);
        fv3 fv3Var = q84.a;
        wye.e(st2VarC, ut3.c, null, new AnonymousClass1(str, this, activity, null), 2);
    }

    public final zkb getState$sdk_release() {
        return this.state;
    }

    public final zkb getUiState() {
        return this.uiState;
    }

    public final void handle(SSODiscoveryFallbackScreenAction sSODiscoveryFallbackScreenAction) {
        sSODiscoveryFallbackScreenAction.getClass();
        if (sSODiscoveryFallbackScreenAction.equals(SSODiscoveryFallbackScreenAction.ResetEverything.INSTANCE)) {
            dispatch$sdk_release(ResetEverything.INSTANCE);
        } else if (!(sSODiscoveryFallbackScreenAction instanceof SSODiscoveryFallbackScreenAction.Submit)) {
            x21.d();
        } else {
            SSODiscoveryFallbackScreenAction.Submit submit = (SSODiscoveryFallbackScreenAction.Submit) sSODiscoveryFallbackScreenAction;
            handleSubmit(submit.getActivity(), submit.getSlug());
        }
    }
}
