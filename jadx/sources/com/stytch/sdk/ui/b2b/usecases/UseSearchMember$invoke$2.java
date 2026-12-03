package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.B2BSearchMemberResponseData;
import com.stytch.sdk.b2b.searchManager.SearchManager;
import com.stytch.sdk.common.StytchResult;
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
@kq3(c = "com.stytch.sdk.ui.b2b.usecases.UseSearchMember$invoke$2", f = "UseSearchMember.kt", l = {15}, m = "invokeSuspend")
public final class UseSearchMember$invoke$2 extends utb implements Function1 {
    final /* synthetic */ String $emailAddress;
    final /* synthetic */ String $organizationId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UseSearchMember$invoke$2(String str, String str2, jf3<? super UseSearchMember$invoke$2> jf3Var) {
        super(1, jf3Var);
        this.$emailAddress = str;
        this.$organizationId = str2;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(jf3<?> jf3Var) {
        return new UseSearchMember$invoke$2(this.$emailAddress, this.$organizationId, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(jf3<? super StytchResult<B2BSearchMemberResponseData>> jf3Var) {
        return ((UseSearchMember$invoke$2) create(jf3Var)).invokeSuspend(iic.a);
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
        SearchManager searchManager = StytchB2BClient.getSearchManager();
        SearchManager.SearchMemberParameters searchMemberParameters = new SearchManager.SearchMemberParameters(this.$emailAddress, this.$organizationId);
        this.label = 1;
        Object objSearchMember = searchManager.searchMember(searchMemberParameters, (jf3<? super StytchResult<B2BSearchMemberResponseData>>) this);
        zh3 zh3Var = zh3.a;
        return objSearchMember == zh3Var ? zh3Var : objSearchMember;
    }
}
