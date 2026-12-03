package com.kakao.sdk.user.model;

import defpackage.cx0;
import defpackage.gl7;
import defpackage.ih1;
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
public final class UserShippingAddresses {
    public static final Companion Companion = new Companion();
    private final Boolean needsAgreement;
    private final List<ShippingAddress> shippingAddresses;
    private final Long userId;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return UserShippingAddresses$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ UserShippingAddresses(int i, Long l, Boolean bool, List list) {
        if (7 != (i & 7)) {
            zpf.b(i, 7, UserShippingAddresses$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.userId = l;
        this.needsAgreement = bool;
        this.shippingAddresses = list;
    }

    public static final void a(UserShippingAddresses userShippingAddresses, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        l53Var.r(pluginGeneratedSerialDescriptor, 0, gl7.a, userShippingAddresses.userId);
        l53Var.r(pluginGeneratedSerialDescriptor, 1, cx0.a, userShippingAddresses.needsAgreement);
        l53Var.r(pluginGeneratedSerialDescriptor, 2, new k40(ShippingAddress$$serializer.INSTANCE, 0), userShippingAddresses.shippingAddresses);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserShippingAddresses)) {
            return false;
        }
        UserShippingAddresses userShippingAddresses = (UserShippingAddresses) obj;
        return rg6.d(this.userId, userShippingAddresses.userId) && rg6.d(this.needsAgreement, userShippingAddresses.needsAgreement) && rg6.d(this.shippingAddresses, userShippingAddresses.shippingAddresses);
    }

    public final int hashCode() {
        Long l = this.userId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Boolean bool = this.needsAgreement;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List<ShippingAddress> list = this.shippingAddresses;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        Long l = this.userId;
        Boolean bool = this.needsAgreement;
        List<ShippingAddress> list = this.shippingAddresses;
        StringBuilder sb = new StringBuilder("UserShippingAddresses(userId=");
        sb.append(l);
        sb.append(", needsAgreement=");
        sb.append(bool);
        sb.append(", shippingAddresses=");
        return ih1.k(sb, list, ")");
    }
}
