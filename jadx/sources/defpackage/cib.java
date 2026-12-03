package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.SplashScreen;
import android.window.SplashScreenView;
import com.pickle.client.R;
import com.pickle.client.app.MainActivity;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cib extends r34 {
    public j72 j;
    public boolean k;
    public final bib l;

    public cib(MainActivity mainActivity) {
        super(mainActivity);
        this.k = true;
        this.l = new bib(this, mainActivity);
    }

    @Override // defpackage.r34
    public final void a() {
        int i;
        MainActivity mainActivity = (MainActivity) this.c;
        Resources.Theme theme = mainActivity.getTheme();
        theme.getClass();
        TypedValue typedValue = new TypedValue();
        if (theme.resolveAttribute(R.attr.postSplashScreenTheme, typedValue, true) && (i = typedValue.resourceId) != 0) {
            mainActivity.setTheme(i);
        }
        if (Build.VERSION.SDK_INT < 33) {
            View decorView = mainActivity.getWindow().getDecorView();
            decorView.getClass();
            ((ViewGroup) decorView).setOnHierarchyChangeListener(this.l);
        }
    }

    @Override // defpackage.r34
    public final void e(x95 x95Var) {
        this.g = x95Var;
        View viewFindViewById = ((MainActivity) this.c).findViewById(android.R.id.content);
        ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
        if (this.j != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.j);
        }
        j72 j72Var = new j72(this, viewFindViewById, 2);
        this.j = j72Var;
        viewTreeObserver.addOnPreDrawListener(j72Var);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [aib] */
    @Override // defpackage.r34
    public final void f(final x95 x95Var) {
        ((MainActivity) this.c).getSplashScreen().setOnExitAnimationListener(new SplashScreen.OnExitAnimationListener() { // from class: aib
            @Override // android.window.SplashScreen.OnExitAnimationListener
            public final void onSplashScreenExit(SplashScreenView splashScreenView) {
                cib cibVar = this.a;
                MainActivity mainActivity = (MainActivity) cibVar.c;
                x95 x95Var2 = x95Var;
                splashScreenView.getClass();
                if (Build.VERSION.SDK_INT < 33) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = mainActivity.getTheme();
                    Window window = mainActivity.getWindow();
                    if (theme.resolveAttribute(android.R.attr.statusBarColor, typedValue, true)) {
                        window.setStatusBarColor(typedValue.data);
                    }
                    if (theme.resolveAttribute(android.R.attr.navigationBarColor, typedValue, true)) {
                        window.setNavigationBarColor(typedValue.data);
                    }
                    if (theme.resolveAttribute(android.R.attr.windowDrawsSystemBarBackgrounds, typedValue, true)) {
                        if (typedValue.data != 0) {
                            window.addFlags(Integer.MIN_VALUE);
                        } else {
                            window.clearFlags(Integer.MIN_VALUE);
                        }
                    }
                    View decorView = window.getDecorView();
                    decorView.getClass();
                    ViewGroup viewGroup = (ViewGroup) decorView;
                    saf.a(theme, viewGroup, typedValue);
                    viewGroup.setOnHierarchyChangeListener(null);
                    window.setDecorFitsSystemWindows(cibVar.k);
                }
                nn6 nn6Var = new nn6(mainActivity);
                ((fib) ((zw9) nn6Var.a)).d = splashScreenView;
                x95Var2.j(nn6Var);
            }
        });
    }
}
