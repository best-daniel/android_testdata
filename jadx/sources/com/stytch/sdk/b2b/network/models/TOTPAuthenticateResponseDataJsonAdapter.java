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
public final class TOTPAuthenticateResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 b2BSessionDataAdapter;
    private final cn6 intAdapter;
    private final cn6 memberDataAdapter;
    private final cn6 nullableSDKDeviceHistoryAdapter;
    private final po6 options;
    private final cn6 organizationDataAdapter;
    private final cn6 stringAdapter;

    public TOTPAuthenticateResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("status_code", "request_id", "member_id", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ConstantsKt.PREFERENCES_NAME_SESSION_JWT, "member_session", "member", "organization", "member_device");
        Class cls = Integer.TYPE;
        fn4 fn4Var = fn4.a;
        this.intAdapter = m18Var.a(cls, fn4Var, "statusCode");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "requestId");
        this.b2BSessionDataAdapter = m18Var.a(B2BSessionData.class, fn4Var, "memberSession");
        this.memberDataAdapter = m18Var.a(MemberData.class, fn4Var, "member");
        this.organizationDataAdapter = m18Var.a(OrganizationData.class, fn4Var, "organization");
        this.nullableSDKDeviceHistoryAdapter = m18Var.a(SDKDeviceHistory.class, fn4Var, "memberDevice");
    }

    @Override // defpackage.cn6
    public TOTPAuthenticateResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        B2BSessionData b2BSessionData = null;
        MemberData memberData = null;
        OrganizationData organizationData = null;
        SDKDeviceHistory sDKDeviceHistory = null;
        while (true) {
            Integer num2 = num;
            String str5 = str;
            String str6 = str2;
            String str7 = str3;
            String str8 = str4;
            B2BSessionData b2BSessionData2 = b2BSessionData;
            MemberData memberData2 = memberData;
            OrganizationData organizationData2 = organizationData;
            SDKDeviceHistory sDKDeviceHistory2 = sDKDeviceHistory;
            if (!ro6Var.l()) {
                ro6Var.h();
                if (num2 == null) {
                    throw lmc.f("statusCode", "status_code", ro6Var);
                }
                int iIntValue = num2.intValue();
                if (str5 == null) {
                    throw lmc.f("requestId", "request_id", ro6Var);
                }
                if (str6 == null) {
                    throw lmc.f("memberId", "member_id", ro6Var);
                }
                if (str7 == null) {
                    throw lmc.f("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                }
                if (str8 == null) {
                    throw lmc.f("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                }
                if (b2BSessionData2 == null) {
                    throw lmc.f("memberSession", "member_session", ro6Var);
                }
                if (memberData2 == null) {
                    throw lmc.f("member", "member", ro6Var);
                }
                if (organizationData2 != null) {
                    return new TOTPAuthenticateResponseData(iIntValue, str5, str6, str7, str8, b2BSessionData2, memberData2, organizationData2, sDKDeviceHistory2);
                }
                throw lmc.f("organization", "organization", ro6Var);
            }
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    num = num2;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    str4 = str8;
                    b2BSessionData = b2BSessionData2;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                case 0:
                    num = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num == null) {
                        throw lmc.l("statusCode", "status_code", ro6Var);
                    }
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    str4 = str8;
                    b2BSessionData = b2BSessionData2;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                case 1:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("requestId", "request_id", ro6Var);
                    }
                    num = num2;
                    str2 = str6;
                    str3 = str7;
                    str4 = str8;
                    b2BSessionData = b2BSessionData2;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                    break;
                case 2:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("memberId", "member_id", ro6Var);
                    }
                    num = num2;
                    str = str5;
                    str3 = str7;
                    str4 = str8;
                    b2BSessionData = b2BSessionData2;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                    break;
                case 3:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                    }
                    num = num2;
                    str = str5;
                    str2 = str6;
                    str4 = str8;
                    b2BSessionData = b2BSessionData2;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                    break;
                case 4:
                    String str9 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str9 == null) {
                        throw lmc.l("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                    }
                    str4 = str9;
                    num = num2;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    b2BSessionData = b2BSessionData2;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                    break;
                case 5:
                    B2BSessionData b2BSessionData3 = (B2BSessionData) this.b2BSessionDataAdapter.fromJson(ro6Var);
                    if (b2BSessionData3 == null) {
                        throw lmc.l("memberSession", "member_session", ro6Var);
                    }
                    b2BSessionData = b2BSessionData3;
                    num = num2;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    str4 = str8;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                    break;
                case 6:
                    memberData = (MemberData) this.memberDataAdapter.fromJson(ro6Var);
                    if (memberData == null) {
                        throw lmc.l("member", "member", ro6Var);
                    }
                    num = num2;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    str4 = str8;
                    b2BSessionData = b2BSessionData2;
                    organizationData = organizationData2;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                    break;
                case 7:
                    organizationData = (OrganizationData) this.organizationDataAdapter.fromJson(ro6Var);
                    if (organizationData == null) {
                        throw lmc.l("organization", "organization", ro6Var);
                    }
                    num = num2;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    str4 = str8;
                    b2BSessionData = b2BSessionData2;
                    memberData = memberData2;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                    break;
                case 8:
                    sDKDeviceHistory = (SDKDeviceHistory) this.nullableSDKDeviceHistoryAdapter.fromJson(ro6Var);
                    num = num2;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    str4 = str8;
                    b2BSessionData = b2BSessionData2;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    break;
                default:
                    num = num2;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    str4 = str8;
                    b2BSessionData = b2BSessionData2;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, TOTPAuthenticateResponseData tOTPAuthenticateResponseData) {
        pp6Var.getClass();
        if (tOTPAuthenticateResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("status_code");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(tOTPAuthenticateResponseData.getStatusCode()));
        pp6Var.p("request_id");
        this.stringAdapter.toJson(pp6Var, tOTPAuthenticateResponseData.getRequestId());
        pp6Var.p("member_id");
        this.stringAdapter.toJson(pp6Var, tOTPAuthenticateResponseData.getMemberId());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        this.stringAdapter.toJson(pp6Var, tOTPAuthenticateResponseData.getSessionToken());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_JWT);
        this.stringAdapter.toJson(pp6Var, tOTPAuthenticateResponseData.getSessionJwt());
        pp6Var.p("member_session");
        this.b2BSessionDataAdapter.toJson(pp6Var, tOTPAuthenticateResponseData.getMemberSession());
        pp6Var.p("member");
        this.memberDataAdapter.toJson(pp6Var, tOTPAuthenticateResponseData.getMember());
        pp6Var.p("organization");
        this.organizationDataAdapter.toJson(pp6Var, tOTPAuthenticateResponseData.getOrganization());
        pp6Var.p("member_device");
        this.nullableSDKDeviceHistoryAdapter.toJson(pp6Var, tOTPAuthenticateResponseData.getMemberDevice());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(50, "GeneratedJsonAdapter(TOTPAuthenticateResponseData)");
    }
}
