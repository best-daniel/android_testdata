package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bkf extends u5d {
    public final d16 o(dh8 dh8Var, String str, int i, dh8 dh8Var2) {
        Parcel parcelI = i();
        t3e.b(parcelI, dh8Var);
        parcelI.writeString(str);
        parcelI.writeInt(i);
        t3e.b(parcelI, dh8Var2);
        Parcel parcelG = g(parcelI, 2);
        d16 d16VarO = dh8.o(parcelG.readStrongBinder());
        parcelG.recycle();
        return d16VarO;
    }

    public final d16 p(dh8 dh8Var, String str, int i, dh8 dh8Var2) {
        Parcel parcelI = i();
        t3e.b(parcelI, dh8Var);
        parcelI.writeString(str);
        parcelI.writeInt(i);
        t3e.b(parcelI, dh8Var2);
        Parcel parcelG = g(parcelI, 3);
        d16 d16VarO = dh8.o(parcelG.readStrongBinder());
        parcelG.recycle();
        return d16VarO;
    }
}
