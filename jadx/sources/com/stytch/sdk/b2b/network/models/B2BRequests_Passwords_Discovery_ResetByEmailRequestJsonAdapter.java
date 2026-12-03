package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.common.ConstantsKt;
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
public final class B2BRequests_Passwords_Discovery_ResetByEmailRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.Passwords.Discovery.ResetByEmailRequest> constructorRef;
    private final cn6 nullableLocaleAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_Passwords_Discovery_ResetByEmailRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("password_reset_token", "password", "pkce_code_verifier", ConstantsKt.PREFERENCES_NAME_IST, "locale");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "passwordResetToken");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "codeVerifier");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
    }

    @Override // defpackage.cn6
    public B2BRequests.Passwords.Discovery.ResetByEmailRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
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
                    throw lmc.l("passwordResetToken", "password_reset_token", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("password", "password", ro6Var);
                }
            } else if (iK == 2) {
                str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
            } else if (iK == 3) {
                str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
            } else if (iK == 4) {
                locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                i = -17;
            }
        }
        ro6Var.h();
        if (i == -17) {
            Locale locale2 = locale;
            String str5 = str4;
            String str6 = str3;
            String str7 = str2;
            String str8 = str;
            if (str8 == null) {
                throw lmc.f("passwordResetToken", "password_reset_token", ro6Var);
            }
            if (str7 != null) {
                return new B2BRequests.Passwords.Discovery.ResetByEmailRequest(str8, str7, str6, str5, locale2);
            }
            throw lmc.f("password", "password", ro6Var);
        }
        Locale locale3 = locale;
        String str9 = str4;
        String str10 = str3;
        String str11 = str2;
        String str12 = str;
        Constructor<B2BRequests.Passwords.Discovery.ResetByEmailRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BRequests.Passwords.Discovery.ResetByEmailRequest.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, Locale.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str12 == null) {
            throw lmc.f("passwordResetToken", "password_reset_token", ro6Var);
        }
        if (str11 == null) {
            throw lmc.f("password", "password", ro6Var);
        }
        B2BRequests.Passwords.Discovery.ResetByEmailRequest resetByEmailRequestNewInstance = declaredConstructor.newInstance(str12, str11, str10, str9, locale3, Integer.valueOf(i), null);
        resetByEmailRequestNewInstance.getClass();
        return resetByEmailRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.Passwords.Discovery.ResetByEmailRequest resetByEmailRequest) {
        pp6Var.getClass();
        if (resetByEmailRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("password_reset_token");
        this.stringAdapter.toJson(pp6Var, resetByEmailRequest.getPasswordResetToken());
        pp6Var.p("password");
        this.stringAdapter.toJson(pp6Var, resetByEmailRequest.getPassword());
        pp6Var.p("pkce_code_verifier");
        this.nullableStringAdapter.toJson(pp6Var, resetByEmailRequest.getCodeVerifier());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_IST);
        this.nullableStringAdapter.toJson(pp6Var, resetByEmailRequest.getIntermediateSessionToken());
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, resetByEmailRequest.getLocale());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(73, "GeneratedJsonAdapter(B2BRequests.Passwords.Discovery.ResetByEmailRequest)");
    }
}
