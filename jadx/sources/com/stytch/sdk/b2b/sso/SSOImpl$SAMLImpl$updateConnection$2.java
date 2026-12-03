package com.stytch.sdk.b2b.sso;

import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.B2BSSOSAMLUpdateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.ConnectionRoleAssignment;
import com.stytch.sdk.b2b.network.models.GroupRoleAssignment;
import com.stytch.sdk.common.StytchResult;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.sso.SSOImpl$SAMLImpl$updateConnection$2", f = "SSOImpl.kt", l = {238}, m = "invokeSuspend")
public final class SSOImpl$SAMLImpl$updateConnection$2 extends utb implements bb5 {
    final /* synthetic */ SSO.SAML.UpdateParameters $parameters;
    int label;
    final /* synthetic */ SSOImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SSOImpl$SAMLImpl$updateConnection$2(SSOImpl sSOImpl, SSO.SAML.UpdateParameters updateParameters, jf3<? super SSOImpl$SAMLImpl$updateConnection$2> jf3Var) {
        super(2, jf3Var);
        this.this$0 = sSOImpl;
        this.$parameters = updateParameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new SSOImpl$SAMLImpl$updateConnection$2(this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSSOSAMLUpdateConnectionResponseData>> jf3Var) {
        return ((SSOImpl$SAMLImpl$updateConnection$2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
        StytchB2BApi.SSO sso = this.this$0.api;
        String connectionId = this.$parameters.getConnectionId();
        String idpEntityId = this.$parameters.getIdpEntityId();
        String displayName = this.$parameters.getDisplayName();
        Map<String, String> attributeMapping = this.$parameters.getAttributeMapping();
        String idpSsoUrl = this.$parameters.getIdpSsoUrl();
        String x509Certificate = this.$parameters.getX509Certificate();
        List<ConnectionRoleAssignment> samlConnectionImplicitRoleAssignment = this.$parameters.getSamlConnectionImplicitRoleAssignment();
        List<GroupRoleAssignment> samlGroupImplicitRoleAssignment = this.$parameters.getSamlGroupImplicitRoleAssignment();
        this.label = 1;
        Object objSamlUpdateConnection = sso.samlUpdateConnection(connectionId, idpEntityId, displayName, attributeMapping, idpSsoUrl, x509Certificate, samlConnectionImplicitRoleAssignment, samlGroupImplicitRoleAssignment, this);
        zh3 zh3Var = zh3.a;
        return objSamlUpdateConnection == zh3Var ? zh3Var : objSamlUpdateConnection;
    }
}
