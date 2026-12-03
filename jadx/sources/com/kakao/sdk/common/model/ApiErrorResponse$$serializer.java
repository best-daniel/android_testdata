package com.kakao.sdk.common.model;

import defpackage.g8a;
import defpackage.k40;
import defpackage.k53;
import defpackage.kd5;
import defpackage.l53;
import defpackage.lob;
import defpackage.tcf;
import defpackage.va6;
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
public final class ApiErrorResponse$$serializer implements kd5 {
    public static final ApiErrorResponse$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        ApiErrorResponse$$serializer apiErrorResponse$$serializer = new ApiErrorResponse$$serializer();
        INSTANCE = apiErrorResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.kakao.sdk.common.model.ApiErrorResponse", apiErrorResponse$$serializer, 6);
        pluginGeneratedSerialDescriptor.k("code", false);
        pluginGeneratedSerialDescriptor.k("msg", false);
        pluginGeneratedSerialDescriptor.k("reason", true);
        pluginGeneratedSerialDescriptor.k("api_type", true);
        pluginGeneratedSerialDescriptor.k("required_scopes", true);
        pluginGeneratedSerialDescriptor.k("allowed_scopes", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        lob lobVar = lob.a;
        return new KSerializer[]{va6.a, lobVar, zye.g(lobVar), zye.g(lobVar), zye.g(new k40(lobVar, 0)), zye.g(new k40(lobVar, 0))};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        k53 k53VarC = decoder.c(pluginGeneratedSerialDescriptor);
        boolean z = true;
        int i = 0;
        int iP = 0;
        Object objX = null;
        String strU = null;
        Object objX2 = null;
        Object objX3 = null;
        Object objX4 = null;
        while (z) {
            int iW = k53VarC.w(pluginGeneratedSerialDescriptor);
            switch (iW) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iP = k53VarC.p(pluginGeneratedSerialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    strU = k53VarC.u(pluginGeneratedSerialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    objX = k53VarC.x(pluginGeneratedSerialDescriptor, 2, lob.a, objX);
                    i |= 4;
                    break;
                case 3:
                    objX2 = k53VarC.x(pluginGeneratedSerialDescriptor, 3, lob.a, objX2);
                    i |= 8;
                    break;
                case 4:
                    objX3 = k53VarC.x(pluginGeneratedSerialDescriptor, 4, new k40(lob.a, 0), objX3);
                    i |= 16;
                    break;
                case 5:
                    objX4 = k53VarC.x(pluginGeneratedSerialDescriptor, 5, new k40(lob.a, 0), objX4);
                    i |= 32;
                    break;
                default:
                    g8a.e(iW);
                    return null;
            }
        }
        k53VarC.b(pluginGeneratedSerialDescriptor);
        return new ApiErrorResponse(i, iP, strU, (String) objX, (String) objX2, (List) objX3, (List) objX4);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        ApiErrorResponse apiErrorResponse = (ApiErrorResponse) obj;
        apiErrorResponse.getClass();
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        l53 l53VarC = encoder.c(pluginGeneratedSerialDescriptor);
        ApiErrorResponse.f(apiErrorResponse, l53VarC, pluginGeneratedSerialDescriptor);
        l53VarC.b(pluginGeneratedSerialDescriptor);
    }

    @Override // defpackage.kd5
    public final KSerializer[] typeParametersSerializers() {
        return tcf.a;
    }
}
