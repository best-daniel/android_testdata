package com.stytch.sdk.ui.b2b;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.B2BSearchOrganizationResponseData;
import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import com.stytch.sdk.b2b.searchManager.SearchManager;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.ui.b2b.data.B2BErrorType;
import com.stytch.sdk.ui.b2b.data.SetActiveOrganization;
import com.stytch.sdk.ui.b2b.data.SetB2BError;
import com.stytch.sdk.ui.b2b.data.SetGenericError;
import com.stytch.sdk.ui.b2b.data.SetIsSearchingForOrganizationBySlug;
import com.stytch.sdk.ui.b2b.data.SetNextRoute;
import com.stytch.sdk.ui.b2b.navigation.Routes;
import com.stytch.sdk.ui.shared.utils.StringExtensionsKt;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.x21;
import defpackage.xh3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.B2BAuthenticationViewModel$performInitialOrgBySlugSearch$1", f = "B2BAuthenticationViewModel.kt", l = {62}, m = "invokeSuspend")
public final class B2BAuthenticationViewModel$performInitialOrgBySlugSearch$1 extends utb implements bb5 {
    final /* synthetic */ String $slug;
    int label;
    final /* synthetic */ B2BAuthenticationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B2BAuthenticationViewModel$performInitialOrgBySlugSearch$1(String str, B2BAuthenticationViewModel b2BAuthenticationViewModel, jf3<? super B2BAuthenticationViewModel$performInitialOrgBySlugSearch$1> jf3Var) {
        super(2, jf3Var);
        this.$slug = str;
        this.this$0 = b2BAuthenticationViewModel;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new B2BAuthenticationViewModel$performInitialOrgBySlugSearch$1(this.$slug, this.this$0, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((B2BAuthenticationViewModel$performInitialOrgBySlugSearch$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
        if (z) {
            StytchResult.Success success = (StytchResult.Success) stytchResult;
            InternalOrganizationData organization = ((B2BSearchOrganizationResponseData) success.getValue()).getOrganization();
            B2BAuthenticationViewModel b2BAuthenticationViewModel = this.this$0;
            if (organization == null) {
                b2BAuthenticationViewModel.dispatch$sdk_release(new SetB2BError(B2BErrorType.Organization));
                return iicVar;
            }
            b2BAuthenticationViewModel.dispatch$sdk_release(new SetActiveOrganization(((B2BSearchOrganizationResponseData) success.getValue()).getOrganization()));
            this.this$0.dispatch$sdk_release(new SetIsSearchingForOrganizationBySlug(false));
            this.this$0.dispatch$sdk_release(new SetNextRoute(Routes.Main.INSTANCE));
        } else {
            if (!(stytchResult instanceof StytchResult.Error)) {
                x21.d();
                return null;
            }
            this.this$0.dispatch$sdk_release(new SetIsSearchingForOrganizationBySlug(false));
            StytchResult.Error error = (StytchResult.Error) stytchResult;
            this.this$0.dispatch$sdk_release(new SetGenericError(error.getException().getMessage(), StringExtensionsKt.getUserFacingErrorMessageId(error.getException()), null, 4, null));
        }
        return iicVar;
    }
}
