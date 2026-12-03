package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.common.ConstantsKt;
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
public final class B2BRequests_Passwords_ResetByEmailRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BRequests.Passwords.ResetByEmailRequest> constructorRef;
    private final cn6 intAdapter;
    private final cn6 nullableLocaleAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public B2BRequests_Passwords_ResetByEmailRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("password_reset_token", "password", "session_duration_minutes", PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER, ConstantsKt.PREFERENCES_NAME_IST, "locale");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "passwordResetToken");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "sessionDurationMinutes");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "intermediateSessionToken");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
    }

    @Override // defpackage.cn6
    public B2BRequests.Passwords.ResetByEmailRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        int i = -1;
        String str = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
        String str4 = null;
        Locale locale = null;
        while (ro6Var.l()) {
            String str5 = str;
            switch (ro6Var.K(this.options)) {
                case -1:
                    ro6Var.c0();
                    ro6Var.f0();
                    break;
                case 0:
                    str = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str == null) {
                        throw lmc.l("passwordResetToken", "password_reset_token", ro6Var);
                    }
                    continue;
                    break;
                case 1:
                    str2 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str2 == null) {
                        throw lmc.l("password", "password", ro6Var);
                    }
                    break;
                case 2:
                    num = (Integer) this.intAdapter.fromJson(ro6Var);
                    if (num == null) {
                        throw lmc.l("sessionDurationMinutes", "session_duration_minutes", ro6Var);
                    }
                    break;
                case 3:
                    str3 = (String) this.stringAdapter.fromJson(ro6Var);
                    if (str3 == null) {
                        throw lmc.l("codeVerifier", PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER, ro6Var);
                    }
                    break;
                case 4:
                    str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                    i &= -17;
                    break;
                case 5:
                    locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                    i &= -33;
                    break;
            }
            str = str5;
        }
        String str6 = str;
        ro6Var.h();
        if (i == -49) {
            if (str6 == null) {
                throw lmc.f("passwordResetToken", "password_reset_token", ro6Var);
            }
            if (str2 == null) {
                throw lmc.f("password", "password", ro6Var);
            }
            if (num == null) {
                throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
            }
            Locale locale2 = locale;
            String str7 = str4;
            String str8 = str3;
            int iIntValue = num.intValue();
            if (str8 != null) {
                return new B2BRequests.Passwords.ResetByEmailRequest(str6, str2, iIntValue, str8, str7, locale2);
            }
            throw lmc.f("codeVerifier", PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER, ro6Var);
        }
        Locale locale3 = locale;
        String str9 = str4;
        String str10 = str3;
        Constructor<B2BRequests.Passwords.ResetByEmailRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = lmc.c;
            Class cls2 = Integer.TYPE;
            declaredConstructor = B2BRequests.Passwords.ResetByEmailRequest.class.getDeclaredConstructor(String.class, String.class, cls2, String.class, String.class, Locale.class, cls2, cls);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        Constructor<B2BRequests.Passwords.ResetByEmailRequest> constructor = declaredConstructor;
        if (str6 == null) {
            throw lmc.f("passwordResetToken", "password_reset_token", ro6Var);
        }
        if (str2 == null) {
            throw lmc.f("password", "password", ro6Var);
        }
        if (num == null) {
            throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
        }
        if (str10 == null) {
            throw lmc.f("codeVerifier", PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER, ro6Var);
        }
        B2BRequests.Passwords.ResetByEmailRequest resetByEmailRequestNewInstance = constructor.newInstance(str6, str2, num, str10, str9, locale3, Integer.valueOf(i), null);
        resetByEmailRequestNewInstance.getClass();
        return resetByEmailRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BRequests.Passwords.ResetByEmailRequest resetByEmailRequest) {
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
        pp6Var.p("session_duration_minutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(resetByEmailRequest.getSessionDurationMinutes()));
        pp6Var.p(PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER);
        this.stringAdapter.toJson(pp6Var, resetByEmailRequest.getCodeVerifier());
        pp6Var.p(ConstantsKt.PREFERENCES_NAME_IST);
        this.nullableStringAdapter.toJson(pp6Var, resetByEmailRequest.getIntermediateSessionToken());
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, resetByEmailRequest.getLocale());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(63, "GeneratedJsonAdapter(B2BRequests.Passwords.ResetByEmailRequest)");
    }
}
