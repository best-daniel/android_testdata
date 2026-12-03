package defpackage;

import java.util.ArrayList;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.json.JsonDecodingException;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cob extends nrf implements qn6 {
    public final ym6 a;
    public final p2d b;
    public final qc c;
    public final z71 d;
    public int e;
    public ee f;
    public final kn6 g;
    public final un6 h;

    public cob(ym6 ym6Var, p2d p2dVar, qc qcVar, SerialDescriptor serialDescriptor, ee eeVar) {
        serialDescriptor.getClass();
        this.a = ym6Var;
        this.b = p2dVar;
        this.c = qcVar;
        this.d = ym6Var.b;
        this.e = -1;
        this.f = eeVar;
        kn6 kn6Var = ym6Var.a;
        this.g = kn6Var;
        this.h = kn6Var.e ? null : new un6(serialDescriptor);
    }

    @Override // defpackage.nrf, defpackage.k53
    public final Object A(SerialDescriptor serialDescriptor, int i, KSerializer kSerializer, Object obj) {
        tqf tqfVar = (tqf) this.c.d;
        serialDescriptor.getClass();
        kSerializer.getClass();
        boolean z = this.b == p2d.MAP && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) tqfVar.e;
            int i2 = tqfVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) tqfVar.d)[i2] = mm5.H1;
            }
        }
        Object objT = t(kSerializer);
        if (z) {
            int[] iArr2 = (int[]) tqfVar.e;
            int i3 = tqfVar.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                tqfVar.b = i4;
                if (i4 == ((Object[]) tqfVar.d).length) {
                    tqfVar.d();
                }
            }
            Object[] objArr = (Object[]) tqfVar.d;
            int i5 = tqfVar.b;
            objArr[i5] = ((kn6) tqfVar.c).k ? objT : gj4.Z;
            ((int[]) tqfVar.e)[i5] = -2;
        }
        return objT;
    }

    @Override // defpackage.nrf, kotlinx.serialization.encoding.Decoder
    public final byte B() {
        qc qcVar = this.c;
        long jK = qcVar.k();
        byte b = (byte) jK;
        if (jK == b) {
            return b;
        }
        qc.t(qcVar, "Failed to parse byte for input '" + jK + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.nrf, kotlinx.serialization.encoding.Decoder
    public final short C() {
        qc qcVar = this.c;
        long jK = qcVar.k();
        short s = (short) jK;
        if (jK == s) {
            return s;
        }
        qc.t(qcVar, "Failed to parse short for input '" + jK + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.nrf, kotlinx.serialization.encoding.Decoder
    public final float D() {
        qc qcVar = this.c;
        String strN = qcVar.n();
        try {
            float f = Float.parseFloat(strN);
            if (Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            qc.t(qcVar, e0f.h(Float.valueOf(f), null), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            qc.t(qcVar, ch0.f('\'', "Failed to parse type 'float' for input '", strN), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.nrf, kotlinx.serialization.encoding.Decoder
    public final double E() {
        qc qcVar = this.c;
        String strN = qcVar.n();
        try {
            double d = Double.parseDouble(strN);
            if (Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            qc.t(qcVar, e0f.h(Double.valueOf(d), null), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            qc.t(qcVar, ch0.f('\'', "Failed to parse type 'double' for input '", strN), 0, null, 6);
            throw null;
        }
    }

    @Override // kotlinx.serialization.encoding.Decoder, defpackage.k53
    public final z71 a() {
        return this.d;
    }

    @Override // defpackage.nrf, defpackage.k53
    public final void b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (serialDescriptor.f() == 0 && i6f.d(this.a, serialDescriptor)) {
            while (w(serialDescriptor) != -1) {
            }
        }
        qc qcVar = this.c;
        if (qcVar.K()) {
            e0f.f(qcVar, "");
            throw null;
        }
        qcVar.j(this.b.b);
        tqf tqfVar = (tqf) qcVar.d;
        int i = tqfVar.b;
        int[] iArr = (int[]) tqfVar.e;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            tqfVar.b = i;
        }
        if (i != -1) {
            tqfVar.b = i - 1;
        }
    }

    @Override // defpackage.nrf, kotlinx.serialization.encoding.Decoder
    public final k53 c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        ym6 ym6Var = this.a;
        p2d p2dVarG = gmf.g(ym6Var, serialDescriptor);
        qc qcVar = this.c;
        tqf tqfVar = (tqf) qcVar.d;
        int i = tqfVar.b + 1;
        tqfVar.b = i;
        if (i == ((Object[]) tqfVar.d).length) {
            tqfVar.d();
        }
        ((Object[]) tqfVar.d)[i] = serialDescriptor;
        qcVar.j(p2dVarG.a);
        if (qcVar.B() == 4) {
            qc.t(qcVar, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int iOrdinal = p2dVarG.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
            return new cob(ym6Var, p2dVarG, qcVar, serialDescriptor, this.f);
        }
        return (this.b == p2dVarG && ym6Var.a.e) ? this : new cob(ym6Var, p2dVarG, qcVar, serialDescriptor, this.f);
    }

    @Override // defpackage.qn6
    public final ym6 d() {
        return this.a;
    }

    @Override // defpackage.nrf, kotlinx.serialization.encoding.Decoder
    public final boolean f() {
        boolean z;
        boolean z2;
        qc qcVar = this.c;
        int iJ = qcVar.J();
        String str = (String) qcVar.g;
        if (iJ == str.length()) {
            qc.t(qcVar, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(iJ) == '\"') {
            iJ++;
            z = true;
        } else {
            z = false;
        }
        int iF = qcVar.F(iJ);
        if (iF >= str.length() || iF == -1) {
            qc.t(qcVar, "EOF", 0, null, 6);
            throw null;
        }
        int i = iF + 1;
        int iCharAt = str.charAt(iF) | ' ';
        if (iCharAt == 102) {
            qcVar.f(i, "alse");
            z2 = false;
        } else {
            if (iCharAt != 116) {
                qc.t(qcVar, "Expected valid boolean literal prefix, but had '" + qcVar.n() + '\'', 0, null, 6);
                throw null;
            }
            qcVar.f(i, "rue");
            z2 = true;
        }
        if (!z) {
            return z2;
        }
        if (qcVar.b == str.length()) {
            qc.t(qcVar, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(qcVar.b) == '\"') {
            qcVar.b++;
            return z2;
        }
        qc.t(qcVar, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // defpackage.nrf, kotlinx.serialization.encoding.Decoder
    public final char g() {
        qc qcVar = this.c;
        String strN = qcVar.n();
        if (strN.length() == 1) {
            return strN.charAt(0);
        }
        qc.t(qcVar, ch0.f('\'', "Expected single char, but got '", strN), 0, null, 6);
        throw null;
    }

    @Override // defpackage.nrf, kotlinx.serialization.encoding.Decoder
    public final int h(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return i6f.c(serialDescriptor, this.a, q(), " at path ".concat(((tqf) this.c.d).a()));
    }

    @Override // defpackage.qn6
    public final b l() {
        kn6 kn6Var = this.a.a;
        b0 b0Var = new b0();
        b0Var.c = this.c;
        b0Var.a = kn6Var.c;
        return b0Var.f();
    }

    @Override // defpackage.nrf, kotlinx.serialization.encoding.Decoder
    public final int n() {
        qc qcVar = this.c;
        long jK = qcVar.k();
        int i = (int) jK;
        if (jK == i) {
            return i;
        }
        qc.t(qcVar, "Failed to parse int for input '" + jK + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.nrf, kotlinx.serialization.encoding.Decoder
    public final String q() {
        boolean z = this.g.c;
        qc qcVar = this.c;
        return z ? qcVar.o() : qcVar.m();
    }

    @Override // defpackage.nrf, kotlinx.serialization.encoding.Decoder
    public final long r() {
        return this.c.k();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0137  */
    /* JADX WARN: Code duplicated, block: B:46:0x0138  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x0138, please report this as an issue */
    @Override // kotlinx.serialization.encoding.Decoder
    public final Object t(KSerializer kSerializer) {
        String message;
        String strA;
        ym6 ym6Var = this.a;
        qc qcVar = this.c;
        tqf tqfVar = (tqf) qcVar.d;
        kSerializer.getClass();
        try {
            if (!(kSerializer instanceof x3)) {
                return kSerializer.deserialize(this);
            }
            String strC = jqf.c(ym6Var, ((x3) kSerializer).getDescriptor());
            String strA2 = qcVar.A(strC, this.g.c);
            if (strA2 != null) {
                try {
                    KSerializer kSerializerA = kqf.a((x3) kSerializer, this, strA2);
                    ee eeVar = new ee(5);
                    eeVar.b = strC;
                    this.f = eeVar;
                    return kSerializerA.deserialize(this);
                } catch (SerializationException e) {
                    String message2 = e.getMessage();
                    message2.getClass();
                    String strT = sob.T(sob.d0(message2, '\n'), ".");
                    String message3 = e.getMessage();
                    message3.getClass();
                    qc.t(qcVar, strT, 0, sob.a0('\n', message3, ""), 2);
                    throw null;
                }
            }
            String strC2 = jqf.c(ym6Var, ((x3) kSerializer).getDescriptor());
            b bVarL = l();
            String strB = ((x3) kSerializer).getDescriptor().b();
            if (!(bVarL instanceof c)) {
                throw new JsonDecodingException(e0f.d(-1, "Expected " + yo9.a(c.class).g() + ", but had " + yo9.a(bVarL.getClass()).g() + " as the serialized body of " + strB, tqfVar.a(), null, ym6Var.a.k ? e0f.g(-1, bVarL.toString()).toString() : null));
            }
            c cVar = (c) bVarL;
            b bVar = (b) cVar.get(strC2);
            if (bVar != null) {
                d dVarH = tn6.h(bVar);
                strA = dVarH instanceof JsonNull ? null : dVarH.a();
            }
            try {
                return qcf.f(ym6Var, strC2, cVar, kqf.a((x3) kSerializer, this, strA));
            } catch (SerializationException e2) {
                String message4 = e2.getMessage();
                message4.getClass();
                throw new JsonDecodingException(e0f.d(-1, message4, null, null, ym6Var.a.k ? e0f.g(-1, cVar.toString()).toString() : null));
            }
            message = e.getMessage();
            message.getClass();
            if (sob.z(message, "at path", false)) {
                throw e;
            }
            throw new MissingFieldException(e.getMessage() + " at path: " + tqfVar.a(), e, e.a, e.b);
        } catch (MissingFieldException e3) {
            message = e3.getMessage();
            message.getClass();
            if (sob.z(message, "at path", false)) {
                throw e3;
            }
            throw new MissingFieldException(e3.getMessage() + " at path: " + tqfVar.a(), e3, e3.a, e3.b);
        }
    }

    @Override // defpackage.nrf, kotlinx.serialization.encoding.Decoder
    public final boolean v() {
        un6 un6Var = this.h;
        return ((un6Var != null ? un6Var.b : false) || this.c.L(true)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:169:0x02a5 A[EDGE_INSN: B:169:0x02a5->B:170:0x02a6 BREAK  A[LOOP:2: B:153:0x0249->B:200:?]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.k53
    public final int w(SerialDescriptor serialDescriptor) {
        boolean z;
        boolean z2;
        char c;
        String strC;
        qc qcVar = this.c;
        tqf tqfVar = (tqf) qcVar.d;
        serialDescriptor.getClass();
        p2d p2dVar = this.b;
        int iOrdinal = p2dVar.ordinal();
        char c2 = ':';
        int i = 0;
        zK = false;
        boolean zK = false;
        boolean z3 = true;
        int iB = -1;
        if (iOrdinal == 0) {
            boolean zK2 = qcVar.K();
            while (true) {
                boolean zD = qcVar.d();
                un6 un6Var = this.h;
                if (zD) {
                    kn6 kn6Var = this.g;
                    boolean z4 = kn6Var.c;
                    String strO = z4 ? qcVar.o() : qcVar.g();
                    qcVar.j(c2);
                    ym6 ym6Var = this.a;
                    int i2 = iB;
                    iB = i6f.b(serialDescriptor, ym6Var, strO);
                    if (iB != -3) {
                        if (kn6Var.g) {
                            boolean zJ = serialDescriptor.j(iB);
                            SerialDescriptor serialDescriptorI = serialDescriptor.i(iB);
                            if (zJ && !serialDescriptorI.d() && qcVar.L(z3)) {
                                z = z3;
                            } else {
                                z = z3;
                                if (rg6.d(serialDescriptorI.a(), iva.d) && ((!serialDescriptorI.d() || !qcVar.L(false)) && (strC = qcVar.C(z4)) != null)) {
                                    int iB2 = i6f.b(serialDescriptorI, ym6Var, strC);
                                    boolean z5 = (ym6Var.a.e || !serialDescriptorI.d()) ? false : z;
                                    if (iB2 == -3 && (zJ || z5)) {
                                        qcVar.m();
                                    }
                                }
                            }
                            zK2 = qcVar.K();
                            z3 = false;
                        }
                        if (un6Var != null) {
                            lk4 lk4Var = un6Var.a;
                            if (iB < 64) {
                                lk4Var.a |= 1 << iB;
                            } else {
                                int i3 = (iB >>> 6) - 1;
                                long[] jArr = (long[]) lk4Var.d;
                                jArr[i3] = jArr[i3] | (1 << (iB & 63));
                            }
                        }
                    } else {
                        z = z3;
                        zK2 = false;
                    }
                    if (z3) {
                        if (!i6f.d(ym6Var, serialDescriptor)) {
                            ee eeVar = this.f;
                            if (eeVar == null || !rg6.d(eeVar.b, strO)) {
                                int i4 = tqfVar.b;
                                int[] iArr = (int[]) tqfVar.e;
                                if (iArr[i4] == -2) {
                                    iArr[i4] = i2;
                                    i4--;
                                    tqfVar.b = i4;
                                }
                                if (i4 != i2) {
                                    tqfVar.b = i4 + i2;
                                }
                                qcVar.s(sob.M(6, ((String) qcVar.g).subSequence(0, qcVar.b).toString(), strO), ch0.f('\'', "Encountered an unknown key '", strO), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.");
                                throw null;
                            }
                            eeVar.b = null;
                        }
                        ArrayList arrayList = new ArrayList();
                        byte B = qcVar.B();
                        if (B == 8 || B == 6) {
                            while (true) {
                                byte B2 = qcVar.B();
                                z2 = z;
                                if (B2 != z2) {
                                    c = 6;
                                    if (B2 == 8 || B2 == 6) {
                                        arrayList.add(Byte.valueOf(B2));
                                    } else if (B2 == 9) {
                                        if (((Number) jv2.W(arrayList)).byteValue() != 8) {
                                            qc.t(qcVar, "found ] instead of }", 0, null, 6);
                                            throw null;
                                        }
                                        ov2.F(arrayList);
                                    } else if (B2 == 7) {
                                        if (((Number) jv2.W(arrayList)).byteValue() != 6) {
                                            qc.t(qcVar, "found } instead of ]", 0, null, 6);
                                            throw null;
                                        }
                                        ov2.F(arrayList);
                                    } else if (B2 == 10) {
                                        qc.t(qcVar, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                        throw null;
                                    }
                                    qcVar.h();
                                    if (arrayList.size() == 0) {
                                        break;
                                    }
                                } else if (z4) {
                                    qcVar.n();
                                } else {
                                    qcVar.g();
                                }
                                z = z2;
                            }
                        } else {
                            qcVar.n();
                            z2 = z;
                            c = 6;
                        }
                        zK2 = qcVar.K();
                        z3 = z2;
                        iB = i2;
                        c2 = ':';
                    } else {
                        iB = i2;
                        z3 = z;
                        c2 = ':';
                    }
                } else {
                    int i5 = iB;
                    if (!zK2) {
                        if (un6Var == null) {
                            iB = i5;
                            break;
                        }
                        lk4 lk4Var2 = un6Var.a;
                        v22 v22Var = (v22) lk4Var2.c;
                        SerialDescriptor serialDescriptor2 = (SerialDescriptor) lk4Var2.b;
                        int iF = serialDescriptor2.f();
                        while (true) {
                            long j = lk4Var2.a;
                            if (j == -1) {
                                if (iF <= 64) {
                                    iB = i5;
                                    break;
                                }
                                long[] jArr2 = (long[]) lk4Var2.d;
                                int length = jArr2.length;
                                loop3: while (true) {
                                    if (i >= length) {
                                        iB = i5;
                                        break;
                                    }
                                    int i6 = i + 1;
                                    int i7 = i6 * 64;
                                    long j2 = jArr2[i];
                                    while (true) {
                                        if (j2 != -1) {
                                            int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j2);
                                            j2 |= 1 << iNumberOfTrailingZeros;
                                            int i8 = iNumberOfTrailingZeros + i7;
                                            if (((Boolean) v22Var.invoke(serialDescriptor2, Integer.valueOf(i8))).booleanValue()) {
                                                jArr2[i] = j2;
                                                iB = i8;
                                                break;
                                            }
                                        } else {
                                            jArr2[i] = j2;
                                            i = i6;
                                        }
                                    }
                                }
                            } else {
                                int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j);
                                lk4Var2.a |= 1 << iNumberOfTrailingZeros2;
                                if (((Boolean) v22Var.invoke(serialDescriptor2, Integer.valueOf(iNumberOfTrailingZeros2))).booleanValue()) {
                                    iB = iNumberOfTrailingZeros2;
                                    break;
                                }
                            }
                        }
                    } else {
                        e0f.f(qcVar, "object");
                        throw null;
                    }
                }
            }
        } else if (iOrdinal != 2) {
            boolean zK3 = qcVar.K();
            if (qcVar.d()) {
                int i9 = this.e;
                if (i9 != -1 && !zK3) {
                    qc.t(qcVar, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                iB = i9 + 1;
                this.e = iB;
            } else if (zK3) {
                e0f.f(qcVar, "array");
                throw null;
            }
        } else {
            int i10 = this.e;
            Object[] objArr = i10 % 2 != 0;
            if (objArr != true) {
                qcVar.j(':');
            } else if (i10 != -1) {
                zK = qcVar.K();
            }
            if (qcVar.d()) {
                if (objArr != false) {
                    int i11 = this.e;
                    int i12 = qcVar.b;
                    if (i11 == -1) {
                        if (zK) {
                            qc.t(qcVar, "Unexpected leading comma", i12, null, 4);
                            throw null;
                        }
                    } else if (!zK) {
                        qc.t(qcVar, "Expected comma after the key-value pair", i12, null, 4);
                        throw null;
                    }
                }
                iB = this.e + 1;
                this.e = iB;
            } else if (zK) {
                e0f.f(qcVar, "object");
                throw null;
            }
        }
        if (p2dVar != p2d.MAP) {
            ((int[]) tqfVar.e)[tqfVar.b] = iB;
        }
        return iB;
    }

    @Override // defpackage.nrf, kotlinx.serialization.encoding.Decoder
    public final Decoder y(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return eob.a(serialDescriptor) ? new rn6(this.c, this.a) : this;
    }
}
