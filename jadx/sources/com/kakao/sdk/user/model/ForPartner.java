package com.kakao.sdk.user.model;

import defpackage.kva;
import defpackage.l53;
import defpackage.lob;
import defpackage.oe9;
import defpackage.rg6;
import defpackage.zpf;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public final class ForPartner {
    public static final Companion Companion = new Companion();
    private final String uuid;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return ForPartner$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ForPartner(int i, String str) {
        if (1 == (i & 1)) {
            this.uuid = str;
        } else {
            zpf.b(i, 1, ForPartner$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public static final void a(ForPartner forPartner, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        l53Var.r(pluginGeneratedSerialDescriptor, 0, lob.a, forPartner.uuid);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ForPartner) && rg6.d(this.uuid, ((ForPartner) obj).uuid);
    }

    public final int hashCode() {
        String str = this.uuid;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return oe9.m("ForPartner(uuid=", this.uuid, ")");
    }
}
