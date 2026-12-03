package com.stytch.sdk.b2b.organization;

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
@kq3(c = "com.stytch.sdk.b2b.organization.OrganizationImpl$OrganizationMembersImpl$update$3", f = "OrganizationImpl.kt", l = {289}, m = "invokeSuspend")
public final class OrganizationImpl$OrganizationMembersImpl$update$3 extends utb implements bb5 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ Organization.OrganizationMembers.UpdateMemberParameters $parameters;
    Object L$0;
    int label;
    final /* synthetic */ OrganizationImpl.OrganizationMembersImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrganizationImpl$OrganizationMembersImpl$update$3(Function1 function1, OrganizationImpl.OrganizationMembersImpl organizationMembersImpl, Organization.OrganizationMembers.UpdateMemberParameters updateMemberParameters, jf3<? super OrganizationImpl$OrganizationMembersImpl$update$3> jf3Var) {
        super(2, jf3Var);
        this.$callback = function1;
        this.this$0 = organizationMembersImpl;
        this.$parameters = updateMemberParameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new OrganizationImpl$OrganizationMembersImpl$update$3(this.$callback, this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((OrganizationImpl$OrganizationMembersImpl$update$3) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        int i = this.label;
        if (i == 0) {
            mwc.g(obj);
            Function1 function2 = this.$callback;
            OrganizationImpl.OrganizationMembersImpl organizationMembersImpl = this.this$0;
            Organization.OrganizationMembers.UpdateMemberParameters updateMemberParameters = this.$parameters;
            this.L$0 = function2;
            this.label = 1;
            Object objUpdate = organizationMembersImpl.update(updateMemberParameters, this);
            zh3 zh3Var = zh3.a;
            if (objUpdate == zh3Var) {
                return zh3Var;
            }
            obj = objUpdate;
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
