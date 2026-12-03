package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class c0d extends k0d {
    public static boolean n = false;
    public static Method o;
    public static Class p;
    public static Field q;
    public static Field r;
    public final WindowInsets c;
    public r96[] d;
    public r96 e;
    public n0d f;
    public r96 g;
    public int h;
    public x84 i;
    public int j;
    public int k;
    public Rect[][] l;
    public Rect[][] m;

    public c0d(n0d n0dVar, WindowInsets windowInsets) {
        super(n0dVar);
        this.e = null;
        this.l = new Rect[10][];
        this.m = new Rect[10][];
        this.c = windowInsets;
    }

    private x84 C(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.a.a.t()) {
            return x84.a(point.x, point.y, true, 0, 0, 0, 0);
        }
        o1a o1aVarB = gof.b(display, 0);
        o1a o1aVarB2 = gof.b(display, 1);
        o1a o1aVarB3 = gof.b(display, 2);
        o1a o1aVarB4 = gof.b(display, 3);
        return x84.a(point.x, point.y, false, o1aVarB != null ? o1aVarB.b : 0, o1aVarB2 != null ? o1aVarB2.b : 0, o1aVarB3 != null ? o1aVarB3.b : 0, o1aVarB4 != null ? o1aVarB4.b : 0);
    }

    private static List<Rect> D(Rect[][] rectArr, int i) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && (rectArr2 = rectArr[qlf.j(i2)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    private Rect[] E(r96 r96Var) {
        ArrayList arrayList = new ArrayList();
        int i = r96Var.a;
        int i2 = r96Var.d;
        int i3 = r96Var.c;
        int i4 = r96Var.b;
        if (i != 0) {
            arrayList.add(new Rect(0, 0, r96Var.a, this.j));
        }
        if (i4 != 0) {
            arrayList.add(new Rect(0, 0, this.k, i4));
        }
        if (i3 != 0) {
            int i5 = this.k;
            arrayList.add(new Rect(i5 - i3, 0, i5, this.j));
        }
        if (i2 != 0) {
            int i6 = this.j;
            arrayList.add(new Rect(0, i6 - i2, this.k, i6));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    private r96 F(int i, boolean z) {
        r96 r96VarA = r96.e;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                r96VarA = r96.a(r96VarA, G(i2, z));
            }
        }
        return r96VarA;
    }

    private r96 H() {
        n0d n0dVar = this.f;
        return n0dVar != null ? n0dVar.a.l() : r96.e;
    }

    private r96 I(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            g8a.r("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!n) {
            K();
        }
        Method method = o;
        if (method != null && p != null && q != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) q.get(r.get(objInvoke));
                if (rect != null) {
                    return r96.c(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    private static void K() {
        try {
            o = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            p = cls;
            q = cls.getDeclaredField("mVisibleInsets");
            r = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            q.setAccessible(true);
            r.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        n = true;
    }

    public static boolean L(int i, int i2) {
        return (i & 6) == (i2 & 6);
    }

    @Override // defpackage.k0d
    public void A(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.l = (Rect[][]) rectArr.clone();
    }

    @Override // defpackage.k0d
    public void B(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.m = (Rect[][]) rectArr.clone();
    }

    public r96 G(int i, boolean z) {
        r96 r96VarL;
        int i2;
        r96 r96Var = r96.e;
        if (i != 1) {
            if (i != 2) {
                if (i == 8) {
                    r96[] r96VarArr = this.d;
                    r96VarL = r96VarArr != null ? r96VarArr[qlf.j(8)] : null;
                    if (r96VarL != null) {
                        return r96VarL;
                    }
                    r96 r96VarN = n();
                    r96 r96VarH = H();
                    int i3 = r96VarN.d;
                    if (i3 > r96VarH.d) {
                        return r96.c(0, 0, 0, i3);
                    }
                    r96 r96Var2 = this.g;
                    if (r96Var2 != null && !r96Var2.equals(r96Var) && (i2 = this.g.d) > r96VarH.d) {
                        return r96.c(0, 0, 0, i2);
                    }
                } else {
                    if (i == 16) {
                        return m();
                    }
                    if (i == 32) {
                        return k();
                    }
                    if (i == 64) {
                        return o();
                    }
                    if (i == 128) {
                        n0d n0dVar = this.f;
                        r84 r84VarH = n0dVar != null ? n0dVar.a.h() : h();
                        if (r84VarH != null) {
                            DisplayCutout displayCutout = r84VarH.a;
                            return r96.c(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
                        }
                    }
                }
            } else {
                if (z) {
                    r96 r96VarH2 = H();
                    r96 r96VarL2 = l();
                    return r96.c(Math.max(r96VarH2.a, r96VarL2.a), 0, Math.max(r96VarH2.c, r96VarL2.c), Math.max(r96VarH2.d, r96VarL2.d));
                }
                if ((this.h & 2) == 0) {
                    r96 r96VarN2 = n();
                    n0d n0dVar2 = this.f;
                    r96VarL = n0dVar2 != null ? n0dVar2.a.l() : null;
                    int iMin = r96VarN2.d;
                    if (r96VarL != null) {
                        iMin = Math.min(iMin, r96VarL.d);
                    }
                    return r96.c(r96VarN2.a, 0, r96VarN2.c, iMin);
                }
            }
        } else {
            if (z) {
                return r96.c(0, Math.max(H().b, n().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return r96.c(0, n().b, 0, 0);
            }
        }
        return r96Var;
    }

    public boolean J(int i) {
        if (i != 1 && i != 2) {
            if (i == 4) {
                return false;
            }
            if (i != 8 && i != 128) {
                return true;
            }
        }
        return !G(i, false).equals(r96.e);
    }

    @Override // defpackage.k0d
    public void d(View view) {
        this.k = view.getWidth();
        this.j = view.getHeight();
        r96 r96VarI = I(view);
        if (r96VarI == null) {
            r96VarI = r96.e;
        }
        x(r96VarI);
    }

    @Override // defpackage.k0d
    public void e(n0d n0dVar) {
        n0dVar.a.y(this.f);
        r96 r96Var = this.g;
        k0d k0dVar = n0dVar.a;
        k0dVar.x(r96Var);
        k0dVar.z(this.h);
        k0dVar.v(this.i);
        k0dVar.A(this.l);
        k0dVar.B(this.m);
    }

    @Override // defpackage.k0d
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        c0d c0dVar = (c0d) obj;
        return Objects.equals(this.g, c0dVar.g) && L(this.h, c0dVar.h);
    }

    @Override // defpackage.k0d
    public List<Rect> f(int i) {
        return D(this.l, i);
    }

    @Override // defpackage.k0d
    public List<Rect> g(int i) {
        return D(this.m, i);
    }

    @Override // defpackage.k0d
    public r96 i(int i) {
        return F(i, false);
    }

    @Override // defpackage.k0d
    public r96 j(int i) {
        return F(i, true);
    }

    @Override // defpackage.k0d
    public final r96 n() {
        r96 r96Var = this.e;
        if (r96Var != null) {
            return r96Var;
        }
        WindowInsets windowInsets = this.c;
        r96 r96VarC = r96.c(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = r96VarC;
        return r96VarC;
    }

    @Override // defpackage.k0d
    public void p(View view) {
        this.i = C(view);
    }

    @Override // defpackage.k0d
    public void q() {
        for (int i = 1; i <= 512; i <<= 1) {
            int iJ = qlf.j(i);
            this.l[iJ] = E(i(i));
            if (i != 8) {
                this.m[iJ] = E(j(i));
            }
        }
    }

    @Override // defpackage.k0d
    public n0d r(int i, int i2, int i3, int i4) {
        b0d wzcVar;
        n0d n0dVarG = n0d.g(this.c, null);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 36) {
            wzcVar = new a0d(n0dVarG);
        } else if (i5 >= 35) {
            wzcVar = new zzc(n0dVarG);
        } else if (i5 >= 34) {
            wzcVar = new yzc(n0dVarG);
        } else if (i5 >= 31) {
            wzcVar = new xzc(n0dVarG);
        } else {
            wzcVar = i5 >= 30 ? new wzc(n0dVarG) : new vzc(n0dVarG);
        }
        wzcVar.h(n0d.e(n(), i, i2, i3, i4));
        wzcVar.f(n0d.e(l(), i, i2, i3, i4));
        return wzcVar.b();
    }

    @Override // defpackage.k0d
    public boolean t() {
        return this.c.isRound();
    }

    @Override // defpackage.k0d
    public boolean u(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && !J(i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.k0d
    public void v(x84 x84Var) {
        this.i = x84Var;
    }

    @Override // defpackage.k0d
    public void w(r96[] r96VarArr) {
        this.d = r96VarArr;
    }

    @Override // defpackage.k0d
    public void x(r96 r96Var) {
        this.g = r96Var;
    }

    @Override // defpackage.k0d
    public void y(n0d n0dVar) {
        this.f = n0dVar;
    }

    @Override // defpackage.k0d
    public void z(int i) {
        this.h = i;
    }

    public c0d(n0d n0dVar, c0d c0dVar) {
        this(n0dVar, new WindowInsets(c0dVar.c));
    }
}
