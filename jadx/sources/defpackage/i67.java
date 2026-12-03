package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class i67 implements n5b {
    public f67 B1;
    public View C1;
    public AdapterView.OnItemClickListener D1;
    public AdapterView.OnItemSelectedListener E1;
    public final Handler J1;
    public Rect L1;
    public boolean M1;
    public final px N1;
    public boolean Y;
    public boolean Z;
    public final Context a;
    public ListAdapter b;
    public me4 c;
    public int f;
    public int g;
    public boolean y1;
    public final int d = -2;
    public int e = -2;
    public final int X = 1002;
    public int z1 = 0;
    public final int A1 = Integer.MAX_VALUE;
    public final e67 F1 = new e67(this, 1);
    public final h67 G1 = new h67(this);
    public final g67 H1 = new g67(this);
    public final e67 I1 = new e67(this, 0);
    public final Rect K1 = new Rect();

    public i67(Context context, AttributeSet attributeSet, int i, int i2) {
        int resourceId;
        this.a = context;
        this.J1 = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hj9.o, i, 0);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.Y = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        px pxVar = new px(context, attributeSet, i, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, hj9.s, i, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            pxVar.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        pxVar.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : dmd.o(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.N1 = pxVar;
        pxVar.setInputMethodMode(1);
    }

    @Override // defpackage.n5b
    public final boolean a() {
        return this.N1.isShowing();
    }

    public final int b() {
        return this.f;
    }

    public final void c(int i) {
        this.f = i;
    }

    @Override // defpackage.n5b
    public final void dismiss() {
        px pxVar = this.N1;
        pxVar.dismiss();
        pxVar.setContentView(null);
        this.c = null;
        this.J1.removeCallbacks(this.F1);
    }

    @Override // defpackage.n5b
    public final void f() {
        int i;
        int iMakeMeasureSpec;
        int paddingBottom;
        me4 me4Var;
        me4 me4Var2 = this.c;
        Context context = this.a;
        px pxVar = this.N1;
        if (me4Var2 == null) {
            me4 me4VarQ = q(context, !this.M1);
            this.c = me4VarQ;
            me4VarQ.setAdapter(this.b);
            this.c.setOnItemClickListener(this.D1);
            this.c.setFocusable(true);
            this.c.setFocusableInTouchMode(true);
            this.c.setOnItemSelectedListener(new b67(this));
            this.c.setOnScrollListener(this.H1);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.E1;
            if (onItemSelectedListener != null) {
                this.c.setOnItemSelectedListener(onItemSelectedListener);
            }
            pxVar.setContentView(this.c);
        }
        Drawable background = pxVar.getBackground();
        Rect rect = this.K1;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.Y) {
                this.g = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int iA = c67.a(pxVar, this.C1, this.g, pxVar.getInputMethodMode() == 2);
        int i3 = this.d;
        if (i3 == -1) {
            paddingBottom = iA + i;
        } else {
            int i4 = this.e;
            if (i4 != -2) {
                iMakeMeasureSpec = i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA2 = this.c.a(iMakeMeasureSpec, iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.c.getPaddingBottom() + this.c.getPaddingTop() + i : 0);
        }
        boolean z = pxVar.getInputMethodMode() == 2;
        pxVar.setWindowLayoutType(this.X);
        if (pxVar.isShowing()) {
            if (this.C1.isAttachedToWindow()) {
                int width = this.e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.C1.getWidth();
                }
                if (i3 == -1) {
                    i3 = z ? paddingBottom : -1;
                    int i5 = this.e;
                    if (z) {
                        pxVar.setWidth(i5 == -1 ? -1 : 0);
                        pxVar.setHeight(0);
                    } else {
                        pxVar.setWidth(i5 == -1 ? -1 : 0);
                        pxVar.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                pxVar.setOutsideTouchable(true);
                int i6 = width;
                View view = this.C1;
                int i7 = this.f;
                int i8 = this.g;
                int i9 = i6 < 0 ? -1 : i6;
                if (i3 < 0) {
                    i3 = -1;
                }
                pxVar.update(view, i7, i8, i9, i3);
                return;
            }
            return;
        }
        int width2 = this.e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.C1.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        pxVar.setWidth(width2);
        pxVar.setHeight(i3);
        d67.b(pxVar, true);
        pxVar.setOutsideTouchable(true);
        pxVar.setTouchInterceptor(this.G1);
        if (this.y1) {
            pxVar.setOverlapAnchor(this.Z);
        }
        d67.a(pxVar, this.L1);
        pxVar.showAsDropDown(this.C1, this.f, this.g, this.z1);
        this.c.setSelection(-1);
        if ((!this.M1 || this.c.isInTouchMode()) && (me4Var = this.c) != null) {
            me4Var.setListSelectionHidden(true);
            me4Var.requestLayout();
        }
        if (this.M1) {
            return;
        }
        this.J1.post(this.I1);
    }

    public final Drawable g() {
        return this.N1.getBackground();
    }

    public final void i(Drawable drawable) {
        this.N1.setBackgroundDrawable(drawable);
    }

    @Override // defpackage.n5b
    public final me4 j() {
        return this.c;
    }

    public final void l(int i) {
        this.g = i;
        this.Y = true;
    }

    public final int o() {
        if (this.Y) {
            return this.g;
        }
        return 0;
    }

    public void p(ListAdapter listAdapter) {
        f67 f67Var = this.B1;
        if (f67Var == null) {
            this.B1 = new f67(this);
        } else {
            ListAdapter listAdapter2 = this.b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(f67Var);
            }
        }
        this.b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.B1);
        }
        me4 me4Var = this.c;
        if (me4Var != null) {
            me4Var.setAdapter(this.b);
        }
    }

    public me4 q(Context context, boolean z) {
        return new me4(context, z);
    }

    public final void r(int i) {
        Drawable background = this.N1.getBackground();
        if (background == null) {
            this.e = i;
            return;
        }
        Rect rect = this.K1;
        background.getPadding(rect);
        this.e = rect.left + rect.right + i;
    }
}
