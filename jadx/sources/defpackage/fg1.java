package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fg1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ig1 b;
    public final /* synthetic */ List c;
    public final /* synthetic */ int d;

    public /* synthetic */ fg1(ig1 ig1Var, List list, int i, int i2) {
        this.a = i2;
        this.b = ig1Var;
        this.c = list;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 1;
        switch (this.a) {
            case 0:
                ig1 ig1Var = this.b;
                ig1Var.a.execute(new fg1(ig1Var, this.c, this.d, i));
                break;
            default:
                ig1 ig1Var2 = this.b;
                List list = this.c;
                int i2 = this.d;
                if (ig1Var2.l.get() && ig1Var2.k.equals(list)) {
                    s9f.g("CameraPresencePrvdr", "Triggering refresh. Attempts left: " + i2);
                    ss1 ss1Var = ig1Var2.h;
                    if (ss1Var != null) {
                        ss1Var.b();
                    }
                    ig1Var2.d(i2 - 1, list);
                    break;
                }
                break;
        }
    }
}
