package com.stytch.sdk.b2b.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.idf;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PrimaryRequiredJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 nullableListOfAllowedAuthMethodsAdapter;
    private final po6 options;

    public PrimaryRequiredJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("allowed_auth_methods");
        this.nullableListOfAllowedAuthMethodsAdapter = m18Var.a(idf.i(List.class, AllowedAuthMethods.class), fn4.a, "allowedAuthMethods");
    }

    @Override // defpackage.cn6
    public PrimaryRequired fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        List list = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                list = (List) this.nullableListOfAllowedAuthMethodsAdapter.fromJson(ro6Var);
            }
        }
        ro6Var.h();
        return new PrimaryRequired(list);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, PrimaryRequired primaryRequired) {
        pp6Var.getClass();
        if (primaryRequired == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("allowed_auth_methods");
        this.nullableListOfAllowedAuthMethodsAdapter.toJson(pp6Var, primaryRequired.getAllowedAuthMethods());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(37, "GeneratedJsonAdapter(PrimaryRequired)");
    }
}
