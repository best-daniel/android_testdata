package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fzc extends mkf {
    public final /* synthetic */ int d;
    public final /* synthetic */ hzc e;

    public /* synthetic */ fzc(hzc hzcVar, int i) {
        this.d = i;
        this.e = hzcVar;
    }

    @Override // defpackage.euc
    public final void c() {
        View view;
        int i = this.d;
        hzc hzcVar = this.e;
        switch (i) {
            case 0:
                if (hzcVar.o && (view = hzcVar.g) != null) {
                    view.setTranslationY(0.0f);
                    hzcVar.d.setTranslationY(0.0f);
                }
                hzcVar.d.setVisibility(8);
                hzcVar.d.setTransitioning(false);
                hzcVar.t = null;
                c96 c96Var = hzcVar.k;
                if (c96Var != null) {
                    c96Var.x(hzcVar.j);
                    hzcVar.j = null;
                    hzcVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = hzcVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = rsc.a;
                    actionBarOverlayLayout.requestApplyInsets();
                }
                break;
            default:
                hzcVar.t = null;
                hzcVar.d.requestLayout();
                break;
        }
    }
}
