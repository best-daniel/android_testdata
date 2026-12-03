package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gn6 implements KSerializer {
    public static final gn6 a = new gn6();
    public static final fn6 b = fn6.b;

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        b0f.a(decoder);
        return new a((List) new k40(wn6.a, 0).e(decoder));
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        a aVar = (a) obj;
        aVar.getClass();
        b0f.b(encoder);
        wn6 wn6Var = wn6.a;
        SerialDescriptor descriptor = wn6Var.getDescriptor();
        descriptor.getClass();
        d40 d40Var = new d40(descriptor, 1);
        int size = aVar.size();
        l53 l53VarZ = encoder.z(d40Var);
        Iterator<b> it = aVar.iterator();
        for (int i = 0; i < size; i++) {
            l53VarZ.h(d40Var, i, wn6Var, it.next());
        }
        l53VarZ.b(d40Var);
    }
}
