package com.stytch.sdk.common;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.rg6;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public interface StytchObjectInfo<T> {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class Available<T> implements StytchObjectInfo<T> {
        public static final int $stable = 8;
        private final Date lastValidatedAt;
        private final T value;

        public Available(Date date, T t) {
            date.getClass();
            this.lastValidatedAt = date;
            this.value = t;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Available copy$default(Available available, Date date, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                date = available.lastValidatedAt;
            }
            if ((i & 2) != 0) {
                obj = available.value;
            }
            return available.copy(date, obj);
        }

        public final Date component1() {
            return this.lastValidatedAt;
        }

        public final T component2() {
            return this.value;
        }

        public final Available<T> copy(Date date, T t) {
            date.getClass();
            return new Available<>(date, t);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Available)) {
                return false;
            }
            Available available = (Available) obj;
            return rg6.d(this.lastValidatedAt, available.lastValidatedAt) && rg6.d(this.value, available.value);
        }

        public final Date getLastValidatedAt() {
            return this.lastValidatedAt;
        }

        public final T getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = this.lastValidatedAt.hashCode() * 31;
            T t = this.value;
            return iHashCode + (t == null ? 0 : t.hashCode());
        }

        public String toString() {
            return "Available(lastValidatedAt=" + this.lastValidatedAt + ", value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class Loading implements StytchObjectInfo {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Loading);
        }

        public int hashCode() {
            return 1279501323;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class Unavailable implements StytchObjectInfo {
        public static final int $stable = 0;
        public static final Unavailable INSTANCE = new Unavailable();

        private Unavailable() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Unavailable);
        }

        public int hashCode() {
            return 1622973343;
        }

        public String toString() {
            return "Unavailable";
        }
    }
}
