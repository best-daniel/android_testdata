package defpackage;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ax9 extends View {
    public static final int[] f = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] g = new int[0];
    public uic a;
    public Boolean b;
    public Long c;
    public q39 d;
    public b1 e;

    private final void setRippleState(boolean z) throws InterruptedException {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.d;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l = this.c;
        long jLongValue = jCurrentAnimationTimeMillis - (l != null ? l.longValue() : 0L);
        if (z || jLongValue >= 5) {
            int[] iArr = z ? f : g;
            uic uicVar = this.a;
            if (uicVar != null) {
                uicVar.setState(iArr);
            }
        } else {
            q39 q39Var = new q39(this, 4);
            this.d = q39Var;
            postDelayed(q39Var, 50L);
        }
        this.c = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$1(ax9 ax9Var) {
        uic uicVar = ax9Var.a;
        if (uicVar != null) {
            uicVar.setState(g);
        }
        ax9Var.d = null;
    }

    public final void b(e89 e89Var, boolean z, long j, int i, long j2, float f2, b1 b1Var) throws InterruptedException {
        long j3 = e89Var.a;
        if (this.a == null || !Boolean.valueOf(z).equals(this.b)) {
            uic uicVar = new uic(z);
            setBackground(uicVar);
            this.a = uicVar;
            this.b = Boolean.valueOf(z);
        }
        uic uicVar2 = this.a;
        uicVar2.getClass();
        this.e = b1Var;
        e(j, i, j2, f2);
        if (z) {
            uicVar2.setHotspot(Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (4294967295L & j3)));
        } else {
            uicVar2.setHotspot(uicVar2.getBounds().centerX(), uicVar2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() throws InterruptedException {
        this.e = null;
        q39 q39Var = this.d;
        if (q39Var != null) {
            removeCallbacks(q39Var);
            q39 q39Var2 = this.d;
            q39Var2.getClass();
            q39Var2.run();
        } else {
            uic uicVar = this.a;
            if (uicVar != null) {
                uicVar.setState(g);
            }
        }
        uic uicVar2 = this.a;
        if (uicVar2 == null) {
            return;
        }
        uicVar2.setVisible(false, false);
        unscheduleDrawable(uicVar2);
    }

    public final void d() throws InterruptedException {
        setRippleState(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) throws InterruptedException {
        if (isAttachedToWindow()) {
            super.draw(canvas);
        } else {
            c();
        }
    }

    public final void e(long j, int i, long j2, float f2) {
        uic uicVar = this.a;
        if (uicVar == null) {
            return;
        }
        if (uicVar.getRadius() != i) {
            uicVar.setRadius(i);
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        long jC = qv2.c(f2, j2);
        qv2 qv2Var = uicVar.b;
        if (!(qv2Var == null ? false : ngc.a(qv2Var.a, jC))) {
            uicVar.b = new qv2(jC);
            uicVar.setColor(ColorStateList.valueOf(tcf.n(jC)));
        }
        Rect rect = new Rect(0, 0, qr7.o(d8b.d(j)), qr7.o(d8b.b(j)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        uicVar.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        b1 b1Var = this.e;
        if (b1Var != null) {
            b1Var.invoke();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
