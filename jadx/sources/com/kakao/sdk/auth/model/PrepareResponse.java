package com.kakao.sdk.auth.model;

import defpackage.kva;
import defpackage.l53;
import defpackage.oe9;
import defpackage.rg6;
import defpackage.zpf;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public final class PrepareResponse {
    public static final Companion Companion = new Companion();
    private final String kauthTxId;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return PrepareResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PrepareResponse(int i, String str) {
        if (1 == (i & 1)) {
            this.kauthTxId = str;
        } else {
            zpf.b(i, 1, PrepareResponse$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public static final void a(PrepareResponse prepareResponse, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        l53Var.q(pluginGeneratedSerialDescriptor, 0, prepareResponse.kauthTxId);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PrepareResponse) && rg6.d(this.kauthTxId, ((PrepareResponse) obj).kauthTxId);
    }

    public final int hashCode() {
        return this.kauthTxId.hashCode();
    }

    public final String toString() {
        return oe9.m("PrepareResponse(kauthTxId=", this.kauthTxId, ")");
    }
}
