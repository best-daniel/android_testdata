package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ib9 implements kd5 {
    public static final ib9 a;
    private static final SerialDescriptor descriptor;

    static {
        ib9 ib9Var = new ib9();
        a = ib9Var;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.pickle.client.protocol.wire.ProfileLinkDto", ib9Var, 4);
        pluginGeneratedSerialDescriptor.k("kind", false);
        pluginGeneratedSerialDescriptor.k("label", false);
        pluginGeneratedSerialDescriptor.k("value", false);
        pluginGeneratedSerialDescriptor.k("url", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        lob lobVar = lob.a;
        return new KSerializer[]{lobVar, lobVar, lobVar, lobVar};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        k53 k53VarC = decoder.c(serialDescriptor);
        boolean z = true;
        int i = 0;
        String strU = null;
        String strU2 = null;
        String strU3 = null;
        String strU4 = null;
        while (z) {
            int iW = k53VarC.w(serialDescriptor);
            if (iW == -1) {
                z = false;
            } else if (iW == 0) {
                strU = k53VarC.u(serialDescriptor, 0);
                i |= 1;
            } else if (iW == 1) {
                strU2 = k53VarC.u(serialDescriptor, 1);
                i |= 2;
            } else if (iW == 2) {
                strU3 = k53VarC.u(serialDescriptor, 2);
                i |= 4;
            } else {
                if (iW != 3) {
                    g8a.e(iW);
                    return null;
                }
                strU4 = k53VarC.u(serialDescriptor, 3);
                i |= 8;
            }
        }
        k53VarC.b(serialDescriptor);
        return new kb9(i, strU, strU2, strU3, strU4);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        kb9 kb9Var = (kb9) obj;
        kb9Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        l53 l53VarC = encoder.c(serialDescriptor);
        l53VarC.q(serialDescriptor, 0, kb9Var.a);
        l53VarC.q(serialDescriptor, 1, kb9Var.b);
        l53VarC.q(serialDescriptor, 2, kb9Var.c);
        l53VarC.q(serialDescriptor, 3, kb9Var.d);
        l53VarC.b(serialDescriptor);
    }
}
