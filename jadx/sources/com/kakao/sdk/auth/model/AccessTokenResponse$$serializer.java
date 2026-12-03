package com.kakao.sdk.auth.model;

import defpackage.g8a;
import defpackage.gl7;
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
public final class AccessTokenResponse$$serializer implements kd5 {
    public static final AccessTokenResponse$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        AccessTokenResponse$$serializer accessTokenResponse$$serializer = new AccessTokenResponse$$serializer();
        INSTANCE = accessTokenResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.kakao.sdk.auth.model.AccessTokenResponse", accessTokenResponse$$serializer, 9);
        pluginGeneratedSerialDescriptor.k("access_token", false);
        pluginGeneratedSerialDescriptor.k("refresh_token", true);
        pluginGeneratedSerialDescriptor.k("expires_in", false);
        pluginGeneratedSerialDescriptor.k("refresh_token_expires_in", true);
        pluginGeneratedSerialDescriptor.k("id_token", true);
        pluginGeneratedSerialDescriptor.k("token_type", false);
        pluginGeneratedSerialDescriptor.k("scope", true);
        pluginGeneratedSerialDescriptor.k("scopes", true);
        pluginGeneratedSerialDescriptor.k("tx_id", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        lob lobVar = lob.a;
        KSerializer kSerializerG = zye.g(lobVar);
        gl7 gl7Var = gl7.a;
        return new KSerializer[]{lobVar, kSerializerG, gl7Var, zye.g(gl7Var), zye.g(lobVar), lobVar, zye.g(lobVar), zye.g(lobVar), zye.g(lobVar)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        k53 k53VarC = decoder.c(pluginGeneratedSerialDescriptor);
        long jI = 0;
        Object objX = null;
        boolean z = true;
        Object objX2 = null;
        Object objX3 = null;
        int i = 0;
        String strU = null;
        Object objX4 = null;
        Object objX5 = null;
        Object objX6 = null;
        String strU2 = null;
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
                    objX2 = k53VarC.x(pluginGeneratedSerialDescriptor, 1, lob.a, objX2);
                    i |= 2;
                    break;
                case 2:
                    jI = k53VarC.i(pluginGeneratedSerialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    objX3 = k53VarC.x(pluginGeneratedSerialDescriptor, 3, gl7.a, objX3);
                    i |= 8;
                    break;
                case 4:
                    objX4 = k53VarC.x(pluginGeneratedSerialDescriptor, 4, lob.a, objX4);
                    i |= 16;
                    break;
                case 5:
                    strU2 = k53VarC.u(pluginGeneratedSerialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    objX5 = k53VarC.x(pluginGeneratedSerialDescriptor, 6, lob.a, objX5);
                    i |= 64;
                    break;
                case 7:
                    objX6 = k53VarC.x(pluginGeneratedSerialDescriptor, 7, lob.a, objX6);
                    i |= 128;
                    break;
                case 8:
                    objX = k53VarC.x(pluginGeneratedSerialDescriptor, 8, lob.a, objX);
                    i |= 256;
                    break;
                default:
                    g8a.e(iW);
                    return null;
            }
        }
        k53VarC.b(pluginGeneratedSerialDescriptor);
        return new AccessTokenResponse(i, strU, (String) objX2, jI, (Long) objX3, (String) objX4, strU2, (String) objX5, (String) objX6, (String) objX);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        AccessTokenResponse accessTokenResponse = (AccessTokenResponse) obj;
        accessTokenResponse.getClass();
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        l53 l53VarC = encoder.c(pluginGeneratedSerialDescriptor);
        AccessTokenResponse.g(accessTokenResponse, l53VarC, pluginGeneratedSerialDescriptor);
        l53VarC.b(pluginGeneratedSerialDescriptor);
    }

    @Override // defpackage.kd5
    public final KSerializer[] typeParametersSerializers() {
        return tcf.a;
    }
}
