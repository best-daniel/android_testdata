package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.pickle.client.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class en1 extends kw7 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View B1;
    public View C1;
    public int D1;
    public boolean E1;
    public boolean F1;
    public int G1;
    public int H1;
    public boolean J1;
    public sw7 K1;
    public ViewTreeObserver L1;
    public PopupWindow.OnDismissListener M1;
    public boolean N1;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList g = new ArrayList();
    public final ArrayList X = new ArrayList();
    public final wx Y = new wx(this, 2);
    public final cn Z = new cn(this, 1);
    public final yn7 y1 = new yn7(this, 14);
    public int z1 = 0;
    public int A1 = 0;
    public boolean I1 = false;

    public en1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.B1 = view;
        this.d = i;
        this.e = z;
        this.D1 = view.getLayoutDirection() == 1 ? 0 : 1;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // defpackage.n5b
    public final boolean a() {
        ArrayList arrayList = this.X;
        return arrayList.size() > 0 && ((dn1) arrayList.get(0)).a.N1.isShowing();
    }

    @Override // defpackage.tw7
    public final boolean b(gqb gqbVar) {
        ArrayList arrayList = this.X;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            dn1 dn1Var = (dn1) obj;
            if (gqbVar == dn1Var.b) {
                dn1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!gqbVar.hasVisibleItems()) {
            return false;
        }
        l(gqbVar);
        sw7 sw7Var = this.K1;
        if (sw7Var != null) {
            sw7Var.F(gqbVar);
        }
        return true;
    }

    @Override // defpackage.tw7
    public final void c(rv7 rv7Var, boolean z) {
        ArrayList arrayList = this.X;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (rv7Var == ((dn1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((dn1) arrayList.get(i2)).b.c(false);
        }
        dn1 dn1Var = (dn1) arrayList.remove(i);
        rv7 rv7Var2 = dn1Var.b;
        qw7 qw7Var = dn1Var.a;
        px pxVar = qw7Var.N1;
        rv7Var2.r(this);
        if (this.N1) {
            nw7.b(pxVar, null);
            pxVar.setAnimationStyle(0);
        }
        qw7Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.D1 = ((dn1) arrayList.get(size2 - 1)).c;
        } else {
            this.D1 = this.B1.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((dn1) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        sw7 sw7Var = this.K1;
        if (sw7Var != null) {
            sw7Var.c(rv7Var, true);
        }
        ViewTreeObserver viewTreeObserver = this.L1;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.L1.removeGlobalOnLayoutListener(this.Y);
            }
            this.L1 = null;
        }
        this.C1.removeOnAttachStateChangeListener(this.Z);
        this.M1.onDismiss();
    }

    @Override // defpackage.tw7
    public final boolean d() {
        return false;
    }

    @Override // defpackage.n5b
    public final void dismiss() {
        ArrayList arrayList = this.X;
        int size = arrayList.size();
        if (size > 0) {
            dn1[] dn1VarArr = (dn1[]) arrayList.toArray(new dn1[size]);
            for (int i = size - 1; i >= 0; i--) {
                dn1 dn1Var = dn1VarArr[i];
                if (dn1Var.a.N1.isShowing()) {
                    dn1Var.a.dismiss();
                }
            }
        }
    }

    @Override // defpackage.n5b
    public final void f() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u((rv7) obj);
        }
        arrayList.clear();
        View view = this.B1;
        this.C1 = view;
        if (view != null) {
            boolean z = this.L1 == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.L1 = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.Y);
            }
            this.C1.addOnAttachStateChangeListener(this.Z);
        }
    }

    @Override // defpackage.tw7
    public final void g(sw7 sw7Var) {
        this.K1 = sw7Var;
    }

    @Override // defpackage.tw7
    public final void i() {
        ArrayList arrayList = this.X;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((dn1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((ov7) adapter).notifyDataSetChanged();
        }
    }

    @Override // defpackage.n5b
    public final me4 j() {
        ArrayList arrayList = this.X;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((dn1) ih1.f(1, arrayList)).a.c;
    }

    @Override // defpackage.kw7
    public final void l(rv7 rv7Var) {
        rv7Var.b(this, this.b);
        if (a()) {
            u(rv7Var);
        } else {
            this.g.add(rv7Var);
        }
    }

    @Override // defpackage.kw7
    public final void n(View view) {
        if (this.B1 != view) {
            this.B1 = view;
            this.A1 = Gravity.getAbsoluteGravity(this.z1, view.getLayoutDirection());
        }
    }

    @Override // defpackage.kw7
    public final void o(boolean z) {
        this.I1 = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        dn1 dn1Var;
        ArrayList arrayList = this.X;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                dn1Var = null;
                break;
            }
            dn1Var = (dn1) arrayList.get(i);
            if (!dn1Var.a.N1.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (dn1Var != null) {
            dn1Var.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.kw7
    public final void p(int i) {
        if (this.z1 != i) {
            this.z1 = i;
            this.A1 = Gravity.getAbsoluteGravity(i, this.B1.getLayoutDirection());
        }
    }

    @Override // defpackage.kw7
    public final void q(int i) {
        this.E1 = true;
        this.G1 = i;
    }

    @Override // defpackage.kw7
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.M1 = onDismissListener;
    }

    @Override // defpackage.kw7
    public final void s(boolean z) {
        this.J1 = z;
    }

    @Override // defpackage.kw7
    public final void t(int i) {
        this.F1 = true;
        this.H1 = i;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0146  */
    public final void u(rv7 rv7Var) {
        boolean z;
        int i;
        View childAt;
        dn1 dn1Var;
        int i2;
        int i3;
        MenuItem item;
        ov7 ov7Var;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.b;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        ov7 ov7Var2 = new ov7(rv7Var, layoutInflaterFrom, this.e, R.layout.abc_cascading_menu_item_layout);
        int i4 = 1;
        if (!a() && this.I1) {
            ov7Var2.c = true;
        } else if (a()) {
            int size = rv7Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item2 = rv7Var.getItem(i5);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            ov7Var2.c = z;
        }
        int iM = kw7.m(ov7Var2, context, this.c);
        qw7 qw7Var = new qw7(context, null, this.d, 0);
        qw7Var.O1 = this.y1;
        qw7Var.D1 = this;
        px pxVar = qw7Var.N1;
        pxVar.setOnDismissListener(this);
        qw7Var.C1 = this.B1;
        qw7Var.z1 = this.A1;
        qw7Var.M1 = true;
        pxVar.setFocusable(true);
        pxVar.setInputMethodMode(2);
        qw7Var.p(ov7Var2);
        qw7Var.r(iM);
        qw7Var.z1 = this.A1;
        ArrayList arrayList = this.X;
        if (arrayList.size() > 0) {
            dn1Var = (dn1) ih1.f(1, arrayList);
            rv7 rv7Var2 = dn1Var.b;
            int size2 = rv7Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    i = i4;
                    item = null;
                    break;
                }
                item = rv7Var2.getItem(i6);
                if (item.hasSubMenu()) {
                    i = i4;
                    if (rv7Var == item.getSubMenu()) {
                        break;
                    }
                } else {
                    i = i4;
                }
                i6++;
                i4 = i;
            }
            if (item == null) {
                childAt = null;
            } else {
                me4 me4Var = dn1Var.a.c;
                ListAdapter adapter = me4Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    ov7Var = (ov7) headerViewListAdapter.getWrappedAdapter();
                } else {
                    ov7Var = (ov7) adapter;
                    headersCount = 0;
                }
                int count = ov7Var.getCount();
                int i7 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (item == ov7Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                childAt = (i7 != -1 && (firstVisiblePosition = (i7 + headersCount) - me4Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < me4Var.getChildCount()) ? me4Var.getChildAt(firstVisiblePosition) : null;
            }
        } else {
            i = 1;
            childAt = null;
            dn1Var = null;
        }
        if (childAt != null) {
            ow7.a(pxVar, false);
            nw7.a(pxVar, null);
            me4 me4Var2 = ((dn1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            me4Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.C1.getWindowVisibleDisplayFrame(rect);
            if (this.D1 == i) {
                if (me4Var2.getWidth() + iArr[0] + iM > rect.right) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            } else if (iArr[0] - iM < 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            boolean z2 = i2 == 1;
            this.D1 = i2;
            qw7Var.C1 = childAt;
            if ((this.A1 & 5) != 5) {
                i3 = 0;
                iM = z2 ? childAt.getWidth() : 0 - iM;
            } else if (z2) {
                i3 = 0;
            } else {
                i3 = 0;
                iM = 0 - childAt.getWidth();
            }
            qw7Var.f = iM;
            qw7Var.y1 = true;
            qw7Var.Z = true;
            qw7Var.l(i3);
        } else {
            if (this.E1) {
                qw7Var.f = this.G1;
            }
            if (this.F1) {
                qw7Var.l(this.H1);
            }
            Rect rect2 = this.a;
            qw7Var.L1 = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new dn1(qw7Var, rv7Var, this.D1));
        qw7Var.f();
        me4 me4Var3 = qw7Var.c;
        me4Var3.setOnKeyListener(this);
        if (dn1Var == null && this.J1 && rv7Var.A1 != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) me4Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(rv7Var.A1);
            me4Var3.addHeaderView(frameLayout, null, false);
            qw7Var.f();
        }
    }
}
