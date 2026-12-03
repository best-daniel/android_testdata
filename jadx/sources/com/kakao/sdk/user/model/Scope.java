package com.kakao.sdk.user.model;

import defpackage.ch0;
import defpackage.cx0;
import defpackage.if3;
import defpackage.ksb;
import defpackage.kva;
import defpackage.l53;
import defpackage.rg6;
import defpackage.zpf;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public final class Scope {
    public static final Companion Companion = new Companion();
    private final boolean agreed;
    private final Boolean delegated;
    private final String displayName;
    private final String id;
    private final Boolean revocable;
    private final ScopeType type;
    private final boolean using;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return Scope$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Scope(int i, String str, String str2, ScopeType scopeType, boolean z, Boolean bool, boolean z2, Boolean bool2) {
        if (127 != (i & 127)) {
            zpf.b(i, 127, Scope$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = str;
        this.displayName = str2;
        this.type = scopeType;
        this.using = z;
        this.delegated = bool;
        this.agreed = z2;
        this.revocable = bool2;
    }

    public static final void a(Scope scope, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        l53Var.q(pluginGeneratedSerialDescriptor, 0, scope.id);
        l53Var.q(pluginGeneratedSerialDescriptor, 1, scope.displayName);
        ScopeType[] scopeTypeArrValues = ScopeType.values();
        scopeTypeArrValues.getClass();
        l53Var.h(pluginGeneratedSerialDescriptor, 2, new if3(scopeTypeArrValues, "com.kakao.sdk.user.model.ScopeType"), scope.type);
        l53Var.p(pluginGeneratedSerialDescriptor, 3, scope.using);
        cx0 cx0Var = cx0.a;
        l53Var.r(pluginGeneratedSerialDescriptor, 4, cx0Var, scope.delegated);
        l53Var.p(pluginGeneratedSerialDescriptor, 5, scope.agreed);
        l53Var.r(pluginGeneratedSerialDescriptor, 6, cx0Var, scope.revocable);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        Scope scope = (Scope) obj;
        return rg6.d(this.id, scope.id) && rg6.d(this.displayName, scope.displayName) && this.type == scope.type && this.using == scope.using && rg6.d(this.delegated, scope.delegated) && this.agreed == scope.agreed && rg6.d(this.revocable, scope.revocable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        int iHashCode = (this.type.hashCode() + ksb.h(this.id.hashCode() * 31, 31, this.displayName)) * 31;
        boolean z = this.using;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = (iHashCode + r0) * 31;
        Boolean bool = this.delegated;
        int iHashCode2 = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        boolean z2 = this.agreed;
        int i2 = (iHashCode2 + (z2 ? 1 : z2)) * 31;
        Boolean bool2 = this.revocable;
        return i2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.displayName;
        ScopeType scopeType = this.type;
        boolean z = this.using;
        Boolean bool = this.delegated;
        boolean z2 = this.agreed;
        Boolean bool2 = this.revocable;
        StringBuilder sbO = ch0.o("Scope(id=", str, ", displayName=", str2, ", type=");
        sbO.append(scopeType);
        sbO.append(", using=");
        sbO.append(z);
        sbO.append(", delegated=");
        sbO.append(bool);
        sbO.append(", agreed=");
        sbO.append(z2);
        sbO.append(", revocable=");
        sbO.append(bool2);
        sbO.append(")");
        return sbO.toString();
    }
}
