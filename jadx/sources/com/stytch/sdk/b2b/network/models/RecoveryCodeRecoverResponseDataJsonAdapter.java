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
public final class RecoveryCodeRecoverResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 b2BSessionDataAdapter;
    private final cn6 intAdapter;
    private final cn6 memberDataAdapter;
    private final cn6 nullableSDKDeviceHistoryAdapter;
    private final po6 options;
    private final cn6 organizationDataAdapter;
    private final cn6 stringAdapter;

    public RecoveryCodeRecoverResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("status_code", "request_id", "member_id", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ConstantsKt.PREFERENCES_NAME_SESSION_JWT, "member_session", "member", "organization", "recovery_codes_remaining", "member_device");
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
    public RecoveryCodeRecoverResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        Integer num2 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        B2BSessionData b2BSessionData = null;
        MemberData memberData = null;
        OrganizationData organizationData = null;
        SDKDeviceHistory sDKDeviceHistory = null;
        while (true) {
            Integer num3 = num;
            Integer num4 = num2;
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
                if (num3 == null) {
                    throw lmc.f("statusCode", "status_code", ro6Var);
                }
                int iIntValue = num3.intValue();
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
                if (organizationData2 == null) {
                    throw lmc.f("organization", "organization", ro6Var);
                }
                if (num4 != null) {
                    return new RecoveryCodeRecoverResponseData(iIntValue, str5, str6, str7, str8, b2BSessionData2, memberData2, organizationData2, num4.intValue(), sDKDeviceHistory2);
                }
                throw lmc.f("recoveryCodesRemaining", "recovery_codes_remaining", ro6Var);
            }
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    num = num3;
                    num2 = num4;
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
                    num2 = num4;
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
                    num = num3;
                    num2 = num4;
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
                    num = num3;
                    num2 = num4;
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
                    num = num3;
                    num2 = num4;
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
                    num = num3;
                    num2 = num4;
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
                    num = num3;
                    num2 = num4;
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
                    num = num3;
                    num2 = num4;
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
                    num = num3;
                    num2 = num4;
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
                    num2 = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num2 == null) {
                        throw lmc.l("recoveryCodesRemaining", "recovery_codes_remaining", ro6Var);
                    }
                    num = num3;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    str4 = str8;
                    b2BSessionData = b2BSessionData2;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    sDKDeviceHistory = sDKDeviceHistory2;
                    break;
                    break;
                case 9:
                    sDKDeviceHistory = (SDKDeviceHistory) this.nullableSDKDeviceHistoryAdapter.fromJson(ro6Var);
                    num = num3;
                    num2 = num4;
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    str4 = str8;
                    b2BSessionData = b2BSessionData2;
                    memberData = memberData2;
                    organizationData = organizationData2;
                    break;
                default:
                    num = num3;
                    num2 = num4;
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
    public void toJson(pp6 pp6Var, RecoveryCodeRecoverResponseData recoveryCodeRecoverResponseData) {
        pp6Var.getClass();
        if (recoveryCodeRecoverResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("status_code");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(recoveryCodeRecoverResponseData.getStatusCode()));
        pp6Var.p("request_id");
        this.stringAdapter.toJson(pp6Var, recoveryCodeRecoverResponseData.getRequestId());
        pp6Var.p("member_id");
        this.stringAdapter.toJson(pp6Var, recoveryCodeRecoverResponseData.getMemberId());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        this.stringAdapter.toJson(pp6Var, recoveryCodeRecoverResponseData.getSessionToken());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_JWT);
        this.stringAdapter.toJson(pp6Var, recoveryCodeRecoverResponseData.getSessionJwt());
        pp6Var.p("member_session");
        this.b2BSessionDataAdapter.toJson(pp6Var, recoveryCodeRecoverResponseData.getMemberSession());
        pp6Var.p("member");
        this.memberDataAdapter.toJson(pp6Var, recoveryCodeRecoverResponseData.getMember());
        pp6Var.p("organization");
        this.organizationDataAdapter.toJson(pp6Var, recoveryCodeRecoverResponseData.getOrganization());
        pp6Var.p("recovery_codes_remaining");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(recoveryCodeRecoverResponseData.getRecoveryCodesRemaining()));
        pp6Var.p("member_device");
        this.nullableSDKDeviceHistoryAdapter.toJson(pp6Var, recoveryCodeRecoverResponseData.getMemberDevice());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(53, "GeneratedJsonAdapter(RecoveryCodeRecoverResponseData)");
    }
}
