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
public final class PasswordResetByExistingPasswordResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private final cn6 intAdapter;
    private final cn6 memberDataAdapter;
    private final cn6 nullableB2BSessionDataAdapter;
    private final cn6 nullableMFARequiredAdapter;
    private final cn6 nullablePrimaryRequiredAdapter;
    private final cn6 nullableSDKDeviceHistoryAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 organizationDataAdapter;
    private final cn6 stringAdapter;

    public PasswordResetByExistingPasswordResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("status_code", "request_id", "member_session", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, "member", "organization", "member_email_id", "member_id", "member_authenticated", ConstantsKt.PREFERENCES_NAME_IST, "mfa_required", "primary_required", "member_device");
        Class cls = Integer.TYPE;
        fn4 fn4Var = fn4.a;
        this.intAdapter = m18Var.a(cls, fn4Var, "statusCode");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "requestId");
        this.nullableB2BSessionDataAdapter = m18Var.a(B2BSessionData.class, fn4Var, "memberSession");
        this.memberDataAdapter = m18Var.a(MemberData.class, fn4Var, "member");
        this.organizationDataAdapter = m18Var.a(OrganizationData.class, fn4Var, "organization");
        this.booleanAdapter = m18Var.a(Boolean.TYPE, fn4Var, "memberAuthenticated");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "intermediateSessionToken");
        this.nullableMFARequiredAdapter = m18Var.a(MFARequired.class, fn4Var, "mfaRequired");
        this.nullablePrimaryRequiredAdapter = m18Var.a(PrimaryRequired.class, fn4Var, "primaryRequired");
        this.nullableSDKDeviceHistoryAdapter = m18Var.a(SDKDeviceHistory.class, fn4Var, "memberDevice");
    }

    @Override // defpackage.cn6
    public PasswordResetByExistingPasswordResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        Boolean bool = null;
        String str = null;
        B2BSessionData b2BSessionData = null;
        String str2 = null;
        String str3 = null;
        MemberData memberData = null;
        OrganizationData organizationData = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        MFARequired mFARequired = null;
        PrimaryRequired primaryRequired = null;
        SDKDeviceHistory sDKDeviceHistory = null;
        while (true) {
            Integer num2 = num;
            Boolean bool2 = bool;
            String str7 = str;
            B2BSessionData b2BSessionData2 = b2BSessionData;
            String str8 = str2;
            String str9 = str3;
            MemberData memberData2 = memberData;
            OrganizationData organizationData2 = organizationData;
            String str10 = str4;
            String str11 = str5;
            String str12 = str6;
            MFARequired mFARequired2 = mFARequired;
            if (!ro6Var.l()) {
                ro6Var.h();
                if (num2 == null) {
                    throw lmc.f("statusCode", "status_code", ro6Var);
                }
                int iIntValue = num2.intValue();
                if (str7 == null) {
                    throw lmc.f("requestId", "request_id", ro6Var);
                }
                if (str8 == null) {
                    throw lmc.f("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                }
                if (str9 == null) {
                    throw lmc.f("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                }
                if (memberData2 == null) {
                    throw lmc.f("member", "member", ro6Var);
                }
                if (organizationData2 == null) {
                    throw lmc.f("organization", "organization", ro6Var);
                }
                if (str10 == null) {
                    throw lmc.f("memberEmailId", "member_email_id", ro6Var);
                }
                if (str11 == null) {
                    throw lmc.f("memberId", "member_id", ro6Var);
                }
                if (bool2 != null) {
                    return new PasswordResetByExistingPasswordResponseData(iIntValue, str7, b2BSessionData2, str8, str9, memberData2, organizationData2, str10, str11, bool2.booleanValue(), str12, mFARequired2, primaryRequired, sDKDeviceHistory);
                }
                throw lmc.f("memberAuthenticated", "member_authenticated", ro6Var);
            }
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    num = num2;
                    bool = bool2;
                    str = str7;
                    b2BSessionData = b2BSessionData2;
                    str2 = str8;
                    str3 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                case 0:
                    num = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num == null) {
                        throw lmc.l("statusCode", "status_code", ro6Var);
                    }
                    bool = bool2;
                    str = str7;
                    b2BSessionData = b2BSessionData2;
                    str2 = str8;
                    str3 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                case 1:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("requestId", "request_id", ro6Var);
                    }
                    num = num2;
                    bool = bool2;
                    b2BSessionData = b2BSessionData2;
                    str2 = str8;
                    str3 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                    break;
                case 2:
                    b2BSessionData = (B2BSessionData) this.nullableB2BSessionDataAdapter.fromJson(ro6Var);
                    num = num2;
                    bool = bool2;
                    str = str7;
                    str2 = str8;
                    str3 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                case 3:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                    }
                    num = num2;
                    bool = bool2;
                    str = str7;
                    b2BSessionData = b2BSessionData2;
                    str3 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                    break;
                case 4:
                    String str13 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str13 == null) {
                        throw lmc.l("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                    }
                    str3 = str13;
                    num = num2;
                    bool = bool2;
                    str = str7;
                    b2BSessionData = b2BSessionData2;
                    str2 = str8;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                    break;
                case 5:
                    memberData = (MemberData) this.memberDataAdapter.fromJson(ro6Var);
                    if (memberData == null) {
                        throw lmc.l("member", "member", ro6Var);
                    }
                    num = num2;
                    bool = bool2;
                    str = str7;
                    b2BSessionData = b2BSessionData2;
                    str2 = str8;
                    str3 = str9;
                    organizationData = organizationData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                    break;
                case 6:
                    organizationData = (OrganizationData) this.organizationDataAdapter.fromJson(ro6Var);
                    if (organizationData == null) {
                        throw lmc.l("organization", "organization", ro6Var);
                    }
                    num = num2;
                    bool = bool2;
                    str = str7;
                    b2BSessionData = b2BSessionData2;
                    str2 = str8;
                    str3 = str9;
                    memberData = memberData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                    break;
                case 7:
                    str4 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str4 == null) {
                        throw lmc.l("memberEmailId", "member_email_id", ro6Var);
                    }
                    num = num2;
                    bool = bool2;
                    str = str7;
                    b2BSessionData = b2BSessionData2;
                    str2 = str8;
                    str3 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str11;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                    break;
                case 8:
                    String str14 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str14 == null) {
                        throw lmc.l("memberId", "member_id", ro6Var);
                    }
                    str5 = str14;
                    num = num2;
                    bool = bool2;
                    str = str7;
                    b2BSessionData = b2BSessionData2;
                    str2 = str8;
                    str3 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str4 = str10;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                    break;
                case 9:
                    bool = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool == null) {
                        throw lmc.l("memberAuthenticated", "member_authenticated", ro6Var);
                    }
                    num = num2;
                    str = str7;
                    b2BSessionData = b2BSessionData2;
                    str2 = str8;
                    str3 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                    break;
                case 10:
                    str6 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    num = num2;
                    bool = bool2;
                    str = str7;
                    b2BSessionData = b2BSessionData2;
                    str2 = str8;
                    str3 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str4 = str10;
                    str5 = str11;
                    mFARequired = mFARequired2;
                    break;
                case 11:
                    mFARequired = (MFARequired) this.nullableMFARequiredAdapter.fromJson(ro6Var);
                    num = num2;
                    bool = bool2;
                    str = str7;
                    b2BSessionData = b2BSessionData2;
                    str2 = str8;
                    str3 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    break;
                case 12:
                    primaryRequired = (PrimaryRequired) this.nullablePrimaryRequiredAdapter.fromJson(ro6Var);
                    num = num2;
                    bool = bool2;
                    str = str7;
                    b2BSessionData = b2BSessionData2;
                    str2 = str8;
                    str3 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                case 13:
                    sDKDeviceHistory = (SDKDeviceHistory) this.nullableSDKDeviceHistoryAdapter.fromJson(ro6Var);
                    num = num2;
                    bool = bool2;
                    str = str7;
                    b2BSessionData = b2BSessionData2;
                    str2 = str8;
                    str3 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
                default:
                    num = num2;
                    bool = bool2;
                    str = str7;
                    b2BSessionData = b2BSessionData2;
                    str2 = str8;
                    str3 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str4 = str10;
                    str5 = str11;
                    str6 = str12;
                    mFARequired = mFARequired2;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, PasswordResetByExistingPasswordResponseData passwordResetByExistingPasswordResponseData) {
        pp6Var.getClass();
        if (passwordResetByExistingPasswordResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("status_code");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(passwordResetByExistingPasswordResponseData.getStatusCode()));
        pp6Var.p("request_id");
        this.stringAdapter.toJson(pp6Var, passwordResetByExistingPasswordResponseData.getRequestId());
        pp6Var.p("member_session");
        this.nullableB2BSessionDataAdapter.toJson(pp6Var, passwordResetByExistingPasswordResponseData.getMemberSession());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_JWT);
        this.stringAdapter.toJson(pp6Var, passwordResetByExistingPasswordResponseData.getSessionJwt());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        this.stringAdapter.toJson(pp6Var, passwordResetByExistingPasswordResponseData.getSessionToken());
        pp6Var.p("member");
        this.memberDataAdapter.toJson(pp6Var, passwordResetByExistingPasswordResponseData.getMember());
        pp6Var.p("organization");
        this.organizationDataAdapter.toJson(pp6Var, passwordResetByExistingPasswordResponseData.getOrganization());
        pp6Var.p("member_email_id");
        this.stringAdapter.toJson(pp6Var, passwordResetByExistingPasswordResponseData.getMemberEmailId());
        pp6Var.p("member_id");
        this.stringAdapter.toJson(pp6Var, passwordResetByExistingPasswordResponseData.getMemberId());
        pp6Var.p("member_authenticated");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(passwordResetByExistingPasswordResponseData.getMemberAuthenticated()));
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_IST);
        this.nullableStringAdapter.toJson(pp6Var, passwordResetByExistingPasswordResponseData.getIntermediateSessionToken());
        pp6Var.p("mfa_required");
        this.nullableMFARequiredAdapter.toJson(pp6Var, passwordResetByExistingPasswordResponseData.getMfaRequired());
        pp6Var.p("primary_required");
        this.nullablePrimaryRequiredAdapter.toJson(pp6Var, passwordResetByExistingPasswordResponseData.getPrimaryRequired());
        pp6Var.p("member_device");
        this.nullableSDKDeviceHistoryAdapter.toJson(pp6Var, passwordResetByExistingPasswordResponseData.getMemberDevice());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(65, "GeneratedJsonAdapter(PasswordResetByExistingPasswordResponseData)");
    }
}
