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
public final class IntermediateSessionExchangeResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private final cn6 intAdapter;
    private final cn6 memberDataAdapter;
    private final cn6 nullableB2BSessionDataAdapter;
    private final cn6 nullableMFARequiredAdapter;
    private final cn6 nullablePrimaryRequiredAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 organizationDataAdapter;
    private final cn6 stringAdapter;

    public IntermediateSessionExchangeResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("status_code", "request_id", "member_session", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, "member_id", "member", "organization", "member_authenticated", ConstantsKt.PREFERENCES_NAME_IST, "mfa_required", "primary_required");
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
    }

    @Override // defpackage.cn6
    public IntermediateSessionExchangeResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        Boolean bool = null;
        String str = null;
        B2BSessionData b2BSessionData = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        MemberData memberData = null;
        OrganizationData organizationData = null;
        String str5 = null;
        MFARequired mFARequired = null;
        PrimaryRequired primaryRequired = null;
        while (true) {
            Integer num2 = num;
            Boolean bool2 = bool;
            String str6 = str;
            B2BSessionData b2BSessionData2 = b2BSessionData;
            String str7 = str2;
            String str8 = str3;
            String str9 = str4;
            MemberData memberData2 = memberData;
            OrganizationData organizationData2 = organizationData;
            String str10 = str5;
            MFARequired mFARequired2 = mFARequired;
            PrimaryRequired primaryRequired2 = primaryRequired;
            if (!ro6Var.l()) {
                ro6Var.h();
                if (num2 == null) {
                    throw lmc.f("statusCode", "status_code", ro6Var);
                }
                int iIntValue = num2.intValue();
                if (str6 == null) {
                    throw lmc.f("requestId", "request_id", ro6Var);
                }
                if (str7 == null) {
                    throw lmc.f("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                }
                if (str8 == null) {
                    throw lmc.f("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                }
                if (str9 == null) {
                    throw lmc.f("memberId", "member_id", ro6Var);
                }
                if (memberData2 == null) {
                    throw lmc.f("member", "member", ro6Var);
                }
                if (organizationData2 == null) {
                    throw lmc.f("organization", "organization", ro6Var);
                }
                if (bool2 != null) {
                    return new IntermediateSessionExchangeResponseData(iIntValue, str6, b2BSessionData2, str7, str8, str9, memberData2, organizationData2, bool2.booleanValue(), str10, mFARequired2, primaryRequired2);
                }
                throw lmc.f("memberAuthenticated", "member_authenticated", ro6Var);
            }
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    num = num2;
                    bool = bool2;
                    str = str6;
                    b2BSessionData = b2BSessionData2;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                case 0:
                    num = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num == null) {
                        throw lmc.l("statusCode", "status_code", ro6Var);
                    }
                    bool = bool2;
                    str = str6;
                    b2BSessionData = b2BSessionData2;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                case 1:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("requestId", "request_id", ro6Var);
                    }
                    num = num2;
                    bool = bool2;
                    b2BSessionData = b2BSessionData2;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                    break;
                case 2:
                    b2BSessionData = (B2BSessionData) this.nullableB2BSessionDataAdapter.fromJson(ro6Var);
                    num = num2;
                    bool = bool2;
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
                case 3:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                    }
                    num = num2;
                    bool = bool2;
                    str = str6;
                    b2BSessionData = b2BSessionData2;
                    str3 = str8;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                    break;
                case 4:
                    String str11 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str11 == null) {
                        throw lmc.l("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                    }
                    str3 = str11;
                    num = num2;
                    bool = bool2;
                    str = str6;
                    b2BSessionData = b2BSessionData2;
                    str2 = str7;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                    break;
                case 5:
                    String str12 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str12 == null) {
                        throw lmc.l("memberId", "member_id", ro6Var);
                    }
                    str4 = str12;
                    num = num2;
                    bool = bool2;
                    str = str6;
                    b2BSessionData = b2BSessionData2;
                    str2 = str7;
                    str3 = str8;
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
                    num = num2;
                    bool = bool2;
                    str = str6;
                    b2BSessionData = b2BSessionData2;
                    str2 = str7;
                    str3 = str8;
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
                    num = num2;
                    bool = bool2;
                    str = str6;
                    b2BSessionData = b2BSessionData2;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    memberData = memberData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                    break;
                case 8:
                    bool = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                    if (bool == null) {
                        throw lmc.l("memberAuthenticated", "member_authenticated", ro6Var);
                    }
                    num = num2;
                    str = str6;
                    b2BSessionData = b2BSessionData2;
                    str2 = str7;
                    str3 = str8;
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
                    num = num2;
                    bool = bool2;
                    str = str6;
                    b2BSessionData = b2BSessionData2;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    mFARequired = mFARequired2;
                    primaryRequired = primaryRequired2;
                    break;
                case 10:
                    mFARequired = (MFARequired) this.nullableMFARequiredAdapter.fromJson(ro6Var);
                    num = num2;
                    bool = bool2;
                    str = str6;
                    b2BSessionData = b2BSessionData2;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    primaryRequired = primaryRequired2;
                    break;
                case 11:
                    primaryRequired = (PrimaryRequired) this.nullablePrimaryRequiredAdapter.fromJson(ro6Var);
                    num = num2;
                    bool = bool2;
                    str = str6;
                    b2BSessionData = b2BSessionData2;
                    str2 = str7;
                    str3 = str8;
                    str4 = str9;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    str5 = str10;
                    mFARequired = mFARequired2;
                    break;
                default:
                    num = num2;
                    bool = bool2;
                    str = str6;
                    b2BSessionData = b2BSessionData2;
                    str2 = str7;
                    str3 = str8;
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
    public void toJson(pp6 pp6Var, IntermediateSessionExchangeResponseData intermediateSessionExchangeResponseData) {
        pp6Var.getClass();
        if (intermediateSessionExchangeResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("status_code");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(intermediateSessionExchangeResponseData.getStatusCode()));
        pp6Var.p("request_id");
        this.stringAdapter.toJson(pp6Var, intermediateSessionExchangeResponseData.getRequestId());
        pp6Var.p("member_session");
        this.nullableB2BSessionDataAdapter.toJson(pp6Var, intermediateSessionExchangeResponseData.getMemberSession());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_JWT);
        this.stringAdapter.toJson(pp6Var, intermediateSessionExchangeResponseData.getSessionJwt());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        this.stringAdapter.toJson(pp6Var, intermediateSessionExchangeResponseData.getSessionToken());
        pp6Var.p("member_id");
        this.stringAdapter.toJson(pp6Var, intermediateSessionExchangeResponseData.getMemberId());
        pp6Var.p("member");
        this.memberDataAdapter.toJson(pp6Var, intermediateSessionExchangeResponseData.getMember());
        pp6Var.p("organization");
        this.organizationDataAdapter.toJson(pp6Var, intermediateSessionExchangeResponseData.getOrganization());
        pp6Var.p("member_authenticated");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(intermediateSessionExchangeResponseData.getMemberAuthenticated()));
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_IST);
        this.nullableStringAdapter.toJson(pp6Var, intermediateSessionExchangeResponseData.getIntermediateSessionToken());
        pp6Var.p("mfa_required");
        this.nullableMFARequiredAdapter.toJson(pp6Var, intermediateSessionExchangeResponseData.getMfaRequired());
        pp6Var.p("primary_required");
        this.nullablePrimaryRequiredAdapter.toJson(pp6Var, intermediateSessionExchangeResponseData.getPrimaryRequired());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(61, "GeneratedJsonAdapter(IntermediateSessionExchangeResponseData)");
    }
}
