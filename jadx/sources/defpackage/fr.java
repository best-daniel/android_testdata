package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fr implements js7 {
    public final /* synthetic */ wsc a;
    public final /* synthetic */ lw6 b;

    public fr(wsc wscVar, lw6 lw6Var) {
        this.a = wscVar;
        this.b = lw6Var;
    }

    @Override // defpackage.js7
    public final int a(ig6 ig6Var, List list, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        wsc wscVar = this.a;
        ViewGroup.LayoutParams layoutParams = wscVar.getLayoutParams();
        layoutParams.getClass();
        wscVar.measure(iMakeMeasureSpec, kr.m(0, i, layoutParams.height));
        return wscVar.getMeasuredWidth();
    }

    @Override // defpackage.js7
    public final ks7 d(ls7 ls7Var, List list, long j) {
        wsc wscVar = this.a;
        int childCount = wscVar.getChildCount();
        cn4 cn4Var = cn4.a;
        if (childCount == 0) {
            return ls7Var.w(bd3.j(j), bd3.i(j), cn4Var, jb.I1);
        }
        if (bd3.j(j) != 0) {
            wscVar.getChildAt(0).setMinimumWidth(bd3.j(j));
        }
        if (bd3.i(j) != 0) {
            wscVar.getChildAt(0).setMinimumHeight(bd3.i(j));
        }
        int iJ = bd3.j(j);
        int iH = bd3.h(j);
        ViewGroup.LayoutParams layoutParams = wscVar.getLayoutParams();
        layoutParams.getClass();
        int iM = kr.m(iJ, iH, layoutParams.width);
        int i = bd3.i(j);
        int iG = bd3.g(j);
        ViewGroup.LayoutParams layoutParams2 = wscVar.getLayoutParams();
        layoutParams2.getClass();
        wscVar.measure(iM, kr.m(i, iG, layoutParams2.height));
        return ls7Var.w(wscVar.getMeasuredWidth(), wscVar.getMeasuredHeight(), cn4Var, new dr(wscVar, this.b, 1));
    }

    @Override // defpackage.js7
    public final int f(ig6 ig6Var, List list, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        wsc wscVar = this.a;
        ViewGroup.LayoutParams layoutParams = wscVar.getLayoutParams();
        layoutParams.getClass();
        wscVar.measure(iMakeMeasureSpec, kr.m(0, i, layoutParams.height));
        return wscVar.getMeasuredWidth();
    }

    @Override // defpackage.js7
    public final int g(ig6 ig6Var, List list, int i) {
        wsc wscVar = this.a;
        ViewGroup.LayoutParams layoutParams = wscVar.getLayoutParams();
        layoutParams.getClass();
        wscVar.measure(kr.m(0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return wscVar.getMeasuredHeight();
    }

    @Override // defpackage.js7
    public final int i(ig6 ig6Var, List list, int i) {
        wsc wscVar = this.a;
        ViewGroup.LayoutParams layoutParams = wscVar.getLayoutParams();
        layoutParams.getClass();
        wscVar.measure(kr.m(0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return wscVar.getMeasuredHeight();
    }
}
