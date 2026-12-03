package com.stytch.sdk.common;

import defpackage.fq6;
import defpackage.ma5;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchLazyDelegate<T> {
    public static final int $stable = 8;
    private final ma5 assertInitialized;
    private final ma5 initializer;
    private T value;

    public StytchLazyDelegate(ma5 ma5Var, ma5 ma5Var2) {
        ma5Var.getClass();
        ma5Var2.getClass();
        this.assertInitialized = ma5Var;
        this.initializer = ma5Var2;
    }

    public T getValue(Object obj, fq6 fq6Var) {
        fq6Var.getClass();
        this.assertInitialized.invoke();
        T t = this.value;
        if (t == null) {
            t = (T) this.initializer.invoke();
            this.value = t;
        }
        t.getClass();
        return t;
    }
}
