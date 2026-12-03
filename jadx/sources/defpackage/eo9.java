package defpackage;

import android.view.animation.BaseInterpolator;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eo9 implements Runnable {
    public int a;
    public int b;
    public OverScroller c;
    public Interpolator d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ RecyclerView g;

    public eo9(RecyclerView recyclerView) {
        this.g = recyclerView;
        jn9 jn9Var = RecyclerView.W2;
        this.d = jn9Var;
        this.e = false;
        this.f = false;
        this.c = new OverScroller(recyclerView.getContext(), jn9Var);
    }

    public final void a(int i, int i2) {
        RecyclerView recyclerView = this.g;
        recyclerView.setScrollState(2);
        this.b = 0;
        this.a = 0;
        Interpolator interpolator = this.d;
        jn9 jn9Var = RecyclerView.W2;
        if (interpolator != jn9Var) {
            this.d = jn9Var;
            this.c = new OverScroller(recyclerView.getContext(), jn9Var);
        }
        this.c.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        b();
    }

    public final void b() {
        if (this.e) {
            this.f = true;
            return;
        }
        RecyclerView recyclerView = this.g;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = rsc.a;
        recyclerView.postOnAnimation(this);
    }

    public final void c(int i, int i2, int i3, BaseInterpolator baseInterpolator) {
        RecyclerView recyclerView = this.g;
        if (i3 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z) {
                iAbs = iAbs2;
            }
            i3 = Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }
        int i4 = i3;
        Interpolator interpolator = baseInterpolator;
        if (baseInterpolator == null) {
            interpolator = RecyclerView.W2;
        }
        if (this.d != interpolator) {
            this.d = interpolator;
            this.c = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.b = 0;
        this.a = 0;
        recyclerView.setScrollState(2);
        this.c.startScroll(0, 0, i, i2, i4);
        b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        RecyclerView recyclerView = this.g;
        int[] iArr = recyclerView.H2;
        if (recyclerView.E1 == null) {
            recyclerView.removeCallbacks(this);
            this.c.abortAnimation();
            return;
        }
        this.f = false;
        this.e = true;
        recyclerView.n();
        OverScroller overScroller = this.c;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i6 = currX - this.a;
            int i7 = currY - this.b;
            this.a = currX;
            this.b = currY;
            int iM = RecyclerView.m(i6, recyclerView.Z1, recyclerView.b2, recyclerView.getWidth());
            int iM2 = RecyclerView.m(i7, recyclerView.a2, recyclerView.c2, recyclerView.getHeight());
            int[] iArr2 = recyclerView.H2;
            iArr2[0] = 0;
            iArr2[1] = 0;
            if (recyclerView.t(iM, iM2, 1, iArr2, null)) {
                iM -= iArr[0];
                iM2 -= iArr[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.l(iM, iM2);
            }
            if (recyclerView.D1 != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                recyclerView.d0(iM, iM2, iArr);
                int i8 = iArr[0];
                int i9 = iArr[1];
                int i10 = iM - i8;
                int i11 = iM2 - i9;
                r47 r47Var = recyclerView.E1.e;
                if (r47Var != null && !r47Var.d && r47Var.e) {
                    int iB = recyclerView.v2.b();
                    if (iB == 0) {
                        r47Var.i();
                    } else if (r47Var.a >= iB) {
                        r47Var.a = iB - 1;
                        r47Var.g(i8, i9);
                    } else {
                        r47Var.g(i8, i9);
                    }
                }
                i = i10;
                i3 = i8;
                i2 = i11;
                i4 = i9;
            } else {
                i = iM;
                i2 = iM2;
                i3 = 0;
                i4 = 0;
            }
            if (!recyclerView.G1.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.H2;
            iArr3[0] = 0;
            iArr3[1] = 0;
            recyclerView.u(i3, i4, i, i2, null, 1, iArr3);
            int i12 = i - iArr[0];
            int i13 = i2 - iArr[1];
            if (i3 != 0 || i4 != 0) {
                recyclerView.v(i3, i4);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i12 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i13 != 0));
            r47 r47Var2 = recyclerView.E1.e;
            if ((r47Var2 == null || !r47Var2.d) && z) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i12 < 0) {
                        i5 = -currVelocity;
                    } else {
                        i5 = i12 > 0 ? currVelocity : 0;
                    }
                    if (i13 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i13 <= 0) {
                        currVelocity = 0;
                    }
                    if (i5 < 0) {
                        recyclerView.x();
                        if (recyclerView.Z1.isFinished()) {
                            recyclerView.Z1.onAbsorb(-i5);
                        }
                    } else if (i5 > 0) {
                        recyclerView.y();
                        if (recyclerView.b2.isFinished()) {
                            recyclerView.b2.onAbsorb(i5);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.z();
                        if (recyclerView.a2.isFinished()) {
                            recyclerView.a2.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.w();
                        if (recyclerView.c2.isFinished()) {
                            recyclerView.c2.onAbsorb(currVelocity);
                        }
                    }
                    if (i5 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = rsc.a;
                        recyclerView.postInvalidateOnAnimation();
                    }
                }
                if (RecyclerView.U2) {
                    cs2 cs2Var = recyclerView.u2;
                    int[] iArr4 = cs2Var.c;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    cs2Var.d = 0;
                }
            } else {
                b();
                wc5 wc5Var = recyclerView.t2;
                if (wc5Var != null) {
                    wc5Var.a(recyclerView, i3, i4);
                }
            }
        }
        r47 r47Var3 = recyclerView.E1.e;
        if (r47Var3 != null && r47Var3.d) {
            r47Var3.g(0, 0);
        }
        this.e = false;
        if (!this.f) {
            recyclerView.setScrollState(0);
            recyclerView.j0(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = rsc.a;
            recyclerView.postOnAnimation(this);
        }
    }
}
