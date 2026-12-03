package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hoe extends u5d {
    public final xmd o() {
        xmd xmdVar;
        Parcel parcelH = h(i(), 4);
        IBinder strongBinder = parcelH.readStrongBinder();
        if (strongBinder == null) {
            xmdVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            xmdVar = iInterfaceQueryLocalInterface instanceof xmd ? (xmd) iInterfaceQueryLocalInterface : new xmd(strongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", 5);
        }
        parcelH.recycle();
        return xmdVar;
    }

    public final hbf p(dh8 dh8Var, GoogleMapOptions googleMapOptions) {
        hbf hbfVar;
        Parcel parcelI = i();
        w3e.d(parcelI, dh8Var);
        w3e.c(parcelI, googleMapOptions);
        Parcel parcelH = h(parcelI, 3);
        IBinder strongBinder = parcelH.readStrongBinder();
        if (strongBinder == null) {
            hbfVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            hbfVar = iInterfaceQueryLocalInterface instanceof hbf ? (hbf) iInterfaceQueryLocalInterface : new hbf(strongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate", 5);
        }
        parcelH.recycle();
        return hbfVar;
    }

    public final o8f q() {
        o8f x1fVar;
        Parcel parcelH = h(i(), 5);
        IBinder strongBinder = parcelH.readStrongBinder();
        int i = a5f.b;
        if (strongBinder == null) {
            x1fVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            x1fVar = iInterfaceQueryLocalInterface instanceof o8f ? (o8f) iInterfaceQueryLocalInterface : new x1f(strongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", 5);
        }
        parcelH.recycle();
        return x1fVar;
    }
}
