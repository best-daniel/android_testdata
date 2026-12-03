package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.pickle.client.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ce9 extends FrameLayout {
    public static final Object c = new Object();
    public final ArrayList a;
    public be9 b;

    public ce9(Context context, List list) {
        super(context);
        this.a = new ArrayList();
        setProtections(list);
    }

    private axb getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof axb) {
            return (axb) tag;
        }
        axb axbVar = new axb(viewGroup);
        viewGroup.setTag(R.id.tag_system_bar_state_monitor, axbVar);
        return axbVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x009f  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b3 A[LOOP:0: B:7:0x0028->B:27:0x00b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bc A[SYNTHETIC] */
    public final void a() {
        int i;
        int i2;
        int i3;
        FrameLayout.LayoutParams layoutParams;
        View view;
        n08 n08Var;
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            b();
            return;
        }
        axb orInstallSystemBarStateMonitor = getOrInstallSystemBarStateMonitor();
        b();
        this.b = new be9(orInstallSystemBarStateMonitor, arrayList);
        int childCount = getChildCount();
        int size = this.b.a.size();
        for (int i4 = 0; i4 < size; i4++) {
            xv2 xv2Var = (xv2) this.b.a.get(i4);
            Context context = getContext();
            int i5 = i4 + childCount;
            ae9 ae9Var = xv2Var.b;
            int i6 = xv2Var.a;
            int i7 = -1;
            if (i6 != 1) {
                if (i6 == 2) {
                    i3 = ae9Var.b;
                    i2 = 48;
                } else if (i6 == 4) {
                    i = ae9Var.a;
                    i2 = 5;
                } else if (i6 != 8) {
                    oq3.n(oe9.j(i6, "Unexpected side: "));
                    return;
                } else {
                    i3 = ae9Var.b;
                    i2 = 80;
                }
                layoutParams = new FrameLayout.LayoutParams(i7, i3, i2);
                r96 r96Var = ae9Var.c;
                layoutParams.leftMargin = r96Var.a;
                layoutParams.topMargin = r96Var.b;
                layoutParams.rightMargin = r96Var.c;
                layoutParams.bottomMargin = r96Var.d;
                view = new View(context);
                view.setTag(c);
                view.setTranslationX(ae9Var.f);
                view.setTranslationY(ae9Var.g);
                view.setAlpha(ae9Var.h);
                view.setVisibility(ae9Var.d ? 0 : 8);
                view.setBackground(ae9Var.e);
                n08Var = new n08(22, layoutParams, view);
                if (ae9Var.i == null) {
                    oq3.j("Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?");
                    return;
                } else {
                    ae9Var.i = n08Var;
                    addView(view, i5, layoutParams);
                }
            } else {
                i = ae9Var.a;
                i2 = 3;
            }
            i7 = i;
            i3 = -1;
            layoutParams = new FrameLayout.LayoutParams(i7, i3, i2);
            r96 r96Var2 = ae9Var.c;
            layoutParams.leftMargin = r96Var2.a;
            layoutParams.topMargin = r96Var2.b;
            layoutParams.rightMargin = r96Var2.c;
            layoutParams.bottomMargin = r96Var2.d;
            view = new View(context);
            view.setTag(c);
            view.setTranslationX(ae9Var.f);
            view.setTranslationY(ae9Var.g);
            view.setAlpha(ae9Var.h);
            view.setVisibility(ae9Var.d ? 0 : 8);
            view.setBackground(ae9Var.e);
            n08Var = new n08(22, layoutParams, view);
            if (ae9Var.i == null) {
                oq3.j("Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?");
                return;
            } else {
                ae9Var.i = n08Var;
                addView(view, i5, layoutParams);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != c) {
            be9 be9Var = this.b;
            int childCount = getChildCount() - (be9Var != null ? be9Var.a.size() : 0);
            if (i > childCount || i < 0) {
                i = childCount;
            }
        }
        super.addView(view, i, layoutParams);
    }

    public final void b() {
        be9 be9Var;
        if (this.b != null) {
            removeViews(getChildCount() - this.b.a.size(), this.b.a.size());
            int size = this.b.a.size();
            int i = 0;
            while (true) {
                be9Var = this.b;
                if (i >= size) {
                    break;
                }
                ((xv2) be9Var.a.get(i)).b.i = null;
                i++;
            }
            ArrayList arrayList = be9Var.a;
            if (!be9Var.f) {
                be9Var.f = true;
                be9Var.b.b.remove(be9Var);
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    ((xv2) arrayList.get(size2)).e = null;
                }
                arrayList.clear();
            }
            this.b = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof axb) {
            axb axbVar = (axb) tag;
            if (axbVar.b.isEmpty()) {
                axbVar.a.post(new q39(axbVar, 16));
                viewGroup.setTag(R.id.tag_system_bar_state_monitor, null);
            }
        }
    }

    public void setProtections(List<xv2> list) {
        ArrayList arrayList = this.a;
        arrayList.clear();
        arrayList.addAll(list);
        if (isAttachedToWindow()) {
            a();
            requestApplyInsets();
        }
    }
}
