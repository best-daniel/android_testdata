package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i16 extends e7d {
    public i16() {
        super("com.google.android.gms.common.api.internal.IStatusCallback", 0);
    }

    @Override // defpackage.e7d
    public final boolean i(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        Status status = (Status) o7d.a(parcel, Status.CREATOR);
        o7d.c(parcel);
        o(status);
        return true;
    }

    public abstract void o(Status status);
}
