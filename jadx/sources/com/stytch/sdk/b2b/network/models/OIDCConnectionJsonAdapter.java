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
public final class OIDCConnectionJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final po6 options;
    private final cn6 stringAdapter;

    public OIDCConnectionJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization_id", "connection_id", "status", "display_name", "redirect_url", "issuer", "client_id", "client_secret", "authorization_url", "token_url", "userinfo_url", "jwks_url");
        this.stringAdapter = m18Var.a(String.class, fn4.a, "organizationId");
    }

    @Override // defpackage.cn6
    public OIDCConnection fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        while (true) {
            String str13 = str;
            String str14 = str2;
            String str15 = str3;
            String str16 = str4;
            String str17 = str5;
            String str18 = str6;
            String str19 = str7;
            String str20 = str8;
            String str21 = str9;
            String str22 = str10;
            String str23 = str11;
            String str24 = str12;
            if (!ro6Var.l()) {
                ro6Var.h();
                if (str13 == null) {
                    throw lmc.f("organizationId", "organization_id", ro6Var);
                }
                if (str14 == null) {
                    throw lmc.f("connectionId", "connection_id", ro6Var);
                }
                if (str15 == null) {
                    throw lmc.f("status", "status", ro6Var);
                }
                if (str16 == null) {
                    throw lmc.f("displayName", "display_name", ro6Var);
                }
                if (str17 == null) {
                    throw lmc.f("redirectUrl", "redirect_url", ro6Var);
                }
                if (str18 == null) {
                    throw lmc.f("issuer", "issuer", ro6Var);
                }
                if (str19 == null) {
                    throw lmc.f("clientId", "client_id", ro6Var);
                }
                if (str20 == null) {
                    throw lmc.f("clientSecret", "client_secret", ro6Var);
                }
                if (str21 == null) {
                    throw lmc.f("authorizationUrl", "authorization_url", ro6Var);
                }
                if (str22 == null) {
                    throw lmc.f("tokenUrl", "token_url", ro6Var);
                }
                if (str23 == null) {
                    throw lmc.f("userInfoUrl", "userinfo_url", ro6Var);
                }
                if (str24 != null) {
                    return new OIDCConnection(str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24);
                }
                throw lmc.f("jwksUrl", "jwks_url", ro6Var);
            }
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    str = str13;
                    str2 = str14;
                    str3 = str15;
                    str4 = str16;
                    str5 = str17;
                    str6 = str18;
                    str7 = str19;
                    str8 = str20;
                    str9 = str21;
                    str10 = str22;
                    str11 = str23;
                    str12 = str24;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("organizationId", "organization_id", ro6Var);
                    }
                    str2 = str14;
                    str3 = str15;
                    str4 = str16;
                    str5 = str17;
                    str6 = str18;
                    str7 = str19;
                    str8 = str20;
                    str9 = str21;
                    str10 = str22;
                    str11 = str23;
                    str12 = str24;
                    break;
                case 1:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("connectionId", "connection_id", ro6Var);
                    }
                    str = str13;
                    str3 = str15;
                    str4 = str16;
                    str5 = str17;
                    str6 = str18;
                    str7 = str19;
                    str8 = str20;
                    str9 = str21;
                    str10 = str22;
                    str11 = str23;
                    str12 = str24;
                    break;
                    break;
                case 2:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("status", "status", ro6Var);
                    }
                    str = str13;
                    str2 = str14;
                    str4 = str16;
                    str5 = str17;
                    str6 = str18;
                    str7 = str19;
                    str8 = str20;
                    str9 = str21;
                    str10 = str22;
                    str11 = str23;
                    str12 = str24;
                    break;
                    break;
                case 3:
                    str4 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str4 == null) {
                        throw lmc.l("displayName", "display_name", ro6Var);
                    }
                    str = str13;
                    str2 = str14;
                    str3 = str15;
                    str5 = str17;
                    str6 = str18;
                    str7 = str19;
                    str8 = str20;
                    str9 = str21;
                    str10 = str22;
                    str11 = str23;
                    str12 = str24;
                    break;
                    break;
                case 4:
                    str5 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str5 == null) {
                        throw lmc.l("redirectUrl", "redirect_url", ro6Var);
                    }
                    str = str13;
                    str2 = str14;
                    str3 = str15;
                    str4 = str16;
                    str6 = str18;
                    str7 = str19;
                    str8 = str20;
                    str9 = str21;
                    str10 = str22;
                    str11 = str23;
                    str12 = str24;
                    break;
                    break;
                case 5:
                    str6 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str6 == null) {
                        throw lmc.l("issuer", "issuer", ro6Var);
                    }
                    str = str13;
                    str2 = str14;
                    str3 = str15;
                    str4 = str16;
                    str5 = str17;
                    str7 = str19;
                    str8 = str20;
                    str9 = str21;
                    str10 = str22;
                    str11 = str23;
                    str12 = str24;
                    break;
                    break;
                case 6:
                    String str25 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str25 == null) {
                        throw lmc.l("clientId", "client_id", ro6Var);
                    }
                    str7 = str25;
                    str = str13;
                    str2 = str14;
                    str3 = str15;
                    str4 = str16;
                    str5 = str17;
                    str6 = str18;
                    str8 = str20;
                    str9 = str21;
                    str10 = str22;
                    str11 = str23;
                    str12 = str24;
                    break;
                    break;
                case 7:
                    str8 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str8 == null) {
                        throw lmc.l("clientSecret", "client_secret", ro6Var);
                    }
                    str = str13;
                    str2 = str14;
                    str3 = str15;
                    str4 = str16;
                    str5 = str17;
                    str6 = str18;
                    str7 = str19;
                    str9 = str21;
                    str10 = str22;
                    str11 = str23;
                    str12 = str24;
                    break;
                    break;
                case 8:
                    str9 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str9 == null) {
                        throw lmc.l("authorizationUrl", "authorization_url", ro6Var);
                    }
                    str = str13;
                    str2 = str14;
                    str3 = str15;
                    str4 = str16;
                    str5 = str17;
                    str6 = str18;
                    str7 = str19;
                    str8 = str20;
                    str10 = str22;
                    str11 = str23;
                    str12 = str24;
                    break;
                    break;
                case 9:
                    str10 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str10 == null) {
                        throw lmc.l("tokenUrl", "token_url", ro6Var);
                    }
                    str = str13;
                    str2 = str14;
                    str3 = str15;
                    str4 = str16;
                    str5 = str17;
                    str6 = str18;
                    str7 = str19;
                    str8 = str20;
                    str9 = str21;
                    str11 = str23;
                    str12 = str24;
                    break;
                    break;
                case 10:
                    str11 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str11 == null) {
                        throw lmc.l("userInfoUrl", "userinfo_url", ro6Var);
                    }
                    str = str13;
                    str2 = str14;
                    str3 = str15;
                    str4 = str16;
                    str5 = str17;
                    str6 = str18;
                    str7 = str19;
                    str8 = str20;
                    str9 = str21;
                    str10 = str22;
                    str12 = str24;
                    break;
                    break;
                case 11:
                    str12 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str12 == null) {
                        throw lmc.l("jwksUrl", "jwks_url", ro6Var);
                    }
                    str = str13;
                    str2 = str14;
                    str3 = str15;
                    str4 = str16;
                    str5 = str17;
                    str6 = str18;
                    str7 = str19;
                    str8 = str20;
                    str9 = str21;
                    str10 = str22;
                    str11 = str23;
                    break;
                    break;
                default:
                    str = str13;
                    str2 = str14;
                    str3 = str15;
                    str4 = str16;
                    str5 = str17;
                    str6 = str18;
                    str7 = str19;
                    str8 = str20;
                    str9 = str21;
                    str10 = str22;
                    str11 = str23;
                    str12 = str24;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, OIDCConnection oIDCConnection) {
        pp6Var.getClass();
        if (oIDCConnection == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, oIDCConnection.getOrganizationId());
        pp6Var.p("connection_id");
        this.stringAdapter.toJson(pp6Var, oIDCConnection.getConnectionId());
        pp6Var.p("status");
        this.stringAdapter.toJson(pp6Var, oIDCConnection.getStatus());
        pp6Var.p("display_name");
        this.stringAdapter.toJson(pp6Var, oIDCConnection.getDisplayName());
        pp6Var.p("redirect_url");
        this.stringAdapter.toJson(pp6Var, oIDCConnection.getRedirectUrl());
        pp6Var.p("issuer");
        this.stringAdapter.toJson(pp6Var, oIDCConnection.getIssuer());
        pp6Var.p("client_id");
        this.stringAdapter.toJson(pp6Var, oIDCConnection.getClientId());
        pp6Var.p("client_secret");
        this.stringAdapter.toJson(pp6Var, oIDCConnection.getClientSecret());
        pp6Var.p("authorization_url");
        this.stringAdapter.toJson(pp6Var, oIDCConnection.getAuthorizationUrl());
        pp6Var.p("token_url");
        this.stringAdapter.toJson(pp6Var, oIDCConnection.getTokenUrl());
        pp6Var.p("userinfo_url");
        this.stringAdapter.toJson(pp6Var, oIDCConnection.getUserInfoUrl());
        pp6Var.p("jwks_url");
        this.stringAdapter.toJson(pp6Var, oIDCConnection.getJwksUrl());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(36, "GeneratedJsonAdapter(OIDCConnection)");
    }
}
