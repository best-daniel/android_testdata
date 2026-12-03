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
public final class NameDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public NameDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("first_name", "last_name", "middle_name");
        this.nullableStringAdapter = m18Var.a(String.class, fn4.a, "firstName");
    }

    @Override // defpackage.cn6
    public NameData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.nullableStringAdapter.fromJson(ro6Var);
            } else if (iK == 1) {
                str2 = (String) this.nullableStringAdapter.fromJson(ro6Var);
            } else if (iK == 2) {
                str3 = (String) this.nullableStringAdapter.fromJson(ro6Var);
            }
        }
        ro6Var.h();
        return new NameData(str, str2, str3);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, NameData nameData) {
        pp6Var.getClass();
        if (nameData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("first_name");
        this.nullableStringAdapter.toJson(pp6Var, nameData.getFirstName());
        pp6Var.p("last_name");
        this.nullableStringAdapter.toJson(pp6Var, nameData.getLastName());
        pp6Var.p("middle_name");
        this.nullableStringAdapter.toJson(pp6Var, nameData.getMiddleName());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(30, "GeneratedJsonAdapter(NameData)");
    }
}
