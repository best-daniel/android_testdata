package defpackage;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.encoding.Decoder;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a2 implements KSerializer {
    public abstract Object a();

    public abstract int b(Object obj);

    public abstract Iterator c(Object obj);

    public abstract int d(Object obj);

    @Override // kotlinx.serialization.KSerializer
    public Object deserialize(Decoder decoder) {
        return e(decoder);
    }

    public final Object e(Decoder decoder) {
        Object objA = a();
        int iB = b(objA);
        k53 k53VarC = decoder.c(getDescriptor());
        while (true) {
            int iW = k53VarC.w(getDescriptor());
            if (iW == -1) {
                k53VarC.b(getDescriptor());
                return h(objA);
            }
            f(k53VarC, iW + iB, objA);
        }
    }

    public abstract void f(k53 k53Var, int i, Object obj);

    public abstract Object g(Object obj);

    public abstract Object h(Object obj);
}
