package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gt3 extends utb implements bb5 {
    public final /* synthetic */ int a = 2;
    public Object b;
    public int c;
    public final /* synthetic */ float d;
    public Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt3(float f, f05 f05Var, mbb mbbVar, tnc tncVar, snc sncVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.d = f;
        this.b = f05Var;
        this.e = mbbVar;
        this.f = tncVar;
        this.g = sncVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        switch (i) {
            case 0:
                return new gt3(this.d, (ht3) obj3, (yia) obj2, jf3Var);
            case 1:
                return new gt3((uab) this.e, this.d, (Function1) obj3, (fja) obj2, jf3Var);
            default:
                return new gt3(this.d, (f05) this.b, (mbb) this.e, (tnc) obj3, (snc) obj2, jf3Var);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        xh3 xh3Var = (xh3) obj;
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((gt3) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    /* JADX WARN: Code duplicated, block: B:161:0x03b4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v9, types: [rab] */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        lo9 lo9Var;
        gu guVar;
        float f;
        m07 m07Var;
        int i;
        float fSignum;
        final lo9 lo9Var2;
        Object objC;
        Object obj2;
        float fFloatValue;
        float f2;
        int i2;
        List list;
        int i3 = this.a;
        float f3 = this.d;
        zh3 zh3Var = zh3.a;
        Object obj3 = this.f;
        Object obj4 = this.g;
        final int i4 = 0;
        switch (i3) {
            case 0:
                int i5 = this.c;
                if (i5 != 0) {
                    if (i5 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    guVar = (gu) this.e;
                    lo9Var = (lo9) this.b;
                    try {
                        mwc.g(obj);
                    } catch (CancellationException unused) {
                        lo9Var.a = ((Number) guVar.c()).floatValue();
                    }
                    f3 = lo9Var.a;
                    break;
                } else {
                    mwc.g(obj);
                    if (Math.abs(f3) > 1.0f) {
                        lo9 lo9Var3 = new lo9();
                        lo9Var3.a = f3;
                        lo9 lo9Var4 = new lo9();
                        gu guVarA = kid.a(0.0f, f3, 28);
                        try {
                            ht3 ht3Var = (ht3) obj3;
                            rq3 rq3Var = ht3Var.a;
                            dz dzVar = new dz(lo9Var4, (yia) obj4, lo9Var3, ht3Var);
                            this.b = lo9Var3;
                            this.e = guVarA;
                            this.c = 1;
                            if (m6f.d(guVarA, rq3Var, false, dzVar, this) == zh3Var) {
                                return zh3Var;
                            }
                            lo9Var = lo9Var3;
                            f3 = lo9Var.a;
                        } catch (CancellationException unused2) {
                            lo9Var = lo9Var3;
                            guVar = guVarA;
                            lo9Var.a = ((Number) guVar.c()).floatValue();
                        }
                    }
                }
                return new Float(f3);
            case 1:
                final Function1 function1 = (Function1) obj3;
                uab uabVar = (uab) this.e;
                m07 m07Var2 = uabVar.a;
                int i6 = this.c;
                if (i6 == 0) {
                    mwc.g(obj);
                    float fA = bmf.a(uabVar.b, f3);
                    switch (m07Var2.a) {
                        case 0:
                            f = 0.0f;
                            float fAbs = Math.abs(fA);
                            m07Var = m07Var2;
                            List list2 = ((p07) m07Var.b).g().k;
                            if (list2.isEmpty()) {
                                i = 0;
                            } else {
                                int size = list2.size();
                                int size2 = list2.size();
                                int i7 = 0;
                                for (int i8 = 0; i8 < size2; i8++) {
                                    i7 += ((l07) list2.get(i8)).q;
                                }
                                i = i7 / size;
                            }
                            float f4 = fAbs - i;
                            if (f4 < 0.0f) {
                                f4 = 0.0f;
                            }
                            fSignum = Math.signum(fA) * f4;
                            break;
                        default:
                            dr8 dr8Var = (dr8) m07Var2.b;
                            int iN = dr8Var.n();
                            y68 y68Var = dr8Var.m;
                            int i9 = ((vq8) ((tbb) y68Var).getValue()).c + iN;
                            if (i9 == 0) {
                                fSignum = 0.0f;
                                f = 0.0f;
                                m07Var2 = m07Var2;
                            } else {
                                f = 0.0f;
                                int i10 = dr8Var.e;
                                if (f3 < 0.0f) {
                                    i10++;
                                }
                                int iD = pj1.d(((int) (fA / i9)) + i10, 0, dr8Var.m());
                                dr8Var.n();
                                int i11 = ((vq8) ((tbb) y68Var).getValue()).c;
                                long j = i10;
                                long j2 = j - 1;
                                int i12 = (int) (j2 < 0 ? 0L : j2);
                                long j3 = j + 1;
                                if (j3 > 2147483647L) {
                                    j3 = 2147483647L;
                                }
                                int iAbs = Math.abs((pj1.d(pj1.d(iD, i12, (int) j3), 0, dr8Var.m()) - i10) * i9) - i9;
                                if (iAbs < 0) {
                                    iAbs = 0;
                                }
                                fSignum = iAbs == 0 ? iAbs : iAbs * Math.signum(f3);
                            }
                            m07Var = m07Var2;
                            break;
                    }
                    if (Float.isNaN(fSignum)) {
                        r86.c("calculateApproachOffset returned NaN. Please use a valid value.");
                    }
                    lo9Var2 = new lo9();
                    float fSignum2 = Math.signum(f3) * Math.abs(fSignum);
                    lo9Var2.a = fSignum2;
                    function1.invoke(new Float(fSignum2));
                    float f5 = lo9Var2.a;
                    ?? r4 = new Function1() { // from class: rab
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            int i13 = i4;
                            iic iicVar = iic.a;
                            Function1 function2 = function1;
                            lo9 lo9Var5 = lo9Var2;
                            float fFloatValue2 = ((Float) obj5).floatValue();
                            switch (i13) {
                                case 0:
                                    float f6 = lo9Var5.a - fFloatValue2;
                                    lo9Var5.a = f6;
                                    function2.invoke(Float.valueOf(f6));
                                    break;
                                default:
                                    float f7 = lo9Var5.a - fFloatValue2;
                                    lo9Var5.a = f7;
                                    function2.invoke(Float.valueOf(f7));
                                    break;
                            }
                            return iicVar;
                        }
                    };
                    this.b = lo9Var2;
                    this.c = 1;
                    objC = uabVar.c((fja) obj4, f5, this.d, r4, this);
                    if (objC != zh3Var) {
                    }
                    return zh3Var;
                }
                if (i6 != 1) {
                    if (i6 == 2) {
                        mwc.g(obj);
                        return obj;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                lo9 lo9Var5 = (lo9) this.b;
                mwc.g(obj);
                lo9Var2 = lo9Var5;
                f = 0.0f;
                m07Var = m07Var2;
                objC = obj;
                gu guVar2 = (gu) objC;
                float fFloatValue2 = ((Number) guVar2.c()).floatValue();
                switch (m07Var.a) {
                    case 0:
                        obj2 = obj4;
                        p07 p07Var = (p07) m07Var.b;
                        List list3 = p07Var.g().k;
                        mnf mnfVar = (mnf) m07Var.c;
                        int size3 = list3.size();
                        float f6 = Float.POSITIVE_INFINITY;
                        int i13 = 0;
                        float f7 = Float.NEGATIVE_INFINITY;
                        while (i13 < size3) {
                            l07 l07Var = (l07) list3.get(i13);
                            l07 l07Var2 = l07Var != null ? l07Var : null;
                            if (l07Var2 != null) {
                                f2 = fFloatValue2;
                                if (l07Var2.t) {
                                    list = list3;
                                    i2 = size3;
                                }
                                i13++;
                                fFloatValue2 = f2;
                                size3 = i2;
                                list3 = list;
                            } else {
                                f2 = fFloatValue2;
                            }
                            k07 k07VarG = p07Var.g();
                            int iE = (int) (k07VarG.p == an8.a ? k07VarG.e() & 4294967295L : k07VarG.e() >> 32);
                            int i14 = -p07Var.g().l;
                            i2 = size3;
                            int i15 = p07Var.g().q;
                            list = list3;
                            int i16 = l07Var.q;
                            int i17 = l07Var.p;
                            float f8 = f7;
                            int i18 = p07Var.g().n;
                            float fU = i17 - mnfVar.u(iE, i16, i14, i15);
                            f7 = (fU > f || fU <= f8) ? f8 : fU;
                            if (fU >= f && fU < f6) {
                                f6 = fU;
                            }
                            i13++;
                            fFloatValue2 = f2;
                            size3 = i2;
                            list3 = list;
                        }
                        float f9 = fFloatValue2;
                        float f10 = f7;
                        char c = Math.abs(f9) < ((k07) ((tbb) p07Var.f).getValue()).i.k0(400.0f) ? (char) 0 : f9 > f ? (char) 1 : (char) 2;
                        if (c == 0) {
                            if (Math.abs(f6) <= Math.abs(f10)) {
                                f10 = f6;
                            }
                        } else if (c == 1) {
                            f10 = f6;
                        } else if (c != 2) {
                            f10 = f;
                        }
                        if (f10 == Float.POSITIVE_INFINITY || f10 == Float.NEGATIVE_INFINITY) {
                            f10 = f;
                        }
                        fFloatValue = f10;
                        break;
                    default:
                        dr8 dr8Var2 = (dr8) m07Var.b;
                        mnf mnfVar2 = dr8Var2.l().n;
                        List list4 = dr8Var2.l().a;
                        int size4 = list4.size();
                        float f11 = Float.NEGATIVE_INFINITY;
                        float f12 = Float.POSITIVE_INFINITY;
                        while (i4 < size4) {
                            qs7 qs7Var = (qs7) list4.get(i4);
                            int iD2 = lof.d(dr8Var2.l());
                            Object obj5 = obj4;
                            int i19 = -dr8Var2.l().f;
                            int i20 = i4;
                            int i21 = dr8Var2.l().d;
                            List list5 = list4;
                            int i22 = dr8Var2.l().b;
                            int i23 = qs7Var.j;
                            dr8Var2.m();
                            float fU2 = i23 - mnfVar2.u(iD2, i22, i19, i21);
                            if (fU2 <= f && fU2 > f11) {
                                f11 = fU2;
                            }
                            if (fU2 >= f && fU2 < f12) {
                                f12 = fU2;
                            }
                            i4 = i20 + 1;
                            obj4 = obj5;
                            list4 = list5;
                        }
                        obj2 = obj4;
                        if (f11 == Float.NEGATIVE_INFINITY) {
                            f11 = f12;
                        }
                        if (f12 == Float.POSITIVE_INFINITY) {
                            f12 = f11;
                        }
                        if (!dr8Var2.d()) {
                            if (nof.d(dr8Var2, fFloatValue2)) {
                                f11 = f;
                                f12 = f11;
                            } else {
                                f12 = f;
                            }
                        }
                        if (!dr8Var2.b()) {
                            f11 = f;
                            if (!nof.d(dr8Var2, fFloatValue2)) {
                                f12 = f11;
                            }
                        }
                        Float fValueOf = Float.valueOf(f11);
                        Float fValueOf2 = Float.valueOf(f12);
                        float fFloatValue3 = fValueOf.floatValue();
                        float fFloatValue4 = fValueOf2.floatValue();
                        fFloatValue = ((Number) ((sq2) m07Var.c).invoke(Float.valueOf(fFloatValue2), Float.valueOf(fFloatValue3), Float.valueOf(fFloatValue4))).floatValue();
                        if (fFloatValue != fFloatValue3 && fFloatValue != fFloatValue4 && fFloatValue != f) {
                            r86.c("Final Snapping Offset Should Be one of " + fFloatValue3 + ", " + fFloatValue4 + " or 0.0");
                        }
                        if (fFloatValue == Float.POSITIVE_INFINITY || fFloatValue == Float.NEGATIVE_INFINITY) {
                            fFloatValue = f;
                        }
                        break;
                }
                if (Float.isNaN(fFloatValue)) {
                    r86.c("calculateSnapOffset returned NaN. Please use a valid value.");
                }
                lo9Var2.a = fFloatValue;
                float f13 = f;
                gu guVarE = kid.e(guVar2, f13, f13, 30);
                rib ribVar = uabVar.c;
                final int i24 = 1;
                Function1 function2 = new Function1() { // from class: rab
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        int i110 = i24;
                        iic iicVar = iic.a;
                        Function1 function3 = function1;
                        lo9 lo9Var6 = lo9Var2;
                        float fFloatValue5 = ((Float) obj6).floatValue();
                        switch (i110) {
                            case 0:
                                float f14 = lo9Var6.a - fFloatValue5;
                                lo9Var6.a = f14;
                                function3.invoke(Float.valueOf(f14));
                                break;
                            default:
                                float f15 = lo9Var6.a - fFloatValue5;
                                lo9Var6.a = f15;
                                function3.invoke(Float.valueOf(f15));
                                break;
                        }
                        return iicVar;
                    }
                };
                this.b = null;
                this.c = 2;
                Object objC2 = tze.c((fja) obj2, fFloatValue, fFloatValue, guVarE, ribVar, function2, this);
                if (objC2 != zh3Var) {
                    return objC2;
                }
                return zh3Var;
            default:
                mbb mbbVar = (mbb) this.e;
                snc sncVar = (snc) obj4;
                tnc tncVar = (tnc) obj3;
                Function1 function3 = tncVar.b;
                y68 y68Var2 = tncVar.c;
                int i25 = this.c;
                try {
                    if (i25 == 0) {
                        mwc.g(obj);
                        float f14 = this.d;
                        f05 f05Var = (f05) this.b;
                        zz9 zz9Var = new zz9(9, mbbVar, tncVar);
                        this.c = 1;
                        if (m6f.a(0.0f, 1.0f, f14, f05Var, zz9Var, this) == zh3Var) {
                            return zh3Var;
                        }
                    } else {
                        if (i25 != 1) {
                            oq3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mwc.g(obj);
                    }
                    mbbVar.m(1.0f);
                    if (((tbb) y68Var2).getValue() == sncVar) {
                        ((tbb) y68Var2).setValue(null);
                    }
                    function3.invoke(sncVar);
                    return iic.a;
                } catch (Throwable th) {
                    mbbVar.m(1.0f);
                    if (((tbb) y68Var2).getValue() == sncVar) {
                        ((tbb) y68Var2).setValue(null);
                    }
                    function3.invoke(sncVar);
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt3(float f, ht3 ht3Var, yia yiaVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.d = f;
        this.f = ht3Var;
        this.g = yiaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt3(uab uabVar, float f, Function1 function1, fja fjaVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.e = uabVar;
        this.d = f;
        this.f = function1;
        this.g = fjaVar;
    }
}
