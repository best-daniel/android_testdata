package com.kakao.sdk.user.model;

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
public final class ScopeInfo$$serializer implements kd5 {
    public static final ScopeInfo$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        ScopeInfo$$serializer scopeInfo$$serializer = new ScopeInfo$$serializer();
        INSTANCE = scopeInfo$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.kakao.sdk.user.model.ScopeInfo", scopeInfo$$serializer, 2);
        pluginGeneratedSerialDescriptor.k("id", false);
        pluginGeneratedSerialDescriptor.k("scopes", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{gl7.a, zye.g(new k40(Scope$$serializer.INSTANCE, 0))};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        k53 k53VarC = decoder.c(pluginGeneratedSerialDescriptor);
        long jI = 0;
        boolean z = true;
        int i = 0;
        Object objX = null;
        while (z) {
            int iW = k53VarC.w(pluginGeneratedSerialDescriptor);
            if (iW == -1) {
                z = false;
            } else if (iW == 0) {
                jI = k53VarC.i(pluginGeneratedSerialDescriptor, 0);
                i |= 1;
            } else {
                if (iW != 1) {
                    g8a.e(iW);
                    return null;
                }
                objX = k53VarC.x(pluginGeneratedSerialDescriptor, 1, new k40(Scope$$serializer.INSTANCE, 0), objX);
                i |= 2;
            }
        }
        k53VarC.b(pluginGeneratedSerialDescriptor);
        return new ScopeInfo(i, jI, (List) objX);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        ScopeInfo scopeInfo = (ScopeInfo) obj;
        scopeInfo.getClass();
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        l53 l53VarC = encoder.c(pluginGeneratedSerialDescriptor);
        ScopeInfo.a(scopeInfo, l53VarC, pluginGeneratedSerialDescriptor);
        l53VarC.b(pluginGeneratedSerialDescriptor);
    }

    @Override // defpackage.kd5
    public final KSerializer[] typeParametersSerializers() {
        return tcf.a;
    }
}
