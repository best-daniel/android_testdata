package com.kakao.sdk.user.model;

import defpackage.cx0;
import defpackage.g8a;
import defpackage.gl7;
import defpackage.k40;
import defpackage.k53;
import defpackage.kd5;
import defpackage.l53;
import defpackage.tcf;
import defpackage.x24;
import defpackage.zye;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@x24
public final class UserShippingAddresses$$serializer implements kd5 {
    public static final UserShippingAddresses$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        UserShippingAddresses$$serializer userShippingAddresses$$serializer = new UserShippingAddresses$$serializer();
        INSTANCE = userShippingAddresses$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.kakao.sdk.user.model.UserShippingAddresses", userShippingAddresses$$serializer, 3);
        pluginGeneratedSerialDescriptor.k("user_id", false);
        pluginGeneratedSerialDescriptor.k("shipping_addresses_needs_agreement", false);
        pluginGeneratedSerialDescriptor.k("shipping_addresses", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{zye.g(gl7.a), zye.g(cx0.a), zye.g(new k40(ShippingAddress$$serializer.INSTANCE, 0))};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        k53 k53VarC = decoder.c(pluginGeneratedSerialDescriptor);
        boolean z = true;
        int i = 0;
        Object objX = null;
        Object objX2 = null;
        Object objX3 = null;
        while (z) {
            int iW = k53VarC.w(pluginGeneratedSerialDescriptor);
            if (iW == -1) {
                z = false;
            } else if (iW == 0) {
                objX = k53VarC.x(pluginGeneratedSerialDescriptor, 0, gl7.a, objX);
                i |= 1;
            } else if (iW == 1) {
                objX2 = k53VarC.x(pluginGeneratedSerialDescriptor, 1, cx0.a, objX2);
                i |= 2;
            } else {
                if (iW != 2) {
                    g8a.e(iW);
                    return null;
                }
                objX3 = k53VarC.x(pluginGeneratedSerialDescriptor, 2, new k40(ShippingAddress$$serializer.INSTANCE, 0), objX3);
                i |= 4;
            }
        }
        k53VarC.b(pluginGeneratedSerialDescriptor);
        return new UserShippingAddresses(i, (Long) objX, (Boolean) objX2, (List) objX3);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        UserShippingAddresses userShippingAddresses = (UserShippingAddresses) obj;
        userShippingAddresses.getClass();
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        l53 l53VarC = encoder.c(pluginGeneratedSerialDescriptor);
        UserShippingAddresses.a(userShippingAddresses, l53VarC, pluginGeneratedSerialDescriptor);
        l53VarC.b(pluginGeneratedSerialDescriptor);
    }

    @Override // defpackage.kd5
    public final KSerializer[] typeParametersSerializers() {
        return tcf.a;
    }
}
