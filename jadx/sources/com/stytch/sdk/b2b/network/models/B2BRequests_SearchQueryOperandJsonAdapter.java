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
public final class B2BRequests_SearchQueryOperandJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 anyAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_SearchQueryOperandJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("filter_name", "filter_value");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "filterName");
        this.anyAdapter = m18Var.a(Object.class, fn4Var, "filterValue");
    }

    @Override // defpackage.cn6
    public B2BRequests.SearchQueryOperand fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        Object objFromJson = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("filterName", "filter_name", ro6Var);
                }
            } else if (iK == 1 && (objFromJson = this.anyAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("filterValue", "filter_value", ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f("filterName", "filter_name", ro6Var);
        }
        if (objFromJson != null) {
            return new B2BRequests.SearchQueryOperand(str, objFromJson);
        }
        throw lmc.f("filterValue", "filter_value", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.SearchQueryOperand searchQueryOperand) {
        pp6Var.getClass();
        if (searchQueryOperand == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("filter_name");
        this.stringAdapter.toJson(pp6Var, searchQueryOperand.getFilterName());
        pp6Var.p("filter_value");
        this.anyAdapter.toJson(pp6Var, searchQueryOperand.getFilterValue());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(52, "GeneratedJsonAdapter(B2BRequests.SearchQueryOperand)");
    }
}
