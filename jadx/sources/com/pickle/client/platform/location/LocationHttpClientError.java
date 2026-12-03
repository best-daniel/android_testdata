package com.pickle.client.platform.location;

import defpackage.oe9;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LocationHttpClientError extends Exception {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class NoCredentials extends LocationHttpClientError {
        public static final NoCredentials a = new NoCredentials();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NoCredentials);
        }

        public final int hashCode() {
            return 212716115;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "NoCredentials";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Rejected extends LocationHttpClientError {
        public final int a;
        public final String b;

        public Rejected(int i, String str) {
            this.a = i;
            this.b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Rejected)) {
                return false;
            }
            Rejected rejected = (Rejected) obj;
            return this.a == rejected.a && this.b.equals(rejected.b);
        }

        public final int hashCode() {
            return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "Rejected(status=" + this.a + ", detail=" + this.b + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class TokenRejected extends LocationHttpClientError {
        public final String a;

        public TokenRejected(String str) {
            this.a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TokenRejected) && this.a.equals(((TokenRejected) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return oe9.m("TokenRejected(detail=", this.a, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Transport extends LocationHttpClientError {
        public static final Transport a = new Transport();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Transport);
        }

        public final int hashCode() {
            return -1289477375;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "Transport";
        }
    }
}
