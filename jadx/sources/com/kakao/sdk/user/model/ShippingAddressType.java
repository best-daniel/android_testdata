package com.kakao.sdk.user.model;

import defpackage.d17;
import defpackage.ex6;
import defpackage.kva;
import defpackage.mic;
import defpackage.tob;
import kotlinx.serialization.KSerializer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva(with = ShippingAddressTypeSerializer.class)
public final class ShippingAddressType {
    private static final /* synthetic */ ShippingAddressType[] $VALUES;
    private static final ex6 $cachedSerializer$delegate;
    public static final Companion Companion;
    public static final ShippingAddressType NEW;
    public static final ShippingAddressType OLD;

    @mic
    public static final ShippingAddressType UNKNOWN;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return (KSerializer) ShippingAddressType.$cachedSerializer$delegate.getValue();
        }
    }

    static {
        ShippingAddressType shippingAddressType = new ShippingAddressType("OLD", 0);
        OLD = shippingAddressType;
        ShippingAddressType shippingAddressType2 = new ShippingAddressType("NEW", 1);
        NEW = shippingAddressType2;
        ShippingAddressType shippingAddressType3 = new ShippingAddressType("UNKNOWN", 2);
        UNKNOWN = shippingAddressType3;
        $VALUES = new ShippingAddressType[]{shippingAddressType, shippingAddressType2, shippingAddressType3};
        Companion = new Companion();
        $cachedSerializer$delegate = tob.c(d17.a, ShippingAddressType$Companion$$cachedSerializer$delegate$1.INSTANCE);
    }

    public static ShippingAddressType valueOf(String str) {
        return (ShippingAddressType) Enum.valueOf(ShippingAddressType.class, str);
    }

    public static ShippingAddressType[] values() {
        return (ShippingAddressType[]) $VALUES.clone();
    }
}
