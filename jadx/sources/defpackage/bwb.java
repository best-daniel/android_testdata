package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bwb implements wwb {
    public final mk8 a;

    public bwb(mk8 mk8Var) {
        mk8Var.getClass();
        this.a = mk8Var;
    }

    @Override // defpackage.wwb
    public final String a() {
        return "onboarding_region_check";
    }

    @Override // defpackage.wwb
    public final Map b() {
        mk8 mk8Var = this.a;
        return jq7.g(new lr8("latitude", new gp6(mk8Var.a)), new lr8("longitude", new gp6(mk8Var.b)), new lr8("region_name", new ip6(mk8Var.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bwb) && rg6.d(this.a, ((bwb) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OnboardingRegionCheck(report=" + this.a + ")";
    }
}
