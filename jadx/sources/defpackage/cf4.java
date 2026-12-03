package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cf4 implements KSerializer {
    public static final cf4 a = new cf4();
    public static final w99 b = new w99("kotlin.time.Duration", q99.l);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        uue uueVar = ye4.b;
        String strQ = decoder.q();
        strQ.getClass();
        try {
            long jF = uof.f(strQ);
            if (jF == ye4.e) {
                throw new IllegalStateException("invariant failed");
            }
            return new ye4(jF);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(oe9.m("Invalid ISO duration string format: '", strQ, "'."), e);
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        long j = ((ye4) obj).a;
        uue uueVar = ye4.b;
        StringBuilder sb = new StringBuilder();
        if (j < 0) {
            sb.append('-');
        }
        sb.append("PT");
        long j2 = j < 0 ? ye4.j(j) : j;
        long jH = ye4.h(j2, df4.HOURS);
        boolean z = false;
        int iH = ye4.f(j2) ? 0 : (int) (ye4.h(j2, df4.MINUTES) % 60);
        int iH2 = ye4.f(j2) ? 0 : (int) (ye4.h(j2, df4.SECONDS) % 60);
        int iE = ye4.e(j2);
        if (ye4.f(j)) {
            jH = 9999999999999L;
        }
        boolean z2 = jH != 0;
        boolean z3 = (iH2 == 0 && iE == 0) ? false : true;
        if (iH != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(jH);
            sb.append('H');
        }
        if (z) {
            sb.append(iH);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            ye4.b(sb, iH2, iE, 9, "S", true);
        }
        encoder.F(sb.toString());
    }
}
