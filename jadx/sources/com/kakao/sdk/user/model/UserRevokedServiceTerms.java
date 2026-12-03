package com.kakao.sdk.user.model;

import defpackage.k40;
import defpackage.kva;
import defpackage.l53;
import defpackage.rg6;
import defpackage.zpf;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public final class UserRevokedServiceTerms {
    public static final Companion Companion = new Companion();
    private final long id;
    private final List<RevokedServiceTerms> revokedServiceTerms;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return UserRevokedServiceTerms$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ UserRevokedServiceTerms(int i, long j, List list) {
        if (3 != (i & 3)) {
            zpf.b(i, 3, UserRevokedServiceTerms$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = j;
        this.revokedServiceTerms = list;
    }

    public static final void a(UserRevokedServiceTerms userRevokedServiceTerms, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        l53Var.D(pluginGeneratedSerialDescriptor, 0, userRevokedServiceTerms.id);
        l53Var.r(pluginGeneratedSerialDescriptor, 1, new k40(RevokedServiceTerms$$serializer.INSTANCE, 0), userRevokedServiceTerms.revokedServiceTerms);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserRevokedServiceTerms)) {
            return false;
        }
        UserRevokedServiceTerms userRevokedServiceTerms = (UserRevokedServiceTerms) obj;
        return this.id == userRevokedServiceTerms.id && rg6.d(this.revokedServiceTerms, userRevokedServiceTerms.revokedServiceTerms);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.id) * 31;
        List<RevokedServiceTerms> list = this.revokedServiceTerms;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "UserRevokedServiceTerms(id=" + this.id + ", revokedServiceTerms=" + this.revokedServiceTerms + ")";
    }
}
