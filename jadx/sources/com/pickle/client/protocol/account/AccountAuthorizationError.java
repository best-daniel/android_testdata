package com.pickle.client.protocol.account;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AccountAuthorizationError extends Exception {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class AppKeyUnavailable extends AccountAuthorizationError {
        public static final AppKeyUnavailable a = new AppKeyUnavailable("app key unavailable");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AppKeyUnavailable);
        }

        public final int hashCode() {
            return -204345851;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "AppKeyUnavailable";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class SessionEnded extends AccountAuthorizationError {
        public static final SessionEnded a = new SessionEnded("session ended");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SessionEnded);
        }

        public final int hashCode() {
            return 858681553;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "SessionEnded";
        }
    }
}
