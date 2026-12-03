package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cgb implements kd5 {
    public static final cgb a;
    private static final SerialDescriptor descriptor;

    static {
        cgb cgbVar = new cgb();
        a = cgbVar;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.pickle.client.protocol.wire.SocialUserLookup", cgbVar, 5);
        pluginGeneratedSerialDescriptor.k("user", true);
        pluginGeneratedSerialDescriptor.k("relationship", true);
        pluginGeneratedSerialDescriptor.k("character_chat", true);
        pluginGeneratedSerialDescriptor.k("chat", true);
        pluginGeneratedSerialDescriptor.k("contact_id", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerG = zye.g(tf2.a);
        lob lobVar = lob.a;
        return new KSerializer[]{kSerializerG, lobVar, zye.g(lobVar), zye.g(fgb.a), zye.g(lobVar)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        k53 k53VarC = decoder.c(serialDescriptor);
        boolean z = true;
        int i = 0;
        vf2 vf2Var = null;
        String strU = null;
        String str = null;
        hgb hgbVar = null;
        String str2 = null;
        while (z) {
            int iW = k53VarC.w(serialDescriptor);
            if (iW == -1) {
                z = false;
            } else if (iW == 0) {
                vf2Var = (vf2) k53VarC.x(serialDescriptor, 0, tf2.a, vf2Var);
                i |= 1;
            } else if (iW == 1) {
                strU = k53VarC.u(serialDescriptor, 1);
                i |= 2;
            } else if (iW == 2) {
                str = (String) k53VarC.x(serialDescriptor, 2, lob.a, str);
                i |= 4;
            } else if (iW == 3) {
                hgbVar = (hgb) k53VarC.x(serialDescriptor, 3, fgb.a, hgbVar);
                i |= 8;
            } else {
                if (iW != 4) {
                    g8a.e(iW);
                    return null;
                }
                str2 = (String) k53VarC.x(serialDescriptor, 4, lob.a, str2);
                i |= 16;
            }
        }
        k53VarC.b(serialDescriptor);
        return new egb(i, vf2Var, strU, str, hgbVar, str2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        egb egbVar = (egb) obj;
        egbVar.getClass();
        String str = egbVar.e;
        hgb hgbVar = egbVar.d;
        String str2 = egbVar.c;
        String str3 = egbVar.b;
        vf2 vf2Var = egbVar.a;
        SerialDescriptor serialDescriptor = descriptor;
        l53 l53VarC = encoder.c(serialDescriptor);
        if (l53VarC.E(serialDescriptor) || vf2Var != null) {
            l53VarC.r(serialDescriptor, 0, tf2.a, vf2Var);
        }
        if (l53VarC.E(serialDescriptor) || !rg6.d(str3, "")) {
            l53VarC.q(serialDescriptor, 1, str3);
        }
        if (l53VarC.E(serialDescriptor) || str2 != null) {
            l53VarC.r(serialDescriptor, 2, lob.a, str2);
        }
        if (l53VarC.E(serialDescriptor) || hgbVar != null) {
            l53VarC.r(serialDescriptor, 3, fgb.a, hgbVar);
        }
        if (l53VarC.E(serialDescriptor) || str != null) {
            l53VarC.r(serialDescriptor, 4, lob.a, str);
        }
        l53VarC.b(serialDescriptor);
    }
}
