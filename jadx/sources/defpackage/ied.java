package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.mlkit_vision_barcode.zzah;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ied extends u5d implements ofd {
    public final vdd o(dh8 dh8Var, zzah zzahVar) {
        vdd vddVar;
        Parcel parcelI = i();
        int i = x3e.a;
        parcelI.writeStrongBinder(dh8Var);
        parcelI.writeInt(1);
        zzahVar.writeToParcel(parcelI, 0);
        Parcel parcelJ = j(parcelI, 1);
        IBinder strongBinder = parcelJ.readStrongBinder();
        if (strongBinder == null) {
            vddVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
            vddVar = iInterfaceQueryLocalInterface instanceof vdd ? (vdd) iInterfaceQueryLocalInterface : new vdd(strongBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", 6);
        }
        parcelJ.recycle();
        return vddVar;
    }
}
