package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class axb {
    public final ywb a;
    public final ArrayList b = new ArrayList();
    public r96 c;
    public r96 d;
    public int e;

    public axb(ViewGroup viewGroup) {
        View childAt;
        r96 r96Var = r96.e;
        this.c = r96Var;
        this.d = r96Var;
        Drawable background = viewGroup.getBackground();
        this.e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        ywb ywbVar = new ywb(this, viewGroup.getContext(), viewGroup);
        this.a = ywbVar;
        ywbVar.setVisibility(8);
        ywbVar.setWillNotDraw(true);
        x95 x95Var = new x95(this, 29);
        WeakHashMap weakHashMap = rsc.a;
        ksc.c(ywbVar, x95Var);
        uzc.a(ywbVar, new zwb(this));
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                childAt = null;
                break;
            }
            childAt = viewGroup.getChildAt(childCount);
            if (childAt.isAttachedToWindow() != viewGroup.isAttachedToWindow()) {
                break;
            } else {
                childCount--;
            }
        }
        if (childAt == null) {
            viewGroup.addView(ywbVar, 0);
        } else {
            childAt.addOnAttachStateChangeListener(new f85(3, viewGroup, ywbVar));
        }
    }
}
