package com.kakao.sdk.auth.model;

import defpackage.g8a;
import defpackage.if3;
import defpackage.k40;
import defpackage.k53;
import defpackage.kd5;
import defpackage.l53;
import defpackage.lob;
import defpackage.tcf;
import defpackage.x24;
import defpackage.yo9;
import defpackage.zye;
import java.util.Date;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@x24
public final class OAuthToken$$serializer implements kd5 {
    public static final OAuthToken$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        OAuthToken$$serializer oAuthToken$$serializer = new OAuthToken$$serializer();
        INSTANCE = oAuthToken$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.kakao.sdk.auth.model.OAuthToken", oAuthToken$$serializer, 6);
        pluginGeneratedSerialDescriptor.k("access_token", false);
        pluginGeneratedSerialDescriptor.k("access_token_expires_at", false);
        pluginGeneratedSerialDescriptor.k("refresh_token", false);
        pluginGeneratedSerialDescriptor.k("refresh_token_expires_at", false);
        pluginGeneratedSerialDescriptor.k("id_token", true);
        pluginGeneratedSerialDescriptor.k("scopes", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        lob lobVar = lob.a;
        return new KSerializer[]{lobVar, new if3(yo9.a(Date.class), new KSerializer[0]), lobVar, new if3(yo9.a(Date.class), new KSerializer[0]), zye.g(lobVar), zye.g(new k40(lobVar, 0))};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        k53 k53VarC = decoder.c(pluginGeneratedSerialDescriptor);
        boolean z = true;
        int i = 0;
        Object objA = null;
        String strU = null;
        Object objA2 = null;
        String strU2 = null;
        Object objX = null;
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
                    objA = k53VarC.A(pluginGeneratedSerialDescriptor, 1, new if3(yo9.a(Date.class), new KSerializer[0]), objA);
                    i |= 2;
                    break;
                case 2:
                    strU2 = k53VarC.u(pluginGeneratedSerialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    objA2 = k53VarC.A(pluginGeneratedSerialDescriptor, 3, new if3(yo9.a(Date.class), new KSerializer[0]), objA2);
                    i |= 8;
                    break;
                case 4:
                    objX = k53VarC.x(pluginGeneratedSerialDescriptor, 4, lob.a, objX);
                    i |= 16;
                    break;
                case 5:
                    objX2 = k53VarC.x(pluginGeneratedSerialDescriptor, 5, new k40(lob.a, 0), objX2);
                    i |= 32;
                    break;
                default:
                    g8a.e(iW);
                    return null;
            }
        }
        k53VarC.b(pluginGeneratedSerialDescriptor);
        return new OAuthToken(i, strU, (Date) objA, strU2, (Date) objA2, (String) objX, (List) objX2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        OAuthToken oAuthToken = (OAuthToken) obj;
        oAuthToken.getClass();
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        l53 l53VarC = encoder.c(pluginGeneratedSerialDescriptor);
        OAuthToken.g(oAuthToken, l53VarC, pluginGeneratedSerialDescriptor);
        l53VarC.b(pluginGeneratedSerialDescriptor);
    }

    @Override // defpackage.kd5
    public final KSerializer[] typeParametersSerializers() {
        return tcf.a;
    }
}
