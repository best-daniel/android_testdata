package com.pickle.client.app.auth;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class IdentitySignInFailure extends Exception {
    public final String a;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Cancelled extends IdentitySignInFailure {
        public static final Cancelled b = new Cancelled("cancelled");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Cancelled);
        }

        public final int hashCode() {
            return -1185247216;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "Cancelled";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Failed extends IdentitySignInFailure {
        public static final Failed b = new Failed("failed");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Failed);
        }

        public final int hashCode() {
            return -682574370;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "Failed";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class IdentityConflict extends IdentitySignInFailure {
        public static final IdentityConflict b = new IdentityConflict("identity_conflict");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IdentityConflict);
        }

        public final int hashCode() {
            return -197544175;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "IdentityConflict";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Unavailable extends IdentitySignInFailure {
        public static final Unavailable b = new Unavailable("unavailable");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Unavailable);
        }

        public final int hashCode() {
            return 38374223;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "Unavailable";
        }
    }

    public IdentitySignInFailure(String str) {
        super(str);
        this.a = str;
    }
}
