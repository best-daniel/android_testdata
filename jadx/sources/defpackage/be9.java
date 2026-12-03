package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class be9 {
    public final ArrayList a = new ArrayList();
    public final axb b;
    public r96 c;
    public r96 d;
    public int e;
    public boolean f;

    public be9(axb axbVar, ArrayList arrayList) {
        r96 r96Var = r96.e;
        this.c = r96Var;
        this.d = r96Var;
        a(arrayList, false);
        a(arrayList, true);
        ArrayList arrayList2 = axbVar.b;
        if (!arrayList2.contains(this)) {
            arrayList2.add(this);
            r96 r96Var2 = axbVar.c;
            r96 r96Var3 = axbVar.d;
            this.c = r96Var2;
            this.d = r96Var3;
            c();
            b(axbVar.e);
        }
        this.b = axbVar;
    }

    public final void a(List list, boolean z) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            xv2 xv2Var = (xv2) list.get(i);
            xv2Var.getClass();
            if (true == z) {
                be9 be9Var = xv2Var.e;
                if (be9Var != null) {
                    throw new IllegalStateException(xv2Var + " (" + (i + 1) + "/" + size + ") is already controlled by " + be9Var + " but is still added to " + this);
                }
                xv2Var.e = this;
                this.a.add(xv2Var);
            }
        }
    }

    public final void b(int i) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            xv2 xv2Var = (xv2) arrayList.get(size);
            if (!xv2Var.g) {
                ColorDrawable colorDrawable = xv2Var.f;
                if (xv2Var.h != i) {
                    xv2Var.h = i;
                    colorDrawable.setColor(i);
                    ae9 ae9Var = xv2Var.b;
                    ae9Var.e = colorDrawable;
                    n08 n08Var = ae9Var.i;
                    if (n08Var != null) {
                        ((View) n08Var.c).setBackground(colorDrawable);
                    }
                }
            }
        }
    }

    public final void c() {
        int i;
        r96 r96VarC;
        ArrayList arrayList = this.a;
        r96 r96Var = r96.e;
        r96 r96VarA = r96Var;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            xv2 xv2Var = (xv2) arrayList.get(size);
            r96 r96Var2 = this.c;
            r96 r96Var3 = this.d;
            xv2Var.c = r96Var2;
            ae9 ae9Var = xv2Var.b;
            xv2Var.d = r96Var3;
            if (!ae9Var.c.equals(r96VarA)) {
                ae9Var.c = r96VarA;
                n08 n08Var = ae9Var.i;
                if (n08Var != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) n08Var.b;
                    layoutParams.leftMargin = r96VarA.a;
                    layoutParams.topMargin = r96VarA.b;
                    layoutParams.rightMargin = r96VarA.c;
                    layoutParams.bottomMargin = r96VarA.d;
                    ((View) n08Var.c).setLayoutParams(layoutParams);
                }
            }
            int i2 = xv2Var.a;
            if (i2 == 1) {
                i = xv2Var.c.a;
                int i3 = xv2Var.d.a;
                if (ae9Var.a != i3) {
                    ae9Var.a = i3;
                    n08 n08Var2 = ae9Var.i;
                    if (n08Var2 != null) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) n08Var2.b;
                        layoutParams2.width = i3;
                        ((View) n08Var2.c).setLayoutParams(layoutParams2);
                    }
                }
                r96VarC = r96.c(i, 0, 0, 0);
            } else if (i2 == 2) {
                i = xv2Var.c.b;
                int i4 = xv2Var.d.b;
                if (ae9Var.b != i4) {
                    ae9Var.b = i4;
                    n08 n08Var3 = ae9Var.i;
                    if (n08Var3 != null) {
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) n08Var3.b;
                        layoutParams3.height = i4;
                        ((View) n08Var3.c).setLayoutParams(layoutParams3);
                    }
                }
                r96VarC = r96.c(0, i, 0, 0);
            } else if (i2 == 4) {
                i = xv2Var.c.c;
                int i5 = xv2Var.d.c;
                if (ae9Var.a != i5) {
                    ae9Var.a = i5;
                    n08 n08Var4 = ae9Var.i;
                    if (n08Var4 != null) {
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) n08Var4.b;
                        layoutParams4.width = i5;
                        ((View) n08Var4.c).setLayoutParams(layoutParams4);
                    }
                }
                r96VarC = r96.c(0, 0, i, 0);
            } else if (i2 != 8) {
                r96VarC = r96Var;
                i = 0;
            } else {
                i = xv2Var.c.d;
                int i6 = xv2Var.d.d;
                if (ae9Var.b != i6) {
                    ae9Var.b = i6;
                    n08 n08Var5 = ae9Var.i;
                    if (n08Var5 != null) {
                        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) n08Var5.b;
                        layoutParams5.height = i6;
                        ((View) n08Var5.c).setLayoutParams(layoutParams5);
                    }
                }
                r96VarC = r96.c(0, 0, 0, i);
            }
            boolean z = i > 0;
            if (ae9Var.d != z) {
                ae9Var.d = z;
                n08 n08Var6 = ae9Var.i;
                if (n08Var6 != null) {
                    ((View) n08Var6.c).setVisibility(z ? 0 : 8);
                }
            }
            float f = 0.0f;
            xv2Var.a(i > 0 ? 1.0f : 0.0f);
            if (i > 0) {
                f = 1.0f;
            }
            xv2Var.b(f);
            r96VarA = r96.a(r96VarA, r96VarC);
        }
    }
}
