package com.pickle.client.app.auth;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class GoogleSignInFailure extends Exception {
    public final String a;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Cancelled extends GoogleSignInFailure {
        public static final Cancelled b = new Cancelled("cancelled");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Cancelled);
        }

        public final int hashCode() {
            return -1328943883;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "Cancelled";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Failed extends GoogleSignInFailure {
        public static final Failed b = new Failed("failed");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Failed);
        }

        public final int hashCode() {
            return 742396697;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "Failed";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Unavailable extends GoogleSignInFailure {
        public static final Unavailable b = new Unavailable("unavailable");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Unavailable);
        }

        public final int hashCode() {
            return -615169292;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "Unavailable";
        }
    }

    public GoogleSignInFailure(String str) {
        super(str);
        this.a = str;
    }
}
