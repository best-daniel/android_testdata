package defpackage;

import android.content.Context;
import android.os.RemoteException;
import android.widget.FrameLayout;
import com.google.android.gms.maps.GoogleMapOptions;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dq7 extends FrameLayout {
    public final aj0 a;

    public dq7(Context context, GoogleMapOptions googleMapOptions) {
        super(context);
        aj0 aj0Var = new aj0();
        aj0Var.e = new wtc(aj0Var, 4);
        aj0Var.i = new ArrayList();
        aj0Var.f = this;
        aj0Var.g = context;
        aj0Var.h = googleMapOptions;
        this.a = aj0Var;
        setClickable(true);
    }

    public final void a() {
        yaa yaaVar = (yaa) this.a.b;
        if (yaaVar != null) {
            try {
                hbf hbfVar = (hbf) yaaVar.c;
                hbfVar.k(hbfVar.i(), 6);
            } catch (RemoteException e) {
                omc.l(e);
            }
        }
    }
}
