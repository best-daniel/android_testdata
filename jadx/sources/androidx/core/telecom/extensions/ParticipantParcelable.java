package androidx.core.telecom.extensions;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import defpackage.iu7;
import java.util.Arrays;
import java.util.Objects;
import java.util.StringJoiner;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class ParticipantParcelable implements Parcelable {
    public static final Parcelable.Creator<ParticipantParcelable> CREATOR = new iu7(9);
    public String a;
    public CharSequence b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ParticipantParcelable)) {
            return false;
        }
        ParticipantParcelable participantParcelable = (ParticipantParcelable) obj;
        return Objects.deepEquals(this.a, participantParcelable.a) && Objects.deepEquals(this.b, participantParcelable.b);
    }

    public final int hashCode() {
        return Arrays.deepHashCode(Arrays.asList(this.a, this.b).toArray());
    }

    public final String toString() {
        StringJoiner stringJoiner = new StringJoiner(", ", "{", "}");
        stringJoiner.add("id: " + Objects.toString(this.a));
        stringJoiner.add("name: " + Objects.toString(this.b));
        return "ParticipantParcelable" + stringJoiner.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        parcel.writeString(this.a);
        if (this.b != null) {
            parcel.writeInt(1);
            TextUtils.writeToParcel(this.b, parcel, i);
        } else {
            parcel.writeInt(0);
        }
        int iDataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition2 - iDataPosition);
        parcel.setDataPosition(iDataPosition2);
    }
}
