package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ig2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ float c;
    public final /* synthetic */ long d;

    public /* synthetic */ ig2(float f, ma5 ma5Var, long j) {
        this.a = 0;
        this.c = f;
        this.b = ma5Var;
        this.d = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        double d;
        int i = this.a;
        long j = this.d;
        iic iicVar = iic.a;
        float f = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                fw9 fw9Var = (fw9) obj;
                fw9Var.getClass();
                float fFloatValue = (((Number) ((ma5) obj2).invoke()).floatValue() * (f - 1.0f)) + 1.0f;
                fw9Var.m(fFloatValue);
                fw9Var.n(fFloatValue);
                fw9Var.v(j);
                break;
            case 1:
                fw9 fw9Var2 = (fw9) obj;
                fw9Var2.getClass();
                float fFloatValue2 = ((Number) ((ma5) obj2).invoke()).floatValue();
                float f2 = ((1.0f - f) * fFloatValue2) + f;
                fw9Var2.m(f2);
                fw9Var2.n(f2);
                fw9Var2.v(j);
                fw9Var2.b(fFloatValue2);
                break;
            default:
                jra jraVar = (jra) obj2;
                pc4 pc4Var = (pc4) obj;
                pc4Var.getClass();
                if (((obb) jraVar.a).k() != 0) {
                    ira iraVar = jraVar.b;
                    double d2 = f;
                    float f3 = (float) (iraVar.a * d2);
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((float) (iraVar.c * d2))) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32);
                    float fMax = (float) (Math.max(iraVar.b - iraVar.a, 0.0d) * d2);
                    fn9 fn9VarH = lq3.h(jFloatToRawIntBits, (((long) Float.floatToRawIntBits((float) (iraVar.d * d2))) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32));
                    double d3 = (iraVar.d * d2) / 2.0d;
                    double d4 = d3 * iraVar.e;
                    double d5 = d3 * iraVar.f;
                    double dIntBitsToFloat = Float.intBitsToFloat((int) (fn9VarH.d() & 4294967295L));
                    double d6 = ((double) (fn9VarH.d - fn9VarH.b)) / 2.0d;
                    double dB = pj1.b(d4, 0.0d, d6);
                    double d7 = d6;
                    double dB2 = pj1.b(d5, 0.0d, d7);
                    double d8 = fn9VarH.a;
                    double d9 = d8 + dB;
                    double d10 = fn9VarH.c;
                    double d11 = d10 - dB2;
                    double d12 = d11 - d9;
                    if (d12 <= 0.0d || Math.abs(dB - dB2) >= d12) {
                        d9 = d8 + d7;
                        d11 = d10 - d7;
                        d12 = d11 - d9;
                        d = d7;
                    } else {
                        d7 = dB2;
                        d = dB;
                    }
                    double dMax = (d - d7) / Math.max(d12, 0.001d);
                    double dSqrt = Math.sqrt(Math.max(1.0d - (dMax * dMax), 0.0d));
                    double degrees = Math.toDegrees(Math.atan2(-dSqrt, dMax));
                    double degrees2 = Math.toDegrees(Math.atan2(dSqrt, dMax));
                    ko koVarA = oo.a();
                    float f4 = (float) ((d * dMax) + d9);
                    double d13 = d * dSqrt;
                    koVarA.j(f4, (float) (dIntBitsToFloat - d13));
                    koVarA.i((float) ((dMax * d7) + d11), (float) (dIntBitsToFloat - (d7 * dSqrt)));
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits((float) (dIntBitsToFloat - d7))) & 4294967295L) | (Float.floatToRawIntBits((float) (d11 - d7)) << 32);
                    float f5 = (float) (d7 * 2.0d);
                    koVarA.e(lq3.h(jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L)), (float) degrees, (float) (degrees2 - degrees));
                    koVarA.i(f4, (float) (dIntBitsToFloat + d13));
                    long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits((float) (dIntBitsToFloat - d))) & 4294967295L) | (Float.floatToRawIntBits((float) (d9 - d)) << 32);
                    float f6 = (float) (d * 2.0d);
                    koVarA.e(lq3.h(jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32)), (float) degrees2, (float) ((degrees + 360.0d) - degrees2));
                    koVarA.f();
                    pc4.N0(pc4Var, koVarA, this.d, 0.0f, null, 60);
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ ig2(Object obj, float f, long j, int i) {
        this.a = i;
        this.b = obj;
        this.c = f;
        this.d = j;
    }
}
