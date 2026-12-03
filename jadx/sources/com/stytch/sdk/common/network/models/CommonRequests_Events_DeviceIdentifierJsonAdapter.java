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
public final class CommonRequests_Events_DeviceIdentifierJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<CommonRequests.Events.DeviceIdentifier> constructorRef;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public CommonRequests_Events_DeviceIdentifierJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("model", "screen_size");
        this.nullableStringAdapter = m18Var.a(String.class, fn4.a, "model");
    }

    @Override // defpackage.cn6
    public CommonRequests.Events.DeviceIdentifier fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -2;
            } else if (iK == 1) {
                str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -3;
            }
        }
        ro6Var.h();
        if (i == -4) {
            return new CommonRequests.Events.DeviceIdentifier(str, str2);
        }
        Constructor<CommonRequests.Events.DeviceIdentifier> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = CommonRequests.Events.DeviceIdentifier.class.getDeclaredConstructor(String.class, String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        CommonRequests.Events.DeviceIdentifier deviceIdentifierNewInstance = declaredConstructor.newInstance(str, str2, Integer.valueOf(i), null);
        deviceIdentifierNewInstance.getClass();
        return deviceIdentifierNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, CommonRequests.Events.DeviceIdentifier deviceIdentifier) {
        pp6Var.getClass();
        if (deviceIdentifier == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("model");
        this.nullableStringAdapter.toJson(pp6Var, deviceIdentifier.getModel());
        pp6Var.p("screen_size");
        this.nullableStringAdapter.toJson(pp6Var, deviceIdentifier.getScreenSize());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(60, "GeneratedJsonAdapter(CommonRequests.Events.DeviceIdentifier)");
    }
}
