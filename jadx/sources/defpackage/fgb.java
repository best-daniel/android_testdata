package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fgb implements kd5 {
    public static final fgb a;
    private static final SerialDescriptor descriptor;

    static {
        fgb fgbVar = new fgb();
        a = fgbVar;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.pickle.client.protocol.wire.SocialUserLookupChat", fgbVar, 3);
        pluginGeneratedSerialDescriptor.k("state", true);
        pluginGeneratedSerialDescriptor.k("room_id", true);
        pluginGeneratedSerialDescriptor.k("role", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        lob lobVar = lob.a;
        return new KSerializer[]{lobVar, zye.g(lobVar), zye.g(lobVar)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        k53 k53VarC = decoder.c(serialDescriptor);
        boolean z = true;
        int i = 0;
        String strU = null;
        String str = null;
        String str2 = null;
        while (z) {
            int iW = k53VarC.w(serialDescriptor);
            if (iW == -1) {
                z = false;
            } else if (iW == 0) {
                strU = k53VarC.u(serialDescriptor, 0);
                i |= 1;
            } else if (iW == 1) {
                str = (String) k53VarC.x(serialDescriptor, 1, lob.a, str);
                i |= 2;
            } else {
                if (iW != 2) {
                    g8a.e(iW);
                    return null;
                }
                str2 = (String) k53VarC.x(serialDescriptor, 2, lob.a, str2);
                i |= 4;
            }
        }
        k53VarC.b(serialDescriptor);
        return new hgb(i, strU, str, str2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        hgb hgbVar = (hgb) obj;
        hgbVar.getClass();
        String str = hgbVar.c;
        String str2 = hgbVar.b;
        String str3 = hgbVar.a;
        SerialDescriptor serialDescriptor = descriptor;
        l53 l53VarC = encoder.c(serialDescriptor);
        if (l53VarC.E(serialDescriptor) || !rg6.d(str3, "")) {
            l53VarC.q(serialDescriptor, 0, str3);
        }
        if (l53VarC.E(serialDescriptor) || str2 != null) {
            l53VarC.r(serialDescriptor, 1, lob.a, str2);
        }
        if (l53VarC.E(serialDescriptor) || str != null) {
            l53VarC.r(serialDescriptor, 2, lob.a, str);
        }
        l53VarC.b(serialDescriptor);
    }
}
