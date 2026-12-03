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
public final class DiscoveredOrganizationJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private final cn6 booleanAdapter;
    private final cn6 membershipAdapter;
    private final cn6 nullableMFARequiredAdapter;
    private final cn6 nullablePrimaryRequiredAdapter;
    private final po6 options;
    private final cn6 organizationDataAdapter;

    public DiscoveredOrganizationJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("organization", "membership", "member_authenticated", "primary_required", "mfa_required");
        fn4 fn4Var = fn4.a;
        this.organizationDataAdapter = m18Var.a(OrganizationData.class, fn4Var, "organization");
        this.membershipAdapter = m18Var.a(Membership.class, fn4Var, "membership");
        this.booleanAdapter = m18Var.a(Boolean.TYPE, fn4Var, "memberAuthenticated");
        this.nullablePrimaryRequiredAdapter = m18Var.a(PrimaryRequired.class, fn4Var, "primaryRequired");
        this.nullableMFARequiredAdapter = m18Var.a(MFARequired.class, fn4Var, "mfaRequired");
    }

    @Override // defpackage.cn6
    public DiscoveredOrganization fromJson(ro6 ro6Var) {
        ro6Var.getClass();
        ro6Var.c();
        Boolean bool = null;
        OrganizationData organizationData = null;
        Membership membership = null;
        PrimaryRequired primaryRequired = null;
        MFARequired mFARequired = null;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                organizationData = (OrganizationData) this.organizationDataAdapter.fromJson(ro6Var);
                if (organizationData == null) {
                    throw lmc.l("organization", "organization", ro6Var);
                }
            } else if (iK == 1) {
                membership = (Membership) this.membershipAdapter.fromJson(ro6Var);
                if (membership == null) {
                    throw lmc.l("membership", "membership", ro6Var);
                }
            } else if (iK == 2) {
                bool = (Boolean) this.booleanAdapter.fromJson(ro6Var);
                if (bool == null) {
                    throw lmc.l("memberAuthenticated", "member_authenticated", ro6Var);
                }
            } else if (iK == 3) {
                primaryRequired = (PrimaryRequired) this.nullablePrimaryRequiredAdapter.fromJson(ro6Var);
            } else if (iK == 4) {
                mFARequired = (MFARequired) this.nullableMFARequiredAdapter.fromJson(ro6Var);
            }
        }
        ro6Var.h();
        if (organizationData == null) {
            throw lmc.f("organization", "organization", ro6Var);
        }
        if (membership == null) {
            throw lmc.f("membership", "membership", ro6Var);
        }
        if (bool != null) {
            return new DiscoveredOrganization(organizationData, membership, bool.booleanValue(), primaryRequired, mFARequired);
        }
        throw lmc.f("memberAuthenticated", "member_authenticated", ro6Var);
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, DiscoveredOrganization discoveredOrganization) {
        pp6Var.getClass();
        if (discoveredOrganization == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("organization");
        this.organizationDataAdapter.toJson(pp6Var, discoveredOrganization.getOrganization());
        pp6Var.p("membership");
        this.membershipAdapter.toJson(pp6Var, discoveredOrganization.getMembership());
        pp6Var.p("member_authenticated");
        this.booleanAdapter.toJson(pp6Var, Boolean.valueOf(discoveredOrganization.getMemberAuthenticated()));
        pp6Var.p("primary_required");
        this.nullablePrimaryRequiredAdapter.toJson(pp6Var, discoveredOrganization.getPrimaryRequired());
        pp6Var.p("mfa_required");
        this.nullableMFARequiredAdapter.toJson(pp6Var, discoveredOrganization.getMfaRequired());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(44, "GeneratedJsonAdapter(DiscoveredOrganization)");
    }
}
