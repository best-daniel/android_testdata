package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gy1 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ gy1(View view, int i) {
        this.a = i;
        this.b = view;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        Window window;
        int i = this.a;
        iic iicVar = iic.a;
        View view = this.b;
        switch (i) {
            case 0:
                ViewParent parent = view.getParent();
                n44 n44Var = parent instanceof n44 ? (n44) parent : null;
                if (n44Var != null && (window = n44Var.getWindow()) != null) {
                    window.clearFlags(2);
                }
                return iicVar;
            case 1:
                view.sendAccessibilityEvent(32);
                return iicVar;
            case 2:
                return Float.valueOf(view.getResources().getDisplayMetrics().density);
            default:
                view.sendAccessibilityEvent(32);
                return iicVar;
        }
    }
}
