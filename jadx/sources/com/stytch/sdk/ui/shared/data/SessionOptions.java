package com.stytch.sdk.ui.shared.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.in6;
import defpackage.qq6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
@in6(generateAdapter = true)
public final class SessionOptions implements Parcelable {
    private final int sessionDurationMinutes;
    public static final Parcelable.Creator<SessionOptions> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ SessionOptions(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 5 : i);
    }

    public static /* synthetic */ SessionOptions copy$default(SessionOptions sessionOptions, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sessionOptions.sessionDurationMinutes;
        }
        return sessionOptions.copy(i);
    }

    public final int component1() {
        return this.sessionDurationMinutes;
    }

    public final SessionOptions copy(int i) {
        return new SessionOptions(i);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SessionOptions) && this.sessionDurationMinutes == ((SessionOptions) obj).sessionDurationMinutes;
    }

    public final int getSessionDurationMinutes() {
        return this.sessionDurationMinutes;
    }

    public int hashCode() {
        return Integer.hashCode(this.sessionDurationMinutes);
    }

    public String toString() {
        return qq6.f(this.sessionDurationMinutes, "SessionOptions(sessionDurationMinutes=", ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.sessionDurationMinutes);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<SessionOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SessionOptions createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new SessionOptions(parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SessionOptions[] newArray(int i) {
            return new SessionOptions[i];
        }
    }

    public SessionOptions(int i) {
        this.sessionDurationMinutes = i;
    }

    public SessionOptions() {
        this(0, 1, null);
    }
}
