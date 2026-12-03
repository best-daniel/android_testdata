package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.common.ConstantsKt;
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
public final class OTPAuthenticateResponseJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 b2BSessionDataAdapter;
    private final cn6 booleanAdapter;
    private final cn6 memberDataAdapter;
    private final po6 options;
    private final cn6 organizationDataAdapter;
    private final cn6 stringAdapter;

    public OTPAuthenticateResponseJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("member_id", "member", "organization_id", "method_id", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, "session", "reset_session", "organization");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "memberId");
        this.memberDataAdapter = m18Var.a(MemberData.class, fn4Var, "member");
        this.b2BSessionDataAdapter = m18Var.a(B2BSessionData.class, fn4Var, "memberSession");
        this.booleanAdapter = m18Var.a(Boolean.TYPE, fn4Var, "resetSession");
        this.organizationDataAdapter = m18Var.a(OrganizationData.class, fn4Var, "organization");
    }

    @Override // defpackage.cn6
    public OTPAuthenticateResponse fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Boolean bool = null;
        String str = null;
        MemberData memberData = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        B2BSessionData b2BSessionData = null;
        OrganizationData organizationData = null;
        while (true) {
            Boolean bool2 = bool;
            String str6 = str;
            MemberData memberData2 = memberData;
            String str7 = str2;
            String str8 = str3;
            String str9 = str4;
            String str10 = str5;
            B2BSessionData b2BSessionData2 = b2BSessionData;
            OrganizationData organizationData2 = organizationData;
            if (!ro6Var.l()) {
                ro6Var.h();
                if (str6 == null) {
                    throw lmc.f("memberId", "member_id", ro6Var);
                }
                if (memberData2 == null) {
                    throw lmc.f("member", "member", ro6Var);
                }
                if (str7 == null) {
                    throw lmc.f("organizationId", "organization_id", ro6Var);
                }
                if (str8 == null) {
                    throw lmc.f("methodId", "method_id", ro6Var);
                }
                if (str9 == null) {
                    throw lmc.f("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                }
                if (str10 == null) {
                    throw lmc.f("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                }
                if (b2BSessionData2 == null) {
                    throw lmc.f("memberSession", "session", ro6Var);
                }
                if (bool2 == null) {
                    throw lmc.f("resetSession", "reset_session", ro6Var);
                }
                boolean zBooleanValue = bool2.booleanValue();
                if (organizationData2 != null) {
                    return new OTPAuthenticateResponse(str6, memberData2, str7, str8, str9, str10, b2BSessionData2, zBooleanValue, organizationData2);
                }
                throw lmc.f("organization", "organization", ro6Var);
            }
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    bool = bool2;
                    str = str6;
                    memberData = memberData2;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    b2BSessionData = b2BSessionData2;
                    organizationData = organizationData2;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("memberId", "member_id", ro6Var);
                    }
                    bool = bool2;
                    memberData = memberData2;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    b2BSessionData = b2BSessionData2;
                    organizationData = organizationData2;
                    break;
                    break;
                case 1:
                    memberData = (MemberData) this.memberDataAdapter.fromJson(ro6Var);
                    if (memberData == null) {
                        throw lmc.l("member", "member", ro6Var);
                    }
                    bool = bool2;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    b2BSessionData = b2BSessionData2;
                    organizationData = organizationData2;
                    break;
                    break;
                case 2:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("organizationId", "organization_id", ro6Var);
                    }
                    bool = bool2;
                    str = str6;
                    memberData = memberData2;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    b2BSessionData = b2BSessionData2;
                    organizationData = organizationData2;
                    break;
                    break;
                case 3:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("methodId", "method_id", ro6Var);
                    }
                    bool = bool2;
                    str = str6;
                    memberData = memberData2;
                    str2 = str7;
                    str4 = str9;
                    str5 = str10;
                    b2BSessionData = b2BSessionData2;
                    organizationData = organizationData2;
                    break;
                    break;
                case 4:
                    str4 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str4 == null) {
                        throw lmc.l("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                    }
                    bool = bool2;
                    str = str6;
                    memberData = memberData2;
                    str2 = str7;
                    str3 = str8;
                    str5 = str10;
                    b2BSessionData = b2BSessionData2;
                    organizationData = organizationData2;
                    break;
                    break;
                case 5:
                    str5 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str5 == null) {
                        throw lmc.l("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                    }
                    bool = bool2;
                    str = str6;
                    memberData = memberData2;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    b2BSessionData = b2BSessionData2;
                    organizationData = organizationData2;
                    break;
                    break;
                case 6:
                    b2BSessionData = (B2BSessionData) this.b2BSessionDataAdapter.fromJson(ro6Var);
                    if (b2BSessionData == null) {
                        throw lmc.l("memberSession", "session", ro6Var);
                    }
                    bool = bool2;
                    str = str6;
                    memberData = memberData2;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    organizationData = organizationData2;
                    break;
                    break;
                case 7:
                    bool = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool == null) {
                        throw lmc.l("resetSession", "reset_session", ro6Var);
                    }
                    str = str6;
                    memberData = memberData2;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    b2BSessionData = b2BSessionData2;
                    organizationData = organizationData2;
                    break;
                case 8:
                    organizationData = (OrganizationData) this.organizationDataAdapter.fromJson(ro6Var);
                    if (organizationData == null) {
                        throw lmc.l("organization", "organization", ro6Var);
                    }
                    bool = bool2;
                    str = str6;
                    memberData = memberData2;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    b2BSessionData = b2BSessionData2;
                    break;
                    break;
                default:
                    bool = bool2;
                    str = str6;
                    memberData = memberData2;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    str5 = str10;
                    b2BSessionData = b2BSessionData2;
                    organizationData = organizationData2;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, OTPAuthenticateResponse oTPAuthenticateResponse) {
        pp6Var.getClass();
        if (oTPAuthenticateResponse == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("member_id");
        this.stringAdapter.toJson(pp6Var, oTPAuthenticateResponse.getMemberId());
        pp6Var.p("member");
        this.memberDataAdapter.toJson(pp6Var, oTPAuthenticateResponse.getMember());
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, oTPAuthenticateResponse.getOrganizationId());
        pp6Var.p("method_id");
        this.stringAdapter.toJson(pp6Var, oTPAuthenticateResponse.getMethodId());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_JWT);
        this.stringAdapter.toJson(pp6Var, oTPAuthenticateResponse.getSessionJwt());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        this.stringAdapter.toJson(pp6Var, oTPAuthenticateResponse.getSessionToken());
        pp6Var.p("session");
        this.b2BSessionDataAdapter.toJson(pp6Var, oTPAuthenticateResponse.getMemberSession());
        pp6Var.p("reset_session");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(oTPAuthenticateResponse.getResetSession()));
        pp6Var.p("organization");
        this.organizationDataAdapter.toJson(pp6Var, oTPAuthenticateResponse.getOrganization());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(45, "GeneratedJsonAdapter(OTPAuthenticateResponse)");
    }
}
