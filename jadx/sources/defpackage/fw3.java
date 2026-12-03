package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fw3 extends View {
    public final Paint A1;
    public final Drawable B1;
    public final int C1;
    public final int D1;
    public final int E1;
    public final int F1;
    public final int G1;
    public final int H1;
    public final int I1;
    public final int J1;
    public final int K1;
    public final StringBuilder L1;
    public final Formatter M1;
    public final b2 N1;
    public final CopyOnWriteArraySet O1;
    public final Point P1;
    public final float Q1;
    public int R1;
    public long S1;
    public int T1;
    public Rect U1;
    public final ValueAnimator V1;
    public float W1;
    public boolean X1;
    public boolean Y1;
    public long Z1;
    public final Rect a;
    public long a2;
    public final Rect b;
    public long b2;
    public final Rect c;
    public long c2;
    public final Rect d;
    public int d2;
    public final Paint e;
    public long[] e2;
    public final Paint f;
    public boolean[] f2;
    public final Paint g;
    public final Paint y1;
    public final Paint z1;

    public fw3(Context context) {
        super(context, null, 0);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new Rect();
        this.d = new Rect();
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint();
        this.f = paint2;
        Paint paint3 = new Paint();
        this.g = paint3;
        Paint paint4 = new Paint();
        this.y1 = paint4;
        Paint paint5 = new Paint();
        this.z1 = paint5;
        Paint paint6 = new Paint();
        this.A1 = paint6;
        paint6.setAntiAlias(true);
        this.O1 = new CopyOnWriteArraySet();
        this.P1 = new Point();
        float f = context.getResources().getDisplayMetrics().density;
        this.Q1 = f;
        this.K1 = a(-50, f);
        int iA = a(4, f);
        int iA2 = a(26, f);
        int iA3 = a(4, f);
        int iA4 = a(12, f);
        int iA5 = a(0, f);
        int iA6 = a(16, f);
        this.C1 = iA;
        this.D1 = iA2;
        this.E1 = 0;
        this.F1 = iA3;
        this.G1 = iA4;
        this.H1 = iA5;
        this.I1 = iA6;
        paint.setColor(-1);
        paint6.setColor(-1);
        paint2.setColor(-855638017);
        paint3.setColor(872415231);
        paint4.setColor(-1291845888);
        paint5.setColor(872414976);
        this.B1 = null;
        StringBuilder sb = new StringBuilder();
        this.L1 = sb;
        this.M1 = new Formatter(sb, Locale.getDefault());
        this.N1 = new b2(this, 29);
        this.J1 = (Math.max(iA5, Math.max(iA4, iA6)) + 1) / 2;
        this.W1 = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.V1 = valueAnimator;
        valueAnimator.addUpdateListener(new ew3(this, 0));
        this.a2 = -9223372036854775807L;
        this.S1 = -9223372036854775807L;
        this.R1 = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static int a(int i, float f) {
        return (int) ((i * f) + 0.5f);
    }

    private long getPositionIncrement() {
        long j = this.S1;
        if (j != -9223372036854775807L) {
            return j;
        }
        long j2 = this.a2;
        if (j2 == -9223372036854775807L) {
            return 0L;
        }
        return j2 / ((long) this.R1);
    }

    private String getProgressText() {
        return mmc.w(this.L1, this.M1, this.b2);
    }

    private long getScrubberPosition() {
        Rect rect = this.b;
        if (rect.width() <= 0 || this.a2 == -9223372036854775807L) {
            return 0L;
        }
        return (((long) this.d.width()) * this.a2) / ((long) rect.width());
    }

    public final boolean b(long j) {
        long j2 = this.a2;
        if (j2 <= 0) {
            return false;
        }
        long j3 = this.Y1 ? this.Z1 : this.b2;
        long jH = mmc.h(j3 + j, 0L, j2);
        if (jH == j3) {
            return false;
        }
        if (this.Y1) {
            f(jH);
        } else {
            c(jH);
        }
        e();
        return true;
    }

    public final void c(long j) {
        this.Z1 = j;
        this.Y1 = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator it = this.O1.iterator();
        while (it.hasNext()) {
            b49 b49Var = ((s39) it.next()).a;
            b49Var.K2 = true;
            TextView textView = b49Var.b2;
            if (textView != null) {
                textView.setText(mmc.w(b49Var.d2, b49Var.e2, j));
            }
            b49Var.a.f();
            p39 p39Var = b49Var.E2;
            if (p39Var != null && b49Var.M2) {
                if (b49Var.h(p39Var)) {
                    try {
                        Method method = b49Var.f;
                        method.getClass();
                        method.invoke(b49Var.E2, Boolean.TRUE);
                    } catch (IllegalAccessException | InvocationTargetException e) {
                        ms4.l(e);
                        return;
                    }
                } else if (b49Var.g(b49Var.E2)) {
                    try {
                        Method method2 = b49Var.z1;
                        method2.getClass();
                        method2.invoke(b49Var.E2, Boolean.TRUE);
                    } catch (IllegalAccessException | InvocationTargetException e2) {
                        ms4.l(e2);
                        return;
                    }
                } else {
                    StringBuilder sb = new StringBuilder("Time bar scrubbing is enabled, but player is not an ExoPlayer or CompositionPlayer instance, so ignoring (because we can't enable scrubbing mode). player.class=");
                    p39 p39Var2 = b49Var.E2;
                    p39Var2.getClass();
                    sb.append(p39Var2.getClass());
                    q8f.B("PlayerControlView", sb.toString());
                }
            }
            if (b49Var.j(b49Var.E2)) {
                b49Var.l(b49Var.E2, j);
            }
        }
    }

    public final void d(boolean z) {
        removeCallbacks(this.N1);
        this.Y1 = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        for (s39 s39Var : this.O1) {
            long j = this.Z1;
            b49 b49Var = s39Var.a;
            b49Var.K2 = false;
            p39 p39Var = b49Var.E2;
            if (p39Var != null) {
                if (!z) {
                    b49Var.l(p39Var, j);
                }
                if (b49Var.h(b49Var.E2)) {
                    try {
                        Method method = b49Var.f;
                        method.getClass();
                        method.invoke(b49Var.E2, Boolean.FALSE);
                    } catch (IllegalAccessException | InvocationTargetException e) {
                        ms4.l(e);
                        return;
                    }
                } else if (b49Var.g(b49Var.E2)) {
                    try {
                        Method method2 = b49Var.z1;
                        method2.getClass();
                        method2.invoke(b49Var.E2, Boolean.FALSE);
                    } catch (IllegalAccessException | InvocationTargetException e2) {
                        ms4.l(e2);
                        return;
                    }
                } else {
                    continue;
                }
            }
            b49Var.a.g();
        }
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.B1;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    public final void e() {
        Rect rect = this.c;
        Rect rect2 = this.b;
        rect.set(rect2);
        Rect rect3 = this.d;
        rect3.set(rect2);
        long j = this.Y1 ? this.Z1 : this.b2;
        if (this.a2 > 0) {
            rect.right = Math.min(rect2.left + ((int) ((((long) rect2.width()) * this.c2) / this.a2)), rect2.right);
            rect3.right = Math.min(rect2.left + ((int) ((((long) rect2.width()) * j) / this.a2)), rect2.right);
        } else {
            int i = rect2.left;
            rect.right = i;
            rect3.right = i;
        }
        invalidate(this.a);
    }

    public final void f(long j) {
        if (this.Z1 == j) {
            return;
        }
        this.Z1 = j;
        Iterator it = this.O1.iterator();
        while (it.hasNext()) {
            b49 b49Var = ((s39) it.next()).a;
            TextView textView = b49Var.b2;
            if (textView != null) {
                textView.setText(mmc.w(b49Var.d2, b49Var.e2, j));
            }
            if (b49Var.j(b49Var.E2)) {
                b49Var.l(b49Var.E2, j);
            }
        }
    }

    public long getPreferredUpdateDelay() {
        int iWidth = (int) (this.b.width() / this.Q1);
        if (iWidth == 0) {
            return Long.MAX_VALUE;
        }
        long j = this.a2;
        if (j == 0 || j == -9223372036854775807L) {
            return Long.MAX_VALUE;
        }
        return j / ((long) iWidth);
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.B1;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        canvas.save();
        Rect rect = this.b;
        int iHeight = rect.height();
        int iCenterY = rect.centerY() - (iHeight / 2);
        int i2 = iCenterY + iHeight;
        long j = this.a2;
        Paint paint = this.g;
        Rect rect2 = this.d;
        if (j <= 0) {
            canvas2 = canvas;
            canvas2.drawRect(rect.left, iCenterY, rect.right, i2, paint);
        } else {
            Rect rect3 = this.c;
            int i3 = rect3.left;
            int i4 = rect3.right;
            int iMax = Math.max(Math.max(rect.left, i4), rect2.right);
            int i5 = rect.right;
            if (iMax < i5) {
                canvas.drawRect(iMax, iCenterY, i5, i2, paint);
            }
            int iMax2 = Math.max(i3, rect2.right);
            if (i4 > iMax2) {
                canvas.drawRect(iMax2, iCenterY, i4, i2, this.f);
            }
            if (rect2.width() > 0) {
                canvas.drawRect(rect2.left, iCenterY, rect2.right, i2, this.e);
            }
            if (this.d2 != 0) {
                long[] jArr = this.e2;
                jArr.getClass();
                boolean[] zArr = this.f2;
                zArr.getClass();
                int i6 = this.F1;
                int i7 = i6 / 2;
                int i8 = 0;
                int i9 = 0;
                while (i9 < this.d2) {
                    int iMin = Math.min(rect.width() - i6, Math.max(i8, ((int) ((((long) rect.width()) * mmc.h(jArr[i9], 0L, this.a2)) / this.a2)) - i7)) + rect.left;
                    int i10 = i9;
                    canvas.drawRect(iMin, iCenterY, iMin + i6, i2, zArr[i9] ? this.z1 : this.y1);
                    i9 = i10 + 1;
                    i8 = i8;
                }
            }
            canvas2 = canvas;
        }
        if (this.a2 > 0) {
            int iG = mmc.g(rect2.right, rect2.left, rect.right);
            int iCenterY2 = rect2.centerY();
            Drawable drawable = this.B1;
            if (drawable == null) {
                if (this.Y1 || isFocused()) {
                    i = this.I1;
                } else {
                    i = isEnabled() ? this.G1 : this.H1;
                }
                canvas2.drawCircle(iG, iCenterY2, (int) ((i * this.W1) / 2.0f), this.A1);
            } else {
                int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.W1)) / 2;
                int intrinsicHeight = ((int) (drawable.getIntrinsicHeight() * this.W1)) / 2;
                drawable.setBounds(iG - intrinsicWidth, iCenterY2 - intrinsicHeight, iG + intrinsicWidth, iCenterY2 + intrinsicHeight);
                drawable.draw(canvas2);
            }
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!this.Y1 || z) {
            return;
        }
        d(false);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.a2 <= 0) {
            return;
        }
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i != 66) {
                switch (i) {
                    case 21:
                        positionIncrement = -positionIncrement;
                        if (b(positionIncrement)) {
                            b2 b2Var = this.N1;
                            removeCallbacks(b2Var);
                            postDelayed(b2Var, 1000L);
                            return true;
                        }
                        break;
                    case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                        if (b(positionIncrement)) {
                            b2 b2Var2 = this.N1;
                            removeCallbacks(b2Var2);
                            postDelayed(b2Var2, 1000L);
                            return true;
                        }
                        break;
                    case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                        if (this.Y1) {
                            d(false);
                            return true;
                        }
                        break;
                }
            } else if (this.Y1) {
                d(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingBottom;
        int paddingBottom2;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i5 - getPaddingRight();
        int i7 = this.X1 ? 0 : this.J1;
        int i8 = this.E1;
        int i9 = this.C1;
        int i10 = this.D1;
        if (i8 == 1) {
            paddingBottom = (i6 - getPaddingBottom()) - i10;
            paddingBottom2 = ((i6 - getPaddingBottom()) - i9) - Math.max(i7 - (i9 / 2), 0);
        } else {
            paddingBottom = (i6 - i10) / 2;
            paddingBottom2 = (i6 - i9) / 2;
        }
        Rect rect = this.a;
        rect.set(paddingLeft, paddingBottom, paddingRight, i10 + paddingBottom);
        this.b.set(rect.left + i7, paddingBottom2, rect.right - i7, i9 + paddingBottom2);
        Rect rect2 = this.U1;
        if (rect2 == null || rect2.width() != i5 || this.U1.height() != i6) {
            Rect rect3 = new Rect(0, 0, i5, i6);
            this.U1 = rect3;
            setSystemGestureExclusionRects(Collections.singletonList(rect3));
        }
        e();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int i3 = this.D1;
        if (mode == 0) {
            size = i3;
        } else if (mode != 1073741824) {
            size = Math.min(i3, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        Drawable drawable = this.B1;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.B1;
        if (drawable == null || !drawable.setLayoutDirection(i)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.a2 > 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            Point point = this.P1;
            point.set(x, y);
            int i = point.x;
            int i2 = point.y;
            int action = motionEvent.getAction();
            Rect rect = this.b;
            Rect rect2 = this.d;
            if (action == 0) {
                int i3 = i;
                if (this.a.contains(i3, i2)) {
                    rect2.right = mmc.g(i3, rect.left, rect.right);
                    c(getScrubberPosition());
                    e();
                    invalidate();
                    return true;
                }
            } else if (action == 1) {
                if (this.Y1) {
                    d(motionEvent.getAction() == 3);
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                    if (this.Y1) {
                        d(motionEvent.getAction() == 3);
                        return true;
                    }
                }
            } else if (this.Y1) {
                if (i2 < this.K1) {
                    int i4 = this.T1;
                    rect2.right = mmc.g(((i - i4) / 3) + i4, rect.left, rect.right);
                } else {
                    this.T1 = i;
                    rect2.right = mmc.g(i, rect.left, rect.right);
                }
                f(getScrubberPosition());
                e();
                invalidate();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.a2 <= 0) {
            return false;
        }
        if (i == 8192) {
            if (b(-getPositionIncrement())) {
                d(false);
            }
        } else {
            if (i != 4096) {
                return false;
            }
            if (b(getPositionIncrement())) {
                d(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void setAdMarkerColor(int i) {
        this.y1.setColor(i);
        invalidate(this.a);
    }

    public void setBufferedColor(int i) {
        this.f.setColor(i);
        invalidate(this.a);
    }

    public void setBufferedPosition(long j) {
        if (this.c2 == j) {
            return;
        }
        this.c2 = j;
        e();
    }

    public void setDuration(long j) {
        if (this.a2 == j) {
            return;
        }
        this.a2 = j;
        if (this.Y1 && j == -9223372036854775807L) {
            d(true);
        }
        e();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!this.Y1 || z) {
            return;
        }
        d(true);
    }

    public void setKeyCountIncrement(int i) {
        crf.f(i > 0);
        this.R1 = i;
        this.S1 = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j) {
        crf.f(j > 0);
        this.R1 = -1;
        this.S1 = j;
    }

    public void setPlayedAdMarkerColor(int i) {
        this.z1.setColor(i);
        invalidate(this.a);
    }

    public void setPlayedColor(int i) {
        this.e.setColor(i);
        invalidate(this.a);
    }

    public void setPosition(long j) {
        if (this.b2 == j) {
            return;
        }
        this.b2 = j;
        setContentDescription(getProgressText());
        e();
    }

    public void setScrubberColor(int i) {
        this.A1.setColor(i);
        invalidate(this.a);
    }

    public void setUnplayedColor(int i) {
        this.g.setColor(i);
        invalidate(this.a);
    }
}
