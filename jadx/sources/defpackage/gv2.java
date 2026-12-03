package defpackage;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gv2 extends a2 {
    public final KSerializer a;

    public gv2(KSerializer kSerializer) {
        this.a = kSerializer;
    }

    @Override // defpackage.a2
    public void f(k53 k53Var, int i, Object obj) {
        i(i, obj, k53Var.A(getDescriptor(), i, this.a, null));
    }

    public abstract void i(int i, Object obj, Object obj2);

    @Override // kotlinx.serialization.KSerializer
    public void serialize(Encoder encoder, Object obj) {
        int iD = d(obj);
        SerialDescriptor descriptor = getDescriptor();
        l53 l53VarZ = encoder.z(descriptor);
        Iterator itC = c(obj);
        for (int i = 0; i < iD; i++) {
            l53VarZ.h(getDescriptor(), i, this.a, itC.next());
        }
        l53VarZ.b(descriptor);
    }
}
