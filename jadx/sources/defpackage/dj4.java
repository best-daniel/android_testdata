package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class dj4 extends cj4 {
    @Override // defpackage.bj4
    public void b(cxb cxbVar, cxb cxbVar2, Window window, View view, boolean z, boolean z2) {
        o0d o0dVar;
        cxbVar.getClass();
        cxbVar2.getClass();
        window.getClass();
        view.getClass();
        plf.l(window, false);
        window.setStatusBarColor(cxbVar.a(z));
        window.setNavigationBarColor(cxbVar2.a(z2));
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(cxbVar2.c == 0);
        z86 z86Var = new z86(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            o0dVar = new q0d(window, z86Var, 1);
        } else {
            o0dVar = i >= 30 ? new o0d(window, z86Var, 1) : new o0d(window, z86Var, 0);
        }
        o0dVar.j(!z);
        o0dVar.i(!z2);
    }
}
