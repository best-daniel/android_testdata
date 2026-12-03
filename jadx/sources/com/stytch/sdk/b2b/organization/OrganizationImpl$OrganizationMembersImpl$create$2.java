package com.stytch.sdk.b2b.organization;

import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.MemberResponseCommonData;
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
@kq3(c = "com.stytch.sdk.b2b.organization.OrganizationImpl$OrganizationMembersImpl$create$2", f = "OrganizationImpl.kt", l = {236}, m = "invokeSuspend")
public final class OrganizationImpl$OrganizationMembersImpl$create$2 extends utb implements bb5 {
    final /* synthetic */ Organization.OrganizationMembers.CreateMemberParameters $parameters;
    int label;
    final /* synthetic */ OrganizationImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrganizationImpl$OrganizationMembersImpl$create$2(OrganizationImpl organizationImpl, Organization.OrganizationMembers.CreateMemberParameters createMemberParameters, jf3<? super OrganizationImpl$OrganizationMembersImpl$create$2> jf3Var) {
        super(2, jf3Var);
        this.this$0 = organizationImpl;
        this.$parameters = createMemberParameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new OrganizationImpl$OrganizationMembersImpl$create$2(this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<MemberResponseCommonData>> jf3Var) {
        return ((OrganizationImpl$OrganizationMembersImpl$create$2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
        StytchB2BApi.Organization organization = this.this$0.api;
        String emailAddress = this.$parameters.getEmailAddress();
        String name = this.$parameters.getName();
        Boolean boolIsBreakGlass = this.$parameters.isBreakGlass();
        Boolean mfaEnrolled = this.$parameters.getMfaEnrolled();
        String mfaPhoneNumber = this.$parameters.getMfaPhoneNumber();
        Map<String, Object> untrustedMetadata = this.$parameters.getUntrustedMetadata();
        Boolean createMemberAsPending = this.$parameters.getCreateMemberAsPending();
        List<String> roles = this.$parameters.getRoles();
        this.label = 1;
        Object objCreateOrganizationMember = organization.createOrganizationMember(emailAddress, name, boolIsBreakGlass, mfaEnrolled, mfaPhoneNumber, untrustedMetadata, createMemberAsPending, roles, this);
        zh3 zh3Var = zh3.a;
        return objCreateOrganizationMember == zh3Var ? zh3Var : objCreateOrganizationMember;
    }
}
