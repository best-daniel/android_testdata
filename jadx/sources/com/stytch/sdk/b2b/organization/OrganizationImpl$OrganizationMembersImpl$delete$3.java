package com.stytch.sdk.b2b.organization;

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
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.organization.OrganizationImpl$OrganizationMembersImpl$delete$3", f = "OrganizationImpl.kt", l = {167}, m = "invokeSuspend")
public final class OrganizationImpl$OrganizationMembersImpl$delete$3 extends utb implements bb5 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ String $memberId;
    int label;
    final /* synthetic */ OrganizationImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrganizationImpl$OrganizationMembersImpl$delete$3(OrganizationImpl organizationImpl, String str, Function1 function1, jf3<? super OrganizationImpl$OrganizationMembersImpl$delete$3> jf3Var) {
        super(2, jf3Var);
        this.this$0 = organizationImpl;
        this.$memberId = str;
        this.$callback = function1;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new OrganizationImpl$OrganizationMembersImpl$delete$3(this.this$0, this.$memberId, this.$callback, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((OrganizationImpl$OrganizationMembersImpl$delete$3) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.label;
        if (i == 0) {
            mwc.g(obj);
            Organization.OrganizationMembers members = this.this$0.getMembers();
            String str = this.$memberId;
            this.label = 1;
            obj = members.delete(str, this);
            zh3 zh3Var = zh3.a;
            if (obj == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        this.$callback.invoke((StytchResult) obj);
        return iic.a;
    }
}
