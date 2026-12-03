package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.server.response.FastJsonResponse$Field;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h8d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iD = dmd.D(parcel);
        String strI = null;
        String strI2 = null;
        zaa zaaVar = null;
        int iW = 0;
        int iW2 = 0;
        boolean zP = false;
        int iW3 = 0;
        boolean zP2 = false;
        int iW4 = 0;
        while (parcel.dataPosition() < iD) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iW = dmd.w(parcel, i);
                    break;
                case 2:
                    iW2 = dmd.w(parcel, i);
                    break;
                case 3:
                    zP = dmd.p(parcel, i);
                    break;
                case 4:
                    iW3 = dmd.w(parcel, i);
                    break;
                case 5:
                    zP2 = dmd.p(parcel, i);
                    break;
                case 6:
                    strI = dmd.i(parcel, i);
                    break;
                case 7:
                    iW4 = dmd.w(parcel, i);
                    break;
                case '\b':
                    strI2 = dmd.i(parcel, i);
                    break;
                case '\t':
                    zaaVar = (zaa) dmd.h(parcel, i, zaa.CREATOR);
                    break;
                default:
                    dmd.B(parcel, i);
                    break;
            }
        }
        dmd.n(parcel, iD);
        return new FastJsonResponse$Field(iW, iW2, zP, iW3, zP2, strI, iW4, strI2, zaaVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new FastJsonResponse$Field[i];
    }
}
