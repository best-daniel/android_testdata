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

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class MembershipJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 nullableMemberDataAdapter;
    private final cn6 nullableMembershipDetailsAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public MembershipJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("type", "details", "member");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "type");
        this.nullableMembershipDetailsAdapter = m18Var.a(MembershipDetails.class, fn4Var, "details");
        this.nullableMemberDataAdapter = m18Var.a(MemberData.class, fn4Var, "member");
    }

    @Override // defpackage.cn6
    public Membership fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        MembershipDetails membershipDetails = null;
        MemberData memberData = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("type", "type", ro6Var);
                }
            } else if (iK == 1) {
                membershipDetails = (MembershipDetails) this.nullableMembershipDetailsAdapter.fromJson(ro6Var);
            } else if (iK == 2) {
                memberData = (MemberData) this.nullableMemberDataAdapter.fromJson(ro6Var);
            }
        }
        ro6Var.h();
        if (str != null) {
            return new Membership(str, membershipDetails, memberData);
        }
        throw lmc.f("type", "type", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, Membership membership) {
        pp6Var.getClass();
        if (membership == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("type");
        this.stringAdapter.toJson(pp6Var, membership.getType());
        pp6Var.p("details");
        this.nullableMembershipDetailsAdapter.toJson(pp6Var, membership.getDetails());
        pp6Var.p("member");
        this.nullableMemberDataAdapter.toJson(pp6Var, membership.getMember());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(32, "GeneratedJsonAdapter(Membership)");
    }
}
