package com.stytch.sdk.b2b.organization;

import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.MemberResponseCommonData;
import com.stytch.sdk.b2b.network.models.MfaMethod;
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
@kq3(c = "com.stytch.sdk.b2b.organization.OrganizationImpl$OrganizationMembersImpl$update$2", f = "OrganizationImpl.kt", l = {270}, m = "invokeSuspend")
public final class OrganizationImpl$OrganizationMembersImpl$update$2 extends utb implements bb5 {
    final /* synthetic */ Organization.OrganizationMembers.UpdateMemberParameters $parameters;
    int label;
    final /* synthetic */ OrganizationImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrganizationImpl$OrganizationMembersImpl$update$2(OrganizationImpl organizationImpl, Organization.OrganizationMembers.UpdateMemberParameters updateMemberParameters, jf3<? super OrganizationImpl$OrganizationMembersImpl$update$2> jf3Var) {
        super(2, jf3Var);
        this.this$0 = organizationImpl;
        this.$parameters = updateMemberParameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new OrganizationImpl$OrganizationMembersImpl$update$2(this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<MemberResponseCommonData>> jf3Var) {
        return ((OrganizationImpl$OrganizationMembersImpl$update$2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
        String memberId = this.$parameters.getMemberId();
        String emailAddress = this.$parameters.getEmailAddress();
        String name = this.$parameters.getName();
        Boolean boolIsBreakGlass = this.$parameters.isBreakGlass();
        Boolean mfaEnrolled = this.$parameters.getMfaEnrolled();
        String mfaPhoneNumber = this.$parameters.getMfaPhoneNumber();
        Map<String, Object> untrustedMetadata = this.$parameters.getUntrustedMetadata();
        List<String> roles = this.$parameters.getRoles();
        Boolean preserveExistingSessions = this.$parameters.getPreserveExistingSessions();
        MfaMethod defaultMfaMethod = this.$parameters.getDefaultMfaMethod();
        this.label = 1;
        Object objUpdateOrganizationMember = organization.updateOrganizationMember(memberId, emailAddress, name, boolIsBreakGlass, mfaEnrolled, mfaPhoneNumber, untrustedMetadata, roles, preserveExistingSessions, defaultMfaMethod, this);
        zh3 zh3Var = zh3.a;
        return objUpdateOrganizationMember == zh3Var ? zh3Var : objUpdateOrganizationMember;
    }
}
