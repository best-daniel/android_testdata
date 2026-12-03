package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.epc;
import defpackage.fpc;
import defpackage.iu7;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new iu7(5);
    public final fpc a;

    public ParcelImpl(Parcel parcel) {
        this.a = new epc(parcel).h();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new epc(parcel).k(this.a);
    }
}
