package defpackage;

import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c19 implements kd5 {
    public static final c19 a;
    private static final SerialDescriptor descriptor;

    static {
        c19 c19Var = new c19();
        a = c19Var;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.pickle.client.app.PlansValues", c19Var, 1);
        pluginGeneratedSerialDescriptor.k("plans", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{e19.b[0].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        k53 k53VarC = decoder.c(serialDescriptor);
        ex6[] ex6VarArr = e19.b;
        boolean z = true;
        int i = 0;
        Map map = null;
        while (z) {
            int iW = k53VarC.w(serialDescriptor);
            if (iW == -1) {
                z = false;
            } else {
                if (iW != 0) {
                    g8a.e(iW);
                    return null;
                }
                map = (Map) k53VarC.A(serialDescriptor, 0, (KSerializer) ex6VarArr[0].getValue(), map);
                i = 1;
            }
        }
        k53VarC.b(serialDescriptor);
        return new e19(i, map);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        e19 e19Var = (e19) obj;
        e19Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        l53 l53VarC = encoder.c(serialDescriptor);
        l53VarC.h(serialDescriptor, 0, (KSerializer) e19.b[0].getValue(), e19Var.a);
        l53VarC.b(serialDescriptor);
    }
}
