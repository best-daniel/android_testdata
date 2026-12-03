package com.kakao.sdk.user.model;

import defpackage.cx0;
import defpackage.g8a;
import defpackage.gl7;
import defpackage.k53;
import defpackage.kd5;
import defpackage.l53;
import defpackage.lob;
import defpackage.ok7;
import defpackage.tcf;
import defpackage.x24;
import defpackage.zye;
import java.util.Date;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@x24
public final class ShippingAddress$$serializer implements kd5 {
    public static final ShippingAddress$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        ShippingAddress$$serializer shippingAddress$$serializer = new ShippingAddress$$serializer();
        INSTANCE = shippingAddress$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.kakao.sdk.user.model.ShippingAddress", shippingAddress$$serializer, 12);
        pluginGeneratedSerialDescriptor.k("id", false);
        pluginGeneratedSerialDescriptor.k("name", false);
        pluginGeneratedSerialDescriptor.k("is_default", false);
        pluginGeneratedSerialDescriptor.k("updated_at", false);
        pluginGeneratedSerialDescriptor.k("type", false);
        pluginGeneratedSerialDescriptor.k("base_address", false);
        pluginGeneratedSerialDescriptor.k("detail_address", false);
        pluginGeneratedSerialDescriptor.k("receiver_name", false);
        pluginGeneratedSerialDescriptor.k("receiver_phone_number1", false);
        pluginGeneratedSerialDescriptor.k("receiver_phone_number2", false);
        pluginGeneratedSerialDescriptor.k("zone_number", false);
        pluginGeneratedSerialDescriptor.k("zip_code", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        lob lobVar = lob.a;
        return new KSerializer[]{gl7.a, zye.g(lobVar), cx0.a, zye.g(new ok7()), zye.g(ShippingAddressTypeSerializer.INSTANCE), zye.g(lobVar), zye.g(lobVar), zye.g(lobVar), zye.g(lobVar), zye.g(lobVar), zye.g(lobVar), zye.g(lobVar)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        long jI;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        k53 k53VarC = decoder.c(pluginGeneratedSerialDescriptor);
        long j = 0;
        Object objX = null;
        Object objX2 = null;
        Object objX3 = null;
        Object objX4 = null;
        Object objX5 = null;
        Object objX6 = null;
        int i = 0;
        Object objX7 = null;
        boolean zS = false;
        Object objX8 = null;
        Object objX9 = null;
        Object objX10 = null;
        boolean z = true;
        while (z) {
            int iW = k53VarC.w(pluginGeneratedSerialDescriptor);
            switch (iW) {
                case -1:
                    jI = j;
                    z = false;
                    break;
                case 0:
                    jI = k53VarC.i(pluginGeneratedSerialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    jI = j;
                    objX4 = k53VarC.x(pluginGeneratedSerialDescriptor, 1, lob.a, objX4);
                    i |= 2;
                    break;
                case 2:
                    jI = j;
                    zS = k53VarC.s(pluginGeneratedSerialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    jI = j;
                    objX6 = k53VarC.x(pluginGeneratedSerialDescriptor, 3, new ok7(), objX6);
                    i |= 8;
                    break;
                case 4:
                    jI = j;
                    objX7 = k53VarC.x(pluginGeneratedSerialDescriptor, 4, ShippingAddressTypeSerializer.INSTANCE, objX7);
                    i |= 16;
                    break;
                case 5:
                    jI = j;
                    objX8 = k53VarC.x(pluginGeneratedSerialDescriptor, 5, lob.a, objX8);
                    i |= 32;
                    break;
                case 6:
                    jI = j;
                    objX9 = k53VarC.x(pluginGeneratedSerialDescriptor, 6, lob.a, objX9);
                    i |= 64;
                    break;
                case 7:
                    jI = j;
                    objX10 = k53VarC.x(pluginGeneratedSerialDescriptor, 7, lob.a, objX10);
                    i |= 128;
                    break;
                case 8:
                    jI = j;
                    objX5 = k53VarC.x(pluginGeneratedSerialDescriptor, 8, lob.a, objX5);
                    i |= 256;
                    break;
                case 9:
                    jI = j;
                    objX2 = k53VarC.x(pluginGeneratedSerialDescriptor, 9, lob.a, objX2);
                    i |= 512;
                    break;
                case 10:
                    jI = j;
                    objX = k53VarC.x(pluginGeneratedSerialDescriptor, 10, lob.a, objX);
                    i |= 1024;
                    break;
                case 11:
                    jI = j;
                    objX3 = k53VarC.x(pluginGeneratedSerialDescriptor, 11, lob.a, objX3);
                    i |= 2048;
                    break;
                default:
                    g8a.e(iW);
                    return null;
            }
            j = jI;
        }
        k53VarC.b(pluginGeneratedSerialDescriptor);
        return new ShippingAddress(i, j, (String) objX4, zS, (Date) objX6, (ShippingAddressType) objX7, (String) objX8, (String) objX9, (String) objX10, (String) objX5, (String) objX2, (String) objX, (String) objX3);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        ShippingAddress shippingAddress = (ShippingAddress) obj;
        shippingAddress.getClass();
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        l53 l53VarC = encoder.c(pluginGeneratedSerialDescriptor);
        ShippingAddress.a(shippingAddress, l53VarC, pluginGeneratedSerialDescriptor);
        l53VarC.b(pluginGeneratedSerialDescriptor);
    }

    @Override // defpackage.kd5
    public final KSerializer[] typeParametersSerializers() {
        return tcf.a;
    }
}
