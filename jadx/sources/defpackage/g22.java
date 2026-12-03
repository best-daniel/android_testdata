package defpackage;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g22 implements kd5 {
    public static final g22 a;
    private static final SerialDescriptor descriptor;

    static {
        g22 g22Var = new g22();
        a = g22Var;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.pickle.client.protocol.chat.ChatHistoryDelta", g22Var, 10);
        pluginGeneratedSerialDescriptor.k("v", false);
        pluginGeneratedSerialDescriptor.k("items", false);
        pluginGeneratedSerialDescriptor.k("reactions", false);
        pluginGeneratedSerialDescriptor.k("card_states", false);
        pluginGeneratedSerialDescriptor.k("next_after", false);
        pluginGeneratedSerialDescriptor.k("has_more", false);
        pluginGeneratedSerialDescriptor.k("head_seq", false);
        pluginGeneratedSerialDescriptor.k("log_epoch", true);
        pluginGeneratedSerialDescriptor.k("projection_version", false);
        pluginGeneratedSerialDescriptor.k("read_seq", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        ex6[] ex6VarArr = i22.k;
        va6 va6Var = va6.a;
        return new KSerializer[]{va6Var, ex6VarArr[1].getValue(), ex6VarArr[2].getValue(), ex6VarArr[3].getValue(), va6Var, cx0.a, va6Var, zye.g(lob.a), va6Var, zye.g(va6Var)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        k53 k53VarC = decoder.c(serialDescriptor);
        ex6[] ex6VarArr = i22.k;
        Integer num = null;
        boolean z = true;
        String str = null;
        int i = 0;
        int iP = 0;
        List list = null;
        List list2 = null;
        List list3 = null;
        int iP2 = 0;
        boolean zS = false;
        int iP3 = 0;
        int iP4 = 0;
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
                    list = (List) k53VarC.A(serialDescriptor, 1, (KSerializer) ex6VarArr[1].getValue(), list);
                    i |= 2;
                    break;
                case 2:
                    list2 = (List) k53VarC.A(serialDescriptor, 2, (KSerializer) ex6VarArr[2].getValue(), list2);
                    i |= 4;
                    break;
                case 3:
                    list3 = (List) k53VarC.A(serialDescriptor, 3, (KSerializer) ex6VarArr[3].getValue(), list3);
                    i |= 8;
                    break;
                case 4:
                    iP2 = k53VarC.p(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    zS = k53VarC.s(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    iP3 = k53VarC.p(serialDescriptor, 6);
                    i |= 64;
                    break;
                case 7:
                    str = (String) k53VarC.x(serialDescriptor, 7, lob.a, str);
                    i |= 128;
                    break;
                case 8:
                    iP4 = k53VarC.p(serialDescriptor, 8);
                    i |= 256;
                    break;
                case 9:
                    num = (Integer) k53VarC.x(serialDescriptor, 9, va6.a, num);
                    i |= 512;
                    break;
                default:
                    g8a.e(iW);
                    return null;
            }
        }
        k53VarC.b(serialDescriptor);
        return new i22(i, iP, list, list2, list3, iP2, zS, iP3, str, iP4, num);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        i22 i22Var = (i22) obj;
        i22Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        l53 l53VarC = encoder.c(serialDescriptor);
        ex6[] ex6VarArr = i22.k;
        int i = i22Var.a;
        Integer num = i22Var.j;
        String str = i22Var.h;
        l53VarC.k(0, i, serialDescriptor);
        l53VarC.h(serialDescriptor, 1, (KSerializer) ex6VarArr[1].getValue(), i22Var.b);
        l53VarC.h(serialDescriptor, 2, (KSerializer) ex6VarArr[2].getValue(), i22Var.c);
        l53VarC.h(serialDescriptor, 3, (KSerializer) ex6VarArr[3].getValue(), i22Var.d);
        l53VarC.k(4, i22Var.e, serialDescriptor);
        l53VarC.p(serialDescriptor, 5, i22Var.f);
        l53VarC.k(6, i22Var.g, serialDescriptor);
        if (l53VarC.E(serialDescriptor) || str != null) {
            l53VarC.r(serialDescriptor, 7, lob.a, str);
        }
        l53VarC.k(8, i22Var.i, serialDescriptor);
        if (l53VarC.E(serialDescriptor) || num != null) {
            l53VarC.r(serialDescriptor, 9, va6.a, num);
        }
        l53VarC.b(serialDescriptor);
    }
}
