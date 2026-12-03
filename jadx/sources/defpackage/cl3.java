package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cl3 {
    public final zk a;
    public final i46 b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public t3c j;
    public f5c k;
    public qh8 l;
    public fn9 n;
    public fn9 o;
    public final Object c = new Object();
    public Function1 m = e43.g;
    public final CursorAnchorInfo.Builder p = new CursorAnchorInfo.Builder();
    public final float[] q = rr7.a();
    public final Matrix r = new Matrix();

    public cl3(zk zkVar, i46 i46Var) {
        this.a = zkVar;
        this.b = i46Var;
    }

    public final void a() {
        i46 i46Var = this.b;
        ex6 ex6Var = (ex6) i46Var.b;
        InputMethodManager inputMethodManager = (InputMethodManager) ex6Var.getValue();
        View view = (View) i46Var.d;
        if (inputMethodManager.isActive(view)) {
            Function1 function1 = this.m;
            float[] fArr = this.q;
            function1.invoke(new rr7(fArr));
            this.a.q(fArr);
            Matrix matrix = this.r;
            x09.e(matrix, fArr);
            t3c t3cVar = this.j;
            t3cVar.getClass();
            long j = t3cVar.b;
            qh8 qh8Var = this.l;
            qh8Var.getClass();
            f5c f5cVar = this.k;
            f5cVar.getClass();
            m48 m48Var = f5cVar.b;
            fn9 fn9Var = this.n;
            fn9Var.getClass();
            float f = fn9Var.d;
            float f2 = fn9Var.b;
            fn9 fn9Var2 = this.o;
            fn9Var2.getClass();
            boolean z = this.f;
            boolean z2 = this.g;
            boolean z3 = this.h;
            boolean z4 = this.i;
            CursorAnchorInfo.Builder builder = this.p;
            builder.reset();
            builder.setMatrix(matrix);
            p5c p5cVar = t3cVar.c;
            int iF = p5c.f(j);
            builder.setSelectionRange(iF, p5c.e(j));
            eu9 eu9Var = eu9.b;
            if (z && iF >= 0) {
                int iOriginalToTransformed = qh8Var.originalToTransformed(iF);
                fn9 fn9VarC = f5cVar.c(iOriginalToTransformed);
                float fC = pj1.c(fn9VarC.a, 0.0f, (int) (f5cVar.c >> 32));
                boolean zC = nlf.c(fn9Var, fC, fn9VarC.b);
                boolean zC2 = nlf.c(fn9Var, fC, fn9VarC.d);
                boolean z5 = f5cVar.a(iOriginalToTransformed) == eu9Var;
                int i = (zC || zC2) ? 1 : 0;
                if (!zC || !zC2) {
                    i |= 2;
                }
                if (z5) {
                    i |= 4;
                }
                float f3 = fn9VarC.b;
                float f4 = fn9VarC.d;
                builder.setInsertionMarkerLocation(fC, f3, f4, f4, i);
            }
            CursorAnchorInfo.Builder builder2 = builder;
            if (z2) {
                int iF2 = p5cVar != null ? p5c.f(p5cVar.a) : -1;
                int iE = p5cVar != null ? p5c.e(p5cVar.a) : -1;
                if (iF2 >= 0 && iF2 < iE) {
                    builder2.setComposingText(iF2, t3cVar.a.b.subSequence(iF2, iE));
                    int iOriginalToTransformed2 = qh8Var.originalToTransformed(iF2);
                    int iOriginalToTransformed3 = qh8Var.originalToTransformed(iE);
                    float[] fArr2 = new float[(iOriginalToTransformed3 - iOriginalToTransformed2) * 4];
                    m48Var.a(faf.d(iOriginalToTransformed2, iOriginalToTransformed3), fArr2);
                    while (iF2 < iE) {
                        int iOriginalToTransformed4 = qh8Var.originalToTransformed(iF2);
                        int i2 = (iOriginalToTransformed4 - iOriginalToTransformed2) * 4;
                        float f5 = fArr2[i2];
                        CursorAnchorInfo.Builder builder3 = builder2;
                        float f6 = fArr2[i2 + 1];
                        int i3 = iE;
                        float f7 = fArr2[i2 + 2];
                        float f8 = fArr2[i2 + 3];
                        int i4 = iF2;
                        int i5 = (fn9Var.a < f7 ? 1 : 0) & (f5 < fn9Var.c ? 1 : 0) & (f2 < f8 ? 1 : 0) & (f6 < f ? 1 : 0);
                        if (!nlf.c(fn9Var, f5, f6) || !nlf.c(fn9Var, f7, f8)) {
                            i5 |= 2;
                        }
                        if (f5cVar.a(iOriginalToTransformed4) == eu9Var) {
                            i5 |= 4;
                        }
                        builder3.addCharacterBounds(i4, f5, f6, f7, f8, i5);
                        builder2 = builder3;
                        iF2 = i4 + 1;
                        iE = i3;
                    }
                }
            }
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 33 && z3) {
                k5.l(builder2, fn9Var2);
            }
            if (i6 >= 34 && z4 && !fn9Var.h()) {
                int i7 = m48Var.f - 1;
                if (i7 < 0) {
                    i7 = 0;
                }
                int iD = pj1.d(m48Var.e(f2), 0, i7);
                int iD2 = pj1.d(m48Var.e(f), 0, i7);
                if (iD <= iD2) {
                    while (true) {
                        builder2.addVisibleLineBounds(f5cVar.f(iD), m48Var.f(iD), f5cVar.g(iD), m48Var.b(iD));
                        if (iD == iD2) {
                            break;
                        } else {
                            iD++;
                        }
                    }
                }
            }
            ((InputMethodManager) ex6Var.getValue()).updateCursorAnchorInfo(view, builder2.build());
            this.e = false;
        }
    }
}
