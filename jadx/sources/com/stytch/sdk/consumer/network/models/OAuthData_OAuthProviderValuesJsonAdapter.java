package com.stytch.sdk.consumer.network.models;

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
public final class OAuthData_OAuthProviderValuesJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 listOfStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public OAuthData_OAuthProviderValuesJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("access_token", "refresh_token", "id_token", "scopes");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "accessToken");
        this.listOfStringAdapter = m18Var.a(idf.i(List.class, String.class), fn4Var, "scopes");
    }

    @Override // defpackage.cn6
    public OAuthData.OAuthProviderValues fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        List list = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("accessToken", "access_token", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("refreshToken", "refresh_token", ro6Var);
                }
            } else if (iK == 2) {
                str3 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str3 == null) {
                    throw lmc.l("idToken", "id_token", ro6Var);
                }
            } else if (iK == 3 && (list = (List) this.listOfStringAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("scopes", "scopes", ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f("accessToken", "access_token", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("refreshToken", "refresh_token", ro6Var);
        }
        if (str3 == null) {
            throw lmc.f("idToken", "id_token", ro6Var);
        }
        if (list != null) {
            return new OAuthData.OAuthProviderValues(str, str2, str3, list);
        }
        throw lmc.f("scopes", "scopes", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, OAuthData.OAuthProviderValues oAuthProviderValues) {
        pp6Var.getClass();
        if (oAuthProviderValues == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("access_token");
        this.stringAdapter.toJson(pp6Var, oAuthProviderValues.getAccessToken());
        pp6Var.p("refresh_token");
        this.stringAdapter.toJson(pp6Var, oAuthProviderValues.getRefreshToken());
        pp6Var.p("id_token");
        this.stringAdapter.toJson(pp6Var, oAuthProviderValues.getIdToken());
        pp6Var.p("scopes");
        this.listOfStringAdapter.toJson(pp6Var, oAuthProviderValues.getScopes());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(51, "GeneratedJsonAdapter(OAuthData.OAuthProviderValues)");
    }
}
