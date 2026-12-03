package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.common.ConstantsKt;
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
public final class DiscoveryAuthenticateResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 listOfDiscoveredOrganizationAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public DiscoveryAuthenticateResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a(ConstantsKt.PREFERENCES_NAME_IST, "email_address", "discovered_organizations");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "intermediateSessionToken");
        this.listOfDiscoveredOrganizationAdapter = m18Var.a(idf.i(List.class, DiscoveredOrganization.class), fn4Var, "discoveredOrganizations");
    }

    @Override // defpackage.cn6
    public DiscoveryAuthenticateResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        List list = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("intermediateSessionToken", ConstantsKt.PREFERENCES_NAME_IST, ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("emailAddress", "email_address", ro6Var);
                }
            } else if (iK == 2 && (list = (List) this.listOfDiscoveredOrganizationAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("discoveredOrganizations", "discovered_organizations", ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f("intermediateSessionToken", ConstantsKt.PREFERENCES_NAME_IST, ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("emailAddress", "email_address", ro6Var);
        }
        if (list != null) {
            return new DiscoveryAuthenticateResponseData(str, str2, list);
        }
        throw lmc.f("discoveredOrganizations", "discovered_organizations", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, DiscoveryAuthenticateResponseData discoveryAuthenticateResponseData) {
        pp6Var.getClass();
        if (discoveryAuthenticateResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_IST);
        this.stringAdapter.toJson(pp6Var, discoveryAuthenticateResponseData.getIntermediateSessionToken());
        pp6Var.p("email_address");
        this.stringAdapter.toJson(pp6Var, discoveryAuthenticateResponseData.getEmailAddress());
        pp6Var.p("discovered_organizations");
        this.listOfDiscoveredOrganizationAdapter.toJson(pp6Var, discoveryAuthenticateResponseData.getDiscoveredOrganizations());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(55, "GeneratedJsonAdapter(DiscoveryAuthenticateResponseData)");
    }
}
