package com.kakao.sdk.user.model;

import defpackage.cx0;
import defpackage.g8a;
import defpackage.if3;
import defpackage.k53;
import defpackage.kd5;
import defpackage.l53;
import defpackage.lob;
import defpackage.tcf;
import defpackage.x24;
import defpackage.yo9;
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
public final class ServiceTerms$$serializer implements kd5 {
    public static final ServiceTerms$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        ServiceTerms$$serializer serviceTerms$$serializer = new ServiceTerms$$serializer();
        INSTANCE = serviceTerms$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.kakao.sdk.user.model.ServiceTerms", serviceTerms$$serializer, 6);
        pluginGeneratedSerialDescriptor.k("tag", false);
        pluginGeneratedSerialDescriptor.k("required", false);
        pluginGeneratedSerialDescriptor.k("agreed", false);
        pluginGeneratedSerialDescriptor.k("revocable", false);
        pluginGeneratedSerialDescriptor.k("agreed_at", false);
        pluginGeneratedSerialDescriptor.k("agreed_by", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerG = zye.g(new if3(yo9.a(Date.class), new KSerializer[0]));
        KSerializer kSerializerG2 = zye.g(ServiceTerms.RefererSerializer.INSTANCE);
        cx0 cx0Var = cx0.a;
        return new KSerializer[]{lob.a, cx0Var, cx0Var, cx0Var, kSerializerG, kSerializerG2};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        k53 k53VarC = decoder.c(pluginGeneratedSerialDescriptor);
        boolean z = true;
        int i = 0;
        boolean zS = false;
        boolean zS2 = false;
        boolean zS3 = false;
        Object objX = null;
        String strU = null;
        Object objX2 = null;
        while (z) {
            int iW = k53VarC.w(pluginGeneratedSerialDescriptor);
            switch (iW) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strU = k53VarC.u(pluginGeneratedSerialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    zS = k53VarC.s(pluginGeneratedSerialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    zS2 = k53VarC.s(pluginGeneratedSerialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    zS3 = k53VarC.s(pluginGeneratedSerialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    objX = k53VarC.x(pluginGeneratedSerialDescriptor, 4, new if3(yo9.a(Date.class), new KSerializer[0]), objX);
                    i |= 16;
                    break;
                case 5:
                    objX2 = k53VarC.x(pluginGeneratedSerialDescriptor, 5, ServiceTerms.RefererSerializer.INSTANCE, objX2);
                    i |= 32;
                    break;
                default:
                    g8a.e(iW);
                    return null;
            }
        }
        k53VarC.b(pluginGeneratedSerialDescriptor);
        return new ServiceTerms(i, strU, zS, zS2, zS3, (Date) objX, (ServiceTerms.Referer) objX2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        ServiceTerms serviceTerms = (ServiceTerms) obj;
        serviceTerms.getClass();
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        l53 l53VarC = encoder.c(pluginGeneratedSerialDescriptor);
        ServiceTerms.a(serviceTerms, l53VarC, pluginGeneratedSerialDescriptor);
        l53VarC.b(pluginGeneratedSerialDescriptor);
    }

    @Override // defpackage.kd5
    public final KSerializer[] typeParametersSerializers() {
        return tcf.a;
    }
}
