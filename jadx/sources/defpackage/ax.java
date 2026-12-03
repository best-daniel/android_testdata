package defpackage;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ax {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, gx gxVar) {
        Objects.requireNonNull(gxVar);
        dv dvVar = new dv(gxVar, 1);
        h5.g(obj).registerOnBackInvokedCallback(1000000, dvVar);
        return dvVar;
    }

    public static void c(Object obj, Object obj2) {
        h5.g(obj).unregisterOnBackInvokedCallback(h5.e(obj2));
    }
}
