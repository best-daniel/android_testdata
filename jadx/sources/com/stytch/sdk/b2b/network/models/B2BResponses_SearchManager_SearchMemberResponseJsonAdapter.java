package com.stytch.sdk.b2b.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BResponses_SearchManager_SearchMemberResponseJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 b2BSearchMemberResponseDataAdapter;
    private final po6 options;

    public B2BResponses_SearchManager_SearchMemberResponseJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("data");
        this.b2BSearchMemberResponseDataAdapter = m18Var.a(B2BSearchMemberResponseData.class, fn4.a, "data");
    }

    @Override // defpackage.cn6
    public B2BResponses.SearchManager.SearchMemberResponse fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        B2BSearchMemberResponseData b2BSearchMemberResponseData = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0 && (b2BSearchMemberResponseData = (B2BSearchMemberResponseData) this.b2BSearchMemberResponseDataAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("data_", "data", ro6Var);
            }
        }
        ro6Var.h();
        if (b2BSearchMemberResponseData != null) {
            return new B2BResponses.SearchManager.SearchMemberResponse(b2BSearchMemberResponseData);
        }
        throw lmc.f("data_", "data", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BResponses.SearchManager.SearchMemberResponse searchMemberResponse) {
        pp6Var.getClass();
        if (searchMemberResponse == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("data");
        this.b2BSearchMemberResponseDataAdapter.toJson(pp6Var, searchMemberResponse.getData$sdk_release());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(69, "GeneratedJsonAdapter(B2BResponses.SearchManager.SearchMemberResponse)");
    }
}
