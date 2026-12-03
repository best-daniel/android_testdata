package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b9d extends e7d implements IInterface {
    public final /* synthetic */ int b;
    public final /* synthetic */ d9d c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9d(d9d d9dVar, int i) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", 1);
        this.b = i;
        this.c = d9dVar;
    }

    @Override // defpackage.e7d
    public final boolean j(int i, Parcel parcel, Parcel parcel2) {
        d9d d9dVar = this.c;
        int i2 = this.b;
        switch (i) {
            case 101:
                w8d.b(parcel);
                s16.e();
                return false;
            case 102:
                Status status = (Status) w8d.a(parcel, Status.CREATOR);
                w8d.b(parcel);
                switch (i2) {
                    case 0:
                        d9dVar.e(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
                break;
            case 103:
                Status status2 = (Status) w8d.a(parcel, Status.CREATOR);
                w8d.b(parcel);
                switch (i2) {
                    case 1:
                        d9dVar.e(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
