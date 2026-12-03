package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dh implements kd5 {
    public static final dh a;
    private static final SerialDescriptor descriptor;

    static {
        dh dhVar = new dh();
        a = dhVar;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.pickle.client.protocol.wire.AgentRequestOption", dhVar, 8);
        pluginGeneratedSerialDescriptor.k("id", false);
        pluginGeneratedSerialDescriptor.k("label", false);
        pluginGeneratedSerialDescriptor.k("icon_image", true);
        pluginGeneratedSerialDescriptor.k("icon_asset", true);
        pluginGeneratedSerialDescriptor.k("icon", true);
        pluginGeneratedSerialDescriptor.k("action", true);
        pluginGeneratedSerialDescriptor.k("emoji", true);
        pluginGeneratedSerialDescriptor.k("label_text", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        lob lobVar = lob.a;
        return new KSerializer[]{lobVar, lobVar, zye.g(lobVar), zye.g(lobVar), zye.g(lobVar), zye.g(lobVar), zye.g(lobVar), zye.g(lobVar)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        k53 k53VarC = decoder.c(serialDescriptor);
        Object obj = null;
        boolean z = true;
        int i = 0;
        String strU = null;
        String strU2 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        while (z) {
            int iW = k53VarC.w(serialDescriptor);
            switch (iW) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strU = k53VarC.u(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    strU2 = k53VarC.u(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    str = (String) k53VarC.x(serialDescriptor, 2, lob.a, str);
                    i |= 4;
                    break;
                case 3:
                    str2 = (String) k53VarC.x(serialDescriptor, 3, lob.a, str2);
                    i |= 8;
                    break;
                case 4:
                    str3 = (String) k53VarC.x(serialDescriptor, 4, lob.a, str3);
                    i |= 16;
                    break;
                case 5:
                    str4 = (String) k53VarC.x(serialDescriptor, 5, lob.a, str4);
                    i |= 32;
                    break;
                case 6:
                    str5 = (String) k53VarC.x(serialDescriptor, 6, lob.a, str5);
                    i |= 64;
                    break;
                case 7:
                    str6 = (String) k53VarC.x(serialDescriptor, 7, lob.a, str6);
                    i |= 128;
                    break;
                default:
                    g8a.e(iW);
                    return obj;
            }
            obj = null;
        }
        k53VarC.b(serialDescriptor);
        return new fh(i, strU, strU2, str, str2, str3, str4, str5, str6);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        fh fhVar = (fh) obj;
        fhVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        l53 l53VarC = encoder.c(serialDescriptor);
        String str = fhVar.a;
        String str2 = fhVar.h;
        String str3 = fhVar.g;
        String str4 = fhVar.f;
        String str5 = fhVar.e;
        String str6 = fhVar.d;
        String str7 = fhVar.c;
        l53VarC.q(serialDescriptor, 0, str);
        l53VarC.q(serialDescriptor, 1, fhVar.b);
        if (l53VarC.E(serialDescriptor) || str7 != null) {
            l53VarC.r(serialDescriptor, 2, lob.a, str7);
        }
        if (l53VarC.E(serialDescriptor) || str6 != null) {
            l53VarC.r(serialDescriptor, 3, lob.a, str6);
        }
        if (l53VarC.E(serialDescriptor) || str5 != null) {
            l53VarC.r(serialDescriptor, 4, lob.a, str5);
        }
        if (l53VarC.E(serialDescriptor) || str4 != null) {
            l53VarC.r(serialDescriptor, 5, lob.a, str4);
        }
        if (l53VarC.E(serialDescriptor) || str3 != null) {
            l53VarC.r(serialDescriptor, 6, lob.a, str3);
        }
        if (l53VarC.E(serialDescriptor) || str2 != null) {
            l53VarC.r(serialDescriptor, 7, lob.a, str2);
        }
        l53VarC.b(serialDescriptor);
    }
}
