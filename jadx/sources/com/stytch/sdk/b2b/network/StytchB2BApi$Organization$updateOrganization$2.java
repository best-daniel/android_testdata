package com.stytch.sdk.b2b.network;

import com.stytch.sdk.b2b.network.models.AllowedAuthMethods;
import com.stytch.sdk.b2b.network.models.AuthMethods;
import com.stytch.sdk.b2b.network.models.B2BRequests;
import com.stytch.sdk.b2b.network.models.B2BResponses;
import com.stytch.sdk.b2b.network.models.EmailInvites;
import com.stytch.sdk.b2b.network.models.EmailJitProvisioning;
import com.stytch.sdk.b2b.network.models.MfaMethod;
import com.stytch.sdk.b2b.network.models.MfaMethods;
import com.stytch.sdk.b2b.network.models.MfaPolicy;
import com.stytch.sdk.b2b.network.models.SsoJitProvisioning;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.zh3;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.network.StytchB2BApi$Organization$updateOrganization$2", f = "StytchB2BApi.kt", l = {335}, m = "invokeSuspend")
public final class StytchB2BApi$Organization$updateOrganization$2 extends utb implements Function1 {
    final /* synthetic */ List<AllowedAuthMethods> $allowedAuthMethods;
    final /* synthetic */ List<MfaMethod> $allowedMfaMethods;
    final /* synthetic */ AuthMethods $authMethods;
    final /* synthetic */ List<String> $emailAllowedDomains;
    final /* synthetic */ EmailInvites $emailInvites;
    final /* synthetic */ EmailJitProvisioning $emailJitProvisioning;
    final /* synthetic */ MfaMethods $mfaMethods;
    final /* synthetic */ MfaPolicy $mfaPolicy;
    final /* synthetic */ String $organizationLogoUrl;
    final /* synthetic */ String $organizationName;
    final /* synthetic */ String $organizationSlug;
    final /* synthetic */ List<String> $rbacEmailImplicitRoleAssignments;
    final /* synthetic */ String $ssoDefaultConnectionId;
    final /* synthetic */ SsoJitProvisioning $ssoJitProvisioning;
    final /* synthetic */ List<String> $ssoJitProvisioningAllowedConnections;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StytchB2BApi$Organization$updateOrganization$2(String str, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List<String> list, List<String> list2, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List<? extends AllowedAuthMethods> list3, MfaMethods mfaMethods, List<? extends MfaMethod> list4, MfaPolicy mfaPolicy, List<String> list5, jf3<? super StytchB2BApi$Organization$updateOrganization$2> jf3Var) {
        super(1, jf3Var);
        this.$organizationName = str;
        this.$organizationSlug = str2;
        this.$organizationLogoUrl = str3;
        this.$ssoDefaultConnectionId = str4;
        this.$ssoJitProvisioning = ssoJitProvisioning;
        this.$ssoJitProvisioningAllowedConnections = list;
        this.$emailAllowedDomains = list2;
        this.$emailJitProvisioning = emailJitProvisioning;
        this.$emailInvites = emailInvites;
        this.$authMethods = authMethods;
        this.$allowedAuthMethods = list3;
        this.$mfaMethods = mfaMethods;
        this.$allowedMfaMethods = list4;
        this.$mfaPolicy = mfaPolicy;
        this.$rbacEmailImplicitRoleAssignments = list5;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new StytchB2BApi$Organization$updateOrganization$2(this.$organizationName, this.$organizationSlug, this.$organizationLogoUrl, this.$ssoDefaultConnectionId, this.$ssoJitProvisioning, this.$ssoJitProvisioningAllowedConnections, this.$emailAllowedDomains, this.$emailJitProvisioning, this.$emailInvites, this.$authMethods, this.$allowedAuthMethods, this.$mfaMethods, this.$allowedMfaMethods, this.$mfaPolicy, this.$rbacEmailImplicitRoleAssignments, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super B2BResponses.Organizations.UpdateOrganizationResponse> jf3Var) {
        return ((StytchB2BApi$Organization$updateOrganization$2) create(jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                mwc.g(obj);
                return obj;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        StytchB2BApiService apiService$sdk_release = StytchB2BApi.INSTANCE.getApiService$sdk_release();
        B2BRequests.Organization.UpdateRequest updateRequest = new B2BRequests.Organization.UpdateRequest(this.$organizationName, this.$organizationSlug, this.$organizationLogoUrl, this.$ssoDefaultConnectionId, this.$ssoJitProvisioning, this.$ssoJitProvisioningAllowedConnections, this.$emailAllowedDomains, this.$emailJitProvisioning, this.$emailInvites, this.$authMethods, this.$allowedAuthMethods, this.$mfaMethods, this.$allowedMfaMethods, this.$mfaPolicy, this.$rbacEmailImplicitRoleAssignments, null, 32768, null);
        this.label = 1;
        Object objUpdateOrganization = apiService$sdk_release.updateOrganization(updateRequest, this);
        zh3 zh3Var = zh3.a;
        return objUpdateOrganization == zh3Var ? zh3Var : objUpdateOrganization;
    }
}
