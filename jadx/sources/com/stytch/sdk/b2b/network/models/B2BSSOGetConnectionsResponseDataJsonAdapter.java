package com.stytch.sdk.b2b.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fmc;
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
public final class B2BSSOGetConnectionsResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 listOfOIDCConnectionAdapter;
    private final cn6 listOfSAMLConnectionAdapter;
    private final po6 options;

    public B2BSSOGetConnectionsResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("saml_connections", "oidc_connections");
        fmc fmcVarI = idf.i(List.class, SAMLConnection.class);
        fn4 fn4Var = fn4.a;
        this.listOfSAMLConnectionAdapter = m18Var.a(fmcVarI, fn4Var, "samlConnections");
        this.listOfOIDCConnectionAdapter = m18Var.a(idf.i(List.class, OIDCConnection.class), fn4Var, "oidcConnections");
    }

    @Override // defpackage.cn6
    public B2BSSOGetConnectionsResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        List list = null;
        List list2 = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                list = (List) this.listOfSAMLConnectionAdapter.fromJson(ro6Var);
                if (list == null) {
                    throw lmc.l("samlConnections", "saml_connections", ro6Var);
                }
            } else if (iK == 1 && (list2 = (List) this.listOfOIDCConnectionAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("oidcConnections", "oidc_connections", ro6Var);
            }
        }
        ro6Var.h();
        if (list == null) {
            throw lmc.f("samlConnections", "saml_connections", ro6Var);
        }
        if (list2 != null) {
            return new B2BSSOGetConnectionsResponseData(list, list2);
        }
        throw lmc.f("oidcConnections", "oidc_connections", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BSSOGetConnectionsResponseData b2BSSOGetConnectionsResponseData) {
        pp6Var.getClass();
        if (b2BSSOGetConnectionsResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("saml_connections");
        this.listOfSAMLConnectionAdapter.toJson(pp6Var, b2BSSOGetConnectionsResponseData.getSamlConnections());
        pp6Var.p("oidc_connections");
        this.listOfOIDCConnectionAdapter.toJson(pp6Var, b2BSSOGetConnectionsResponseData.getOidcConnections());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(54, "GeneratedJsonAdapter(B2BSSOGetConnectionsResponseData)");
    }
}
