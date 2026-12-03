package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.dpc;
import defpackage.epc;
import defpackage.fpc;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(dpc dpcVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        fpc fpcVarH = remoteActionCompat.a;
        boolean z = true;
        if (dpcVar.e(1)) {
            fpcVarH = dpcVar.h();
        }
        remoteActionCompat.a = (IconCompat) fpcVarH;
        CharSequence charSequence = remoteActionCompat.b;
        if (dpcVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((epc) dpcVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (dpcVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((epc) dpcVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) dpcVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (dpcVar.e(5)) {
            z2 = ((epc) dpcVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!dpcVar.e(6)) {
            z = z3;
        } else if (((epc) dpcVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, dpc dpcVar) {
        dpcVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        dpcVar.i(1);
        dpcVar.k(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        dpcVar.i(2);
        Parcel parcel = ((epc) dpcVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        dpcVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.d;
        dpcVar.i(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.e;
        dpcVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        dpcVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
