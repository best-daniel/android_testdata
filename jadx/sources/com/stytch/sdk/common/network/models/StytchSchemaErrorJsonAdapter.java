package com.stytch.sdk.common.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchSchemaErrorJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 nullableAnyAdapter;
    private final po6 options;

    public StytchSchemaErrorJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("body", "params", "query");
        this.nullableAnyAdapter = m18Var.a(Object.class, fn4.a, "body");
    }

    @Override // defpackage.cn6
    public StytchSchemaError fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Object objFromJson = null;
        Object objFromJson2 = null;
        Object objFromJson3 = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                objFromJson = this.nullableAnyAdapter.fromJson(ro6Var);
            } else if (iK == 1) {
                objFromJson2 = this.nullableAnyAdapter.fromJson(ro6Var);
            } else if (iK == 2) {
                objFromJson3 = this.nullableAnyAdapter.fromJson(ro6Var);
            }
        }
        ro6Var.h();
        return new StytchSchemaError(objFromJson, objFromJson2, objFromJson3);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, StytchSchemaError stytchSchemaError) {
        pp6Var.getClass();
        if (stytchSchemaError == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("body");
        this.nullableAnyAdapter.toJson(pp6Var, stytchSchemaError.getBody());
        pp6Var.p("params");
        this.nullableAnyAdapter.toJson(pp6Var, stytchSchemaError.getParams());
        pp6Var.p("query");
        this.nullableAnyAdapter.toJson(pp6Var, stytchSchemaError.getQuery());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(39, "GeneratedJsonAdapter(StytchSchemaError)");
    }
}
