package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ck implements qi1 {
    public Canvas a = dk.a;
    public Rect b;
    public Rect c;

    @Override // defpackage.qi1
    public final void a(ko koVar, rbc rbcVar) {
        Canvas canvas = this.a;
        if (koVar instanceof ko) {
            canvas.drawPath(koVar.a, gfc.e(rbcVar));
        } else {
            g8a.r("Unable to obtain android.graphics.Path");
        }
    }

    @Override // defpackage.qi1
    public final void b(float f, float f2) {
        this.a.scale(f, f2);
    }

    @Override // defpackage.qi1
    public final void c(float f) {
        this.a.rotate(f);
    }

    @Override // defpackage.qi1
    public final void d(float f, float f2, float f3, float f4, float f5, float f6, rbc rbcVar) {
        this.a.drawRoundRect(f, f2, f3, f4, f5, f6, (Paint) rbcVar.c);
    }

    @Override // defpackage.qi1
    public final void e(ko koVar, int i) {
        Canvas canvas = this.a;
        if (koVar instanceof ko) {
            canvas.clipPath(koVar.a, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
        } else {
            g8a.r("Unable to obtain android.graphics.Path");
        }
    }

    @Override // defpackage.qi1
    public final void f(float f, float f2, float f3, float f4, float f5, float f6, rbc rbcVar) {
        this.a.drawArc(f, f2, f3, f4, f5, f6, false, (Paint) rbcVar.c);
    }

    @Override // defpackage.qi1
    public final void g(float f, float f2, float f3, float f4, rbc rbcVar) {
        this.a.drawRect(f, f2, f3, f4, gfc.e(rbcVar));
    }

    @Override // defpackage.qi1
    public final void h(fn9 fn9Var, rbc rbcVar) {
        this.a.saveLayer(fn9Var.a, fn9Var.b, fn9Var.c, fn9Var.d, (Paint) rbcVar.c, 31);
    }

    @Override // defpackage.qi1
    public final void i() {
        this.a.save();
    }

    @Override // defpackage.qi1
    public final void j() {
        this.a.disableZ();
    }

    @Override // defpackage.qi1
    public final void k(float[] fArr) {
        if (mcf.d(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        x09.e(matrix, fArr);
        this.a.concat(matrix);
    }

    @Override // defpackage.qi1
    public final void l(float f, long j, rbc rbcVar) {
        this.a.drawCircle(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), f, (Paint) rbcVar.c);
    }

    @Override // defpackage.qi1
    public final void m(float f, float f2, float f3, float f4, int i) {
        this.a.clipRect(f, f2, f3, f4, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.qi1
    public final void n(float f, float f2) {
        this.a.translate(f, f2);
    }

    @Override // defpackage.qi1
    public final void o() {
        this.a.restore();
    }

    @Override // defpackage.qi1
    public final void q(fn fnVar, long j, long j2, long j3, rbc rbcVar) {
        if (this.b == null) {
            this.b = new Rect();
            this.c = new Rect();
        }
        Canvas canvas = this.a;
        Bitmap bitmapB = q78.b(fnVar);
        Rect rect = this.b;
        rect.getClass();
        int i = (int) (j >> 32);
        rect.left = i;
        int i2 = (int) (j & 4294967295L);
        rect.top = i2;
        rect.right = i + ((int) (j2 >> 32));
        rect.bottom = i2 + ((int) (j2 & 4294967295L));
        Rect rect2 = this.c;
        rect2.getClass();
        rect2.left = 0;
        rect2.top = 0;
        rect2.right = (int) (j3 >> 32);
        rect2.bottom = (int) (j3 & 4294967295L);
        canvas.drawBitmap(bitmapB, rect, rect2, (Paint) rbcVar.c);
    }

    @Override // defpackage.qi1
    public final void r(long j, long j2, rbc rbcVar) {
        this.a.drawLine(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), (Paint) rbcVar.c);
    }

    @Override // defpackage.qi1
    public final void s() {
        this.a.enableZ();
    }

    @Override // defpackage.qi1
    public final void t(fn fnVar, rbc rbcVar) {
        this.a.drawBitmap(q78.b(fnVar), Float.intBitsToFloat(0), Float.intBitsToFloat(0), (Paint) rbcVar.c);
    }
}
