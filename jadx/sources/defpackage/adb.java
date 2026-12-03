package defpackage;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class adb implements kd5 {
    public static final adb a;
    private static final SerialDescriptor descriptor;

    static {
        adb adbVar = new adb();
        a = adbVar;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.pickle.client.protocol.wire.SocialFriendsResponse", adbVar, 3);
        pluginGeneratedSerialDescriptor.k("friends", true);
        pluginGeneratedSerialDescriptor.k("birthdays_this_week", true);
        pluginGeneratedSerialDescriptor.k("friends_reward_granted", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        ex6[] ex6VarArr = cdb.d;
        return new KSerializer[]{ex6VarArr[0].getValue(), zye.g((KSerializer) ex6VarArr[1].getValue()), zye.g(cx0.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        k53 k53VarC = decoder.c(serialDescriptor);
        ex6[] ex6VarArr = cdb.d;
        boolean z = true;
        int i = 0;
        List list = null;
        List list2 = null;
        Boolean bool = null;
        while (z) {
            int iW = k53VarC.w(serialDescriptor);
            if (iW == -1) {
                z = false;
            } else if (iW == 0) {
                list = (List) k53VarC.A(serialDescriptor, 0, (KSerializer) ex6VarArr[0].getValue(), list);
                i |= 1;
            } else if (iW == 1) {
                list2 = (List) k53VarC.x(serialDescriptor, 1, (KSerializer) ex6VarArr[1].getValue(), list2);
                i |= 2;
            } else {
                if (iW != 2) {
                    g8a.e(iW);
                    return null;
                }
                bool = (Boolean) k53VarC.x(serialDescriptor, 2, cx0.a, bool);
                i |= 4;
            }
        }
        k53VarC.b(serialDescriptor);
        return new cdb(i, list, list2, bool);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        cdb cdbVar = (cdb) obj;
        cdbVar.getClass();
        Boolean bool = cdbVar.c;
        List list = cdbVar.b;
        List list2 = cdbVar.a;
        SerialDescriptor serialDescriptor = descriptor;
        l53 l53VarC = encoder.c(serialDescriptor);
        ex6[] ex6VarArr = cdb.d;
        if (l53VarC.E(serialDescriptor) || !rg6.d(list2, bn4.a)) {
            l53VarC.h(serialDescriptor, 0, (KSerializer) ex6VarArr[0].getValue(), list2);
        }
        if (l53VarC.E(serialDescriptor) || list != null) {
            l53VarC.r(serialDescriptor, 1, (KSerializer) ex6VarArr[1].getValue(), list);
        }
        if (l53VarC.E(serialDescriptor) || bool != null) {
            l53VarC.r(serialDescriptor, 2, cx0.a, bool);
        }
        l53VarC.b(serialDescriptor);
    }
}
