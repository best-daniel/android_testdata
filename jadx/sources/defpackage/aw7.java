package defpackage;

import android.view.ActionProvider;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class aw7 implements ActionProvider.VisibilityListener {
    public r26 a;
    public final ActionProvider b;

    public aw7(dw7 dw7Var, ActionProvider actionProvider) {
        this.b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        r26 r26Var = this.a;
        if (r26Var != null) {
            rv7 rv7Var = ((zv7) r26Var.b).B1;
            rv7Var.X = true;
            rv7Var.p(true);
        }
    }
}
