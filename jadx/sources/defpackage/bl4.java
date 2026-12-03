package defpackage;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bl4 {
    public int a;
    public final Object b;
    public final Object c;

    public bl4(sn9 sn9Var) {
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = sn9Var;
    }

    public static bl4 a(sn9 sn9Var, int i) {
        if (i == 0) {
            return new bn8(sn9Var, 0);
        }
        int i2 = 1;
        if (i == 1) {
            return new bn8(sn9Var, i2);
        }
        oq3.n("invalid orientation");
        return null;
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m(View view);

    public abstract int n(View view);

    public abstract void o(int i);

    public bl4(el4 el4Var) {
        this.a = 0;
        this.c = new jt3();
        this.b = el4Var;
    }
}
