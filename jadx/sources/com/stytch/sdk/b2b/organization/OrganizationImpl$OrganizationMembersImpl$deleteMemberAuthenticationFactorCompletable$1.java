package com.stytch.sdk.b2b.organization;

import com.stytch.sdk.b2b.member.MemberAuthenticationFactor;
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

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.organization.OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactorCompletable$1", f = "OrganizationImpl.kt", l = {229}, m = "invokeSuspend")
public final class OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactorCompletable$1 extends utb implements bb5 {
    final /* synthetic */ MemberAuthenticationFactor $authenticationFactor;
    final /* synthetic */ String $memberId;
    int label;
    final /* synthetic */ OrganizationImpl.OrganizationMembersImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactorCompletable$1(OrganizationImpl.OrganizationMembersImpl organizationMembersImpl, String str, MemberAuthenticationFactor memberAuthenticationFactor, jf3<? super OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactorCompletable$1> jf3Var) {
        super(2, jf3Var);
        this.this$0 = organizationMembersImpl;
        this.$memberId = str;
        this.$authenticationFactor = memberAuthenticationFactor;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactorCompletable$1(this.this$0, this.$memberId, this.$authenticationFactor, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<MemberResponseCommonData>> jf3Var) {
        return ((OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactorCompletable$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
        OrganizationImpl.OrganizationMembersImpl organizationMembersImpl = this.this$0;
        String str = this.$memberId;
        MemberAuthenticationFactor memberAuthenticationFactor = this.$authenticationFactor;
        this.label = 1;
        Object objDeleteMemberAuthenticationFactor = organizationMembersImpl.deleteMemberAuthenticationFactor(str, memberAuthenticationFactor, this);
        zh3 zh3Var = zh3.a;
        return objDeleteMemberAuthenticationFactor == zh3Var ? zh3Var : objDeleteMemberAuthenticationFactor;
    }
}
