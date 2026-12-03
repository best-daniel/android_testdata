package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class bu3 extends pn9 {
    public static TimeInterpolator r;
    public final ArrayList g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public final ArrayList m;
    public final ArrayList n;
    public final ArrayList o;
    public final ArrayList p;
    public final ArrayList q;

    public bu3() {
        this.a = null;
        this.b = new ArrayList();
        this.c = 120L;
        this.d = 120L;
        this.e = 250L;
        this.f = 250L;
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = new ArrayList();
    }

    public static void k(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((fo9) arrayList.get(size)).a.animate().cancel();
        }
    }

    @Override // defpackage.pn9
    public final boolean a(fo9 fo9Var, fo9 fo9Var2, in0 in0Var, in0 in0Var2) {
        int i;
        int i2;
        int i3 = in0Var.a;
        int i4 = in0Var.b;
        if (fo9Var2.o()) {
            int i5 = in0Var.a;
            i2 = in0Var.b;
            i = i5;
        } else {
            i = in0Var2.a;
            i2 = in0Var2.b;
        }
        if (fo9Var == fo9Var2) {
            return j(fo9Var, i3, i4, i, i2);
        }
        View view = fo9Var.a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        o(fo9Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = fo9Var2.a;
        o(fo9Var2);
        view2.setTranslationX(-((int) ((i - i3) - translationX)));
        view2.setTranslationY(-((int) ((i2 - i4) - translationY)));
        view2.setAlpha(0.0f);
        zt3 zt3Var = new zt3();
        zt3Var.a = fo9Var;
        zt3Var.b = fo9Var2;
        zt3Var.c = i3;
        zt3Var.d = i4;
        zt3Var.e = i;
        zt3Var.f = i2;
        this.j.add(zt3Var);
        return true;
    }

    @Override // defpackage.pn9
    public void e(fo9 fo9Var) {
        View view = fo9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((au3) arrayList.get(size)).a == fo9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(fo9Var);
                arrayList.remove(size);
            }
        }
        m(this.j, fo9Var);
        if (this.g.remove(fo9Var)) {
            view.setAlpha(1.0f);
            c(fo9Var);
        }
        if (this.h.remove(fo9Var)) {
            view.setAlpha(1.0f);
            c(fo9Var);
        }
        ArrayList arrayList2 = this.m;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            m(arrayList3, fo9Var);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.l;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            for (int size4 = arrayList5.size() - 1; size4 >= 0; size4--) {
                if (((au3) arrayList5.get(size4)).a == fo9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(fo9Var);
                    arrayList5.remove(size4);
                    if (!arrayList5.isEmpty()) {
                        break;
                    }
                    arrayList4.remove(size3);
                    break;
                }
            }
        }
        ArrayList arrayList6 = this.k;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(fo9Var)) {
                view.setAlpha(1.0f);
                c(fo9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.p.remove(fo9Var);
        this.n.remove(fo9Var);
        this.q.remove(fo9Var);
        this.o.remove(fo9Var);
        l();
    }

    @Override // defpackage.pn9
    public void f() {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            au3 au3Var = (au3) arrayList.get(size);
            View view = au3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(au3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.g;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            c((fo9) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.h;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            fo9 fo9Var = (fo9) arrayList3.get(size3);
            fo9Var.a.setAlpha(1.0f);
            c(fo9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.j;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            zt3 zt3Var = (zt3) arrayList4.get(size4);
            fo9 fo9Var2 = zt3Var.a;
            if (fo9Var2 != null) {
                n(zt3Var, fo9Var2);
            }
            fo9 fo9Var3 = zt3Var.b;
            if (fo9Var3 != null) {
                n(zt3Var, fo9Var3);
            }
        }
        arrayList4.clear();
        if (g()) {
            ArrayList arrayList5 = this.l;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    au3 au3Var2 = (au3) arrayList6.get(size6);
                    View view2 = au3Var2.a.a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(au3Var2.a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.k;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    fo9 fo9Var4 = (fo9) arrayList8.get(size8);
                    fo9Var4.a.setAlpha(1.0f);
                    c(fo9Var4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.m;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    zt3 zt3Var2 = (zt3) arrayList10.get(size10);
                    fo9 fo9Var5 = zt3Var2.a;
                    if (fo9Var5 != null) {
                        n(zt3Var2, fo9Var5);
                    }
                    fo9 fo9Var6 = zt3Var2.b;
                    if (fo9Var6 != null) {
                        n(zt3Var2, fo9Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            k(this.p);
            k(this.o);
            k(this.n);
            k(this.q);
            d();
        }
    }

    @Override // defpackage.pn9
    public boolean g() {
        return (this.h.isEmpty() && this.j.isEmpty() && this.i.isEmpty() && this.g.isEmpty() && this.o.isEmpty() && this.p.isEmpty() && this.n.isEmpty() && this.q.isEmpty() && this.l.isEmpty() && this.k.isEmpty() && this.m.isEmpty()) ? false : true;
    }

    @Override // defpackage.pn9
    public void h() {
        long j = this.d;
        ArrayList arrayList = this.g;
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.i;
        boolean zIsEmpty2 = arrayList2.isEmpty();
        ArrayList arrayList3 = this.j;
        boolean zIsEmpty3 = arrayList3.isEmpty();
        ArrayList arrayList4 = this.h;
        boolean zIsEmpty4 = arrayList4.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fo9 fo9Var = (fo9) obj;
            View view = fo9Var.a;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            this.p.add(fo9Var);
            viewPropertyAnimatorAnimate.setDuration(j).alpha(0.0f).setListener(new wt3(this, fo9Var, viewPropertyAnimatorAnimate, view)).start();
            arrayList = arrayList;
            zIsEmpty = zIsEmpty;
        }
        boolean z = zIsEmpty;
        arrayList.clear();
        if (!zIsEmpty2) {
            ArrayList arrayList5 = new ArrayList();
            arrayList5.addAll(arrayList2);
            this.l.add(arrayList5);
            arrayList2.clear();
            vt3 vt3Var = new vt3(this, arrayList5, 0);
            if (z) {
                vt3Var.run();
            } else {
                View view2 = ((au3) arrayList5.get(0)).a.a;
                WeakHashMap weakHashMap = rsc.a;
                view2.postOnAnimationDelayed(vt3Var, j);
            }
        }
        if (!zIsEmpty3) {
            ArrayList arrayList6 = new ArrayList();
            arrayList6.addAll(arrayList3);
            this.m.add(arrayList6);
            arrayList3.clear();
            ub5 ub5Var = new ub5(this, arrayList6, false, 5);
            if (z) {
                ub5Var.run();
            } else {
                View view3 = ((zt3) arrayList6.get(0)).a.a;
                WeakHashMap weakHashMap2 = rsc.a;
                view3.postOnAnimationDelayed(ub5Var, j);
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList arrayList7 = new ArrayList();
        arrayList7.addAll(arrayList4);
        this.k.add(arrayList7);
        arrayList4.clear();
        vt3 vt3Var2 = new vt3(this, arrayList7, 1);
        if (z && zIsEmpty2 && zIsEmpty3) {
            vt3Var2.run();
            return;
        }
        if (z) {
            j = 0;
        }
        long jMax = Math.max(!zIsEmpty2 ? this.e : 0L, zIsEmpty3 ? 0L : this.f) + j;
        View view4 = ((fo9) arrayList7.get(0)).a;
        WeakHashMap weakHashMap3 = rsc.a;
        view4.postOnAnimationDelayed(vt3Var2, jMax);
    }

    public void i(fo9 fo9Var) {
        o(fo9Var);
        fo9Var.a.setAlpha(0.0f);
        this.h.add(fo9Var);
    }

    public final boolean j(fo9 fo9Var, int i, int i2, int i3, int i4) {
        View view = fo9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) fo9Var.a.getTranslationY());
        o(fo9Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            c(fo9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        au3 au3Var = new au3();
        au3Var.a = fo9Var;
        au3Var.b = translationX;
        au3Var.c = translationY;
        au3Var.d = i3;
        au3Var.e = i4;
        this.i.add(au3Var);
        return true;
    }

    public final void l() {
        if (g()) {
            return;
        }
        d();
    }

    public final void m(ArrayList arrayList, fo9 fo9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            zt3 zt3Var = (zt3) arrayList.get(size);
            if (n(zt3Var, fo9Var) && zt3Var.a == null && zt3Var.b == null) {
                arrayList.remove(zt3Var);
            }
        }
    }

    public final boolean n(zt3 zt3Var, fo9 fo9Var) {
        if (zt3Var.b == fo9Var) {
            zt3Var.b = null;
        } else {
            if (zt3Var.a != fo9Var) {
                return false;
            }
            zt3Var.a = null;
        }
        View view = fo9Var.a;
        View view2 = fo9Var.a;
        view.setAlpha(1.0f);
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        c(fo9Var);
        return true;
    }

    public final void o(fo9 fo9Var) {
        if (r == null) {
            r = new ValueAnimator().getInterpolator();
        }
        fo9Var.a.animate().setInterpolator(r);
        e(fo9Var);
    }
}
