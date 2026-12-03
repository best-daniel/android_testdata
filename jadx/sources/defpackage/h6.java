package defpackage;

import android.os.CancellationSignal;
import android.util.Log;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import kotlin.jvm.functions.Function1;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h6 implements Function1 {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ h6(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        boolean z = false;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                ((RealCall) this.b).cancel();
                return iicVar;
            case 1:
                ((ki1) this.b).cancel();
                return iicVar;
            case 2:
                o95 o95Var = (o95) obj;
                o95Var.getClass();
                hk1 hk1Var = (hk1) this.b;
                an anVarE = o95Var.e();
                ak1 ak1Var = new ak1(anVarE, hk1Var);
                nj1 nj1Var = hk1Var.n;
                anVarE.a.getFrameNumber();
                return Boolean.valueOf(yf3.a(new lk1(nj1Var, ak1Var), true));
            case 3:
                ((CancellationSignal) this.b).cancel();
                return iicVar;
            case 4:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                i59 i59Var = (i59) this.b;
                if (i59Var != null) {
                    i59Var.d = zBooleanValue;
                }
                return iicVar;
            case 5:
                KeyEvent keyEvent = ((xq6) obj).a;
                ita itaVar = (ita) this.b;
                if (w6f.a.c(keyEvent) == tq6.COPY) {
                    itaVar.b();
                    z = true;
                }
                return Boolean.valueOf(z);
            case 6:
                KeyEvent keyEvent2 = ((xq6) obj).a;
                keyEvent2.getClass();
                if (!hyb.g.contains(new sq6(m2f.c(keyEvent2.getKeyCode())))) {
                    return Boolean.FALSE;
                }
                if (g1f.c(keyEvent2) == 1) {
                    ((ma5) this.b).invoke();
                }
                return Boolean.TRUE;
            case 7:
                float[] fArr = ((rr7) obj).a;
                uv6 uv6Var = (uv6) this.b;
                if (uv6Var.r()) {
                    j3f.e(uv6Var).l(uv6Var, fArr);
                }
                return iicVar;
            case 8:
                Log.d("ZwiebackCookieClient", "Zwieback cookie set successfully.");
                return (p0e) this.b;
            default:
                xdf xdfVar = (xdf) this.b;
                ImageView imageView = xdfVar.k2;
                if (imageView == null) {
                    rg6.l("image");
                    throw null;
                }
                imageView.setVisibility(8);
                FrameLayout frameLayout = xdfVar.n2;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                    return iicVar;
                }
                rg6.l("loadingFailedUi");
                throw null;
        }
    }
}
