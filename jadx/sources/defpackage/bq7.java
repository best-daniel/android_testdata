package defpackage;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bq7 {
    public static final gq8 a = xbf.a(3, 0.0f);

    public static final void a(up7 up7Var, eh5 eh5Var, eq8 eq8Var) {
        p24 p24Var = up7Var.b;
        int iZ0 = p24Var.z0(eq8Var.b(up7Var.c));
        int iZ1 = p24Var.z0(eq8Var.d());
        int iZ2 = p24Var.z0(eq8Var.c(up7Var.c));
        int iZ3 = p24Var.z0(eq8Var.a());
        eh5Var.getClass();
        try {
            oue oueVar = eh5Var.a;
            Parcel parcelI = oueVar.i();
            parcelI.writeInt(iZ0);
            parcelI.writeInt(iZ1);
            parcelI.writeInt(iZ2);
            parcelI.writeInt(iZ3);
            oueVar.k(parcelI, 39);
        } catch (RemoteException e) {
            omc.l(e);
        }
    }
}
