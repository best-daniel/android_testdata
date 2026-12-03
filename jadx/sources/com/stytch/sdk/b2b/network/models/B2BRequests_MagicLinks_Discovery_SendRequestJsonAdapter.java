package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.common.network.models.Locale;
import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BRequests_MagicLinks_Discovery_SendRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.MagicLinks.Discovery.SendRequest> constructorRef;
    private final cn6 nullableLocaleAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_MagicLinks_Discovery_SendRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("email_address", "discovery_redirect_url", "pkce_code_challenge", "login_template_id", "locale");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "email");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "discoveryRedirectUrl");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
    }

    @Override // defpackage.cn6
    public B2BRequests.MagicLinks.Discovery.SendRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Locale locale = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("email", "email_address", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -3;
            } else if (iK == 2) {
                str3 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str3 == null) {
                    throw lmc.l("codeChallenge", "pkce_code_challenge", ro6Var);
                }
            } else if (iK == 3) {
                str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -9;
            } else if (iK == 4) {
                locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                i &= -17;
            }
        }
        ro6Var.h();
        if (i == -27) {
            Locale locale2 = locale;
            String str5 = str4;
            String str6 = str3;
            String str7 = str2;
            String str8 = str;
            if (str8 == null) {
                throw lmc.f("email", "email_address", ro6Var);
            }
            if (str6 != null) {
                return new B2BRequests.MagicLinks.Discovery.SendRequest(str8, str7, str6, str5, locale2);
            }
            throw lmc.f("codeChallenge", "pkce_code_challenge", ro6Var);
        }
        Locale locale3 = locale;
        String str9 = str4;
        String str10 = str3;
        String str11 = str2;
        String str12 = str;
        Constructor<B2BRequests.MagicLinks.Discovery.SendRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BRequests.MagicLinks.Discovery.SendRequest.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, Locale.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str12 == null) {
            throw lmc.f("email", "email_address", ro6Var);
        }
        if (str10 == null) {
            throw lmc.f("codeChallenge", "pkce_code_challenge", ro6Var);
        }
        B2BRequests.MagicLinks.Discovery.SendRequest sendRequestNewInstance = declaredConstructor.newInstance(str12, str11, str10, str9, locale3, Integer.valueOf(i), null);
        sendRequestNewInstance.getClass();
        return sendRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.MagicLinks.Discovery.SendRequest sendRequest) {
        pp6Var.getClass();
        if (sendRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("email_address");
        this.stringAdapter.toJson(pp6Var, sendRequest.getEmail());
        pp6Var.p("discovery_redirect_url");
        this.nullableStringAdapter.toJson(pp6Var, sendRequest.getDiscoveryRedirectUrl());
        pp6Var.p("pkce_code_challenge");
        this.stringAdapter.toJson(pp6Var, sendRequest.getCodeChallenge());
        pp6Var.p("login_template_id");
        this.nullableStringAdapter.toJson(pp6Var, sendRequest.getLoginTemplateId());
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, sendRequest.getLocale());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(66, "GeneratedJsonAdapter(B2BRequests.MagicLinks.Discovery.SendRequest)");
    }
}
