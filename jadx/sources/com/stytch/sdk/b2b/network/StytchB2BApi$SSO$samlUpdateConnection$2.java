package com.stytch.sdk.b2b.network;

import com.stytch.sdk.b2b.network.models.B2BRequests;
import com.stytch.sdk.b2b.network.models.B2BResponses;
import com.stytch.sdk.b2b.network.models.ConnectionRoleAssignment;
import com.stytch.sdk.b2b.network.models.GroupRoleAssignment;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.zh3;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.network.StytchB2BApi$SSO$samlUpdateConnection$2", f = "StytchB2BApi.kt", l = {790}, m = "invokeSuspend")
public final class StytchB2BApi$SSO$samlUpdateConnection$2 extends utb implements Function1 {
    final /* synthetic */ Map<String, String> $attributeMapping;
    final /* synthetic */ String $connectionId;
    final /* synthetic */ String $displayName;
    final /* synthetic */ String $idpEntityId;
    final /* synthetic */ String $idpSsoUrl;
    final /* synthetic */ List<ConnectionRoleAssignment> $samlConnectionImplicitRoleAssignment;
    final /* synthetic */ List<GroupRoleAssignment> $samlGroupImplicitRoleAssignment;
    final /* synthetic */ String $x509Certificate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchB2BApi$SSO$samlUpdateConnection$2(String str, String str2, String str3, Map<String, String> map, String str4, String str5, List<ConnectionRoleAssignment> list, List<GroupRoleAssignment> list2, jf3<? super StytchB2BApi$SSO$samlUpdateConnection$2> jf3Var) {
        super(1, jf3Var);
        this.$connectionId = str;
        this.$idpEntityId = str2;
        this.$displayName = str3;
        this.$attributeMapping = map;
        this.$idpSsoUrl = str4;
        this.$x509Certificate = str5;
        this.$samlConnectionImplicitRoleAssignment = list;
        this.$samlGroupImplicitRoleAssignment = list2;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new StytchB2BApi$SSO$samlUpdateConnection$2(this.$connectionId, this.$idpEntityId, this.$displayName, this.$attributeMapping, this.$idpSsoUrl, this.$x509Certificate, this.$samlConnectionImplicitRoleAssignment, this.$samlGroupImplicitRoleAssignment, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super B2BResponses.SSO.B2BSSOSAMLUpdateConnectionResponse> jf3Var) {
        return ((StytchB2BApi$SSO$samlUpdateConnection$2) create(jf3Var)).invokeSuspend(iic.a);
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
        String str = this.$connectionId;
        B2BRequests.SSO.SAMLUpdateRequest sAMLUpdateRequest = new B2BRequests.SSO.SAMLUpdateRequest(str, this.$idpEntityId, this.$displayName, this.$attributeMapping, this.$idpSsoUrl, this.$x509Certificate, this.$samlConnectionImplicitRoleAssignment, this.$samlGroupImplicitRoleAssignment);
        this.label = 1;
        Object objSsoSamlUpdate = apiService$sdk_release.ssoSamlUpdate(str, sAMLUpdateRequest, this);
        zh3 zh3Var = zh3.a;
        return objSsoSamlUpdate == zh3Var ? zh3Var : objSsoSamlUpdate;
    }
}
