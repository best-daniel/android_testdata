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
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SSORegistrationJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 nullableMapOfStringNullableAnyAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public SSORegistrationJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("connection_id", "external_id", "registration_id", "sso_attributes");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "connectionId");
        this.nullableMapOfStringNullableAnyAdapter = m18Var.a(idf.i(Map.class, String.class, Object.class), fn4Var, "ssoAttributes");
    }

    @Override // defpackage.cn6
    public SSORegistration fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        Map map = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("connectionId", "connection_id", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("externalId", "external_id", ro6Var);
                }
            } else if (iK == 2) {
                str3 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str3 == null) {
                    throw lmc.l("registrationId", "registration_id", ro6Var);
                }
            } else if (iK == 3) {
                map = (Map) this.nullableMapOfStringNullableAnyAdapter.fromJson(ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f("connectionId", "connection_id", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("externalId", "external_id", ro6Var);
        }
        if (str3 != null) {
            return new SSORegistration(str, str2, str3, map);
        }
        throw lmc.f("registrationId", "registration_id", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, SSORegistration sSORegistration) {
        pp6Var.getClass();
        if (sSORegistration == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("connection_id");
        this.stringAdapter.toJson(pp6Var, sSORegistration.getConnectionId());
        pp6Var.p("external_id");
        this.stringAdapter.toJson(pp6Var, sSORegistration.getExternalId());
        pp6Var.p("registration_id");
        this.stringAdapter.toJson(pp6Var, sSORegistration.getRegistrationId());
        pp6Var.p("sso_attributes");
        this.nullableMapOfStringNullableAnyAdapter.toJson(pp6Var, sSORegistration.getSsoAttributes());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(37, "GeneratedJsonAdapter(SSORegistration)");
    }
}
