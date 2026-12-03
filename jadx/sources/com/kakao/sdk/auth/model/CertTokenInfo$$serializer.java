package com.kakao.sdk.auth.model;

import com.stytch.sdk.common.ConstantsKt;
import defpackage.g8a;
import defpackage.k53;
import defpackage.kd5;
import defpackage.l53;
import defpackage.lob;
import defpackage.tcf;
import defpackage.x24;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@x24
public final class CertTokenInfo$$serializer implements kd5 {
    public static final CertTokenInfo$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        CertTokenInfo$$serializer certTokenInfo$$serializer = new CertTokenInfo$$serializer();
        INSTANCE = certTokenInfo$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.kakao.sdk.auth.model.CertTokenInfo", certTokenInfo$$serializer, 2);
        pluginGeneratedSerialDescriptor.k(ConstantsKt.QUERY_TOKEN, false);
        pluginGeneratedSerialDescriptor.k("tx_id", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{OAuthToken$$serializer.INSTANCE, lob.a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        k53 k53VarC = decoder.c(pluginGeneratedSerialDescriptor);
        boolean z = true;
        int i = 0;
        Object objA = null;
        String strU = null;
        while (z) {
            int iW = k53VarC.w(pluginGeneratedSerialDescriptor);
            if (iW == -1) {
                z = false;
            } else if (iW == 0) {
                objA = k53VarC.A(pluginGeneratedSerialDescriptor, 0, OAuthToken$$serializer.INSTANCE, objA);
                i |= 1;
            } else {
                if (iW != 1) {
                    g8a.e(iW);
                    return null;
                }
                strU = k53VarC.u(pluginGeneratedSerialDescriptor, 1);
                i |= 2;
            }
        }
        k53VarC.b(pluginGeneratedSerialDescriptor);
        return new CertTokenInfo(i, (OAuthToken) objA, strU);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        CertTokenInfo certTokenInfo = (CertTokenInfo) obj;
        certTokenInfo.getClass();
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        l53 l53VarC = encoder.c(pluginGeneratedSerialDescriptor);
        CertTokenInfo.a(certTokenInfo, l53VarC, pluginGeneratedSerialDescriptor);
        l53VarC.b(pluginGeneratedSerialDescriptor);
    }

    @Override // defpackage.kd5
    public final KSerializer[] typeParametersSerializers() {
        return tcf.a;
    }
}
