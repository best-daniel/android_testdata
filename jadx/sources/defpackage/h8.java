package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h8 implements kd5 {
    public static final h8 a;
    private static final SerialDescriptor descriptor;

    static {
        h8 h8Var = new h8();
        a = h8Var;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.pickle.client.protocol.wire.AccountStateDto", h8Var, 7);
        pluginGeneratedSerialDescriptor.k("user_id", false);
        pluginGeneratedSerialDescriptor.k("account_lineage", true);
        pluginGeneratedSerialDescriptor.k("account_rev", false);
        pluginGeneratedSerialDescriptor.k("entry", false);
        pluginGeneratedSerialDescriptor.k("onboarding", true);
        pluginGeneratedSerialDescriptor.k("market", true);
        pluginGeneratedSerialDescriptor.k("character_room_id", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        lob lobVar = lob.a;
        return new KSerializer[]{lobVar, zye.g(gl7.a), va6.a, lobVar, hj8.a, zye.g(lobVar), lobVar};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        k53 k53VarC = decoder.c(serialDescriptor);
        boolean z = true;
        int i = 0;
        int iP = 0;
        String strU = null;
        Long l = null;
        String strU2 = null;
        jj8 jj8Var = null;
        String str = null;
        String strU3 = null;
        while (z) {
            int iW = k53VarC.w(serialDescriptor);
            switch (iW) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strU = k53VarC.u(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    l = (Long) k53VarC.x(serialDescriptor, 1, gl7.a, l);
                    i |= 2;
                    break;
                case 2:
                    iP = k53VarC.p(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    strU2 = k53VarC.u(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    jj8Var = (jj8) k53VarC.A(serialDescriptor, 4, hj8.a, jj8Var);
                    i |= 16;
                    break;
                case 5:
                    str = (String) k53VarC.x(serialDescriptor, 5, lob.a, str);
                    i |= 32;
                    break;
                case 6:
                    strU3 = k53VarC.u(serialDescriptor, 6);
                    i |= 64;
                    break;
                default:
                    g8a.e(iW);
                    return null;
            }
        }
        k53VarC.b(serialDescriptor);
        return new j8(i, strU, l, iP, strU2, jj8Var, str, strU3);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        j8 j8Var = (j8) obj;
        j8Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        l53 l53VarC = encoder.c(serialDescriptor);
        String str = j8Var.a;
        String str2 = j8Var.f;
        jj8 jj8Var = j8Var.e;
        Long l = j8Var.b;
        l53VarC.q(serialDescriptor, 0, str);
        if (l53VarC.E(serialDescriptor) || l != null) {
            l53VarC.r(serialDescriptor, 1, gl7.a, l);
        }
        l53VarC.k(2, j8Var.c, serialDescriptor);
        l53VarC.q(serialDescriptor, 3, j8Var.d);
        if (l53VarC.E(serialDescriptor) || !rg6.d(jj8Var, new jj8())) {
            l53VarC.h(serialDescriptor, 4, hj8.a, jj8Var);
        }
        if (l53VarC.E(serialDescriptor) || str2 != null) {
            l53VarC.r(serialDescriptor, 5, lob.a, str2);
        }
        l53VarC.q(serialDescriptor, 6, j8Var.g);
        l53VarC.b(serialDescriptor);
    }
}
