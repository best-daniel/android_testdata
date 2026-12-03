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
public final class AgtResponse {
    public static final Companion Companion = new Companion();
    private final String agt;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return AgtResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ AgtResponse(int i, String str) {
        if (1 == (i & 1)) {
            this.agt = str;
        } else {
            zpf.b(i, 1, AgtResponse$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public static final void b(AgtResponse agtResponse, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        l53Var.q(pluginGeneratedSerialDescriptor, 0, agtResponse.agt);
    }

    public final String a() {
        return this.agt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AgtResponse) && rg6.d(this.agt, ((AgtResponse) obj).agt);
    }

    public final int hashCode() {
        return this.agt.hashCode();
    }

    public final String toString() {
        return oe9.m("AgtResponse(agt=", this.agt, ")");
    }
}
