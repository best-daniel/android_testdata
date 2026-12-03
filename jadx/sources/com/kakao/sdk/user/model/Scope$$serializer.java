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
import defpackage.zye;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@x24
public final class Scope$$serializer implements kd5 {
    public static final Scope$$serializer INSTANCE;
    private static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Scope$$serializer scope$$serializer = new Scope$$serializer();
        INSTANCE = scope$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.kakao.sdk.user.model.Scope", scope$$serializer, 7);
        pluginGeneratedSerialDescriptor.k("id", false);
        pluginGeneratedSerialDescriptor.k("display_name", false);
        pluginGeneratedSerialDescriptor.k("type", false);
        pluginGeneratedSerialDescriptor.k("using", false);
        pluginGeneratedSerialDescriptor.k("delegated", false);
        pluginGeneratedSerialDescriptor.k("agreed", false);
        pluginGeneratedSerialDescriptor.k("revocable", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        ScopeType[] scopeTypeArrValues = ScopeType.values();
        scopeTypeArrValues.getClass();
        if3 if3Var = new if3(scopeTypeArrValues, "com.kakao.sdk.user.model.ScopeType");
        cx0 cx0Var = cx0.a;
        KSerializer kSerializerG = zye.g(cx0Var);
        KSerializer kSerializerG2 = zye.g(cx0Var);
        lob lobVar = lob.a;
        return new KSerializer[]{lobVar, lobVar, if3Var, cx0Var, kSerializerG, cx0Var, kSerializerG2};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        k53 k53VarC = decoder.c(pluginGeneratedSerialDescriptor);
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean zS = false;
        boolean zS2 = false;
        Object objA = null;
        String strU = null;
        String strU2 = null;
        Object objX = null;
        Object objX2 = null;
        while (z) {
            int iW = k53VarC.w(pluginGeneratedSerialDescriptor);
            switch (iW) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strU = k53VarC.u(pluginGeneratedSerialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    strU2 = k53VarC.u(pluginGeneratedSerialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    ScopeType[] scopeTypeArrValues = ScopeType.values();
                    scopeTypeArrValues.getClass();
                    objA = k53VarC.A(pluginGeneratedSerialDescriptor, 2, new if3(scopeTypeArrValues, "com.kakao.sdk.user.model.ScopeType"), objA);
                    i |= 4;
                    break;
                case 3:
                    zS = k53VarC.s(pluginGeneratedSerialDescriptor, 3);
                    i |= 8;
                    continue;
                case 4:
                    objX = k53VarC.x(pluginGeneratedSerialDescriptor, 4, cx0.a, objX);
                    i |= 16;
                    continue;
                case 5:
                    zS2 = k53VarC.s(pluginGeneratedSerialDescriptor, 5);
                    i |= 32;
                    continue;
                case 6:
                    objX2 = k53VarC.x(pluginGeneratedSerialDescriptor, 6, cx0.a, objX2);
                    i |= 64;
                    continue;
                default:
                    g8a.e(iW);
                    return obj;
            }
            obj = null;
        }
        k53VarC.b(pluginGeneratedSerialDescriptor);
        return new Scope(i, strU, strU2, (ScopeType) objA, zS, (Boolean) objX, zS2, (Boolean) objX2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Scope scope = (Scope) obj;
        scope.getClass();
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        l53 l53VarC = encoder.c(pluginGeneratedSerialDescriptor);
        Scope.a(scope, l53VarC, pluginGeneratedSerialDescriptor);
        l53VarC.b(pluginGeneratedSerialDescriptor);
    }

    @Override // defpackage.kd5
    public final KSerializer[] typeParametersSerializers() {
        return tcf.a;
    }
}
