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
public final class B2BRequests_SSO_OIDCUpdateRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.SSO.OIDCUpdateRequest> constructorRef;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_SSO_OIDCUpdateRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("connection_id", "display_name", "issuer", "client_id", "client_secret", "authorization_url", "token_url", "userinfo_url", "jwks_url");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "connectionId");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "displayName");
    }

    @Override // defpackage.cn6
    public B2BRequests.SSO.OIDCUpdateRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        int i = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        while (ro6Var.l()) {
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("connectionId", "connection_id", ro6Var);
                    }
                    break;
                    break;
                case 1:
                    str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -3;
                    break;
                case 2:
                    str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -5;
                    break;
                case 3:
                    str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -9;
                    break;
                case 4:
                    str5 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -17;
                    break;
                case 5:
                    str6 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -33;
                    break;
                case 6:
                    str7 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -65;
                    break;
                case 7:
                    str8 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -129;
                    break;
                case 8:
                    str9 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -257;
                    break;
            }
        }
        ro6Var.h();
        if (i == -511) {
            String str10 = str9;
            String str11 = str8;
            String str12 = str7;
            String str13 = str6;
            String str14 = str5;
            String str15 = str4;
            String str16 = str3;
            String str17 = str2;
            String str18 = str;
            if (str18 != null) {
                return new B2BRequests.SSO.OIDCUpdateRequest(str18, str17, str16, str15, str14, str13, str12, str11, str10);
            }
            throw lmc.f("connectionId", "connection_id", ro6Var);
        }
        String str19 = str9;
        String str20 = str8;
        String str21 = str7;
        String str22 = str6;
        String str23 = str5;
        String str24 = str4;
        String str25 = str3;
        String str26 = str2;
        String str27 = str;
        Constructor<B2BRequests.SSO.OIDCUpdateRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BRequests.SSO.OIDCUpdateRequest.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str27 == null) {
            throw lmc.f("connectionId", "connection_id", ro6Var);
        }
        B2BRequests.SSO.OIDCUpdateRequest oIDCUpdateRequestNewInstance = declaredConstructor.newInstance(str27, str26, str25, str24, str23, str22, str21, str20, str19, Integer.valueOf(i), null);
        oIDCUpdateRequestNewInstance.getClass();
        return oIDCUpdateRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.SSO.OIDCUpdateRequest oIDCUpdateRequest) {
        pp6Var.getClass();
        if (oIDCUpdateRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("connection_id");
        this.stringAdapter.toJson(pp6Var, oIDCUpdateRequest.getConnectionId());
        pp6Var.p("display_name");
        this.nullableStringAdapter.toJson(pp6Var, oIDCUpdateRequest.getDisplayName());
        pp6Var.p("issuer");
        this.nullableStringAdapter.toJson(pp6Var, oIDCUpdateRequest.getIssuer());
        pp6Var.p("client_id");
        this.nullableStringAdapter.toJson(pp6Var, oIDCUpdateRequest.getClientId());
        pp6Var.p("client_secret");
        this.nullableStringAdapter.toJson(pp6Var, oIDCUpdateRequest.getClientSecret());
        pp6Var.p("authorization_url");
        this.nullableStringAdapter.toJson(pp6Var, oIDCUpdateRequest.getAuthorizationUrl());
        pp6Var.p("token_url");
        this.nullableStringAdapter.toJson(pp6Var, oIDCUpdateRequest.getTokenUrl());
        pp6Var.p("userinfo_url");
        this.nullableStringAdapter.toJson(pp6Var, oIDCUpdateRequest.getUserInfoUrl());
        pp6Var.p("jwks_url");
        this.nullableStringAdapter.toJson(pp6Var, oIDCUpdateRequest.getJwksUrl());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(55, "GeneratedJsonAdapter(B2BRequests.SSO.OIDCUpdateRequest)");
    }
}
