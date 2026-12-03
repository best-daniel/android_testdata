package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.gj4;
import defpackage.oq3;
import defpackage.pt2;
import defpackage.qq6;
import defpackage.ubb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Parcelable.ClassLoaderCreator {
    public static ParcelableSnapshotMutableState a(Parcel parcel, ClassLoader classLoader) {
        ubb ubbVar;
        if (classLoader == null) {
            classLoader = f.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i = parcel.readInt();
        if (i == 0) {
            ubbVar = pt2.g;
        } else if (i == 1) {
            ubbVar = gj4.F1;
        } else {
            if (i != 2) {
                oq3.j(qq6.f(i, "Unsupported MutableState policy ", " was restored"));
                return null;
            }
            ubbVar = pt2.Y;
        }
        return new ParcelableSnapshotMutableState(value, ubbVar);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new ParcelableSnapshotMutableState[i];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }
}
