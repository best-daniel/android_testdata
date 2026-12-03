package com.stytch.sdk.b2b.network;

import com.stytch.sdk.b2b.network.models.AllowedAuthMethods;
import com.stytch.sdk.b2b.network.models.AuthMethods;
import com.stytch.sdk.b2b.network.models.B2BRequests;
import com.stytch.sdk.b2b.network.models.B2BResponses;
import com.stytch.sdk.b2b.network.models.EmailInvites;
import com.stytch.sdk.b2b.network.models.EmailJitProvisioning;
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
@kq3(c = "com.stytch.sdk.b2b.network.StytchB2BApi$Discovery$createOrganization$2", f = "StytchB2BApi.kt", l = {720}, m = "invokeSuspend")
public final class StytchB2BApi$Discovery$createOrganization$2 extends utb implements Function1 {
    final /* synthetic */ List<AllowedAuthMethods> $allowedAuthMethods;
    final /* synthetic */ AuthMethods $authMethods;
    final /* synthetic */ List<String> $emailAllowedDomains;
    final /* synthetic */ EmailInvites $emailInvites;
    final /* synthetic */ EmailJitProvisioning $emailJitProvisioning;
    final /* synthetic */ String $intermediateSessionToken;
    final /* synthetic */ String $organizationLogoUrl;
    final /* synthetic */ String $organizationName;
    final /* synthetic */ String $organizationSlug;
    final /* synthetic */ int $sessionDurationMinutes;
    final /* synthetic */ SsoJitProvisioning $ssoJitProvisioning;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StytchB2BApi$Discovery$createOrganization$2(String str, int i, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List<String> list, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List<? extends AllowedAuthMethods> list2, jf3<? super StytchB2BApi$Discovery$createOrganization$2> jf3Var) {
        super(1, jf3Var);
        this.$intermediateSessionToken = str;
        this.$sessionDurationMinutes = i;
        this.$organizationName = str2;
        this.$organizationSlug = str3;
        this.$organizationLogoUrl = str4;
        this.$ssoJitProvisioning = ssoJitProvisioning;
        this.$emailAllowedDomains = list;
        this.$emailJitProvisioning = emailJitProvisioning;
        this.$emailInvites = emailInvites;
        this.$authMethods = authMethods;
        this.$allowedAuthMethods = list2;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new StytchB2BApi$Discovery$createOrganization$2(this.$intermediateSessionToken, this.$sessionDurationMinutes, this.$organizationName, this.$organizationSlug, this.$organizationLogoUrl, this.$ssoJitProvisioning, this.$emailAllowedDomains, this.$emailJitProvisioning, this.$emailInvites, this.$authMethods, this.$allowedAuthMethods, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super B2BResponses.Discovery.CreateOrganizationResponse> jf3Var) {
        return ((StytchB2BApi$Discovery$createOrganization$2) create(jf3Var)).invokeSuspend(iic.a);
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
        B2BRequests.Discovery.CreateRequest createRequest = new B2BRequests.Discovery.CreateRequest(this.$intermediateSessionToken, this.$sessionDurationMinutes, this.$organizationName, this.$organizationSlug, this.$organizationLogoUrl, this.$ssoJitProvisioning, this.$emailAllowedDomains, this.$emailJitProvisioning, this.$emailInvites, this.$authMethods, this.$allowedAuthMethods);
        this.label = 1;
        Object objCreateOrganization = apiService$sdk_release.createOrganization(createRequest, this);
        zh3 zh3Var = zh3.a;
        return objCreateOrganization == zh3Var ? zh3Var : objCreateOrganization;
    }
}
