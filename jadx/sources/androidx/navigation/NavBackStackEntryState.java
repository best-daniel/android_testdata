package androidx.navigation;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ba8;
import defpackage.h27;
import defpackage.iu7;
import defpackage.n98;
import defpackage.u98;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class NavBackStackEntryState implements Parcelable {
    public static final Parcelable.Creator<NavBackStackEntryState> CREATOR = new iu7(2);
    public final String a;
    public final int b;
    public final Bundle c;
    public final Bundle d;

    public NavBackStackEntryState(Parcel parcel) {
        String string = parcel.readString();
        string.getClass();
        this.a = string;
        this.b = parcel.readInt();
        this.c = parcel.readBundle(NavBackStackEntryState.class.getClassLoader());
        Bundle bundle = parcel.readBundle(NavBackStackEntryState.class.getClassLoader());
        bundle.getClass();
        this.d = bundle;
    }

    public final n98 a(Context context, ba8 ba8Var, h27 h27Var, u98 u98Var) {
        context.getClass();
        h27Var.getClass();
        Bundle bundle = this.c;
        if (bundle != null) {
            bundle.setClassLoader(context.getClassLoader());
        } else {
            bundle = null;
        }
        return new n98(context, ba8Var, bundle, h27Var, u98Var, this.a, this.d);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
        parcel.writeBundle(this.c);
        parcel.writeBundle(this.d);
    }

    public NavBackStackEntryState(n98 n98Var) {
        n98Var.getClass();
        this.a = n98Var.f;
        this.b = n98Var.b.f;
        this.c = n98Var.a();
        Bundle bundle = new Bundle();
        this.d = bundle;
        n98Var.Y.b(bundle);
    }
}
