package defpackage;

import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.recaptchabase.ExecuteResult;
import com.google.android.gms.recaptchabase.InitResult;
import com.google.android.play.core.review.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e7d extends Binder implements IInterface {
    public final /* synthetic */ int a;

    public e7d(String str, int i) {
        this.a = i;
        switch (i) {
            case 1:
                attachInterface(this, str);
                break;
            case 2:
                attachInterface(this, str);
                break;
            case 3:
                attachInterface(this, str);
                break;
            case 4:
                attachInterface(this, str);
                break;
            case 5:
                attachInterface(this, str);
                break;
            case 6:
                attachInterface(this, str);
                break;
            default:
                attachInterface(this, str);
                break;
        }
    }

    public static void g(Parcel parcel) {
        int i = rkd.a;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(oe9.j(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }

    public static void h(Parcel parcel) {
        int i = r3e.a;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(oe9.j(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int i = this.a;
        return this;
    }

    public abstract boolean e(int i, Parcel parcel, Parcel parcel2);

    public abstract boolean f(Parcel parcel, int i);

    public abstract boolean i(int i, Parcel parcel, Parcel parcel2);

    public abstract boolean j(int i, Parcel parcel, Parcel parcel2);

    public boolean k(int i, Parcel parcel, Parcel parcel2) {
        return false;
    }

    public abstract boolean l(Parcel parcel, int i);

    public abstract void m(Status status, ExecuteResult executeResult);

    public abstract void n(Status status, InitResult initResult);

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        boolean zOnTransact = false;
        switch (this.a) {
            case 0:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return i(i, parcel, parcel2);
            case 1:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return j(i, parcel, parcel2);
            case 2:
                if (i > 16777215) {
                    zOnTransact = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                if (zOnTransact) {
                    return true;
                }
                return e(i, parcel, parcel2);
            case 3:
                if (i > 16777215) {
                    zOnTransact = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                if (zOnTransact) {
                    return true;
                }
                return f(parcel, i);
            case 4:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return k(i, parcel, parcel2);
            case 5:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return l(parcel, i);
            case 6:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return k(i, parcel, parcel2);
            case 7:
            default:
                return super.onTransact(i, parcel, parcel2, i2);
            case 8:
                if (i > 16777215) {
                    if (!super.onTransact(i, parcel, parcel2, i2)) {
                    }
                    return true;
                }
                parcel.enforceInterface(getInterfaceDescriptor());
                c cVar = (c) this;
                if (i != 2) {
                    return false;
                }
                Parcelable.Creator creator = Bundle.CREATOR;
                int i3 = e4e.a;
                Bundle bundle = (Bundle) (parcel.readInt() == 0 ? null : (Parcelable) creator.createFromParcel(parcel));
                int iDataAvail = parcel.dataAvail();
                if (iDataAvail > 0) {
                    throw new BadParcelableException(oe9.j(iDataAvail, "Parcel data not fully consumed, unread size: "));
                }
                cVar.o(bundle);
                return true;
            case 9:
                if (i > 16777215) {
                    if (!super.onTransact(i, parcel, parcel2, i2)) {
                    }
                    return true;
                }
                parcel.enforceInterface(getInterfaceDescriptor());
                if (i == 1) {
                    Status status = (Status) a4e.a(parcel, Status.CREATOR);
                    InitResult initResult = (InitResult) a4e.a(parcel, InitResult.CREATOR);
                    int iDataAvail2 = parcel.dataAvail();
                    if (iDataAvail2 > 0) {
                        throw new BadParcelableException(oe9.j(iDataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                    n(status, initResult);
                } else {
                    if (i != 2) {
                        return false;
                    }
                    Status status2 = (Status) a4e.a(parcel, Status.CREATOR);
                    ExecuteResult executeResult = (ExecuteResult) a4e.a(parcel, ExecuteResult.CREATOR);
                    int iDataAvail3 = parcel.dataAvail();
                    if (iDataAvail3 > 0) {
                        throw new BadParcelableException(oe9.j(iDataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                    m(status2, executeResult);
                }
                return true;
        }
    }

    public e7d(int i) {
        this.a = i;
        switch (i) {
            case 9:
                attachInterface(this, "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseCallbacks");
                break;
        }
    }
}
