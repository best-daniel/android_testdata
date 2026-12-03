package com.stytch.sdk.ui.b2b.data;

import defpackage.ch0;
import defpackage.cn6;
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
public final class B2BOAuthOptionsJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BOAuthOptions> constructorRef;
    private final cn6 listOfB2BOAuthProviderConfigAdapter;
    private final po6 options;

    public B2BOAuthOptionsJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("providers");
        this.listOfB2BOAuthProviderConfigAdapter = m18Var.a(idf.i(List.class, B2BOAuthProviderConfig.class), fn4.a, "providers");
    }

    @Override // defpackage.cn6
    public B2BOAuthOptions fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        List list = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                list = (List) this.listOfB2BOAuthProviderConfigAdapter.fromJson(ro6Var);
                if (list == null) {
                    throw lmc.l("providers", "providers", ro6Var);
                }
                i = -2;
            } else {
                continue;
            }
        }
        ro6Var.h();
        if (i == -2) {
            list.getClass();
            return new B2BOAuthOptions(list);
        }
        Constructor<B2BOAuthOptions> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BOAuthOptions.class.getDeclaredConstructor(List.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        B2BOAuthOptions b2BOAuthOptionsNewInstance = declaredConstructor.newInstance(list, Integer.valueOf(i), null);
        b2BOAuthOptionsNewInstance.getClass();
        return b2BOAuthOptionsNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BOAuthOptions b2BOAuthOptions) {
        pp6Var.getClass();
        if (b2BOAuthOptions == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("providers");
        this.listOfB2BOAuthProviderConfigAdapter.toJson(pp6Var, b2BOAuthOptions.getProviders());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(37, "GeneratedJsonAdapter(B2BOAuthOptions)");
    }
}
