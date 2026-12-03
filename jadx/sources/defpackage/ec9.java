package defpackage;

import android.graphics.Bitmap;
import androidx.compose.runtime.j;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ec9 {
    public static final rib l = uhd.g(1.0f, 246.74011f, null, 4);
    public static final rib m = new rib(1.0f, 246.74011f, Float.valueOf(0.001f));
    public static final rq3 n = new rq3(new a50(4));
    public final long a;
    public final float b;
    public final long c;
    public final long d;
    public final float e;
    public final float f;
    public final mbb g;
    public final y68 h;
    public float i;
    public long j;
    public ekb k;

    public ec9(Bitmap bitmap, long j, float f, float f2) {
        bitmap.getClass();
        this.a = j;
        this.b = f;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(bitmap.getWidth())) << 32) | (((long) Float.floatToRawIntBits(bitmap.getHeight())) & 4294967295L);
        this.c = jFloatToRawIntBits;
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (j & 4294967295L)) - f) / 2.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (j >> 32)) - f) / 2.0f)) << 32);
        this.d = jFloatToRawIntBits2;
        int i = (int) (jFloatToRawIntBits >> 32);
        int i2 = (int) (jFloatToRawIntBits & 4294967295L);
        float fMin = Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        float f3 = fMin <= 0.0f ? 1.0f : f / fMin;
        this.e = f3;
        this.f = Math.max(4.0f * f3, f2);
        this.g = j.b(f3);
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i) * f3)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i2) * f3)) & 4294967295L);
        this.h = j.f(new nh8((((long) Float.floatToRawIntBits(((f - Float.intBitsToFloat((int) (jFloatToRawIntBits3 >> 32))) / 2.0f) + Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(((f - Float.intBitsToFloat((int) (jFloatToRawIntBits3 & 4294967295L))) / 2.0f) + Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L)))) & 4294967295L)));
        this.i = f3;
        this.j = 0L;
    }

    public static float a(long j, boolean z) {
        return Float.intBitsToFloat((int) (z ? j >> 32 : j & 4294967295L));
    }

    public final long b() {
        return ((nh8) ((tbb) this.h).getValue()).a;
    }

    public final long c(float f) {
        long j = this.d;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float f2 = this.b;
        long j2 = this.c;
        float fMin = Math.min((fIntBitsToFloat + f2) - (Float.intBitsToFloat((int) (j2 >> 32)) * f), Float.intBitsToFloat((int) (j >> 32)));
        return (((long) Float.floatToRawIntBits(Math.min((Float.intBitsToFloat((int) (j & 4294967295L)) + f2) - (Float.intBitsToFloat((int) (j2 & 4294967295L)) * f), Float.intBitsToFloat((int) (j & 4294967295L))))) & 4294967295L) | (Float.floatToRawIntBits(fMin) << 32);
    }

    public final void d(float f, boolean z) {
        long jB = b();
        ((tbb) this.h).setValue(new nh8(z ? nh8.a(jB, f, 0.0f, 2) : nh8.a(jB, 0.0f, f, 1)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object e(long j, long j2, kf3 kf3Var) {
        bc9 bc9Var;
        if (kf3Var instanceof bc9) {
            bc9Var = (bc9) kf3Var;
            int i = bc9Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bc9Var.c = i - Integer.MIN_VALUE;
            } else {
                bc9Var = new bc9(this, kf3Var);
            }
        } else {
            bc9Var = new bc9(this, kf3Var);
        }
        bc9 bc9Var2 = bc9Var;
        Object obj = bc9Var2.a;
        int i2 = bc9Var2.c;
        iic iicVar = iic.a;
        if (i2 != 0) {
            if (i2 == 1) {
                mwc.g(obj);
                return iicVar;
            }
            if (i2 == 2) {
                mwc.g(obj);
                return iicVar;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        mbb mbbVar = this.g;
        final float fC = pj1.c(mbbVar.k(), this.e, this.f);
        float fK = mbbVar.k();
        zh3 zh3Var = zh3.a;
        if (fC == fK) {
            x90 x90Var = new x90(this, j, null);
            bc9Var2.c = 2;
            if (qkf.d(x90Var, bc9Var2) == zh3Var) {
                return zh3Var;
            }
        } else {
            final float fK2 = mbbVar.k();
            final long jB = b();
            long jF = nh8.f(j2, nh8.h(fC / fK2, nh8.f(j2, jB)));
            long jC = c(fC);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jF >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jC >> 32));
            long j3 = this.d;
            float fC2 = pj1.c(fIntBitsToFloat, fIntBitsToFloat2, Float.intBitsToFloat((int) (j3 >> 32)));
            final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(pj1.c(Float.intBitsToFloat((int) (jF & 4294967295L)), Float.intBitsToFloat((int) (jC & 4294967295L)), Float.intBitsToFloat((int) (j3 & 4294967295L))))) & 4294967295L) | (Float.floatToRawIntBits(fC2) << 32);
            bb5 bb5Var = new bb5() { // from class: zb9
                @Override // defpackage.bb5
                public final Object invoke(Object obj2, Object obj3) {
                    float fFloatValue = ((Float) obj2).floatValue();
                    ((Float) obj3).getClass();
                    float fC3 = dcf.c(fK2, fC, fFloatValue);
                    ec9 ec9Var = this.a;
                    ec9Var.g.m(fC3);
                    long jF2 = rmf.f(jB, jFloatToRawIntBits, fFloatValue);
                    ((tbb) ec9Var.h).setValue(new nh8(jF2));
                    return iic.a;
                }
            };
            bc9Var2.c = 1;
            if (m6f.c(0.0f, 1.0f, m, bb5Var, bc9Var2, 4) == zh3Var) {
                return zh3Var;
            }
        }
        return iicVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x011b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object f(boolean z, float f, kf3 kf3Var) {
        dc9 dc9Var;
        float fA;
        lo9 lo9Var;
        float f2;
        lo9 lo9Var2;
        float f3;
        float f4;
        final boolean z2 = z;
        if (kf3Var instanceof dc9) {
            dc9Var = (dc9) kf3Var;
            int i = dc9Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                dc9Var.Z = i - Integer.MIN_VALUE;
            } else {
                dc9Var = new dc9(this, kf3Var);
            }
        } else {
            dc9Var = new dc9(this, kf3Var);
        }
        dc9 dc9Var2 = dc9Var;
        Object obj = dc9Var2.X;
        int i2 = dc9Var2.Z;
        final int i3 = 1;
        iic iicVar = iic.a;
        zh3 zh3Var = zh3.a;
        if (i2 == 0) {
            mwc.g(obj);
            float fA2 = a(c(this.g.k()), z2);
            fA = a(this.d, z2);
            float fA3 = a(b(), z2);
            final int i4 = 0;
            if (fA3 < fA2 || fA3 > fA) {
                float fC = pj1.c(fA3, fA2, fA);
                bb5 bb5Var = new bb5(this) { // from class: ac9
                    public final /* synthetic */ ec9 b;

                    {
                        this.b = this;
                    }

                    @Override // defpackage.bb5
                    public final Object invoke(Object obj2, Object obj3) {
                        int i5 = i4;
                        iic iicVar2 = iic.a;
                        boolean z3 = z2;
                        ec9 ec9Var = this.b;
                        float fFloatValue = ((Float) obj2).floatValue();
                        ((Float) obj3).getClass();
                        switch (i5) {
                            case 0:
                                ec9Var.d(fFloatValue, z3);
                                break;
                            default:
                                ec9Var.d(fFloatValue, z3);
                                break;
                        }
                        return iicVar2;
                    }
                };
                dc9Var2.a = z2;
                dc9Var2.b = f;
                dc9Var2.c = fA2;
                dc9Var2.d = fA;
                dc9Var2.e = fA3;
                dc9Var2.Z = 1;
                if (m6f.a(fA3, fC, f, l, bb5Var, dc9Var2) == zh3Var) {
                    return zh3Var;
                }
                return iicVar;
            }
            if (f != 0.0f) {
                lo9 lo9Var3 = new lo9();
                lo9Var3.a = Float.NaN;
                lo9 lo9Var4 = new lo9();
                gu guVarA = kid.a(fA3, f, 28);
                xi6 xi6Var = new xi6(fA2, fA, lo9Var3, lo9Var4, this, z2);
                dc9Var2.f = lo9Var3;
                dc9Var2.g = lo9Var4;
                dc9Var2.a = z2;
                dc9Var2.b = f;
                dc9Var2.c = fA2;
                dc9Var2.d = fA;
                dc9Var2.e = fA3;
                dc9Var2.Z = 2;
                if (m6f.d(guVarA, n, false, xi6Var, dc9Var2) != zh3Var) {
                    lo9Var = lo9Var4;
                    f2 = f;
                    lo9Var2 = lo9Var3;
                    f3 = fA2;
                    f4 = fA3;
                }
                return zh3Var;
            }
            return iicVar;
        }
        if (i2 == 1) {
            mwc.g(obj);
            return iicVar;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                mwc.g(obj);
                return obj;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        f4 = dc9Var2.e;
        fA = dc9Var2.d;
        f3 = dc9Var2.c;
        f2 = dc9Var2.b;
        z2 = dc9Var2.a;
        lo9Var = dc9Var2.g;
        lo9Var2 = dc9Var2.f;
        mwc.g(obj);
        if (!Float.isNaN(lo9Var2.a)) {
            float f5 = lo9Var2.a;
            float f6 = lo9Var.a;
            bb5 bb5Var2 = new bb5(this) { // from class: ac9
                public final /* synthetic */ ec9 b;

                {
                    this.b = this;
                }

                @Override // defpackage.bb5
                public final Object invoke(Object obj2, Object obj3) {
                    int i5 = i3;
                    iic iicVar2 = iic.a;
                    boolean z3 = z2;
                    ec9 ec9Var = this.b;
                    float fFloatValue = ((Float) obj2).floatValue();
                    ((Float) obj3).getClass();
                    switch (i5) {
                        case 0:
                            ec9Var.d(fFloatValue, z3);
                            break;
                        default:
                            ec9Var.d(fFloatValue, z3);
                            break;
                    }
                    return iicVar2;
                }
            };
            dc9Var2.f = null;
            dc9Var2.g = null;
            dc9Var2.a = z2;
            dc9Var2.b = f2;
            dc9Var2.c = f3;
            dc9Var2.d = fA;
            dc9Var2.e = f4;
            dc9Var2.Z = 3;
            Object objA = m6f.a(f5, f5, f6, l, bb5Var2, dc9Var2);
            if (objA == zh3Var) {
                return zh3Var;
            }
            return objA;
        }
        return iicVar;
    }
}
