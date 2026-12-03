package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonDecodingException;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class co6 implements KSerializer {
    public static final co6 a = new co6();
    public static final w99 b = swe.b("kotlinx.serialization.json.JsonLiteral", q99.l);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        qn6 qn6VarA = b0f.a(decoder);
        b bVarL = qn6VarA.l();
        if (bVarL instanceof bo6) {
            return (bo6) bVarL;
        }
        throw new JsonDecodingException(e0f.d(-1, "Unexpected JSON element, expected JsonLiteral, had " + yo9.a(bVarL.getClass()), null, null, qn6VarA.d().a.k ? e0f.g(-1, bVarL.toString()).toString() : null));
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        bo6 bo6Var = (bo6) obj;
        bo6Var.getClass();
        String str = bo6Var.c;
        b0f.b(encoder);
        if (bo6Var.a) {
            encoder.F(str);
            return;
        }
        SerialDescriptor serialDescriptor = bo6Var.b;
        if (serialDescriptor != null) {
            encoder.x(serialDescriptor).F(str);
            return;
        }
        str.getClass();
        Long lX = zob.x(10, str);
        if (lX != null) {
            encoder.B(lX.longValue());
            return;
        }
        ngc ngcVarI = iff.i(str);
        if (ngcVarI != null) {
            encoder.x(rgc.b).B(ngcVarI.a);
            return;
        }
        Double dH = yob.h(str);
        if (dH != null) {
            encoder.f(dH.doubleValue());
            return;
        }
        Boolean boolH0 = sob.h0(str);
        if (boolH0 != null) {
            encoder.j(boolH0.booleanValue());
        } else {
            encoder.F(str);
        }
    }
}
