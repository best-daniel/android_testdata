package com.stytch.sdk.b2b.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.idf;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BRequests_SearchQueryJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 listOfSearchQueryOperandAdapter;
    private final po6 options;
    private final cn6 searchOperatorAdapter;

    public B2BRequests_SearchQueryJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("operator", "operands");
        fn4 fn4Var = fn4.a;
        this.searchOperatorAdapter = m18Var.a(SearchOperator.class, fn4Var, "operator");
        this.listOfSearchQueryOperandAdapter = m18Var.a(idf.i(List.class, B2BRequests.SearchQueryOperand.class), fn4Var, "operands");
    }

    @Override // defpackage.cn6
    public B2BRequests.SearchQuery fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        SearchOperator searchOperator = null;
        List list = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                searchOperator = (SearchOperator) this.searchOperatorAdapter.fromJson(ro6Var);
                if (searchOperator == null) {
                    throw lmc.l("operator_", "operator", ro6Var);
                }
            } else if (iK == 1 && (list = (List) this.listOfSearchQueryOperandAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("operands", "operands", ro6Var);
            }
        }
        ro6Var.h();
        if (searchOperator == null) {
            throw lmc.f("operator_", "operator", ro6Var);
        }
        if (list != null) {
            return new B2BRequests.SearchQuery(searchOperator, list);
        }
        throw lmc.f("operands", "operands", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.SearchQuery searchQuery) {
        pp6Var.getClass();
        if (searchQuery == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("operator");
        this.searchOperatorAdapter.toJson(pp6Var, searchQuery.getOperator());
        pp6Var.p("operands");
        this.listOfSearchQueryOperandAdapter.toJson(pp6Var, searchQuery.getOperands());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(45, "GeneratedJsonAdapter(B2BRequests.SearchQuery)");
    }
}
