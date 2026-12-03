package com.stytch.sdk.consumer.network.models;

import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManagerImplKt;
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
public final class ConsumerRequests_MagicLinks_AuthenticateRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 intAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public ConsumerRequests_MagicLinks_AuthenticateRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a(ConstantsKt.QUERY_TOKEN, PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER, "session_duration_minutes");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, ConstantsKt.QUERY_TOKEN);
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "sessionDurationMinutes");
    }

    @Override // defpackage.cn6
    public ConsumerRequests.MagicLinks.AuthenticateRequest fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        Integer num = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l(ConstantsKt.QUERY_TOKEN, ConstantsKt.QUERY_TOKEN, ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("codeVerifier", PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER, ro6Var);
                }
            } else if (iK == 2 && (num = (Integer) this.intAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("sessionDurationMinutes", "session_duration_minutes", ro6Var);
            }
        }
        ro6Var.h();
        if (str == null) {
            throw lmc.f(ConstantsKt.QUERY_TOKEN, ConstantsKt.QUERY_TOKEN, ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("codeVerifier", PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER, ro6Var);
        }
        if (num != null) {
            return new ConsumerRequests.MagicLinks.AuthenticateRequest(str, str2, num.intValue());
        }
        throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerRequests.MagicLinks.AuthenticateRequest authenticateRequest) {
        pp6Var.getClass();
        if (authenticateRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p(ConstantsKt.QUERY_TOKEN);
        this.stringAdapter.toJson(pp6Var, authenticateRequest.getToken());
        pp6Var.p(PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER);
        this.stringAdapter.toJson(pp6Var, authenticateRequest.getCodeVerifier());
        pp6Var.p("session_duration_minutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(authenticateRequest.getSessionDurationMinutes()));
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(69, "GeneratedJsonAdapter(ConsumerRequests.MagicLinks.AuthenticateRequest)");
    }
}
