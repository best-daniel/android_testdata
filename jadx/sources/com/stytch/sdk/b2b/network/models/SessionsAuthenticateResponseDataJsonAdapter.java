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
public final class SessionsAuthenticateResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 b2BSessionDataAdapter;
    private final cn6 intAdapter;
    private final cn6 memberDataAdapter;
    private final po6 options;
    private final cn6 organizationDataAdapter;
    private final cn6 stringAdapter;

    public SessionsAuthenticateResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("status_code", "request_id", "member_session", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, "member", "organization");
        Class cls = Integer.TYPE;
        fn4 fn4Var = fn4.a;
        this.intAdapter = m18Var.a(cls, fn4Var, "statusCode");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "requestId");
        this.b2BSessionDataAdapter = m18Var.a(B2BSessionData.class, fn4Var, "memberSession");
        this.memberDataAdapter = m18Var.a(MemberData.class, fn4Var, "member");
        this.organizationDataAdapter = m18Var.a(OrganizationData.class, fn4Var, "organization");
    }

    @Override // defpackage.cn6
    public SessionsAuthenticateResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        String str = null;
        B2BSessionData b2BSessionData = null;
        String str2 = null;
        String str3 = null;
        MemberData memberData = null;
        OrganizationData organizationData = null;
        while (true) {
            Integer num2 = num;
            String str4 = str;
            B2BSessionData b2BSessionData2 = b2BSessionData;
            String str5 = str2;
            String str6 = str3;
            if (!ro6Var.l()) {
                MemberData memberData2 = memberData;
                ro6Var.h();
                if (num2 == null) {
                    throw lmc.f("statusCode", "status_code", ro6Var);
                }
                int iIntValue = num2.intValue();
                if (str4 == null) {
                    throw lmc.f("requestId", "request_id", ro6Var);
                }
                if (b2BSessionData2 == null) {
                    throw lmc.f("memberSession", "member_session", ro6Var);
                }
                if (str5 == null) {
                    throw lmc.f("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                }
                if (str6 == null) {
                    throw lmc.f("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                }
                if (memberData2 == null) {
                    throw lmc.f("member", "member", ro6Var);
                }
                if (organizationData != null) {
                    return new SessionsAuthenticateResponseData(iIntValue, str4, b2BSessionData2, str5, str6, memberData2, organizationData);
                }
                throw lmc.f("organization", "organization", ro6Var);
            }
            MemberData memberData3 = memberData;
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    num = num2;
                    memberData = memberData3;
                    str = str4;
                    b2BSessionData = b2BSessionData2;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 0:
                    num = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num == null) {
                        throw lmc.l("statusCode", "status_code", ro6Var);
                    }
                    memberData = memberData3;
                    str = str4;
                    b2BSessionData = b2BSessionData2;
                    str2 = str5;
                    str3 = str6;
                    break;
                case 1:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("requestId", "request_id", ro6Var);
                    }
                    num = num2;
                    memberData = memberData3;
                    b2BSessionData = b2BSessionData2;
                    str2 = str5;
                    str3 = str6;
                    break;
                    break;
                case 2:
                    b2BSessionData = (B2BSessionData) this.b2BSessionDataAdapter.fromJson(ro6Var);
                    if (b2BSessionData == null) {
                        throw lmc.l("memberSession", "member_session", ro6Var);
                    }
                    num = num2;
                    memberData = memberData3;
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    break;
                    break;
                case 3:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("sessionJwt", ConstantsKt.PREFERENCES_NAME_SESSION_JWT, ro6Var);
                    }
                    num = num2;
                    memberData = memberData3;
                    str = str4;
                    b2BSessionData = b2BSessionData2;
                    str3 = str6;
                    break;
                    break;
                case 4:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("sessionToken", ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN, ro6Var);
                    }
                    num = num2;
                    memberData = memberData3;
                    str = str4;
                    b2BSessionData = b2BSessionData2;
                    str2 = str5;
                    break;
                    break;
                case 5:
                    memberData = (MemberData) this.memberDataAdapter.fromJson(ro6Var);
                    if (memberData == null) {
                        throw lmc.l("member", "member", ro6Var);
                    }
                    num = num2;
                    str = str4;
                    b2BSessionData = b2BSessionData2;
                    str2 = str5;
                    str3 = str6;
                    break;
                    break;
                case 6:
                    organizationData = (OrganizationData) this.organizationDataAdapter.fromJson(ro6Var);
                    if (organizationData == null) {
                        throw lmc.l("organization", "organization", ro6Var);
                    }
                    num = num2;
                    memberData = memberData3;
                    str = str4;
                    b2BSessionData = b2BSessionData2;
                    str2 = str5;
                    str3 = str6;
                    break;
                default:
                    num = num2;
                    memberData = memberData3;
                    str = str4;
                    b2BSessionData = b2BSessionData2;
                    str2 = str5;
                    str3 = str6;
                    break;
            }
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, SessionsAuthenticateResponseData sessionsAuthenticateResponseData) {
        pp6Var.getClass();
        if (sessionsAuthenticateResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("status_code");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(sessionsAuthenticateResponseData.getStatusCode()));
        pp6Var.p("request_id");
        this.stringAdapter.toJson(pp6Var, sessionsAuthenticateResponseData.getRequestId());
        pp6Var.p("member_session");
        this.b2BSessionDataAdapter.toJson(pp6Var, sessionsAuthenticateResponseData.getMemberSession());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_JWT);
        this.stringAdapter.toJson(pp6Var, sessionsAuthenticateResponseData.getSessionJwt());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
        this.stringAdapter.toJson(pp6Var, sessionsAuthenticateResponseData.getSessionToken());
        pp6Var.p("member");
        this.memberDataAdapter.toJson(pp6Var, sessionsAuthenticateResponseData.getMember());
        pp6Var.p("organization");
        this.organizationDataAdapter.toJson(pp6Var, sessionsAuthenticateResponseData.getOrganization());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(54, "GeneratedJsonAdapter(SessionsAuthenticateResponseData)");
    }
}
