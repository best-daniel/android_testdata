package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ghd extends u5d implements lid {
    public final int o(int i, String str, String str2) {
        Parcel parcelL = l();
        parcelL.writeInt(i);
        parcelL.writeString(str);
        parcelL.writeString(str2);
        Parcel parcelM = m(parcelL, 1);
        int i2 = parcelM.readInt();
        parcelM.recycle();
        return i2;
    }

    public final int p(int i, String str, String str2, Bundle bundle) {
        Parcel parcelL = l();
        parcelL.writeInt(i);
        parcelL.writeString(str);
        parcelL.writeString(str2);
        int i2 = rkd.a;
        parcelL.writeInt(1);
        bundle.writeToParcel(parcelL, 0);
        Parcel parcelM = m(parcelL, 10);
        int i3 = parcelM.readInt();
        parcelM.recycle();
        return i3;
    }

    public final Bundle q(String str, String str2, Bundle bundle) {
        Parcel parcelL = l();
        parcelL.writeInt(9);
        parcelL.writeString(str);
        parcelL.writeString(str2);
        int i = rkd.a;
        parcelL.writeInt(1);
        bundle.writeToParcel(parcelL, 0);
        Parcel parcelM = m(parcelL, 902);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) rkd.a(parcelM);
        parcelM.recycle();
        return bundle2;
    }

    public final Bundle r(String str, String str2, Bundle bundle) {
        Parcel parcelL = l();
        parcelL.writeInt(9);
        parcelL.writeString(str);
        parcelL.writeString(str2);
        int i = rkd.a;
        parcelL.writeInt(1);
        bundle.writeToParcel(parcelL, 0);
        Parcel parcelM = m(parcelL, 12);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) rkd.a(parcelM);
        parcelM.recycle();
        return bundle2;
    }

    public final Bundle s(String str, String str2, String str3) {
        Parcel parcelL = l();
        parcelL.writeInt(3);
        parcelL.writeString(str);
        parcelL.writeString(str2);
        parcelL.writeString(str3);
        parcelL.writeString(null);
        Parcel parcelM = m(parcelL, 3);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) rkd.a(parcelM);
        parcelM.recycle();
        return bundle;
    }

    public final Bundle t(int i, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelL = l();
        parcelL.writeInt(i);
        parcelL.writeString(str);
        parcelL.writeString(str2);
        parcelL.writeString(str3);
        parcelL.writeString(null);
        int i2 = rkd.a;
        parcelL.writeInt(1);
        bundle.writeToParcel(parcelL, 0);
        Parcel parcelM = m(parcelL, 8);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) rkd.a(parcelM);
        parcelM.recycle();
        return bundle2;
    }

    public final Bundle u(String str, String str2, String str3) {
        Parcel parcelL = l();
        parcelL.writeInt(3);
        parcelL.writeString(str);
        parcelL.writeString(str2);
        parcelL.writeString(str3);
        Parcel parcelM = m(parcelL, 4);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) rkd.a(parcelM);
        parcelM.recycle();
        return bundle;
    }

    public final Bundle v(int i, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelL = l();
        parcelL.writeInt(i);
        parcelL.writeString(str);
        parcelL.writeString(str2);
        parcelL.writeString(str3);
        int i2 = rkd.a;
        parcelL.writeInt(1);
        bundle.writeToParcel(parcelL, 0);
        Parcel parcelM = m(parcelL, 11);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) rkd.a(parcelM);
        parcelM.recycle();
        return bundle2;
    }

    public final Bundle w(int i, String str, String str2, Bundle bundle, Bundle bundle2) {
        Parcel parcelL = l();
        parcelL.writeInt(i);
        parcelL.writeString(str);
        parcelL.writeString(str2);
        int i2 = rkd.a;
        parcelL.writeInt(1);
        bundle.writeToParcel(parcelL, 0);
        parcelL.writeInt(1);
        bundle2.writeToParcel(parcelL, 0);
        Parcel parcelM = m(parcelL, 901);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle3 = (Bundle) rkd.a(parcelM);
        parcelM.recycle();
        return bundle3;
    }

    public final void x(String str, Bundle bundle, k7e k7eVar) {
        Parcel parcelL = l();
        parcelL.writeInt(18);
        parcelL.writeString(str);
        int i = rkd.a;
        parcelL.writeInt(1);
        bundle.writeToParcel(parcelL, 0);
        parcelL.writeStrongBinder(k7eVar);
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.b.transact(1301, parcelL, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcelL.recycle();
            parcelObtain.recycle();
        }
    }

    public final void y(String str, Bundle bundle, r9e r9eVar) {
        Parcel parcelL = l();
        parcelL.writeInt(25);
        parcelL.writeString(str);
        int i = rkd.a;
        parcelL.writeInt(1);
        bundle.writeToParcel(parcelL, 0);
        parcelL.writeStrongBinder(r9eVar);
        n(parcelL, 2101);
    }
}
