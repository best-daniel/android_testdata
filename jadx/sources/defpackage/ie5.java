package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ie5 extends Drawable implements Animatable {
    public boolean X;
    public Paint Y;
    public Rect Z;
    public final pt a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int f;
    public boolean e = true;
    public final int g = -1;

    public ie5(pt ptVar) {
        this.a = ptVar;
    }

    public final void a() {
        arf.a("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.d);
        oe5 oe5Var = (oe5) this.a.b;
        if (oe5Var.a.l.c == 1) {
            invalidateSelf();
            return;
        }
        if (this.b) {
            return;
        }
        this.b = true;
        ArrayList arrayList = oe5Var.c;
        if (oe5Var.j) {
            oq3.j("Cannot subscribe to a cleared frame loader");
            return;
        }
        if (arrayList.contains(this)) {
            oq3.j("Cannot subscribe twice in a row");
            return;
        }
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(this);
        if (zIsEmpty && !oe5Var.f) {
            oe5Var.f = true;
            oe5Var.j = false;
            oe5Var.a();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.d) {
            return;
        }
        if (this.X) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            Rect rect = this.Z;
            if (rect == null) {
                rect = new Rect();
                this.Z = rect;
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, rect);
            this.X = false;
        }
        oe5 oe5Var = (oe5) this.a.b;
        me5 me5Var = oe5Var.i;
        Bitmap bitmap = me5Var != null ? me5Var.e : oe5Var.l;
        Rect rect2 = this.Z;
        if (rect2 == null) {
            rect2 = new Rect();
            this.Z = rect2;
        }
        Paint paint = this.Y;
        if (paint == null) {
            paint = new Paint(2);
            this.Y = paint;
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect2, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((oe5) this.a.b).p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ((oe5) this.a.b).o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.X = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Paint paint = this.Y;
        if (paint == null) {
            paint = new Paint(2);
            this.Y = paint;
        }
        paint.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.Y;
        if (paint == null) {
            paint = new Paint(2);
            this.Y = paint;
        }
        paint.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        arf.a("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.d);
        this.e = z;
        if (!z) {
            this.b = false;
            oe5 oe5Var = (oe5) this.a.b;
            ArrayList arrayList = oe5Var.c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                oe5Var.f = false;
            }
        } else if (this.c) {
            a();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.c = true;
        this.f = 0;
        if (this.e) {
            a();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.c = false;
        this.b = false;
        oe5 oe5Var = (oe5) this.a.b;
        ArrayList arrayList = oe5Var.c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            oe5Var.f = false;
        }
    }
}
