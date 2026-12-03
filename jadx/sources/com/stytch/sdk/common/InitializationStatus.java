package com.stytch.sdk.common;

import defpackage.ih1;
import defpackage.rg6;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class InitializationStatus {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Failure extends InitializationStatus {
        public static final int $stable = 8;
        private final List<Throwable> errors;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Failure(List<? extends Throwable> list) {
            super(null);
            list.getClass();
            this.errors = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Failure copy$default(Failure failure, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = failure.errors;
            }
            return failure.copy(list);
        }

        public final List<Throwable> component1() {
            return this.errors;
        }

        public final Failure copy(List<? extends Throwable> list) {
            list.getClass();
            return new Failure(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Failure) && rg6.d(this.errors, ((Failure) obj).errors);
        }

        public final List<Throwable> getErrors() {
            return this.errors;
        }

        public int hashCode() {
            return this.errors.hashCode();
        }

        public String toString() {
            return ih1.i("Failure(errors=", ")", this.errors);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Loading extends InitializationStatus {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Loading);
        }

        public int hashCode() {
            return 1510259503;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Success extends InitializationStatus {
        public static final int $stable = 0;
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Success);
        }

        public int hashCode() {
            return -693560842;
        }

        public String toString() {
            return "Success";
        }
    }

    public /* synthetic */ InitializationStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private InitializationStatus() {
    }
}
