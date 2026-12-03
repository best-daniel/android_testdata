package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ap4 implements kd5 {
    public static final ap4 a;
    private static final SerialDescriptor descriptor;

    static {
        ap4 ap4Var = new ap4();
        a = ap4Var;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.pickle.client.app.EnergyValues", ap4Var, 2);
        pluginGeneratedSerialDescriptor.k("pct", false);
        pluginGeneratedSerialDescriptor.k("exhausted", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{zye.g(va6.a), cx0.a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        k53 k53VarC = decoder.c(serialDescriptor);
        boolean z = true;
        int i = 0;
        boolean zS = false;
        Integer num = null;
        while (z) {
            int iW = k53VarC.w(serialDescriptor);
            if (iW == -1) {
                z = false;
            } else if (iW == 0) {
                num = (Integer) k53VarC.x(serialDescriptor, 0, va6.a, num);
                i |= 1;
            } else {
                if (iW != 1) {
                    g8a.e(iW);
                    return null;
                }
                zS = k53VarC.s(serialDescriptor, 1);
                i |= 2;
            }
        }
        k53VarC.b(serialDescriptor);
        return new cp4(i, num, zS);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        cp4 cp4Var = (cp4) obj;
        cp4Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        l53 l53VarC = encoder.c(serialDescriptor);
        l53VarC.r(serialDescriptor, 0, va6.a, cp4Var.a);
        l53VarC.p(serialDescriptor, 1, cp4Var.b);
        l53VarC.b(serialDescriptor);
    }
}
