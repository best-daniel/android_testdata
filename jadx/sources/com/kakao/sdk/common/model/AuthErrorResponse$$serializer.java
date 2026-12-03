package com.kakao.sdk.common.model;

import defpackage.g8a;
import defpackage.k53;
import defpackage.kd5;
import defpackage.l53;
import defpackage.lob;
import defpackage.tcf;
import defpackage.x24;
import defpackage.zye;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@x24
public final class AuthErrorResponse$$serializer implements kd5 {
    public static final AuthErrorResponse$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        AuthErrorResponse$$serializer authErrorResponse$$serializer = new AuthErrorResponse$$serializer();
        INSTANCE = authErrorResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.kakao.sdk.common.model.AuthErrorResponse", authErrorResponse$$serializer, 2);
        pluginGeneratedSerialDescriptor.k("error", false);
        pluginGeneratedSerialDescriptor.k("error_description", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        lob lobVar = lob.a;
        return new KSerializer[]{lobVar, zye.g(lobVar)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        k53 k53VarC = decoder.c(pluginGeneratedSerialDescriptor);
        boolean z = true;
        int i = 0;
        String strU = null;
        Object objX = null;
        while (z) {
            int iW = k53VarC.w(pluginGeneratedSerialDescriptor);
            if (iW == -1) {
                z = false;
            } else if (iW == 0) {
                strU = k53VarC.u(pluginGeneratedSerialDescriptor, 0);
                i |= 1;
            } else {
                if (iW != 1) {
                    g8a.e(iW);
                    return null;
                }
                objX = k53VarC.x(pluginGeneratedSerialDescriptor, 1, lob.a, objX);
                i |= 2;
            }
        }
        k53VarC.b(pluginGeneratedSerialDescriptor);
        return new AuthErrorResponse(i, strU, (String) objX);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        AuthErrorResponse authErrorResponse = (AuthErrorResponse) obj;
        authErrorResponse.getClass();
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        l53 l53VarC = encoder.c(pluginGeneratedSerialDescriptor);
        AuthErrorResponse.c(authErrorResponse, l53VarC, pluginGeneratedSerialDescriptor);
        l53VarC.b(pluginGeneratedSerialDescriptor);
    }

    @Override // defpackage.kd5
    public final KSerializer[] typeParametersSerializers() {
        return tcf.a;
    }
}
