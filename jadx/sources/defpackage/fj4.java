package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fj4 extends ej4 {
    @Override // defpackage.dj4, defpackage.bj4
    public void b(cxb cxbVar, cxb cxbVar2, Window window, View view, boolean z, boolean z2) {
        cxbVar.getClass();
        cxbVar2.getClass();
        window.getClass();
        view.getClass();
        int i = 0;
        plf.l(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        int iA = cxbVar.a(z);
        int iA2 = cxbVar2.a(z2);
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            int i2 = 0;
            while (true) {
                if ((i2 < viewGroup.getChildCount() ? 1 : i) == 0) {
                    if (iA != 0 || iA2 != 0) {
                        List listN = kv2.n(new xv2(2, iA), new xv2(1, iA2), new xv2(4, iA2), new xv2(8, iA2));
                        ce9 ce9Var = new ce9(((ViewGroup) view).getContext(), listN);
                        ce9Var.setTag(listN);
                        viewGroup.addView(ce9Var);
                        break;
                    }
                    break;
                }
                int i3 = i2 + 1;
                View childAt = viewGroup.getChildAt(i2);
                if (childAt == null) {
                    throw new IndexOutOfBoundsException();
                }
                Object tag = childAt.getTag();
                if (tag instanceof List) {
                    List list = (List) tag;
                    if (list.size() == 4 && (list.get(i) instanceof xv2)) {
                        for (Object obj : (Iterable) tag) {
                            if ((obj instanceof xv2 ? (xv2) obj : null) != null) {
                                xv2 xv2Var = (xv2) obj;
                                int i4 = xv2Var.a;
                                ae9 ae9Var = xv2Var.b;
                                ColorDrawable colorDrawable = xv2Var.f;
                                if (i4 == 1) {
                                    xv2Var.g = true;
                                    if (xv2Var.h != iA2) {
                                        xv2Var.h = iA2;
                                        colorDrawable.setColor(iA2);
                                        ae9Var.e = colorDrawable;
                                        n08 n08Var = ae9Var.i;
                                        if (n08Var != null) {
                                            ((View) n08Var.c).setBackground(colorDrawable);
                                        }
                                    }
                                } else if (i4 == 2) {
                                    xv2Var.g = true;
                                    if (xv2Var.h != iA) {
                                        xv2Var.h = iA;
                                        colorDrawable.setColor(iA);
                                        ae9Var.e = colorDrawable;
                                        n08 n08Var2 = ae9Var.i;
                                        if (n08Var2 != null) {
                                            ((View) n08Var2.c).setBackground(colorDrawable);
                                        }
                                    }
                                } else if (i4 == 4) {
                                    xv2Var.g = true;
                                    if (xv2Var.h != iA2) {
                                        xv2Var.h = iA2;
                                        colorDrawable.setColor(iA2);
                                        ae9Var.e = colorDrawable;
                                        n08 n08Var3 = ae9Var.i;
                                        if (n08Var3 != null) {
                                            ((View) n08Var3.c).setBackground(colorDrawable);
                                        }
                                    }
                                } else if (i4 == 8) {
                                    xv2Var.g = true;
                                    if (xv2Var.h != iA2) {
                                        xv2Var.h = iA2;
                                        colorDrawable.setColor(iA2);
                                        ae9Var.e = colorDrawable;
                                        n08 n08Var4 = ae9Var.i;
                                        if (n08Var4 != null) {
                                            ((View) n08Var4.c).setBackground(colorDrawable);
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    }
                }
                i2 = i3;
                i = 0;
            }
        }
        window.setNavigationBarContrastEnforced(cxbVar2.c == 0);
        z86 z86Var = new z86(view);
        int i5 = Build.VERSION.SDK_INT;
        o0d q0dVar = i5 >= 35 ? new q0d(window, z86Var, 1) : i5 >= 30 ? new o0d(window, z86Var, 1) : new o0d(window, z86Var, 0);
        q0dVar.j(!z);
        q0dVar.i(!z2);
    }
}
