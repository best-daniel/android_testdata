package com.stytch.sdk.b2b.network.models;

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
public final class MFARequiredJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<MFARequired> constructorRef;
    private final cn6 nullableMemberOptionsAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public MFARequiredJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("member_options", "secondary_auth_initiated");
        fn4 fn4Var = fn4.a;
        this.nullableMemberOptionsAdapter = m18Var.a(MemberOptions.class, fn4Var, "memberOptions");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "secondaryAuthInitiated");
    }

    @Override // defpackage.cn6
    public MFARequired fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        MemberOptions memberOptions = null;
        String str = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                memberOptions = (MemberOptions) this.nullableMemberOptionsAdapter.fromJson(ro6Var);
                i &= -2;
            } else if (iK == 1) {
                str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i &= -3;
            }
        }
        ro6Var.h();
        if (i == -4) {
            return new MFARequired(memberOptions, str);
        }
        Constructor<MFARequired> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = MFARequired.class.getDeclaredConstructor(MemberOptions.class, String.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        MFARequired mFARequiredNewInstance = declaredConstructor.newInstance(memberOptions, str, Integer.valueOf(i), null);
        mFARequiredNewInstance.getClass();
        return mFARequiredNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, MFARequired mFARequired) {
        pp6Var.getClass();
        if (mFARequired == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("member_options");
        this.nullableMemberOptionsAdapter.toJson(pp6Var, mFARequired.getMemberOptions());
        pp6Var.p("secondary_auth_initiated");
        this.nullableStringAdapter.toJson(pp6Var, mFARequired.getSecondaryAuthInitiated());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(33, "GeneratedJsonAdapter(MFARequired)");
    }
}
