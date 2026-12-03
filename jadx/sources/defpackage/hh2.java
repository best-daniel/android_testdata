package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hh2 implements kd5 {
    public static final hh2 a;
    private static final SerialDescriptor descriptor;

    static {
        hh2 hh2Var = new hh2();
        a = hh2Var;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.pickle.client.protocol.wire.ChatReplyDraft", hh2Var, 9);
        pluginGeneratedSerialDescriptor.k("entryId", false);
        pluginGeneratedSerialDescriptor.k("partIndex", false);
        pluginGeneratedSerialDescriptor.k("quoteText", false);
        pluginGeneratedSerialDescriptor.k("quoteRole", false);
        pluginGeneratedSerialDescriptor.k("quoteName", true);
        pluginGeneratedSerialDescriptor.k("targetSeq", true);
        pluginGeneratedSerialDescriptor.k("resumeSeq", true);
        pluginGeneratedSerialDescriptor.k("quoteKind", true);
        pluginGeneratedSerialDescriptor.k("quotePath", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        lob lobVar = lob.a;
        va6 va6Var = va6.a;
        return new KSerializer[]{lobVar, va6Var, lobVar, lobVar, zye.g(lobVar), zye.g(va6Var), zye.g(va6Var), zye.g(lobVar), zye.g(lobVar)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        k53 k53VarC = decoder.c(serialDescriptor);
        Object obj = null;
        boolean z = true;
        String str = null;
        String strU = null;
        String strU2 = null;
        String strU3 = null;
        String str2 = null;
        Integer num = null;
        Integer num2 = null;
        String str3 = null;
        int i = 0;
        int iP = 0;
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
                    iP = k53VarC.p(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    strU2 = k53VarC.u(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    strU3 = k53VarC.u(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    str2 = (String) k53VarC.x(serialDescriptor, 4, lob.a, str2);
                    i |= 16;
                    break;
                case 5:
                    num = (Integer) k53VarC.x(serialDescriptor, 5, va6.a, num);
                    i |= 32;
                    break;
                case 6:
                    num2 = (Integer) k53VarC.x(serialDescriptor, 6, va6.a, num2);
                    i |= 64;
                    break;
                case 7:
                    str3 = (String) k53VarC.x(serialDescriptor, 7, lob.a, str3);
                    i |= 128;
                    break;
                case 8:
                    str = (String) k53VarC.x(serialDescriptor, 8, lob.a, str);
                    i |= 256;
                    break;
                default:
                    g8a.e(iW);
                    return obj;
            }
            obj = null;
        }
        k53VarC.b(serialDescriptor);
        return new jh2(i, strU, iP, strU2, strU3, str2, num, num2, str3, str);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        jh2 jh2Var = (jh2) obj;
        jh2Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        l53 l53VarC = encoder.c(serialDescriptor);
        String str = jh2Var.a;
        String str2 = jh2Var.i;
        String str3 = jh2Var.h;
        Integer num = jh2Var.g;
        Integer num2 = jh2Var.f;
        String str4 = jh2Var.e;
        l53VarC.q(serialDescriptor, 0, str);
        l53VarC.k(1, jh2Var.b, serialDescriptor);
        l53VarC.q(serialDescriptor, 2, jh2Var.c);
        l53VarC.q(serialDescriptor, 3, jh2Var.d);
        if (l53VarC.E(serialDescriptor) || str4 != null) {
            l53VarC.r(serialDescriptor, 4, lob.a, str4);
        }
        if (l53VarC.E(serialDescriptor) || num2 != null) {
            l53VarC.r(serialDescriptor, 5, va6.a, num2);
        }
        if (l53VarC.E(serialDescriptor) || num != null) {
            l53VarC.r(serialDescriptor, 6, va6.a, num);
        }
        if (l53VarC.E(serialDescriptor) || str3 != null) {
            l53VarC.r(serialDescriptor, 7, lob.a, str3);
        }
        if (l53VarC.E(serialDescriptor) || str2 != null) {
            l53VarC.r(serialDescriptor, 8, lob.a, str2);
        }
        l53VarC.b(serialDescriptor);
    }
}
