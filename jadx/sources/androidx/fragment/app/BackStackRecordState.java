package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import defpackage.mo0;
import defpackage.oq3;
import defpackage.x85;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new a(0);
    public final ArrayList A1;
    public final boolean B1;
    public final int X;
    public final CharSequence Y;
    public final int Z;
    public final int[] a;
    public final ArrayList b;
    public final int[] c;
    public final int[] d;
    public final int e;
    public final String f;
    public final int g;
    public final CharSequence y1;
    public final ArrayList z1;

    public BackStackRecordState(mo0 mo0Var) {
        int size = mo0Var.a.size();
        this.a = new int[size * 6];
        if (!mo0Var.g) {
            oq3.j("Not on back stack");
            throw null;
        }
        this.b = new ArrayList(size);
        this.c = new int[size];
        this.d = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            x85 x85Var = (x85) mo0Var.a.get(i2);
            int i3 = i + 1;
            this.a[i] = x85Var.a;
            ArrayList arrayList = this.b;
            Fragment fragment = x85Var.b;
            arrayList.add(fragment != null ? fragment.e : null);
            int[] iArr = this.a;
            iArr[i3] = x85Var.c ? 1 : 0;
            iArr[i + 2] = x85Var.d;
            iArr[i + 3] = x85Var.e;
            int i4 = i + 5;
            iArr[i + 4] = x85Var.f;
            i += 6;
            iArr[i4] = x85Var.g;
            this.c[i2] = x85Var.h.ordinal();
            this.d[i2] = x85Var.i.ordinal();
        }
        this.e = mo0Var.f;
        this.f = mo0Var.i;
        this.g = mo0Var.s;
        this.X = mo0Var.j;
        this.Y = mo0Var.k;
        this.Z = mo0Var.l;
        this.y1 = mo0Var.m;
        this.z1 = mo0Var.n;
        this.A1 = mo0Var.o;
        this.B1 = mo0Var.p;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.a);
        parcel.writeStringList(this.b);
        parcel.writeIntArray(this.c);
        parcel.writeIntArray(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.X);
        TextUtils.writeToParcel(this.Y, parcel, 0);
        parcel.writeInt(this.Z);
        TextUtils.writeToParcel(this.y1, parcel, 0);
        parcel.writeStringList(this.z1);
        parcel.writeStringList(this.A1);
        parcel.writeInt(this.B1 ? 1 : 0);
    }

    public BackStackRecordState(Parcel parcel) {
        this.a = parcel.createIntArray();
        this.b = parcel.createStringArrayList();
        this.c = parcel.createIntArray();
        this.d = parcel.createIntArray();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.g = parcel.readInt();
        this.X = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.Y = (CharSequence) creator.createFromParcel(parcel);
        this.Z = parcel.readInt();
        this.y1 = (CharSequence) creator.createFromParcel(parcel);
        this.z1 = parcel.createStringArrayList();
        this.A1 = parcel.createStringArrayList();
        this.B1 = parcel.readInt() != 0;
    }
}
