package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import defpackage.cx7;
import defpackage.qv7;
import defpackage.rv7;
import defpackage.yaa;
import defpackage.zv7;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements qv7, cx7, AdapterView.OnItemClickListener {
    public static final int[] b = {R.attr.background, R.attr.divider};
    public rv7 a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        yaa yaaVarY = yaa.y(context, attributeSet, b, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) yaaVarY.c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(yaaVarY.o(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(yaaVarY.o(1));
        }
        yaaVarY.C();
    }

    @Override // defpackage.qv7
    public final boolean a(zv7 zv7Var) {
        return this.a.q(zv7Var, null, 0);
    }

    @Override // defpackage.cx7
    public final void b(rv7 rv7Var) {
        this.a = rv7Var;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        a((zv7) getAdapter().getItem(i));
    }
}
