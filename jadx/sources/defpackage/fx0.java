package defpackage;

import android.text.Layout;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fx0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fx0(long j, float[] fArr, mo9 mo9Var, lo9 lo9Var) {
        this.a = 1;
        this.b = j;
        this.c = fArr;
        this.d = mo9Var;
        this.e = lo9Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        long j;
        boolean z;
        float fA;
        float fA2;
        b20 b20Var;
        int i = this.a;
        iic iicVar = iic.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (i) {
            case 0:
                fn9 fn9Var = (fn9) obj4;
                oo9 oo9Var = (oo9) obj3;
                long j2 = this.b;
                wu0 wu0Var = (wu0) obj2;
                nw6 nw6Var = (nw6) obj;
                nw6Var.a();
                float f = fn9Var.a;
                float f2 = fn9Var.b;
                si1 si1Var = nw6Var.a;
                ((h9d) si1Var.b.a).z(f, f2);
                try {
                    pc4.E(nw6Var, (fn) oo9Var.a, j2, 0L, 0.0f, wu0Var, 0, 890);
                    return iicVar;
                } finally {
                    ((h9d) si1Var.b.a).z(-f, -f2);
                }
            case 1:
                float[] fArr = (float[]) obj4;
                mo9 mo9Var = (mo9) obj3;
                lo9 lo9Var = (lo9) obj2;
                pr8 pr8Var = (pr8) obj;
                int i2 = pr8Var.b;
                fo foVar = pr8Var.a;
                int iE = pr8Var.c;
                long j3 = this.b;
                int iF = i2 > p5c.f(j3) ? pr8Var.b : p5c.f(j3);
                if (iE >= p5c.e(j3)) {
                    iE = p5c.e(j3);
                }
                long jD = faf.d(pr8Var.d(iF), pr8Var.d(iE));
                int i3 = mo9Var.a;
                d5c d5cVar = foVar.d;
                int iF2 = p5c.f(jD);
                int iE2 = p5c.e(jD);
                Layout layout = d5cVar.f;
                int length = layout.getText().length();
                if (iF2 < 0) {
                    p86.a("startOffset must be > 0");
                }
                if (iF2 >= length) {
                    p86.a("startOffset must be less than text length");
                }
                if (iE2 <= iF2) {
                    p86.a("endOffset must be greater than startOffset");
                }
                if (iE2 > length) {
                    p86.a("endOffset must be smaller or equal to text length");
                }
                if (fArr.length - i3 < (iE2 - iF2) * 4) {
                    p86.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int iG = d5cVar.g(iF2);
                int iG2 = d5cVar.g(iE2 - 1);
                ap5 ap5Var = new ap5(d5cVar);
                if (iG <= iG2) {
                    while (true) {
                        int lineStart = layout.getLineStart(iG);
                        int iF3 = d5cVar.f(iG);
                        int iMax = Math.max(iF2, lineStart);
                        int iMin = Math.min(iE2, iF3);
                        float fH = d5cVar.h(iG);
                        float fE = d5cVar.e(iG);
                        j = jD;
                        int i4 = i3;
                        boolean z2 = false;
                        boolean z3 = layout.getParagraphDirection(iG) == 1;
                        while (iMax < iMin) {
                            boolean zIsRtlCharAt = layout.isRtlCharAt(iMax);
                            if (!z3 || zIsRtlCharAt) {
                                if (z3 && zIsRtlCharAt) {
                                    z2 = false;
                                    float fA3 = ap5Var.a(iMax, false, false, false);
                                    z = z3;
                                    fA = ap5Var.a(iMax + 1, true, true, false);
                                    fA2 = fA3;
                                } else {
                                    z = z3;
                                    z2 = false;
                                    if (z || !zIsRtlCharAt) {
                                        fA = ap5Var.a(iMax, false, false, false);
                                        fA2 = ap5Var.a(iMax + 1, true, true, false);
                                    } else {
                                        fA2 = ap5Var.a(iMax, false, false, true);
                                        fA = ap5Var.a(iMax + 1, true, true, true);
                                    }
                                }
                                fArr[i4] = fA;
                                fArr[i4 + 1] = fH;
                                fArr[i4 + 2] = fA2;
                                fArr[i4 + 3] = fE;
                                i4 += 4;
                                iMax++;
                                z3 = z;
                            } else {
                                fA = ap5Var.a(iMax, z2, z2, true);
                                z = z3;
                                fA2 = ap5Var.a(iMax + 1, true, true, true);
                            }
                            z2 = false;
                            fArr[i4] = fA;
                            fArr[i4 + 1] = fH;
                            fArr[i4 + 2] = fA2;
                            fArr[i4 + 3] = fE;
                            i4 += 4;
                            iMax++;
                            z3 = z;
                        }
                        if (iG != iG2) {
                            iG++;
                            jD = j;
                            i3 = i4;
                        }
                    }
                } else {
                    j = jD;
                }
                int iD = (p5c.d(j) * 4) + mo9Var.a;
                for (int i5 = mo9Var.a; i5 < iD; i5 += 4) {
                    int i6 = i5 + 1;
                    float f3 = fArr[i6];
                    float f4 = lo9Var.a;
                    fArr[i6] = f3 + f4;
                    int i7 = i5 + 3;
                    fArr[i7] = fArr[i7] + f4;
                }
                mo9Var.a = iD;
                lo9Var.a = foVar.b() + lo9Var.a;
                return iicVar;
            default:
                long j4 = this.b;
                ko koVar = (ko) obj2;
                pc4 pc4Var = (pc4) obj;
                float fInvoke = ((p25) obj4).invoke();
                float fMax = (Math.max(Math.min(1.0f, fInvoke) - 0.4f, 0.0f) * 5.0f) / 3.0f;
                float fC = pj1.c(Math.abs(fInvoke) - 1.0f, 0.0f, 2.0f);
                float fPow = (((0.4f * fMax) - 0.25f) + (fC - (((float) Math.pow(fC, 2.0d)) / 4.0f))) * 0.5f;
                float f5 = fPow * 360.0f;
                float f6 = ((0.8f * fMax) + fPow) * 360.0f;
                float fMin = Math.min(1.0f, fMax);
                a50 a50Var = new a50();
                a50Var.a = f6;
                a50Var.b = fMin;
                float fFloatValue = ((Number) ((ykb) obj3).getValue()).floatValue();
                long jB0 = pc4Var.B0();
                b20 b20VarP0 = pc4Var.p0();
                long jL = b20VarP0.L();
                b20VarP0.B().i();
                try {
                    ((h9d) b20VarP0.a).w(fPow, jB0);
                    fn9 fn9VarG = lq3.g((pc4Var.k0(2.5f) / 2.0f) + pc4Var.k0(5.5f), zye.f(pc4Var.f()));
                    b20Var = b20VarP0;
                    try {
                        pc4.L(pc4Var, j4, f5, f6 - f5, fn9VarG.f(), fn9VarG.e(), fFloatValue, new apb(pc4Var.k0(2.5f), 0.0f, 0, 0, null, 26), 768);
                        s21.d(pc4Var, koVar, fn9VarG, j4, fFloatValue, a50Var);
                        ch0.u(b20Var, jL);
                        return iicVar;
                    } catch (Throwable th) {
                        th = th;
                        ch0.u(b20Var, jL);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    b20Var = b20VarP0;
                }
                break;
        }
    }

    public /* synthetic */ fx0(Object obj, Object obj2, long j, Object obj3, int i) {
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }
}
