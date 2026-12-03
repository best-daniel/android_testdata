package com.stytch.sdk.b2b.network.models;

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
public final class B2BSCIMGetConnectionGroupsResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<B2BSCIMGetConnectionGroupsResponseData> constructorRef;
    private final cn6 listOfSCIMGroupAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public B2BSCIMGetConnectionGroupsResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("scim_groups", "next_cursor");
        fmc fmcVarI = idf.i(List.class, SCIMGroup.class);
        fn4 fn4Var = fn4.a;
        this.listOfSCIMGroupAdapter = m18Var.a(fmcVarI, fn4Var, "scimGroups");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "nextCursor");
    }

    @Override // defpackage.cn6
    public B2BSCIMGetConnectionGroupsResponseData fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        List list = null;
        String str = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                list = (List) this.listOfSCIMGroupAdapter.fromJson(ro6Var);
                if (list == null) {
                    throw lmc.l("scimGroups", "scim_groups", ro6Var);
                }
            } else if (iK == 1) {
                str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i = -3;
            }
        }
        ro6Var.h();
        if (i == -3) {
            if (list != null) {
                return new B2BSCIMGetConnectionGroupsResponseData(list, str);
            }
            throw lmc.f("scimGroups", "scim_groups", ro6Var);
        }
        Constructor<B2BSCIMGetConnectionGroupsResponseData> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = B2BSCIMGetConnectionGroupsResponseData.class.getDeclaredConstructor(List.class, String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (list == null) {
            throw lmc.f("scimGroups", "scim_groups", ro6Var);
        }
        B2BSCIMGetConnectionGroupsResponseData b2BSCIMGetConnectionGroupsResponseDataNewInstance = declaredConstructor.newInstance(list, str, Integer.valueOf(i), null);
        b2BSCIMGetConnectionGroupsResponseDataNewInstance.getClass();
        return b2BSCIMGetConnectionGroupsResponseDataNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, B2BSCIMGetConnectionGroupsResponseData b2BSCIMGetConnectionGroupsResponseData) {
        pp6Var.getClass();
        if (b2BSCIMGetConnectionGroupsResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("scim_groups");
        this.listOfSCIMGroupAdapter.toJson(pp6Var, b2BSCIMGetConnectionGroupsResponseData.getScimGroups());
        pp6Var.p("next_cursor");
        this.nullableStringAdapter.toJson(pp6Var, b2BSCIMGetConnectionGroupsResponseData.getNextCursor());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(60, "GeneratedJsonAdapter(B2BSCIMGetConnectionGroupsResponseData)");
    }
}
