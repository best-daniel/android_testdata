package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e67 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ i67 b;

    public /* synthetic */ e67(i67 i67Var, int i) {
        this.a = i;
        this.b = i67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        i67 i67Var = this.b;
        switch (i) {
            case 0:
                me4 me4Var = i67Var.c;
                if (me4Var != null) {
                    me4Var.setListSelectionHidden(true);
                    me4Var.requestLayout();
                }
                break;
            default:
                me4 me4Var2 = i67Var.c;
                if (me4Var2 != null && me4Var2.isAttachedToWindow() && i67Var.c.getCount() > i67Var.c.getChildCount() && i67Var.c.getChildCount() <= i67Var.A1) {
                    i67Var.N1.setInputMethodMode(2);
                    i67Var.f();
                    break;
                }
                break;
        }
    }
}
