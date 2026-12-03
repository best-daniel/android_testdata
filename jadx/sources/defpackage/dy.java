package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import androidx.appcompat.widget.b;
import com.pickle.client.R;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dy extends i67 implements ey {
    public CharSequence O1;
    public zx P1;
    public final Rect Q1;
    public int R1;
    public final /* synthetic */ b S1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy(b bVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.S1 = bVar;
        this.Q1 = new Rect();
        this.C1 = bVar;
        this.M1 = true;
        this.N1.setFocusable(true);
        this.D1 = new ay(this, 0);
    }

    @Override // defpackage.ey
    public final CharSequence d() {
        return this.O1;
    }

    @Override // defpackage.ey
    public final void h(CharSequence charSequence) {
        this.O1 = charSequence;
    }

    @Override // defpackage.ey
    public final void m(int i) {
        this.R1 = i;
    }

    @Override // defpackage.ey
    public final void n(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        px pxVar = this.N1;
        boolean zIsShowing = pxVar.isShowing();
        s();
        pxVar.setInputMethodMode(2);
        f();
        me4 me4Var = this.c;
        me4Var.setChoiceMode(1);
        me4Var.setTextDirection(i);
        me4Var.setTextAlignment(i2);
        b bVar = this.S1;
        int selectedItemPosition = bVar.getSelectedItemPosition();
        me4 me4Var2 = this.c;
        if (pxVar.isShowing() && me4Var2 != null) {
            me4Var2.setListSelectionHidden(false);
            me4Var2.setSelection(selectedItemPosition);
            if (me4Var2.getChoiceMode() != 0) {
                me4Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = bVar.getViewTreeObserver()) == null) {
            return;
        }
        wx wxVar = new wx(this, 1);
        viewTreeObserver.addOnGlobalLayoutListener(wxVar);
        pxVar.setOnDismissListener(new cy(this, wxVar));
    }

    @Override // defpackage.i67, defpackage.ey
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.P1 = (zx) listAdapter;
    }

    public final void s() {
        int i;
        px pxVar = this.N1;
        Drawable background = pxVar.getBackground();
        b bVar = this.S1;
        Rect rect = bVar.y1;
        if (background != null) {
            background.getPadding(rect);
            i = bVar.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = bVar.getPaddingLeft();
        int paddingRight = bVar.getPaddingRight();
        int width = bVar.getWidth();
        int i2 = bVar.g;
        if (i2 == -2) {
            int iA = bVar.a(this.P1, pxVar.getBackground());
            int i3 = (bVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iA > i3) {
                iA = i3;
            }
            r(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i2);
        }
        this.f = bVar.getLayoutDirection() == 1 ? (((width - paddingRight) - this.e) - this.R1) + i : paddingLeft + this.R1 + i;
    }
}
