package com.stytch.sdk.ui.b2c.data;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fmc;
import defpackage.fn4;
import defpackage.idf;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class OTPOptionsJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<OTPOptions> constructorRef;
    private final cn6 intAdapter;
    private final cn6 listOfOTPMethodsAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public OTPOptionsJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("methods", "expirationMinutes", "loginTemplateId", "signupTemplateId");
        fmc fmcVarI = idf.i(List.class, OTPMethods.class);
        fn4 fn4Var = fn4.a;
        this.listOfOTPMethodsAdapter = m18Var.a(fmcVarI, fn4Var, "methods");
        this.intAdapter = m18Var.a(Integer.TYPE, fn4Var, "expirationMinutes");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "loginTemplateId");
    }

    @Override // defpackage.cn6
    public OTPOptions fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = 0;
        List list = null;
        String str = null;
        String str2 = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                list = (List) this.listOfOTPMethodsAdapter.fromJson(ro6Var);
                if (list == null) {
                    throw lmc.l("methods", "methods", ro6Var);
                }
                i &= -2;
            } else if (iK == 1) {
                num = (Integer) this.intAdapter.fromJson(ro6Var);
                if (num == null) {
                    throw lmc.l("expirationMinutes", "expirationMinutes", ro6Var);
                }
                i &= -3;
            } else if (iK == 2) {
                str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -5;
            } else if (iK == 3) {
                str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -9;
            }
        }
        ro6Var.h();
        if (i == -16) {
            list.getClass();
            return new OTPOptions(list, num.intValue(), str, str2);
        }
        Constructor<OTPOptions> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = lmc.c;
            Class cls2 = Integer.TYPE;
            declaredConstructor = OTPOptions.class.getDeclaredConstructor(List.class, cls2, String.class, String.class, cls2, cls);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        OTPOptions oTPOptionsNewInstance = declaredConstructor.newInstance(list, num, str, str2, Integer.valueOf(i), null);
        oTPOptionsNewInstance.getClass();
        return oTPOptionsNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, OTPOptions oTPOptions) {
        pp6Var.getClass();
        if (oTPOptions == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("methods");
        this.listOfOTPMethodsAdapter.toJson(pp6Var, oTPOptions.getMethods());
        pp6Var.p("expirationMinutes");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(oTPOptions.getExpirationMinutes()));
        pp6Var.p("loginTemplateId");
        this.nullableStringAdapter.toJson(pp6Var, oTPOptions.getLoginTemplateId());
        pp6Var.p("signupTemplateId");
        this.nullableStringAdapter.toJson(pp6Var, oTPOptions.getSignupTemplateId());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(32, "GeneratedJsonAdapter(OTPOptions)");
    }
}
