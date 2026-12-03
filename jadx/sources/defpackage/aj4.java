package defpackage;

import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class aj4 {
    public static final int a = Color.argb(230, 255, 255, 255);
    public static final int b = Color.argb(128, 27, 27, 27);
    public static dj4 c;

    public static final void a(g23 g23Var, cxb cxbVar, cxb cxbVar2) {
        View decorView = g23Var.getWindow().getDecorView();
        decorView.getClass();
        dj4 ej4Var = c;
        if (ej4Var == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 35) {
                ej4Var = new fj4();
            } else {
                ej4Var = i >= 30 ? new ej4() : new dj4();
            }
            c = ej4Var;
        }
        dj4 dj4Var = ej4Var;
        dr0 dr0Var = new dr0(dj4Var, cxbVar, cxbVar2, g23Var, decorView, 1);
        ViewGroup viewGroup = (ViewGroup) decorView;
        int i2 = 0;
        while (true) {
            if (!(i2 < viewGroup.getChildCount())) {
                q01 q01Var = new q01(dr0Var, viewGroup.getContext());
                q01Var.setTag(dj4Var);
                q01Var.setVisibility(8);
                q01Var.setWillNotDraw(true);
                viewGroup.addView(q01Var);
                break;
            }
            int i3 = i2 + 1;
            View childAt = viewGroup.getChildAt(i2);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            if (childAt.getTag() instanceof bj4) {
                break;
            } else {
                i2 = i3;
            }
        }
        dr0Var.run();
        Window window = g23Var.getWindow();
        window.getClass();
        dj4Var.a(window);
    }
}
