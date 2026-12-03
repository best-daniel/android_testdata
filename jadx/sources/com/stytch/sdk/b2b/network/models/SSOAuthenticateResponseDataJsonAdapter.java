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
public final class SSOAuthenticateResponseDataJsonAdapter extends cn6 {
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

    public SSOAuthenticateResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization_id", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, "member_session", "reset_session", "member_id", "member", "organization", "member_authenticated", ConstantsKt.PREFERENCES_NAME_IST, "mfa_required", "primary_required", "member_device");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "organizationId");
        this.nullableB2BSessionDataAdapter = m18Var.a(B2BSessionData.class, fn4Var, "memberSession");
        this.booleanAdapter = m18Var.a(Boolean.TYPE, fn4Var, "resetSession");
        this.memberDataAdapter = m18Var.a(MemberData.class, fn4Var, "member");
        this.organizationDataAdapter = m18Var.a(OrganizationData.class, fn4Var, "organization");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "intermediateSessionToken");
        this.nullableMFARequiredAdapter = m18Var.a(MFARequired.class, fn4Var, "mfaRequired");
        this.nullablePrimaryRequiredAdapter = m18Var.a(PrimaryRequired.class, fn4Var, "primaryRequired");
        this.nullableSDKDeviceHistoryAdapter = m18Var.a(SDKDeviceHistory.class, fn4Var, "memberDevice");
    }

    @Override // defpackage.cn6
    public SSOAuthenticateResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Boolean bool = null;
        Boolean bool2 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        B2BSessionData b2BSessionData = null;
        String str4 = null;
        MemberData memberData = null;
        OrganizationData organizationData = null;
        String str5 = null;
        MFARequired mFARequired = null;
        PrimaryRequired primaryRequired = null;
        SDKDeviceHistory sDKDeviceHistory = null;
        while (true) {
            Boolean bool3 = bool;
            Boolean bool4 = bool2;
            String str6 = str;
            String str7 = str2;
            String str8 = str3;
            B2BSessionData b2BSessionData2 = b2BSessionData;
            String str9 = str4;
            MemberData memberData2 = memberData;
            OrganizationData organizationData2 = organizationData;
            String str10 = str5;
            MFARequired mFARequired2 = mFARequired;
            PrimaryRequired primaryRequired2 = primaryRequired;
            if (!ro6Var.l()) {
                ro6Var.h();
                if (str6 == null) {
                    throw lmc.f("organizationId", "organization_id", ro6Var);
                }
                if (str7 == null) {
                    throw lmc.f("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                }
                if (str8 == null) {
                    throw lmc.f("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                }
                if (bool3 == null) {
                    throw lmc.f("resetSession", "reset_session", ro6Var);
                }
                boolean zBooleanValue = bool3.booleanValue();
                if (str9 == null) {
                    throw lmc.f("memberId", "member_id", ro6Var);
                }
                if (memberData2 == null) {
                    throw lmc.f("member", "member", ro6Var);
                }
                if (organizationData2 == null) {
                    throw lmc.f("organization", "organization", ro6Var);
                }
                if (bool4 != null) {
                    return new SSOAuthenticateResponseData(str6, str7, str8, b2BSessionData2, zBooleanValue, str9, memberData2, organizationData2, bool4.booleanValue(), str10, mFARequired2, primaryRequired2, sDKDeviceHistory);
                }
                throw lmc.f("memberAuthenticated", "member_authenticated", ro6Var);
            }
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    bool = bool3;
                    bool2 = bool4;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    b2BSessionData = b2BSessionData2;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("organizationId", "organization_id", ro6Var);
                    }
                    bool = bool3;
                    bool2 = bool4;
                    str2 = str7;
                    str3 = str8;
                    b2BSessionData = b2BSessionData2;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                    break;
                case 1:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                    }
                    bool = bool3;
                    bool2 = bool4;
                    str = str6;
                    str3 = str8;
                    b2BSessionData = b2BSessionData2;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                    break;
                case 2:
                    String str11 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str11 == null) {
                        throw lmc.l("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                    }
                    str3 = str11;
                    bool = bool3;
                    bool2 = bool4;
                    str = str6;
                    str2 = str7;
                    b2BSessionData = b2BSessionData2;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                    break;
                case 3:
                    b2BSessionData = (B2BSessionData) this.nullableB2BSessionDataAdapter.fromJson(ro6Var);
                    bool = bool3;
                    bool2 = bool4;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                case 4:
                    bool = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool == null) {
                        throw lmc.l("resetSession", "reset_session", ro6Var);
                    }
                    bool2 = bool4;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    b2BSessionData = b2BSessionData2;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                case 5:
                    String str12 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str12 == null) {
                        throw lmc.l("memberId", "member_id", ro6Var);
                    }
                    str4 = str12;
                    bool = bool3;
                    bool2 = bool4;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    b2BSessionData = b2BSessionData2;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                    break;
                case 6:
                    memberData = (MemberData) this.memberDataAdapter.fromJson(ro6Var);
                    if (memberData == null) {
                        throw lmc.l("member", "member", ro6Var);
                    }
                    bool = bool3;
                    bool2 = bool4;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    b2BSessionData = b2BSessionData2;
                    str4 = str9;
                    organizationData = organizationData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                    break;
                case 7:
                    organizationData = (OrganizationData) this.organizationDataAdapter.fromJson(ro6Var);
                    if (organizationData == null) {
                        throw lmc.l("organization", "organization", ro6Var);
                    }
                    bool = bool3;
                    bool2 = bool4;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    b2BSessionData = b2BSessionData2;
                    str4 = str9;
                    memberData = memberData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                    break;
                case 8:
                    bool2 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool2 == null) {
                        throw lmc.l("memberAuthenticated", "member_authenticated", ro6Var);
                    }
                    bool = bool3;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    b2BSessionData = b2BSessionData2;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                    break;
                case 9:
                    str5 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    bool = bool3;
                    bool2 = bool4;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    b2BSessionData = b2BSessionData2;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                case 10:
                    mFARequired = (MFARequired) this.nullableMFARequiredAdapter.fromJson(ro6Var);
                    bool = bool3;
                    bool2 = bool4;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    b2BSessionData = b2BSessionData2;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    primaryRequired = primaryRequired2;
                    break;
                case 11:
                    primaryRequired = (PrimaryRequired) this.nullablePrimaryRequiredAdapter.fromJson(ro6Var);
                    bool = bool3;
                    bool2 = bool4;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    b2BSessionData = b2BSessionData2;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    break;
                case 12:
                    sDKDeviceHistory = (SDKDeviceHistory) this.nullableSDKDeviceHistoryAdapter.fromJson(ro6Var);
                    bool = bool3;
                    bool2 = bool4;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    b2BSessionData = b2BSessionData2;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                default:
                    bool = bool3;
                    bool2 = bool4;
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    b2BSessionData = b2BSessionData2;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, SSOAuthenticateResponseData sSOAuthenticateResponseData) {
        pp6Var.getClass();
        if (sSOAuthenticateResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization_id");
        this.stringAdapter.toJson(pp6Var, sSOAuthenticateResponseData.getOrganizationId());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_JWT);
        this.stringAdapter.toJson(pp6Var, sSOAuthenticateResponseData.getSessionJwt());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        this.stringAdapter.toJson(pp6Var, sSOAuthenticateResponseData.getSessionToken());
        pp6Var.p("member_session");
        this.nullableB2BSessionDataAdapter.toJson(pp6Var, sSOAuthenticateResponseData.getMemberSession());
        pp6Var.p("reset_session");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(sSOAuthenticateResponseData.getResetSession()));
        pp6Var.p("member_id");
        this.stringAdapter.toJson(pp6Var, sSOAuthenticateResponseData.getMemberId());
        pp6Var.p("member");
        this.memberDataAdapter.toJson(pp6Var, sSOAuthenticateResponseData.getMember());
        pp6Var.p("organization");
        this.organizationDataAdapter.toJson(pp6Var, sSOAuthenticateResponseData.getOrganization());
        pp6Var.p("member_authenticated");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(sSOAuthenticateResponseData.getMemberAuthenticated()));
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_IST);
        this.nullableStringAdapter.toJson(pp6Var, sSOAuthenticateResponseData.getIntermediateSessionToken());
        pp6Var.p("mfa_required");
        this.nullableMFARequiredAdapter.toJson(pp6Var, sSOAuthenticateResponseData.getMfaRequired());
        pp6Var.p("primary_required");
        this.nullablePrimaryRequiredAdapter.toJson(pp6Var, sSOAuthenticateResponseData.getPrimaryRequired());
        pp6Var.p("member_device");
        this.nullableSDKDeviceHistoryAdapter.toJson(pp6Var, sSOAuthenticateResponseData.getMemberDevice());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(49, "GeneratedJsonAdapter(SSOAuthenticateResponseData)");
    }
}
