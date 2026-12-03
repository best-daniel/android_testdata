package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class awb implements wwb {
    public final boolean a;

    public awb(boolean z) {
        this.a = z;
    }

    @Override // defpackage.wwb
    public final String a() {
        return "onboarding_consents";
    }

    @Override // defpackage.wwb
    public final Map b() {
        return jq7.g(new lr8("terms", new dp6(true)), new lr8("privacy", new dp6(true)), new lr8("marketing", new dp6(this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof awb) && this.a == ((awb) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return ih1.j("OnboardingConsents(marketing=", ")", this.a);
    }
}
