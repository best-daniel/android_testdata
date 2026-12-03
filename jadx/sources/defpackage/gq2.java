package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gq2 implements kd5 {
    public static final gq2 a;
    private static final SerialDescriptor descriptor;

    static {
        gq2 gq2Var = new gq2();
        a = gq2Var;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.pickle.client.protocol.chat.ChatSyncReaction", gq2Var, 6);
        pluginGeneratedSerialDescriptor.k("seq", false);
        pluginGeneratedSerialDescriptor.k("target_id", false);
        pluginGeneratedSerialDescriptor.k("part", false);
        pluginGeneratedSerialDescriptor.k("actor", false);
        pluginGeneratedSerialDescriptor.k("emoji", false);
        pluginGeneratedSerialDescriptor.k("at", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        va6 va6Var = va6.a;
        lob lobVar = lob.a;
        return new KSerializer[]{va6Var, lobVar, va6Var, lobVar, lobVar, da4.a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        k53 k53VarC = decoder.c(serialDescriptor);
        int i = 0;
        int iP = 0;
        int iP2 = 0;
        String strU = null;
        String strU2 = null;
        String strU3 = null;
        double dZ = 0.0d;
        boolean z = true;
        while (z) {
            int iW = k53VarC.w(serialDescriptor);
            switch (iW) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iP = k53VarC.p(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    strU = k53VarC.u(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    iP2 = k53VarC.p(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    strU2 = k53VarC.u(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    strU3 = k53VarC.u(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    dZ = k53VarC.z(serialDescriptor, 5);
                    i |= 32;
                    break;
                default:
                    g8a.e(iW);
                    return null;
            }
        }
        k53VarC.b(serialDescriptor);
        return new iq2(i, iP, strU, iP2, strU2, strU3, dZ);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        iq2 iq2Var = (iq2) obj;
        iq2Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        l53 l53VarC = encoder.c(serialDescriptor);
        l53VarC.k(0, iq2Var.a, serialDescriptor);
        l53VarC.q(serialDescriptor, 1, iq2Var.b);
        l53VarC.k(2, iq2Var.c, serialDescriptor);
        l53VarC.q(serialDescriptor, 3, iq2Var.d);
        l53VarC.q(serialDescriptor, 4, iq2Var.e);
        l53VarC.A(serialDescriptor, 5, iq2Var.f);
        l53VarC.b(serialDescriptor);
    }
}
