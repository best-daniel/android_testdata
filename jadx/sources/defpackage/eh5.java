package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eh5 {
    public final oue a;
    public z86 b;

    public eh5(oue oueVar) {
        new HashMap();
        new HashMap();
        brf.h(oueVar);
        this.a = oueVar;
    }

    public final CameraPosition a() {
        try {
            oue oueVar = this.a;
            Parcel parcelH = oueVar.h(oueVar.i(), 1);
            CameraPosition cameraPosition = (CameraPosition) w3e.a(parcelH, CameraPosition.CREATOR);
            parcelH.recycle();
            return cameraPosition;
        } catch (RemoteException e) {
            omc.l(e);
            return null;
        }
    }

    public final z86 b() {
        m4e m4eVar;
        try {
            z86 z86Var = this.b;
            if (z86Var != null) {
                return z86Var;
            }
            oue oueVar = this.a;
            Parcel parcelH = oueVar.h(oueVar.i(), 25);
            IBinder strongBinder = parcelH.readStrongBinder();
            if (strongBinder == null) {
                m4eVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                m4eVar = iInterfaceQueryLocalInterface instanceof m4e ? (m4e) iInterfaceQueryLocalInterface : new m4e(strongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", 5);
            }
            parcelH.recycle();
            z86 z86Var2 = new z86(m4eVar);
            this.b = z86Var2;
            return z86Var2;
        } catch (RemoteException e) {
            omc.l(e);
            return null;
        }
    }

    public final void c(pm7 pm7Var) {
        try {
            oue oueVar = this.a;
            d16 d16Var = (d16) pm7Var.a;
            Parcel parcelI = oueVar.i();
            w3e.d(parcelI, d16Var);
            oueVar.k(parcelI, 4);
        } catch (RemoteException e) {
            omc.l(e);
        }
    }

    public final void d(String str) {
        try {
            oue oueVar = this.a;
            Parcel parcelI = oueVar.i();
            parcelI.writeString(str);
            oueVar.k(parcelI, 61);
        } catch (RemoteException e) {
            omc.l(e);
        }
    }
}
