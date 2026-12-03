package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hub extends ir8 {
    public float X = 1.0f;
    public wu0 Y;
    public final fub f;
    public final long g;

    public hub(fub fubVar, long j) {
        this.f = fubVar;
        this.g = j;
    }

    @Override // defpackage.ir8
    public final boolean c(float f) {
        this.X = f;
        return true;
    }

    @Override // defpackage.ir8
    public final boolean e(wu0 wu0Var) {
        this.Y = wu0Var;
        return true;
    }

    @Override // defpackage.ir8
    public final long h() {
        return this.g;
    }

    @Override // defpackage.ir8
    public final void i(pc4 pc4Var) {
        int iSaveLayer;
        if (Float.intBitsToFloat((int) (pc4Var.f() >> 32)) <= 0.0f || Float.intBitsToFloat((int) (pc4Var.f() & 4294967295L)) <= 0.0f) {
            return;
        }
        Canvas canvasA = dk.a(pc4Var.p0().B());
        wu0 wu0Var = this.Y;
        if (wu0Var != null || this.X < 1.0f) {
            Paint paint = new Paint();
            paint.setAlpha(pj1.d((int) (this.X * 255.0f), 0, 255));
            paint.setColorFilter(wu0Var != null ? wu0Var.a : null);
            iSaveLayer = canvasA.saveLayer(0.0f, 0.0f, Float.intBitsToFloat((int) (pc4Var.f() >> 32)), Float.intBitsToFloat((int) (pc4Var.f() & 4294967295L)), paint);
        } else {
            iSaveLayer = canvasA.save();
        }
        o7a o7aVar = this.f.a;
        RectF rectF = new RectF(0.0f, 0.0f, Float.intBitsToFloat((int) (pc4Var.f() >> 32)), Float.intBitsToFloat((int) (pc4Var.f() & 4294967295L)));
        n08 n08Var = new n08(28);
        n08Var.c = new p68(rectF.left, rectF.top, rectF.width(), rectF.height());
        new x7a(canvasA).V(o7aVar, n08Var);
        canvasA.restoreToCount(iSaveLayer);
    }
}
