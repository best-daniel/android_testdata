package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b01 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ b01(xh3 xh3Var, List list, ea0 ea0Var, boolean z, Context context, y68 y68Var) {
        this.a = 1;
        this.c = xh3Var;
        this.d = list;
        this.e = ea0Var;
        this.b = z;
        this.f = context;
        this.g = y68Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        Function1 function1;
        int i = this.a;
        boolean z = this.b;
        iic iicVar = iic.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (i) {
            case 0:
                final e11 e11Var = (e11) obj5;
                lgb lgbVar = (lgb) obj4;
                m01 m01Var = (m01) obj3;
                g01 g01Var = (g01) obj2;
                ykb ykbVar = (ykb) obj;
                final float fDoubleValue = (float) (((Number) ykbVar.getValue()).doubleValue() * ((double) e11Var.c));
                if (e11Var.n != fDoubleValue) {
                    e11Var.n = fDoubleValue;
                    ValueAnimator valueAnimator = e11Var.o;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    final float f = e11Var.m;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(e11.c0);
                    valueAnimatorOfFloat.setInterpolator(new o01());
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: p01
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                            valueAnimator2.getClass();
                            float fFloatValue = 1.0f;
                            if (valueAnimator2.getAnimatedFraction() < 1.0f) {
                                Object animatedValue = valueAnimator2.getAnimatedValue();
                                animatedValue.getClass();
                                fFloatValue = ((Float) animatedValue).floatValue();
                            }
                            float f2 = fDoubleValue;
                            float f3 = f;
                            float fC = hh3.c(f2, f3, fFloatValue, f3);
                            e11 e11Var2 = e11Var;
                            e11Var2.m = fC;
                            e11Var2.c();
                            e11Var2.a();
                        }
                    });
                    valueAnimatorOfFloat.start();
                    e11Var.o = valueAnimatorOfFloat;
                }
                if (lgbVar.a(((Number) ykbVar.getValue()).doubleValue(), z) && m01Var.h) {
                    m01Var.e(g01Var.f, tn6.a(Boolean.FALSE));
                }
                break;
            case 1:
                wye.e((xh3) obj5, null, null, new mk2((List) obj4, (ea0) obj3, this.b, (Context) obj2, (y68) obj, null), 3);
                break;
            default:
                String str = (String) obj5;
                rd6 rd6Var = (rd6) obj4;
                ma5 ma5Var = (ma5) obj3;
                iz2 iz2Var = (iz2) obj2;
                nr4 nr4Var = (nr4) obj;
                if (str != null) {
                    dt0 dt0Var = rd6Var.a;
                    d dVarA = tn6.a(Boolean.valueOf(!z));
                    dVarA.getClass();
                    if (zob.t(str, "local.", false)) {
                        dt0Var.h(sob.S(str, "local."), dVarA, null);
                    } else {
                        ag6 ag6Var = (ag6) dt0Var.a.get(str);
                        if (ag6Var != null && (function1 = ag6Var.b) != null) {
                            function1.invoke(dVarA);
                        }
                    }
                }
                ma5Var.invoke();
                ma maVar = rd6Var.b;
                List list = (List) iz2Var.i.get("change");
                if (list == null) {
                    list = bn4.a;
                }
                maVar.j(list, nr4Var);
                break;
        }
        return iicVar;
    }

    public /* synthetic */ b01(Object obj, Object obj2, boolean z, Object obj3, Object obj4, Object obj5, int i) {
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
    }
}
