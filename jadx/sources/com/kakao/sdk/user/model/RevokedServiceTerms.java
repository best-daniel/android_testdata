package com.kakao.sdk.user.model;

import defpackage.kva;
import defpackage.l53;
import defpackage.rg6;
import defpackage.zpf;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public final class RevokedServiceTerms {
    public static final Companion Companion = new Companion();
    private final boolean agreed;
    private final String tag;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return RevokedServiceTerms$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ RevokedServiceTerms(String str, int i, boolean z) {
        if (3 != (i & 3)) {
            zpf.b(i, 3, RevokedServiceTerms$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.tag = str;
        this.agreed = z;
    }

    public static final void a(RevokedServiceTerms revokedServiceTerms, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        l53Var.q(pluginGeneratedSerialDescriptor, 0, revokedServiceTerms.tag);
        l53Var.p(pluginGeneratedSerialDescriptor, 1, revokedServiceTerms.agreed);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RevokedServiceTerms)) {
            return false;
        }
        RevokedServiceTerms revokedServiceTerms = (RevokedServiceTerms) obj;
        return rg6.d(this.tag, revokedServiceTerms.tag) && this.agreed == revokedServiceTerms.agreed;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final int hashCode() {
        int iHashCode = this.tag.hashCode() * 31;
        boolean z = this.agreed;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public final String toString() {
        return "RevokedServiceTerms(tag=" + this.tag + ", agreed=" + this.agreed + ")";
    }
}
