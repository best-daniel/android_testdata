package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.common.ConstantsKt;
import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.idf;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BPasswordDiscoveryAuthenticateResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 intAdapter;
    private final cn6 listOfDiscoveredOrganizationAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BPasswordDiscoveryAuthenticateResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("email_address", "discovered_organizations", "status_code", "request_id", ConstantsKt.PREFERENCES_NAME_IST);
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "emailAddress");
        this.listOfDiscoveredOrganizationAdapter = m18Var.a(idf.i(List.class, DiscoveredOrganization.class), fn4Var, "discoveredOrganizations");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "statusCode");
    }

    @Override // defpackage.cn6
    public B2BPasswordDiscoveryAuthenticateResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        String str = null;
        List list = null;
        String str2 = null;
        String str3 = null;
        while (true) {
            Integer num2 = num;
            if (!ro6Var.l()) {
                String str4 = str;
                List list2 = list;
                ro6Var.h();
                if (str4 == null) {
                    throw lmc.f("emailAddress", "email_address", ro6Var);
                }
                if (list2 == null) {
                    throw lmc.f("discoveredOrganizations", "discovered_organizations", ro6Var);
                }
                if (num2 == null) {
                    throw lmc.f("statusCode", "status_code", ro6Var);
                }
                int iIntValue = num2.intValue();
                if (str2 == null) {
                    throw lmc.f("requestId", "request_id", ro6Var);
                }
                if (str3 != null) {
                    return new B2BPasswordDiscoveryAuthenticateResponseData(str4, list2, iIntValue, str2, str3);
                }
                throw lmc.f("intermediateSessionToken", ConstantsKt.PREFERENCES_NAME_IST, ro6Var);
            }
            String str5 = str;
            int iK = ro6Var.K(this.options);
            List list3 = list;
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("emailAddress", "email_address", ro6Var);
                }
                num = num2;
                list = list3;
            } else if (iK != 1) {
                if (iK == 2) {
                    num = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num == null) {
                        throw lmc.l("statusCode", "status_code", ro6Var);
                    }
                } else if (iK == 3) {
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("requestId", "request_id", ro6Var);
                    }
                } else if (iK == 4 && (str3 = (String) this.stringAdapter.fromJson(ro6Var)) == null) {
                    throw lmc.l("intermediateSessionToken", ConstantsKt.PREFERENCES_NAME_IST, ro6Var);
                }
                str = str5;
                list = list3;
            } else {
                list = (List) this.listOfDiscoveredOrganizationAdapter.fromJson(ro6Var);
                if (list == null) {
                    throw lmc.l("discoveredOrganizations", "discovered_organizations", ro6Var);
                }
                num = num2;
                str = str5;
            }
            num = num2;
            str = str5;
            list = list3;
        }
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BPasswordDiscoveryAuthenticateResponseData b2BPasswordDiscoveryAuthenticateResponseData) {
        pp6Var.getClass();
        if (b2BPasswordDiscoveryAuthenticateResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("email_address");
        this.stringAdapter.toJson(pp6Var, b2BPasswordDiscoveryAuthenticateResponseData.getEmailAddress());
        pp6Var.p("discovered_organizations");
        this.listOfDiscoveredOrganizationAdapter.toJson(pp6Var, b2BPasswordDiscoveryAuthenticateResponseData.getDiscoveredOrganizations());
        pp6Var.p("status_code");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(b2BPasswordDiscoveryAuthenticateResponseData.getStatusCode()));
        pp6Var.p("request_id");
        this.stringAdapter.toJson(pp6Var, b2BPasswordDiscoveryAuthenticateResponseData.getRequestId());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_IST);
        this.stringAdapter.toJson(pp6Var, b2BPasswordDiscoveryAuthenticateResponseData.getIntermediateSessionToken());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(66, "GeneratedJsonAdapter(B2BPasswordDiscoveryAuthenticateResponseData)");
    }
}
