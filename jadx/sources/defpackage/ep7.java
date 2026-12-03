package defpackage;

import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ep7 implements KSerializer {
    public final KSerializer a;
    public final KSerializer b;
    public final /* synthetic */ int c;
    public final gva d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ep7(KSerializer kSerializer, KSerializer kSerializer2, int i) {
        this(kSerializer, kSerializer2, (byte) 0);
        this.c = i;
        kSerializer.getClass();
        kSerializer2.getClass();
        switch (i) {
            case 1:
                this(kSerializer, kSerializer2, (byte) 0);
                SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[0];
                if (sob.K("kotlin.Pair")) {
                    oq3.n("Blank serial names are prohibited");
                    throw null;
                }
                ns2 ns2Var = new ns2("kotlin.Pair");
                ns2.a(ns2Var, "first", kSerializer.getDescriptor());
                ns2.a(ns2Var, "second", kSerializer2.getDescriptor());
                this.d = new gva("kotlin.Pair", cpb.d, ns2Var.c.size(), x40.M(serialDescriptorArr), ns2Var);
                return;
            default:
                this.d = swe.d("kotlin.collections.Map.Entry", cpb.f, new SerialDescriptor[0], new e86(18, kSerializer, kSerializer2));
                return;
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        Object dp7Var;
        SerialDescriptor descriptor = getDescriptor();
        k53 k53VarC = decoder.c(descriptor);
        Object obj = jof.a;
        Object objA = obj;
        Object objA2 = objA;
        while (true) {
            int iW = k53VarC.w(getDescriptor());
            if (iW == -1) {
                if (objA == obj) {
                    throw new SerializationException("Element 'key' is missing");
                }
                if (objA2 == obj) {
                    throw new SerializationException("Element 'value' is missing");
                }
                switch (this.c) {
                    case 0:
                        dp7Var = new dp7(objA, objA2);
                        break;
                    default:
                        dp7Var = new lr8(objA, objA2);
                        break;
                }
                k53VarC.b(descriptor);
                return dp7Var;
            }
            if (iW == 0) {
                objA = k53VarC.A(getDescriptor(), 0, this.a, null);
            } else {
                if (iW != 1) {
                    throw new SerializationException(oe9.j(iW, "Invalid index: "));
                }
                objA2 = k53VarC.A(getDescriptor(), 1, this.b, null);
            }
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        int i = this.c;
        return this.d;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Object key;
        Object value;
        l53 l53VarC = encoder.c(getDescriptor());
        SerialDescriptor descriptor = getDescriptor();
        KSerializer kSerializer = this.a;
        int i = this.c;
        switch (i) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                key = entry.getKey();
                break;
            default:
                lr8 lr8Var = (lr8) obj;
                lr8Var.getClass();
                key = lr8Var.a;
                break;
        }
        l53VarC.h(descriptor, 0, kSerializer, key);
        SerialDescriptor descriptor2 = getDescriptor();
        KSerializer kSerializer2 = this.b;
        switch (i) {
            case 0:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                value = entry2.getValue();
                break;
            default:
                lr8 lr8Var2 = (lr8) obj;
                lr8Var2.getClass();
                value = lr8Var2.b;
                break;
        }
        l53VarC.h(descriptor2, 1, kSerializer2, value);
        l53VarC.b(getDescriptor());
    }

    public ep7(KSerializer kSerializer, KSerializer kSerializer2, byte b) {
        this.a = kSerializer;
        this.b = kSerializer2;
    }
}
