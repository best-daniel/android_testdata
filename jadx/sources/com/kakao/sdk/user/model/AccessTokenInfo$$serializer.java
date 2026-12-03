package com.kakao.sdk.user.model;

import defpackage.g8a;
import defpackage.gl7;
import defpackage.k53;
import defpackage.kd5;
import defpackage.l53;
import defpackage.tcf;
import defpackage.va6;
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
public final class AccessTokenInfo$$serializer implements kd5 {
    public static final AccessTokenInfo$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        AccessTokenInfo$$serializer accessTokenInfo$$serializer = new AccessTokenInfo$$serializer();
        INSTANCE = accessTokenInfo$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.kakao.sdk.user.model.AccessTokenInfo", accessTokenInfo$$serializer, 4);
        pluginGeneratedSerialDescriptor.k("id", false);
        pluginGeneratedSerialDescriptor.k("expires_in", false);
        pluginGeneratedSerialDescriptor.k("app_id", false);
        pluginGeneratedSerialDescriptor.k("expiresInMillis", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        gl7 gl7Var = gl7.a;
        return new KSerializer[]{zye.g(gl7Var), gl7Var, va6.a, zye.g(gl7Var)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        k53 k53VarC = decoder.c(pluginGeneratedSerialDescriptor);
        int i = 0;
        int iP = 0;
        Object objX = null;
        long jI = 0;
        boolean z = true;
        Object objX2 = null;
        while (z) {
            int iW = k53VarC.w(pluginGeneratedSerialDescriptor);
            if (iW == -1) {
                z = false;
            } else if (iW == 0) {
                objX2 = k53VarC.x(pluginGeneratedSerialDescriptor, 0, gl7.a, objX2);
                i |= 1;
            } else if (iW == 1) {
                jI = k53VarC.i(pluginGeneratedSerialDescriptor, 1);
                i |= 2;
            } else if (iW == 2) {
                iP = k53VarC.p(pluginGeneratedSerialDescriptor, 2);
                i |= 4;
            } else {
                if (iW != 3) {
                    g8a.e(iW);
                    return null;
                }
                objX = k53VarC.x(pluginGeneratedSerialDescriptor, 3, gl7.a, objX);
                i |= 8;
            }
        }
        k53VarC.b(pluginGeneratedSerialDescriptor);
        return new AccessTokenInfo(i, (Long) objX2, jI, iP, (Long) objX);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        AccessTokenInfo accessTokenInfo = (AccessTokenInfo) obj;
        accessTokenInfo.getClass();
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        l53 l53VarC = encoder.c(pluginGeneratedSerialDescriptor);
        AccessTokenInfo.a(accessTokenInfo, l53VarC, pluginGeneratedSerialDescriptor);
        l53VarC.b(pluginGeneratedSerialDescriptor);
    }

    @Override // defpackage.kd5
    public final KSerializer[] typeParametersSerializers() {
        return tcf.a;
    }
}
