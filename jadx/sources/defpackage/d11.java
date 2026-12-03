package defpackage;

import android.view.ScaleGestureDetector;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d11 extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public float a;
    public float b;
    public final /* synthetic */ e11 c;

    public d11(e11 e11Var) {
        this.c = e11Var;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        scaleGestureDetector.getClass();
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        float focusX = scaleGestureDetector.getFocusX();
        float focusY = scaleGestureDetector.getFocusY();
        float f = this.a;
        float f2 = this.b;
        e11 e11Var = this.c;
        float fC = pj1.c(e11Var.y * scaleFactor, e11Var.z, 1.0f);
        float f3 = fC / e11Var.y;
        e11Var.A = ((e11Var.A + f) * f3) - focusX;
        e11Var.B = ((e11Var.B + f2) * f3) - focusY;
        e11Var.y = fC;
        e11Var.c();
        e11Var.a();
        this.a = scaleGestureDetector.getFocusX();
        this.b = scaleGestureDetector.getFocusY();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        scaleGestureDetector.getClass();
        this.c.Z.s = true;
        this.a = scaleGestureDetector.getFocusX();
        this.b = scaleGestureDetector.getFocusY();
        return true;
    }
}
