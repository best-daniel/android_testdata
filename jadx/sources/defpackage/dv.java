package defpackage;

import android.window.OnBackInvokedCallback;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dv implements OnBackInvokedCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dv(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onBackInvoked() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ma5 ma5Var = (ma5) obj;
                if (ma5Var != null) {
                    ma5Var.invoke();
                }
                break;
            case 1:
                ((gx) obj).D();
                break;
            case 2:
                ((ar7) obj).a();
                break;
            case 3:
                ((ii8) obj).a();
                break;
            default:
                ((Runnable) obj).run();
                break;
        }
    }
}
