package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.gj4;
import defpackage.oq3;
import defpackage.pt2;
import defpackage.tbb;
import defpackage.ubb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class ParcelableSnapshotMutableState<T> extends tbb implements Parcelable {
    public static final Parcelable.Creator<ParcelableSnapshotMutableState<Object>> CREATOR = new f();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        pt2 pt2Var = pt2.g;
        ubb ubbVar = this.b;
        if (ubbVar.equals(pt2Var)) {
            i2 = 0;
        } else if (ubbVar.equals(gj4.F1)) {
            i2 = 1;
        } else {
            if (!ubbVar.equals(pt2.Y)) {
                oq3.j("Only known types of MutableState's SnapshotMutationPolicy are supported");
                return;
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }
}
