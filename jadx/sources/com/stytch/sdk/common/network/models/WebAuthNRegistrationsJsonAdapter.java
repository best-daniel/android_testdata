package com.stytch.sdk.common.network.models;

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
public final class WebAuthNRegistrationsJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private volatile Constructor<WebAuthNRegistrations> constructorRef;
    private final cn6 nullableStringAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public WebAuthNRegistrationsJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("domain", "userAgent", "verified", "webauthn_registration_id", "name");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "domain");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "userAgent");
        this.booleanAdapter = m18Var.a(Boolean.TYPE, fn4Var, "verified");
    }

    @Override // defpackage.cn6
    public WebAuthNRegistrations fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        Boolean bool = null;
        String str3 = null;
        String str4 = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("domain", "domain", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -3;
            } else if (iK == 2) {
                bool = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                if (bool == null) {
                    throw lmc.l("verified", "verified", ro6Var);
                }
            } else if (iK == 3) {
                str3 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str3 == null) {
                    throw lmc.l("id", "webauthn_registration_id", ro6Var);
                }
            } else if (iK == 4) {
                str4 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -17;
            }
        }
        ro6Var.h();
        if (i == -19) {
            Boolean bool2 = bool;
            String str5 = str2;
            String str6 = str;
            if (str6 == null) {
                throw lmc.f("domain", "domain", ro6Var);
            }
            if (bool2 == null) {
                throw lmc.f("verified", "verified", ro6Var);
            }
            String str7 = str4;
            String str8 = str3;
            boolean zBooleanValue = bool2.booleanValue();
            if (str8 != null) {
                return new WebAuthNRegistrations(str6, str5, zBooleanValue, str8, str7);
            }
            throw lmc.f("id", "webauthn_registration_id", ro6Var);
        }
        Boolean bool3 = bool;
        String str9 = str4;
        String str10 = str2;
        String str11 = str3;
        String str12 = str;
        Constructor<WebAuthNRegistrations> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = WebAuthNRegistrations.class.getDeclaredConstructor(String.class, String.class, Boolean.TYPE, String.class, String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        Constructor<WebAuthNRegistrations> constructor = declaredConstructor;
        if (str12 == null) {
            throw lmc.f("domain", "domain", ro6Var);
        }
        if (bool3 == null) {
            throw lmc.f("verified", "verified", ro6Var);
        }
        if (str11 == null) {
            throw lmc.f("id", "webauthn_registration_id", ro6Var);
        }
        WebAuthNRegistrations webAuthNRegistrationsNewInstance = constructor.newInstance(str12, str10, bool3, str11, str9, Integer.valueOf(i), null);
        webAuthNRegistrationsNewInstance.getClass();
        return webAuthNRegistrationsNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, WebAuthNRegistrations webAuthNRegistrations) {
        pp6Var.getClass();
        if (webAuthNRegistrations == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("domain");
        this.stringAdapter.toJson(pp6Var, webAuthNRegistrations.getDomain());
        pp6Var.p("userAgent");
        this.nullableStringAdapter.toJson(pp6Var, webAuthNRegistrations.getUserAgent());
        pp6Var.p("verified");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(webAuthNRegistrations.getVerified()));
        pp6Var.p("webauthn_registration_id");
        this.stringAdapter.toJson(pp6Var, webAuthNRegistrations.getId());
        pp6Var.p("name");
        this.nullableStringAdapter.toJson(pp6Var, webAuthNRegistrations.getName());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(43, "GeneratedJsonAdapter(WebAuthNRegistrations)");
    }
}
