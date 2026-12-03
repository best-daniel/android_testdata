package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cw4 {
    public static rl5 a(y0d y0dVar, FoldingFeature foldingFeature) {
        nf nfVar;
        bf bfVar;
        y0dVar.getClass();
        foldingFeature.getClass();
        int type = foldingFeature.getType();
        if (type == 1) {
            nfVar = nf.Y;
        } else {
            if (type != 2) {
                return null;
            }
            nfVar = nf.Z;
        }
        int state = foldingFeature.getState();
        if (state == 1) {
            bfVar = bf.f;
        } else {
            if (state != 2) {
                return null;
            }
            bfVar = bf.g;
        }
        Rect bounds = foldingFeature.getBounds();
        bounds.getClass();
        gy0 gy0Var = new gy0(bounds);
        Rect rectC = y0dVar.a.c();
        if (gy0Var.a() == 0 && gy0Var.b() == 0) {
            return null;
        }
        if (gy0Var.b() != rectC.width() && gy0Var.a() != rectC.height()) {
            return null;
        }
        if (gy0Var.b() < rectC.width() && gy0Var.a() < rectC.height()) {
            return null;
        }
        if (gy0Var.b() == rectC.width() && gy0Var.a() == rectC.height()) {
            return null;
        }
        Rect bounds2 = foldingFeature.getBounds();
        bounds2.getClass();
        return new rl5(new gy0(bounds2), nfVar, bfVar);
    }

    public static x0d b(y0d y0dVar, WindowLayoutInfo windowLayoutInfo) {
        y0dVar.getClass();
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        displayFeatures.getClass();
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            rl5 rl5VarA = foldingFeature instanceof FoldingFeature ? a(y0dVar, foldingFeature) : null;
            if (rl5VarA != null) {
                arrayList.add(rl5VarA);
            }
        }
        return new x0d(arrayList);
    }

    public static x0d c(Context context, WindowLayoutInfo windowLayoutInfo) {
        c1d c1dVar = uue.B1;
        jy0 jy0Var = jy0.b;
        r24 r24Var = r24.b;
        int i = Build.VERSION.SDK_INT;
        q24 q24Var = i >= 34 ? r24.a : mnf.d;
        kv2.a(1, 2, 4, 8, 16, 32, 64, 128);
        if (i >= 30) {
            if (i >= 34) {
                c1dVar = r24Var;
            } else if (i >= 30) {
                c1dVar = jy0Var;
            }
            return b(c1dVar.l(context, q24Var), windowLayoutInfo);
        }
        if (!(context instanceof Activity)) {
            g8a.r("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
            return null;
        }
        Activity activity = (Activity) context;
        if (i >= 34) {
            c1dVar = r24Var;
        } else if (i >= 30) {
            c1dVar = jy0Var;
        }
        return b(c1dVar.a(activity, q24Var), windowLayoutInfo);
    }
}
