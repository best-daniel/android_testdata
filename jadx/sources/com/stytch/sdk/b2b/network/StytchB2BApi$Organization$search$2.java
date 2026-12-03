package com.stytch.sdk.b2b.network;

import com.stytch.sdk.b2b.network.models.B2BRequests;
import com.stytch.sdk.b2b.network.models.B2BResponses;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.zh3;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.b2b.network.StytchB2BApi$Organization$search$2", f = "StytchB2BApi.kt", l = {447}, m = "invokeSuspend")
public final class StytchB2BApi$Organization$search$2 extends utb implements Function1 {
    final /* synthetic */ String $cursor;
    final /* synthetic */ Integer $limit;
    final /* synthetic */ B2BRequests.SearchQuery $query;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchB2BApi$Organization$search$2(String str, Integer num, B2BRequests.SearchQuery searchQuery, jf3<? super StytchB2BApi$Organization$search$2> jf3Var) {
        super(1, jf3Var);
        this.$cursor = str;
        this.$limit = num;
        this.$query = searchQuery;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new StytchB2BApi$Organization$search$2(this.$cursor, this.$limit, this.$query, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super B2BResponses.Organizations.MemberSearchResponse> jf3Var) {
        return ((StytchB2BApi$Organization$search$2) create(jf3Var)).invokeSuspend(iic.a);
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
        B2BRequests.Organization.SearchMembersRequest searchMembersRequest = new B2BRequests.Organization.SearchMembersRequest(this.$cursor, this.$limit, this.$query);
        this.label = 1;
        Object objSearchMembers = apiService$sdk_release.searchMembers(searchMembersRequest, this);
        zh3 zh3Var = zh3.a;
        return objSearchMembers == zh3Var ? zh3Var : objSearchMembers;
    }
}
