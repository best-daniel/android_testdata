package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.network.models.SDKDeviceHistory;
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
public final class B2BEMLAuthenticateDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private final cn6 memberDataAdapter;
    private final cn6 nullableB2BSessionDataAdapter;
    private final cn6 nullableMFARequiredAdapter;
    private final cn6 nullablePrimaryRequiredAdapter;
    private final cn6 nullableSDKDeviceHistoryAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 organizationDataAdapter;
    private final cn6 stringAdapter;

    public B2BEMLAuthenticateDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("member", "organization_id", "method_id", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ConstantsKt.PREFERENCES_NAME_SESSION_JWT, "member_session", "reset_sessions", "member_id", "organization", "member_authenticated", ConstantsKt.PREFERENCES_NAME_IST, "mfa_required", "primary_required", "member_device");
        fn4 fn4Var = fn4.a;
        this.memberDataAdapter = m18Var.a(MemberData.class, fn4Var, "member");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "organizationId");
        this.nullableB2BSessionDataAdapter = m18Var.a(B2BSessionData.class, fn4Var, "memberSession");
        this.booleanAdapter = m18Var.a(Boolean.TYPE, fn4Var, "resetSessions");
        this.organizationDataAdapter = m18Var.a(OrganizationData.class, fn4Var, "organization");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "intermediateSessionToken");
        this.nullableMFARequiredAdapter = m18Var.a(MFARequired.class, fn4Var, "mfaRequired");
        this.nullablePrimaryRequiredAdapter = m18Var.a(PrimaryRequired.class, fn4Var, "primaryRequired");
        this.nullableSDKDeviceHistoryAdapter = m18Var.a(SDKDeviceHistory.class, fn4Var, "memberDevice");
    }

    @Override // defpackage.cn6
    public B2BEMLAuthenticateData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Boolean bool = null;
        Boolean bool2 = null;
        MemberData memberData = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        B2BSessionData b2BSessionData = null;
        String str5 = null;
        OrganizationData organizationData = null;
        String str6 = null;
        MFARequired mFARequired = null;
        PrimaryRequired primaryRequired = null;
        SDKDeviceHistory sDKDeviceHistory = null;
        while (true) {
            Boolean bool3 = bool;
            Boolean bool4 = bool2;
            MemberData memberData2 = memberData;
            String str7 = str;
            String str8 = str2;
            String str9 = str3;
            String str10 = str4;
            B2BSessionData b2BSessionData2 = b2BSessionData;
            String str11 = str5;
            OrganizationData organizationData2 = organizationData;
            String str12 = str6;
            MFARequired mFARequired2 = mFARequired;
            if (!ro6Var.l()) {
                ro6Var.h();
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
                    throw lmc.f("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                }
                if (str10 == null) {
                    throw lmc.f("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                }
                if (bool3 == null) {
                    throw lmc.f("resetSessions", "reset_sessions", ro6Var);
                }
                boolean zBooleanValue = bool3.booleanValue();
                if (str11 == null) {
                    throw lmc.f("memberId", "member_id", ro6Var);
                }
                if (organizationData2 == null) {
                    throw lmc.f("organization", "organization", ro6Var);
                }
                if (bool4 != null) {
                    return new B2BEMLAuthenticateData(memberData2, str7, str8, str9, str10, b2BSessionData2, zBooleanValue, str11, organizationData2, bool4.booleanValue(), str12, mFARequired2, primaryRequired, sDKDeviceHistory);
                }
                throw lmc.f("memberAuthenticated", "member_authenticated", ro6Var);
            }
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    bool = bool3;
                    bool2 = bool4;
                    memberData = memberData2;
                    str = str7;
                    str2 = str8;
                    str3 = str9;
                    str4 = str10;
                    b2BSessionData = b2BSessionData2;
                    str5 = str11;
                    organizationData = organizationData2;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                case 0:
                    memberData = (MemberData) this.memberDataAdapter.fromJson(ro6Var);
                    if (memberData == null) {
                        throw lmc.l("member", "member", ro6Var);
                    }
                    bool = bool3;
                    bool2 = bool4;
                    str = str7;
                    str2 = str8;
                    str3 = str9;
                    str4 = str10;
                    b2BSessionData = b2BSessionData2;
                    str5 = str11;
                    organizationData = organizationData2;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                    break;
                case 1:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("organizationId", "organization_id", ro6Var);
                    }
                    bool = bool3;
                    bool2 = bool4;
                    memberData = memberData2;
                    str2 = str8;
                    str3 = str9;
                    str4 = str10;
                    b2BSessionData = b2BSessionData2;
                    str5 = str11;
                    organizationData = organizationData2;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                    break;
                case 2:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("methodId", "method_id", ro6Var);
                    }
                    bool = bool3;
                    bool2 = bool4;
                    memberData = memberData2;
                    str = str7;
                    str3 = str9;
                    str4 = str10;
                    b2BSessionData = b2BSessionData2;
                    str5 = str11;
                    organizationData = organizationData2;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                    break;
                case 3:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                    }
                    bool = bool3;
                    bool2 = bool4;
                    memberData = memberData2;
                    str = str7;
                    str2 = str8;
                    str4 = str10;
                    b2BSessionData = b2BSessionData2;
                    str5 = str11;
                    organizationData = organizationData2;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                    break;
                case 4:
                    String str13 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str13 == null) {
                        throw lmc.l("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                    }
                    str4 = str13;
                    bool = bool3;
                    bool2 = bool4;
                    memberData = memberData2;
                    str = str7;
                    str2 = str8;
                    str3 = str9;
                    b2BSessionData = b2BSessionData2;
                    str5 = str11;
                    organizationData = organizationData2;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                    break;
                case 5:
                    b2BSessionData = (B2BSessionData) this.nullableB2BSessionDataAdapter.fromJson(ro6Var);
                    bool = bool3;
                    bool2 = bool4;
                    memberData = memberData2;
                    str = str7;
                    str2 = str8;
                    str3 = str9;
                    str4 = str10;
                    str5 = str11;
                    organizationData = organizationData2;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                case 6:
                    bool = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool == null) {
                        throw lmc.l("resetSessions", "reset_sessions", ro6Var);
                    }
                    bool2 = bool4;
                    memberData = memberData2;
                    str = str7;
                    str2 = str8;
                    str3 = str9;
                    str4 = str10;
                    b2BSessionData = b2BSessionData2;
                    str5 = str11;
                    organizationData = organizationData2;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                case 7:
                    String str14 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str14 == null) {
                        throw lmc.l("memberId", "member_id", ro6Var);
                    }
                    str5 = str14;
                    bool = bool3;
                    bool2 = bool4;
                    memberData = memberData2;
                    str = str7;
                    str2 = str8;
                    str3 = str9;
                    str4 = str10;
                    b2BSessionData = b2BSessionData2;
                    organizationData = organizationData2;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                    break;
                case 8:
                    organizationData = (OrganizationData) this.organizationDataAdapter.fromJson(ro6Var);
                    if (organizationData == null) {
                        throw lmc.l("organization", "organization", ro6Var);
                    }
                    bool = bool3;
                    bool2 = bool4;
                    memberData = memberData2;
                    str = str7;
                    str2 = str8;
                    str3 = str9;
                    str4 = str10;
                    b2BSessionData = b2BSessionData2;
                    str5 = str11;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                    break;
                case 9:
                    bool2 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool2 == null) {
                        throw lmc.l("memberAuthenticated", "member_authenticated", ro6Var);
                    }
                    bool = bool3;
                    memberData = memberData2;
                    str = str7;
                    str2 = str8;
                    str3 = str9;
                    str4 = str10;
                    b2BSessionData = b2BSessionData2;
                    str5 = str11;
                    organizationData = organizationData2;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                    break;
                case 10:
                    str6 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    bool = bool3;
                    bool2 = bool4;
                    memberData = memberData2;
                    str = str7;
                    str2 = str8;
                    str3 = str9;
                    str4 = str10;
                    b2BSessionData = b2BSessionData2;
                    str5 = str11;
                    organizationData = organizationData2;
                    mFARequired = mFARequired2;
                    break;
                case 11:
                    mFARequired = (MFARequired) this.nullableMFARequiredAdapter.fromJson(ro6Var);
                    bool = bool3;
                    bool2 = bool4;
                    memberData = memberData2;
                    str = str7;
                    str2 = str8;
                    str3 = str9;
                    str4 = str10;
                    b2BSessionData = b2BSessionData2;
                    str5 = str11;
                    organizationData = organizationData2;
                    str6 = str12;
                    break;
                case 12:
                    primaryRequired = (PrimaryRequired) this.nullablePrimaryRequiredAdapter.fromJson(ro6Var);
                    bool = bool3;
                    bool2 = bool4;
                    memberData = memberData2;
                    str = str7;
                    str2 = str8;
                    str3 = str9;
                    str4 = str10;
                    b2BSessionData = b2BSessionData2;
                    str5 = str11;
                    organizationData = organizationData2;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                case 13:
                    sDKDeviceHistory = (SDKDeviceHistory) this.nullableSDKDeviceHistoryAdapter.fromJson(ro6Var);
                    bool = bool3;
                    bool2 = bool4;
                    memberData = memberData2;
                    str = str7;
                    str2 = str8;
                    str3 = str9;
                    str4 = str10;
                    b2BSessionData = b2BSessionData2;
                    str5 = str11;
                    organizationData = organizationData2;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                default:
                    bool = bool3;
                    bool2 = bool4;
                    memberData = memberData2;
                    str = str7;
                    str2 = str8;
                    str3 = str9;
                    str4 = str10;
                    b2BSessionData = b2BSessionData2;
                    str5 = str11;
                    organizationData = organizationData2;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BEMLAuthenticateData b2BEMLAuthenticateData) {
        pp6Var.getClass();
        if (b2BEMLAuthenticateData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("member");
        this.memberDataAdapter.toJson(pp6Var, b2BEMLAuthenticateData.getMember());
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, b2BEMLAuthenticateData.getOrganizationId());
        pp6Var.p("method_id");
        this.stringAdapter.toJson(pp6Var, b2BEMLAuthenticateData.getMethodId());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        this.stringAdapter.toJson(pp6Var, b2BEMLAuthenticateData.getSessionToken());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_JWT);
        this.stringAdapter.toJson(pp6Var, b2BEMLAuthenticateData.getSessionJwt());
        pp6Var.p("member_session");
        this.nullableB2BSessionDataAdapter.toJson(pp6Var, b2BEMLAuthenticateData.getMemberSession());
        pp6Var.p("reset_sessions");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(b2BEMLAuthenticateData.getResetSessions()));
        pp6Var.p("member_id");
        this.stringAdapter.toJson(pp6Var, b2BEMLAuthenticateData.getMemberId());
        pp6Var.p("organization");
        this.organizationDataAdapter.toJson(pp6Var, b2BEMLAuthenticateData.getOrganization());
        pp6Var.p("member_authenticated");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(b2BEMLAuthenticateData.getMemberAuthenticated()));
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_IST);
        this.nullableStringAdapter.toJson(pp6Var, b2BEMLAuthenticateData.getIntermediateSessionToken());
        pp6Var.p("mfa_required");
        this.nullableMFARequiredAdapter.toJson(pp6Var, b2BEMLAuthenticateData.getMfaRequired());
        pp6Var.p("primary_required");
        this.nullablePrimaryRequiredAdapter.toJson(pp6Var, b2BEMLAuthenticateData.getPrimaryRequired());
        pp6Var.p("member_device");
        this.nullableSDKDeviceHistoryAdapter.toJson(pp6Var, b2BEMLAuthenticateData.getMemberDevice());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(44, "GeneratedJsonAdapter(B2BEMLAuthenticateData)");
    }
}
