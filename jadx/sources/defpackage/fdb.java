package defpackage;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fdb implements kd5 {
    public static final fdb a;
    private static final SerialDescriptor descriptor;

    static {
        fdb fdbVar = new fdb();
        a = fdbVar;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.pickle.client.protocol.account.SocialHttpClient.ContactsMatchResponse", fdbVar, 1);
        pluginGeneratedSerialDescriptor.k("users", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{hdb.b[0].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        k53 k53VarC = decoder.c(serialDescriptor);
        ex6[] ex6VarArr = hdb.b;
        boolean z = true;
        int i = 0;
        List list = null;
        while (z) {
            int iW = k53VarC.w(serialDescriptor);
            if (iW == -1) {
                z = false;
            } else {
                if (iW != 0) {
                    g8a.e(iW);
                    return null;
                }
                list = (List) k53VarC.A(serialDescriptor, 0, (KSerializer) ex6VarArr[0].getValue(), list);
                i = 1;
            }
        }
        k53VarC.b(serialDescriptor);
        return new hdb(i, list);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        hdb hdbVar = (hdb) obj;
        hdbVar.getClass();
        List list = hdbVar.a;
        SerialDescriptor serialDescriptor = descriptor;
        l53 l53VarC = encoder.c(serialDescriptor);
        ex6[] ex6VarArr = hdb.b;
        if (l53VarC.E(serialDescriptor) || !rg6.d(list, bn4.a)) {
            l53VarC.h(serialDescriptor, 0, (KSerializer) ex6VarArr[0].getValue(), list);
        }
        l53VarC.b(serialDescriptor);
    }
}
