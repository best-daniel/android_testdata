package com.stytch.sdk.consumer.network.models;

import com.stytch.sdk.common.network.models.Locale;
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
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ConsumerRequests_MagicLinks_Email_LoginOrCreateUserRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<ConsumerRequests.MagicLinks.Email.LoginOrCreateUserRequest> constructorRef;
    private final cn6 nullableLocaleAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public ConsumerRequests_MagicLinks_Email_LoginOrCreateUserRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("email", "login_magic_link_url", "signup_magic_link_url", PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE, "login_template_id", "signup_template_id", "locale");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "email");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "loginMagicLinkUrl");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
    }

    @Override // defpackage.cn6
    public ConsumerRequests.MagicLinks.Email.LoginOrCreateUserRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        int i = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        Locale locale = null;
        while (ro6Var.l()) {
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("email", "email", ro6Var);
                    }
                    break;
                    break;
                case 1:
                    str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    break;
                case 2:
                    str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    break;
                case 3:
                    str4 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str4 == null) {
                        throw lmc.l("codeChallenge", PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE, ro6Var);
                    }
                    break;
                    break;
                case 4:
                    str5 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -17;
                    break;
                case 5:
                    str6 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -33;
                    break;
                case 6:
                    locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                    i &= -65;
                    break;
            }
        }
        ro6Var.h();
        if (i == -113) {
            Locale locale2 = locale;
            String str7 = str6;
            String str8 = str5;
            String str9 = str4;
            String str10 = str3;
            String str11 = str2;
            String str12 = str;
            if (str12 == null) {
                throw lmc.f("email", "email", ro6Var);
            }
            if (str9 != null) {
                return new ConsumerRequests.MagicLinks.Email.LoginOrCreateUserRequest(str12, str11, str10, str9, str8, str7, locale2);
            }
            throw lmc.f("codeChallenge", PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE, ro6Var);
        }
        Locale locale3 = locale;
        String str13 = str6;
        String str14 = str5;
        String str15 = str4;
        String str16 = str3;
        String str17 = str2;
        String str18 = str;
        Constructor<ConsumerRequests.MagicLinks.Email.LoginOrCreateUserRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = ConsumerRequests.MagicLinks.Email.LoginOrCreateUserRequest.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, String.class, String.class, Locale.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        Constructor<ConsumerRequests.MagicLinks.Email.LoginOrCreateUserRequest> constructor = declaredConstructor;
        if (str18 == null) {
            throw lmc.f("email", "email", ro6Var);
        }
        if (str15 == null) {
            throw lmc.f("codeChallenge", PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE, ro6Var);
        }
        ConsumerRequests.MagicLinks.Email.LoginOrCreateUserRequest loginOrCreateUserRequestNewInstance = constructor.newInstance(str18, str17, str16, str15, str14, str13, locale3, Integer.valueOf(i), null);
        loginOrCreateUserRequestNewInstance.getClass();
        return loginOrCreateUserRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerRequests.MagicLinks.Email.LoginOrCreateUserRequest loginOrCreateUserRequest) {
        pp6Var.getClass();
        if (loginOrCreateUserRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("email");
        this.stringAdapter.toJson(pp6Var, loginOrCreateUserRequest.getEmail());
        pp6Var.p("login_magic_link_url");
        this.nullableStringAdapter.toJson(pp6Var, loginOrCreateUserRequest.getLoginMagicLinkUrl());
        pp6Var.p("signup_magic_link_url");
        this.nullableStringAdapter.toJson(pp6Var, loginOrCreateUserRequest.getSignupMagicLinkUrl());
        pp6Var.p(PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE);
        this.stringAdapter.toJson(pp6Var, loginOrCreateUserRequest.getCodeChallenge());
        pp6Var.p("login_template_id");
        this.nullableStringAdapter.toJson(pp6Var, loginOrCreateUserRequest.getLoginTemplateId());
        pp6Var.p("signup_template_id");
        this.nullableStringAdapter.toJson(pp6Var, loginOrCreateUserRequest.getSignupTemplateId());
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, loginOrCreateUserRequest.getLocale());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(80, "GeneratedJsonAdapter(ConsumerRequests.MagicLinks.Email.LoginOrCreateUserRequest)");
    }
}
