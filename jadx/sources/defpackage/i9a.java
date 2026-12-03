package defpackage;

import java.util.List;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i9a implements kd5 {
    public static final i9a a;
    private static final SerialDescriptor descriptor;

    static {
        i9a i9aVar = new i9a();
        a = i9aVar;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.pickle.client.app.SavedState", i9aVar, 5);
        pluginGeneratedSerialDescriptor.k("selected_tab", true);
        pluginGeneratedSerialDescriptor.k("tab_runs", true);
        pluginGeneratedSerialDescriptor.k("drawer_root_tabs", true);
        pluginGeneratedSerialDescriptor.k("composer_drafts", true);
        pluginGeneratedSerialDescriptor.k("drawer_open", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kd5
    public final KSerializer[] childSerializers() {
        ex6[] ex6VarArr = k9a.f;
        return new KSerializer[]{zye.g(lob.a), ex6VarArr[1].getValue(), ex6VarArr[2].getValue(), ex6VarArr[3].getValue(), cx0.a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        k53 k53VarC = decoder.c(serialDescriptor);
        ex6[] ex6VarArr = k9a.f;
        boolean z = true;
        int i = 0;
        boolean zS = false;
        String str = null;
        Map map = null;
        List list = null;
        Map map2 = null;
        while (z) {
            int iW = k53VarC.w(serialDescriptor);
            if (iW == -1) {
                z = false;
            } else if (iW == 0) {
                str = (String) k53VarC.x(serialDescriptor, 0, lob.a, str);
                i |= 1;
            } else if (iW == 1) {
                map = (Map) k53VarC.A(serialDescriptor, 1, (KSerializer) ex6VarArr[1].getValue(), map);
                i |= 2;
            } else if (iW == 2) {
                list = (List) k53VarC.A(serialDescriptor, 2, (KSerializer) ex6VarArr[2].getValue(), list);
                i |= 4;
            } else if (iW == 3) {
                map2 = (Map) k53VarC.A(serialDescriptor, 3, (KSerializer) ex6VarArr[3].getValue(), map2);
                i |= 8;
            } else {
                if (iW != 4) {
                    g8a.e(iW);
                    return null;
                }
                zS = k53VarC.s(serialDescriptor, 4);
                i |= 16;
            }
        }
        k53VarC.b(serialDescriptor);
        return new k9a(i, str, map, list, map2, zS);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        k9a k9aVar = (k9a) obj;
        k9aVar.getClass();
        boolean z = k9aVar.e;
        Map map = k9aVar.d;
        List list = k9aVar.c;
        Map map2 = k9aVar.b;
        String str = k9aVar.a;
        SerialDescriptor serialDescriptor = descriptor;
        l53 l53VarC = encoder.c(serialDescriptor);
        ex6[] ex6VarArr = k9a.f;
        if (l53VarC.E(serialDescriptor) || str != null) {
            l53VarC.r(serialDescriptor, 0, lob.a, str);
        }
        boolean zE = l53VarC.E(serialDescriptor);
        cn4 cn4Var = cn4.a;
        if (zE || !rg6.d(map2, cn4Var)) {
            l53VarC.h(serialDescriptor, 1, (KSerializer) ex6VarArr[1].getValue(), map2);
        }
        if (l53VarC.E(serialDescriptor) || !rg6.d(list, bn4.a)) {
            l53VarC.h(serialDescriptor, 2, (KSerializer) ex6VarArr[2].getValue(), list);
        }
        if (l53VarC.E(serialDescriptor) || !rg6.d(map, cn4Var)) {
            l53VarC.h(serialDescriptor, 3, (KSerializer) ex6VarArr[3].getValue(), map);
        }
        if (l53VarC.E(serialDescriptor) || z) {
            l53VarC.p(serialDescriptor, 4, z);
        }
        l53VarC.b(serialDescriptor);
    }
}
