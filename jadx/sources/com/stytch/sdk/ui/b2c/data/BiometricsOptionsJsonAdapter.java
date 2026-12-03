package com.stytch.sdk.ui.b2c.data;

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
public final class BiometricsOptionsJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private volatile Constructor<BiometricsOptions> constructorRef;
    private final po6 options;

    public BiometricsOptionsJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("showBiometricRegistrationOnLogin");
        this.booleanAdapter = m18Var.a(Boolean.TYPE, fn4.a, "showBiometricRegistrationOnLogin");
    }

    @Override // defpackage.cn6
    public BiometricsOptions fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        Boolean bool = Boolean.FALSE;
        ro6Var.c();
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                bool = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                if (bool == null) {
                    throw lmc.l("showBiometricRegistrationOnLogin", "showBiometricRegistrationOnLogin", ro6Var);
                }
                i = -2;
            } else {
                continue;
            }
        }
        ro6Var.h();
        if (i == -2) {
            return new BiometricsOptions(bool.booleanValue());
        }
        Constructor<BiometricsOptions> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = BiometricsOptions.class.getDeclaredConstructor(Boolean.TYPE, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        BiometricsOptions biometricsOptionsNewInstance = declaredConstructor.newInstance(bool, Integer.valueOf(i), null);
        biometricsOptionsNewInstance.getClass();
        return biometricsOptionsNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, BiometricsOptions biometricsOptions) {
        pp6Var.getClass();
        if (biometricsOptions == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("showBiometricRegistrationOnLogin");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(biometricsOptions.getShowBiometricRegistrationOnLogin()));
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(39, "GeneratedJsonAdapter(BiometricsOptions)");
    }
}
