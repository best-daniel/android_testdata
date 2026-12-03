package com.stytch.sdk.consumer.network.models;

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
public final class ConsumerRequests_Passwords_ResetByEmailRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<ConsumerRequests.Passwords.ResetByEmailRequest> constructorRef;
    private final cn6 intAdapter;
    private final cn6 nullableLocaleAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public ConsumerRequests_Passwords_ResetByEmailRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a(ConstantsKt.QUERY_TOKEN, "password", "session_duration_minutes", PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER, "locale");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, ConstantsKt.QUERY_TOKEN);
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "sessionDurationMinutes");
        this.nullableLocaleAdapter = m18Var.a(Locale.class, fn4Var, "locale");
    }

    @Override // defpackage.cn6
    public ConsumerRequests.Passwords.ResetByEmailRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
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
                    throw lmc.l(ConstantsKt.QUERY_TOKEN, ConstantsKt.QUERY_TOKEN, ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("password", "password", ro6Var);
                }
            } else if (iK == 2) {
                num = (Integer) this.intAdapter.fromJson(ro6Var);
                if (num == null) {
                    throw lmc.l("sessionDurationMinutes", "session_duration_minutes", ro6Var);
                }
            } else if (iK == 3) {
                str3 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str3 == null) {
                    throw lmc.l("codeVerifier", PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER, ro6Var);
                }
            } else if (iK == 4) {
                locale = (Locale) this.nullableLocaleAdapter.fromJson(ro6Var);
                i = -17;
            }
        }
        ro6Var.h();
        if (i == -17) {
            Integer num2 = num;
            String str4 = str2;
            String str5 = str;
            if (str5 == null) {
                throw lmc.f(ConstantsKt.QUERY_TOKEN, ConstantsKt.QUERY_TOKEN, ro6Var);
            }
            if (str4 == null) {
                throw lmc.f("password", "password", ro6Var);
            }
            if (num2 == null) {
                throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
            }
            Locale locale2 = locale;
            String str6 = str3;
            int iIntValue = num2.intValue();
            if (str6 != null) {
                return new ConsumerRequests.Passwords.ResetByEmailRequest(str5, str4, iIntValue, str6, locale2);
            }
            throw lmc.f("codeVerifier", PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER, ro6Var);
        }
        Integer num3 = num;
        Locale locale3 = locale;
        String str7 = str2;
        String str8 = str3;
        String str9 = str;
        Constructor<ConsumerRequests.Passwords.ResetByEmailRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = lmc.c;
            Class cls2 = Integer.TYPE;
            declaredConstructor = ConsumerRequests.Passwords.ResetByEmailRequest.class.getDeclaredConstructor(String.class, String.class, cls2, String.class, Locale.class, cls2, cls);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        Constructor<ConsumerRequests.Passwords.ResetByEmailRequest> constructor = declaredConstructor;
        if (str9 == null) {
            throw lmc.f(ConstantsKt.QUERY_TOKEN, ConstantsKt.QUERY_TOKEN, ro6Var);
        }
        if (str7 == null) {
            throw lmc.f("password", "password", ro6Var);
        }
        if (num3 == null) {
            throw lmc.f("sessionDurationMinutes", "session_duration_minutes", ro6Var);
        }
        if (str8 == null) {
            throw lmc.f("codeVerifier", PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER, ro6Var);
        }
        ConsumerRequests.Passwords.ResetByEmailRequest resetByEmailRequestNewInstance = constructor.newInstance(str9, str7, num3, str8, locale3, Integer.valueOf(i), null);
        resetByEmailRequestNewInstance.getClass();
        return resetByEmailRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerRequests.Passwords.ResetByEmailRequest resetByEmailRequest) {
        pp6Var.getClass();
        if (resetByEmailRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p(ConstantsKt.QUERY_TOKEN);
        this.stringAdapter.toJson(pp6Var, resetByEmailRequest.getToken());
        pp6Var.p("password");
        this.stringAdapter.toJson(pp6Var, resetByEmailRequest.getPassword());
        pp6Var.p("session_duration_minutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(resetByEmailRequest.getSessionDurationMinutes()));
        pp6Var.p(PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER);
        this.stringAdapter.toJson(pp6Var, resetByEmailRequest.getCodeVerifier());
        pp6Var.p("locale");
        this.nullableLocaleAdapter.toJson(pp6Var, resetByEmailRequest.getLocale());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(68, "GeneratedJsonAdapter(ConsumerRequests.Passwords.ResetByEmailRequest)");
    }
}
