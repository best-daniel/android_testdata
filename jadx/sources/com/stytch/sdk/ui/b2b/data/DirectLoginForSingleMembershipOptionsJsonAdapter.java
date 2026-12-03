package com.stytch.sdk.ui.b2b.data;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class DirectLoginForSingleMembershipOptionsJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private final po6 options;

    public DirectLoginForSingleMembershipOptionsJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("status", "ignoreInvites", "ignoreJitProvisioning");
        this.booleanAdapter = m18Var.a(Boolean.TYPE, fn4.a, "status");
    }

    @Override // defpackage.cn6
    public DirectLoginForSingleMembershipOptions fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Boolean bool = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                bool = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                if (bool == null) {
                    throw lmc.l("status", "status", ro6Var);
                }
            } else if (iK == 1) {
                bool2 = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                if (bool2 == null) {
                    throw lmc.l("ignoreInvites", "ignoreInvites", ro6Var);
                }
            } else if (iK == 2 && (bool3 = (Boolean) this.booleanAdapter.fromJson(ro6Var)) == null) {
                throw lmc.l("ignoreJitProvisioning", "ignoreJitProvisioning", ro6Var);
            }
        }
        ro6Var.h();
        if (bool == null) {
            throw lmc.f("status", "status", ro6Var);
        }
        boolean zBooleanValue = bool.booleanValue();
        if (bool2 == null) {
            throw lmc.f("ignoreInvites", "ignoreInvites", ro6Var);
        }
        boolean zBooleanValue2 = bool2.booleanValue();
        if (bool3 != null) {
            return new DirectLoginForSingleMembershipOptions(zBooleanValue, zBooleanValue2, bool3.booleanValue());
        }
        throw lmc.f("ignoreJitProvisioning", "ignoreJitProvisioning", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptions) {
        pp6Var.getClass();
        if (directLoginForSingleMembershipOptions == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("status");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(directLoginForSingleMembershipOptions.getStatus()));
        pp6Var.p("ignoreInvites");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(directLoginForSingleMembershipOptions.getIgnoreInvites()));
        pp6Var.p("ignoreJitProvisioning");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(directLoginForSingleMembershipOptions.getIgnoreJitProvisioning()));
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(59, "GeneratedJsonAdapter(DirectLoginForSingleMembershipOptions)");
    }
}
