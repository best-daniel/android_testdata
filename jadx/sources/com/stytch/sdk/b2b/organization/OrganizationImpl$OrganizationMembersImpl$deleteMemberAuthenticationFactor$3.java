package com.stytch.sdk.b2b.organization;

import com.stytch.sdk.b2b.member.MemberAuthenticationFactor;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.organization.OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactor$3", f = "OrganizationImpl.kt", l = {219}, m = "invokeSuspend")
public final class OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactor$3 extends utb implements bb5 {
    final /* synthetic */ MemberAuthenticationFactor $authenticationFactor;
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ String $memberId;
    Object L$0;
    int label;
    final /* synthetic */ OrganizationImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactor$3(Function1 function1, OrganizationImpl organizationImpl, String str, MemberAuthenticationFactor memberAuthenticationFactor, jf3<? super OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactor$3> jf3Var) {
        super(2, jf3Var);
        this.$callback = function1;
        this.this$0 = organizationImpl;
        this.$memberId = str;
        this.$authenticationFactor = memberAuthenticationFactor;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactor$3(this.$callback, this.this$0, this.$memberId, this.$authenticationFactor, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((OrganizationImpl$OrganizationMembersImpl$deleteMemberAuthenticationFactor$3) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        int i = this.label;
        if (i == 0) {
            mwc.g(obj);
            Function1 function2 = this.$callback;
            Organization.OrganizationMembers members = this.this$0.getMembers();
            String str = this.$memberId;
            MemberAuthenticationFactor memberAuthenticationFactor = this.$authenticationFactor;
            this.L$0 = function2;
            this.label = 1;
            Object objDeleteMemberAuthenticationFactor = members.deleteMemberAuthenticationFactor(str, memberAuthenticationFactor, this);
            zh3 zh3Var = zh3.a;
            if (objDeleteMemberAuthenticationFactor == zh3Var) {
                return zh3Var;
            }
            obj = objDeleteMemberAuthenticationFactor;
            function1 = function2;
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            function1 = (Function1) this.L$0;
            mwc.g(obj);
        }
        function1.invoke(obj);
        return iic.a;
    }
}
