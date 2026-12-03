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
public final class ConsumerRequests_Passwords_ResetByEmailStartRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<ConsumerRequests.Passwords.ResetByEmailStartRequest> constructorRef;
    private final cn6 nullableIntAdapter;
    private final cn6 nullableLocaleAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public ConsumerRequests_Passwords_ResetByEmailStartRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("email", PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE, "login_redirect_url", "login_expiration_minutes", "reset_password_redirect_url", "reset_password_expiration_minutes", "reset_password_template_id", "locale");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "email");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "loginRedirectUrl");
        this.nullableIntAdapter = m18Var.a(Integer.class, fn4Var, "loginExpirationMinutes");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
    }

    @Override // defpackage.cn6
    public ConsumerRequests.Passwords.ResetByEmailStartRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        int i = -1;
        String str = null;
        String str2 = null;
        String str3 = null;
        Integer num = null;
        String str4 = null;
        Integer num2 = null;
        String str5 = null;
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
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("codeChallenge", PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE, ro6Var);
                    }
                    break;
                    break;
                case 2:
                    str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    break;
                case 3:
                    num = (Integer) this.nullableIntAdapter.fromJson(ro6Var);
                    break;
                case 4:
                    str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    break;
                case 5:
                    num2 = (Integer) this.nullableIntAdapter.fromJson(ro6Var);
                    break;
                case 6:
                    str5 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    break;
                case 7:
                    locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                    i = -129;
                    break;
            }
        }
        ro6Var.h();
        if (i == -129) {
            Locale locale2 = locale;
            String str6 = str5;
            Integer num3 = num2;
            String str7 = str4;
            Integer num4 = num;
            String str8 = str3;
            String str9 = str2;
            String str10 = str;
            if (str10 == null) {
                throw lmc.f("email", "email", ro6Var);
            }
            if (str9 != null) {
                return new ConsumerRequests.Passwords.ResetByEmailStartRequest(str10, str9, str8, num4, str7, num3, str6, locale2);
            }
            throw lmc.f("codeChallenge", PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE, ro6Var);
        }
        Locale locale3 = locale;
        String str11 = str5;
        Integer num5 = num2;
        String str12 = str4;
        Integer num6 = num;
        String str13 = str3;
        String str14 = str2;
        String str15 = str;
        Constructor<ConsumerRequests.Passwords.ResetByEmailStartRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = ConsumerRequests.Passwords.ResetByEmailStartRequest.class.getDeclaredConstructor(String.class, String.class, String.class, Integer.class, String.class, Integer.class, String.class, Locale.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str15 == null) {
            throw lmc.f("email", "email", ro6Var);
        }
        if (str14 == null) {
            throw lmc.f("codeChallenge", PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE, ro6Var);
        }
        ConsumerRequests.Passwords.ResetByEmailStartRequest resetByEmailStartRequestNewInstance = declaredConstructor.newInstance(str15, str14, str13, num6, str12, num5, str11, locale3, Integer.valueOf(i), null);
        resetByEmailStartRequestNewInstance.getClass();
        return resetByEmailStartRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerRequests.Passwords.ResetByEmailStartRequest resetByEmailStartRequest) {
        pp6Var.getClass();
        if (resetByEmailStartRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("email");
        this.stringAdapter.toJson(pp6Var, resetByEmailStartRequest.getEmail());
        pp6Var.p(PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE);
        this.stringAdapter.toJson(pp6Var, resetByEmailStartRequest.getCodeChallenge());
        pp6Var.p("login_redirect_url");
        this.nullableStringAdapter.toJson(pp6Var, resetByEmailStartRequest.getLoginRedirectUrl());
        pp6Var.p("login_expiration_minutes");
        this.nullableIntAdapter.toJson(pp6Var, resetByEmailStartRequest.getLoginExpirationMinutes());
        pp6Var.p("reset_password_redirect_url");
        this.nullableStringAdapter.toJson(pp6Var, resetByEmailStartRequest.getResetPasswordRedirectUrl());
        pp6Var.p("reset_password_expiration_minutes");
        this.nullableIntAdapter.toJson(pp6Var, resetByEmailStartRequest.getResetPasswordExpirationMinutes());
        pp6Var.p("reset_password_template_id");
        this.nullableStringAdapter.toJson(pp6Var, resetByEmailStartRequest.getResetPasswordTemplateId());
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, resetByEmailStartRequest.getLocale());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(73, "GeneratedJsonAdapter(ConsumerRequests.Passwords.ResetByEmailStartRequest)");
    }
}
