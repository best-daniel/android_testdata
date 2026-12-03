package com.stytch.sdk.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.errors.StytchError;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public abstract class StytchResult<T> implements Parcelable {
    public static final int $stable = 0;

    public /* synthetic */ StytchResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class Error extends StytchResult {
        private final StytchError exception;
        public static final Parcelable.Creator<Error> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(StytchError stytchError) {
            super(null);
            stytchError.getClass();
            this.exception = stytchError;
        }

        public static /* synthetic */ Error copy$default(Error error, StytchError stytchError, int i, Object obj) {
            if ((i & 1) != 0) {
                stytchError = error.exception;
            }
            return error.copy(stytchError);
        }

        public final StytchError component1() {
            return this.exception;
        }

        public final Error copy(StytchError stytchError) {
            stytchError.getClass();
            return new Error(stytchError);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Error) && rg6.d(this.exception, ((Error) obj).exception);
        }

        public final StytchError getException() {
            return this.exception;
        }

        public int hashCode() {
            return this.exception.hashCode();
        }

        public String toString() {
            return "Error(exception=" + this.exception + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeSerializable(this.exception);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<Error> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Error createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Error((StytchError) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Error[] newArray(int i) {
                return new Error[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class Success<T> extends StytchResult<T> {
        public static final int $stable = 0;
        public static final Parcelable.Creator<Success<?>> CREATOR = new Creator();
        private final T value;

        public Success(T t) {
            super(null);
            this.value = t;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = success.value;
            }
            return success.copy(obj);
        }

        public final T component1() {
            return this.value;
        }

        public final Success<T> copy(T t) {
            return new Success<>(t);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Success) && rg6.d(this.value, ((Success) obj).value);
        }

        public final T getValue() {
            return this.value;
        }

        public int hashCode() {
            T t = this.value;
            if (t == null) {
                return 0;
            }
            return t.hashCode();
        }

        public String toString() {
            return "Success(value=" + this.value + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeValue(this.value);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<Success<?>> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Success<?> createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Success<>(parcel.readValue(Success.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Success<?>[] newArray(int i) {
                return new Success[i];
            }
        }
    }

    private StytchResult() {
    }
}
