package androidx.fragment.app;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import defpackage.dc;
import defpackage.gc;
import defpackage.i48;
import defpackage.j27;
import defpackage.nd3;
import defpackage.o85;
import defpackage.otc;
import defpackage.ptc;
import defpackage.qi8;
import defpackage.r85;
import defpackage.ri8;
import defpackage.s9a;
import defpackage.si8;
import defpackage.v9a;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends i48 implements si8, ptc, ri8, gc, v9a, r85 {
    public final /* synthetic */ g X;
    public final g d;
    public final Context e;
    public final Handler f;
    public final o85 g;

    public f(g gVar) {
        this.X = gVar;
        Handler handler = new Handler();
        this.g = new o85();
        this.d = gVar;
        this.e = gVar;
        this.f = handler;
    }

    @Override // defpackage.r85
    public final void a(Fragment fragment) {
        this.X.onAttachFragment(fragment);
    }

    @Override // defpackage.si8
    public final void addOnConfigurationChangedListener(nd3 nd3Var) {
        this.X.addOnConfigurationChangedListener(nd3Var);
    }

    @Override // defpackage.i48
    public final View f(int i) {
        return this.X.findViewById(i);
    }

    @Override // defpackage.i48
    public final boolean g() {
        Window window = this.X.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // defpackage.gc
    public final dc getActivityResultRegistry() {
        return this.X.getActivityResultRegistry();
    }

    @Override // defpackage.a37
    public final j27 getLifecycle() {
        return this.X.mFragmentLifecycleRegistry;
    }

    @Override // defpackage.ri8
    public final qi8 getOnBackPressedDispatcher() {
        return this.X.getOnBackPressedDispatcher();
    }

    @Override // defpackage.v9a
    public final s9a getSavedStateRegistry() {
        return this.X.getSavedStateRegistry();
    }

    @Override // defpackage.ptc
    public final otc getViewModelStore() {
        return this.X.getViewModelStore();
    }

    @Override // defpackage.si8
    public final void removeOnConfigurationChangedListener(nd3 nd3Var) {
        this.X.removeOnConfigurationChangedListener(nd3Var);
    }
}
