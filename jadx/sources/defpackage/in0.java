package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class in0 {
    public int a;
    public int b;

    public int a() {
        int i = this.b;
        if (i == 2) {
            return 10;
        }
        if (i == 5) {
            return 11;
        }
        if (i == 29) {
            return 12;
        }
        if (i == 42) {
            return 16;
        }
        if (i != 22) {
            return i != 23 ? 0 : 15;
        }
        return 1073741824;
    }

    public void b(fo9 fo9Var) {
        View view = fo9Var.a;
        this.a = view.getLeft();
        this.b = view.getTop();
        view.getRight();
        view.getBottom();
    }

    public /* synthetic */ in0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
