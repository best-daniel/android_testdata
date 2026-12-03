package com.kakao.sdk.common.model;

import defpackage.g8a;
import defpackage.k53;
import defpackage.kd5;
import defpackage.l53;
import defpackage.lob;
import defpackage.tcf;
import defpackage.va6;
import defpackage.x24;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@x24
public final class ApiError$$serializer implements kd5 {
    public static final ApiError$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        ApiError$$serializer apiError$$serializer = new ApiError$$serializer();
        INSTANCE = apiError$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.kakao.sdk.common.model.ApiError", apiError$$serializer, 4);
        pluginGeneratedSerialDescriptor.k("msg", false);
        pluginGeneratedSerialDescriptor.k("status_code", false);
        pluginGeneratedSerialDescriptor.k("reason", false);
        pluginGeneratedSerialDescriptor.k("response", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{lob.a, va6.a, ApiErrorCauseSerializer.INSTANCE, ApiErrorResponse$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        k53 k53VarC = decoder.c(pluginGeneratedSerialDescriptor);
        boolean z = true;
        int i = 0;
        int iP = 0;
        Object objA = null;
        String strU = null;
        Object objA2 = null;
        while (z) {
            int iW = k53VarC.w(pluginGeneratedSerialDescriptor);
            if (iW == -1) {
                z = false;
            } else if (iW == 0) {
                strU = k53VarC.u(pluginGeneratedSerialDescriptor, 0);
                i |= 1;
            } else if (iW == 1) {
                iP = k53VarC.p(pluginGeneratedSerialDescriptor, 1);
                i |= 2;
            } else if (iW == 2) {
                objA = k53VarC.A(pluginGeneratedSerialDescriptor, 2, ApiErrorCauseSerializer.INSTANCE, objA);
                i |= 4;
            } else {
                if (iW != 3) {
                    g8a.e(iW);
                    return null;
                }
                objA2 = k53VarC.A(pluginGeneratedSerialDescriptor, 3, ApiErrorResponse$$serializer.INSTANCE, objA2);
                i |= 8;
            }
        }
        k53VarC.b(pluginGeneratedSerialDescriptor);
        return new ApiError(i, strU, iP, (ApiErrorCause) objA, (ApiErrorResponse) objA2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        ApiError apiError = (ApiError) obj;
        apiError.getClass();
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        l53 l53VarC = encoder.c(pluginGeneratedSerialDescriptor);
        ApiError.h(apiError, l53VarC, pluginGeneratedSerialDescriptor);
        l53VarC.b(pluginGeneratedSerialDescriptor);
    }

    @Override // defpackage.kd5
    public final KSerializer[] typeParametersSerializers() {
        return tcf.a;
    }
}
