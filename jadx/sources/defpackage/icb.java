package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class icb implements kd5 {
    public static final icb a;
    private static final SerialDescriptor descriptor;

    static {
        icb icbVar = new icb();
        a = icbVar;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.pickle.client.protocol.wire.SocialActivityUnreadResponse", icbVar, 1);
        pluginGeneratedSerialDescriptor.k("unread", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{va6.a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        k53 k53VarC = decoder.c(serialDescriptor);
        boolean z = true;
        int i = 0;
        int iP = 0;
        while (z) {
            int iW = k53VarC.w(serialDescriptor);
            if (iW == -1) {
                z = false;
            } else {
                if (iW != 0) {
                    g8a.e(iW);
                    return null;
                }
                iP = k53VarC.p(serialDescriptor, 0);
                i = 1;
            }
        }
        k53VarC.b(serialDescriptor);
        return new kcb(i, iP);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        kcb kcbVar = (kcb) obj;
        kcbVar.getClass();
        int i = kcbVar.a;
        SerialDescriptor serialDescriptor = descriptor;
        l53 l53VarC = encoder.c(serialDescriptor);
        if (l53VarC.E(serialDescriptor) || i != 0) {
            l53VarC.k(0, i, serialDescriptor);
        }
        l53VarC.b(serialDescriptor);
    }
}
