package com.stytch.sdk.common.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class NoResponseDataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final po6 options;

    public NoResponseDataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a(new String[0]);
    }

    @Override // defpackage.cn6
    public NoResponseData fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        while (ro6Var.l()) {
            if (ro6Var.K(this.options) == -1) {
                ro6Var.c0();
                ro6Var.f0();
            }
        }
        ro6Var.h();
        return new NoResponseData();
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, NoResponseData noResponseData) {
        pp6Var.getClass();
        if (noResponseData == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
        } else {
            pp6Var.c();
            pp6Var.i();
        }
    }

    public String toString() {
        return ch0.g(36, "GeneratedJsonAdapter(NoResponseData)");
    }
}
