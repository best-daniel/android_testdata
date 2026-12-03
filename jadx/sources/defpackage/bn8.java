package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bn8 extends bl4 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bn8(sn9 sn9Var, int i) {
        super(sn9Var);
        this.d = i;
    }

    @Override // defpackage.bl4
    public final int b(View view) {
        int right;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                tn9 tn9Var = (tn9) view.getLayoutParams();
                ((sn9) obj).getClass();
                right = view.getRight() + ((tn9) view.getLayoutParams()).b.right;
                i = ((ViewGroup.MarginLayoutParams) tn9Var).rightMargin;
                break;
            default:
                tn9 tn9Var2 = (tn9) view.getLayoutParams();
                ((sn9) obj).getClass();
                right = view.getBottom() + ((tn9) view.getLayoutParams()).b.bottom;
                i = ((ViewGroup.MarginLayoutParams) tn9Var2).bottomMargin;
                break;
        }
        return right + i;
    }

    @Override // defpackage.bl4
    public final int c(View view) {
        int iA;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                tn9 tn9Var = (tn9) view.getLayoutParams();
                ((sn9) obj).getClass();
                iA = sn9.A(view) + ((ViewGroup.MarginLayoutParams) tn9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) tn9Var).rightMargin;
                break;
            default:
                tn9 tn9Var2 = (tn9) view.getLayoutParams();
                ((sn9) obj).getClass();
                iA = sn9.z(view) + ((ViewGroup.MarginLayoutParams) tn9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) tn9Var2).bottomMargin;
                break;
        }
        return iA + i;
    }

    @Override // defpackage.bl4
    public final int d(View view) {
        int iZ;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                tn9 tn9Var = (tn9) view.getLayoutParams();
                ((sn9) obj).getClass();
                iZ = sn9.z(view) + ((ViewGroup.MarginLayoutParams) tn9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) tn9Var).bottomMargin;
                break;
            default:
                tn9 tn9Var2 = (tn9) view.getLayoutParams();
                ((sn9) obj).getClass();
                iZ = sn9.A(view) + ((ViewGroup.MarginLayoutParams) tn9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) tn9Var2).rightMargin;
                break;
        }
        return iZ + i;
    }

    @Override // defpackage.bl4
    public final int e(View view) {
        int left;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                tn9 tn9Var = (tn9) view.getLayoutParams();
                ((sn9) obj).getClass();
                left = view.getLeft() - ((tn9) view.getLayoutParams()).b.left;
                i = ((ViewGroup.MarginLayoutParams) tn9Var).leftMargin;
                break;
            default:
                tn9 tn9Var2 = (tn9) view.getLayoutParams();
                ((sn9) obj).getClass();
                left = view.getTop() - ((tn9) view.getLayoutParams()).b.top;
                i = ((ViewGroup.MarginLayoutParams) tn9Var2).topMargin;
                break;
        }
        return left - i;
    }

    @Override // defpackage.bl4
    public final int f() {
        switch (this.d) {
            case 0:
                return ((sn9) this.b).n;
            default:
                return ((sn9) this.b).o;
        }
    }

    @Override // defpackage.bl4
    public final int g() {
        int i;
        int iF;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                sn9 sn9Var = (sn9) obj;
                i = sn9Var.n;
                iF = sn9Var.F();
                break;
            default:
                sn9 sn9Var2 = (sn9) obj;
                i = sn9Var2.o;
                iF = sn9Var2.D();
                break;
        }
        return i - iF;
    }

    @Override // defpackage.bl4
    public final int h() {
        switch (this.d) {
            case 0:
                return ((sn9) this.b).F();
            default:
                return ((sn9) this.b).D();
        }
    }

    @Override // defpackage.bl4
    public final int i() {
        switch (this.d) {
            case 0:
                return ((sn9) this.b).l;
            default:
                return ((sn9) this.b).m;
        }
    }

    @Override // defpackage.bl4
    public final int j() {
        switch (this.d) {
            case 0:
                return ((sn9) this.b).m;
            default:
                return ((sn9) this.b).l;
        }
    }

    @Override // defpackage.bl4
    public final int k() {
        switch (this.d) {
            case 0:
                return ((sn9) this.b).E();
            default:
                return ((sn9) this.b).G();
        }
    }

    @Override // defpackage.bl4
    public final int l() {
        int iE;
        int iF;
        int i = this.d;
        Object obj = this.b;
        switch (i) {
            case 0:
                sn9 sn9Var = (sn9) obj;
                iE = sn9Var.n - sn9Var.E();
                iF = sn9Var.F();
                break;
            default:
                sn9 sn9Var2 = (sn9) obj;
                iE = sn9Var2.o - sn9Var2.G();
                iF = sn9Var2.D();
                break;
        }
        return iE - iF;
    }

    @Override // defpackage.bl4
    public final int m(View view) {
        int i = this.d;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Rect rect = (Rect) obj;
                ((sn9) obj2).K(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) obj;
                ((sn9) obj2).K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // defpackage.bl4
    public final int n(View view) {
        int i = this.d;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Rect rect = (Rect) obj;
                ((sn9) obj2).K(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) obj;
                ((sn9) obj2).K(view, rect2);
                return rect2.top;
        }
    }

    @Override // defpackage.bl4
    public final void o(int i) {
        switch (this.d) {
            case 0:
                ((sn9) this.b).O(i);
                break;
            default:
                ((sn9) this.b).P(i);
                break;
        }
    }
}
