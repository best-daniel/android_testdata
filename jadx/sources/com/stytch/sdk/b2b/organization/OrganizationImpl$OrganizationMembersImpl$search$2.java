package com.stytch.sdk.b2b.organization;

import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.B2BRequests;
import com.stytch.sdk.b2b.network.models.MemberSearchResponseData;
import com.stytch.sdk.b2b.network.models.SearchOperator;
import com.stytch.sdk.common.StytchResult;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.kv2;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.organization.OrganizationImpl$OrganizationMembersImpl$search$2", f = "OrganizationImpl.kt", l = {305}, m = "invokeSuspend")
public final class OrganizationImpl$OrganizationMembersImpl$search$2 extends utb implements bb5 {
    final /* synthetic */ Organization.OrganizationMembers.SearchParameters $parameters;
    int label;
    final /* synthetic */ OrganizationImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrganizationImpl$OrganizationMembersImpl$search$2(OrganizationImpl organizationImpl, Organization.OrganizationMembers.SearchParameters searchParameters, jf3<? super OrganizationImpl$OrganizationMembersImpl$search$2> jf3Var) {
        super(2, jf3Var);
        this.this$0 = organizationImpl;
        this.$parameters = searchParameters;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new OrganizationImpl$OrganizationMembersImpl$search$2(this.this$0, this.$parameters, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<MemberSearchResponseData>> jf3Var) {
        return ((OrganizationImpl$OrganizationMembersImpl$search$2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.label;
        B2BRequests.SearchQuery searchQuery = null;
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
        String cursor = this.$parameters.getCursor();
        Integer limit = this.$parameters.getLimit();
        Organization.OrganizationMembers.SearchQuery query = this.$parameters.getQuery();
        if (query != null) {
            SearchOperator operator = query.getOperator();
            List<Organization.OrganizationMembers.SearchQueryOperand> operands = query.getOperands();
            ArrayList arrayList = new ArrayList(kv2.d(operands, 10));
            for (Organization.OrganizationMembers.SearchQueryOperand searchQueryOperand : operands) {
                arrayList.add(new B2BRequests.SearchQueryOperand(searchQueryOperand.getFilterName(), searchQueryOperand.getFilterValue()));
            }
            searchQuery = new B2BRequests.SearchQuery(operator, arrayList);
        }
        this.label = 1;
        Object objSearch = organization.search(cursor, limit, searchQuery, this);
        zh3 zh3Var = zh3.a;
        return objSearch == zh3Var ? zh3Var : objSearch;
    }
}
