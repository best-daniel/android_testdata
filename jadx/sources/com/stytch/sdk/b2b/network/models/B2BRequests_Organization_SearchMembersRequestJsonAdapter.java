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
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BRequests_Organization_SearchMembersRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.Organization.SearchMembersRequest> constructorRef;
    private final cn6 nullableIntAdapter;
    private final cn6 nullableSearchQueryAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public B2BRequests_Organization_SearchMembersRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("cursor", "limit", "query");
        fn4 fn4Var = fn4.a;
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "cursor");
        this.nullableIntAdapter = m18Var.a(Integer.class, fn4Var, "limit");
        this.nullableSearchQueryAdapter = m18Var.a(B2BRequests.SearchQuery.class, fn4Var, "query");
    }

    @Override // defpackage.cn6
    public B2BRequests.Organization.SearchMembersRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        Integer num = null;
        B2BRequests.SearchQuery searchQuery = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -2;
            } else if (iK == 1) {
                num = (Integer) this.nullableIntAdapter.fromJson(ro6Var);
                i &= -3;
            } else if (iK == 2) {
                searchQuery = (B2BRequests.SearchQuery) this.nullableSearchQueryAdapter.fromJson(ro6Var);
                i &= -5;
            }
        }
        ro6Var.h();
        if (i == -8) {
            return new B2BRequests.Organization.SearchMembersRequest(str, num, searchQuery);
        }
        Constructor<B2BRequests.Organization.SearchMembersRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BRequests.Organization.SearchMembersRequest.class.getDeclaredConstructor(String.class, Integer.class, B2BRequests.SearchQuery.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        B2BRequests.Organization.SearchMembersRequest searchMembersRequestNewInstance = declaredConstructor.newInstance(str, num, searchQuery, Integer.valueOf(i), null);
        searchMembersRequestNewInstance.getClass();
        return searchMembersRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.Organization.SearchMembersRequest searchMembersRequest) {
        pp6Var.getClass();
        if (searchMembersRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("cursor");
        this.nullableStringAdapter.toJson(pp6Var, searchMembersRequest.getCursor());
        pp6Var.p("limit");
        this.nullableIntAdapter.toJson(pp6Var, searchMembersRequest.getLimit());
        pp6Var.p("query");
        this.nullableSearchQueryAdapter.toJson(pp6Var, searchMembersRequest.getQuery());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(67, "GeneratedJsonAdapter(B2BRequests.Organization.SearchMembersRequest)");
    }
}
