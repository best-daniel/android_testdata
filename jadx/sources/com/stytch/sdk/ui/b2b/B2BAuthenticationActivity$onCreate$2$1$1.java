package com.stytch.sdk.ui.b2b;

import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import com.stytch.sdk.ui.b2b.data.AuthFlowType;
import com.stytch.sdk.ui.b2b.data.B2BErrorType;
import com.stytch.sdk.ui.b2b.data.SetB2BError;
import com.stytch.sdk.ui.b2b.navigation.Route;
import com.stytch.sdk.ui.b2b.navigation.Routes;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.rg6;
import defpackage.utb;
import defpackage.xh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.B2BAuthenticationActivity$onCreate$2$1$1", f = "B2BAuthenticationActivity.kt", l = {}, m = "invokeSuspend")
public final class B2BAuthenticationActivity$onCreate$2$1$1 extends utb implements bb5 {
    final /* synthetic */ InternalOrganizationData $activeOrganization;
    final /* synthetic */ AuthFlowType $authFlowType;
    final /* synthetic */ Route $currentRoute;
    final /* synthetic */ boolean $isSearchingForOrganizationBySlug;
    final /* synthetic */ String $organizationSlug;
    int label;
    final /* synthetic */ B2BAuthenticationActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B2BAuthenticationActivity$onCreate$2$1$1(AuthFlowType authFlowType, InternalOrganizationData internalOrganizationData, String str, boolean z, B2BAuthenticationActivity b2BAuthenticationActivity, Route route, jf3<? super B2BAuthenticationActivity$onCreate$2$1$1> jf3Var) {
        super(2, jf3Var);
        this.$authFlowType = authFlowType;
        this.$activeOrganization = internalOrganizationData;
        this.$organizationSlug = str;
        this.$isSearchingForOrganizationBySlug = z;
        this.this$0 = b2BAuthenticationActivity;
        this.$currentRoute = route;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new B2BAuthenticationActivity$onCreate$2$1$1(this.$authFlowType, this.$activeOrganization, this.$organizationSlug, this.$isSearchingForOrganizationBySlug, this.this$0, this.$currentRoute, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((B2BAuthenticationActivity$onCreate$2$1$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        boolean z = this.$authFlowType == AuthFlowType.ORGANIZATION && this.$activeOrganization == null;
        if (z && this.$organizationSlug != null && !this.$isSearchingForOrganizationBySlug) {
            this.this$0.getViewModel().performInitialOrgBySlugSearch$sdk_release(this.$organizationSlug);
        } else if (z && !this.$isSearchingForOrganizationBySlug && rg6.d(this.$currentRoute, Routes.Main.INSTANCE)) {
            this.this$0.getViewModel().dispatch$sdk_release(new SetB2BError(B2BErrorType.Organization));
        } else {
            this.this$0.render();
        }
        return iic.a;
    }
}
