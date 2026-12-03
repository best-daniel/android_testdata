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
public final class CaptchaSettingsJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private volatile Constructor<CaptchaSettings> constructorRef;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public CaptchaSettingsJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("enabled", "siteKey");
        Class cls = Boolean.TYPE;
        fn4 fn4Var = fn4.a;
        this.booleanAdapter = m18Var.a(cls, fn4Var, "enabled");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "siteKey");
    }

    @Override // defpackage.cn6
    public CaptchaSettings fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        Boolean bool = Boolean.FALSE;
        ro6Var.c();
        String str = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                bool = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                if (bool == null) {
                    throw lmc.l("enabled", "enabled", ro6Var);
                }
                i &= -2;
            } else if (iK == 1) {
                str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -3;
            }
        }
        ro6Var.h();
        if (i == -4) {
            return new CaptchaSettings(bool.booleanValue(), str);
        }
        Constructor<CaptchaSettings> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = CaptchaSettings.class.getDeclaredConstructor(Boolean.TYPE, String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        CaptchaSettings captchaSettingsNewInstance = declaredConstructor.newInstance(bool, str, Integer.valueOf(i), null);
        captchaSettingsNewInstance.getClass();
        return captchaSettingsNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, CaptchaSettings captchaSettings) {
        pp6Var.getClass();
        if (captchaSettings == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("enabled");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(captchaSettings.getEnabled()));
        pp6Var.p("siteKey");
        this.nullableStringAdapter.toJson(pp6Var, captchaSettings.getSiteKey());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(37, "GeneratedJsonAdapter(CaptchaSettings)");
    }
}
