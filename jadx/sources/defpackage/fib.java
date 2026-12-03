package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.window.SplashScreenView;
import com.pickle.client.app.MainActivity;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fib extends zw9 {
    public SplashScreenView d;

    @Override // defpackage.zw9
    public final ViewGroup G() {
        SplashScreenView splashScreenView = this.d;
        if (splashScreenView != null) {
            return splashScreenView;
        }
        rg6.l("platformView");
        throw null;
    }

    @Override // defpackage.zw9
    public final void K() {
        MainActivity mainActivity = (MainActivity) this.b;
        SplashScreenView splashScreenView = this.d;
        if (splashScreenView == null) {
            rg6.l("platformView");
            throw null;
        }
        splashScreenView.remove();
        if (Build.VERSION.SDK_INT < 33) {
            Resources.Theme theme = mainActivity.getTheme();
            theme.getClass();
            View decorView = mainActivity.getWindow().getDecorView();
            decorView.getClass();
            saf.a(theme, decorView, new TypedValue());
        }
    }

    @Override // defpackage.zw9
    public final void z() {
    }
}
