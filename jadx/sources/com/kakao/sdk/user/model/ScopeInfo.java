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
public final class ScopeInfo {
    public static final Companion Companion = new Companion();
    private final long id;
    private final List<Scope> scopes;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return ScopeInfo$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ScopeInfo(int i, long j, List list) {
        if (3 != (i & 3)) {
            zpf.b(i, 3, ScopeInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = j;
        this.scopes = list;
    }

    public static final void a(ScopeInfo scopeInfo, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        l53Var.D(pluginGeneratedSerialDescriptor, 0, scopeInfo.id);
        l53Var.r(pluginGeneratedSerialDescriptor, 1, new k40(Scope$$serializer.INSTANCE, 0), scopeInfo.scopes);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScopeInfo)) {
            return false;
        }
        ScopeInfo scopeInfo = (ScopeInfo) obj;
        return this.id == scopeInfo.id && rg6.d(this.scopes, scopeInfo.scopes);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.id) * 31;
        List<Scope> list = this.scopes;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "ScopeInfo(id=" + this.id + ", scopes=" + this.scopes + ")";
    }
}
