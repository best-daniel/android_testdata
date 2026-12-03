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
public final class DiscoveredOrganizationsResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 listOfDiscoveredOrganizationAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public DiscoveredOrganizationsResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("email_address", "discovered_organizations");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "emailAddress");
        this.listOfDiscoveredOrganizationAdapter = m18Var.a(idf.i(List.class, DiscoveredOrganization.class), fn4Var, "discoveredOrganizations");
    }

    @Override // defpackage.cn6
    public DiscoveredOrganizationsResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        List list = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("emailAddress", "email_address", ro6Var);
                }
            } else if (iK == 1 && (list = (List) this.listOfDiscoveredOrganizationAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("discoveredOrganizations", "discovered_organizations", ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f("emailAddress", "email_address", ro6Var);
        }
        if (list != null) {
            return new DiscoveredOrganizationsResponseData(str, list);
        }
        throw lmc.f("discoveredOrganizations", "discovered_organizations", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, DiscoveredOrganizationsResponseData discoveredOrganizationsResponseData) {
        pp6Var.getClass();
        if (discoveredOrganizationsResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("email_address");
        this.stringAdapter.toJson(pp6Var, discoveredOrganizationsResponseData.getEmailAddress());
        pp6Var.p("discovered_organizations");
        this.listOfDiscoveredOrganizationAdapter.toJson(pp6Var, discoveredOrganizationsResponseData.getDiscoveredOrganizations());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(57, "GeneratedJsonAdapter(DiscoveredOrganizationsResponseData)");
    }
}
