package com.pickle.client.protocol.account;

import defpackage.qq6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AttachmentHttpClient$ClientError extends Exception {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Http extends AttachmentHttpClient$ClientError {
        public final int a;

        public Http(int i) {
            this.a = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Http) && this.a == ((Http) obj).a;
        }

        public final int hashCode() {
            return Integer.hashCode(this.a);
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return qq6.f(this.a, "Http(status=", ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class InvalidResponse extends AttachmentHttpClient$ClientError {
        public static final InvalidResponse a = new InvalidResponse();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof InvalidResponse);
        }

        public final int hashCode() {
            return 1636969674;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "InvalidResponse";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class NoToken extends AttachmentHttpClient$ClientError {
        public static final NoToken a = new NoToken();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NoToken);
        }

        public final int hashCode() {
            return -825792470;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "NoToken";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class TooLarge extends AttachmentHttpClient$ClientError {
        public static final TooLarge a = new TooLarge();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TooLarge);
        }

        public final int hashCode() {
            return -1517424363;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "TooLarge";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Transport extends AttachmentHttpClient$ClientError {
        public static final Transport a = new Transport();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Transport);
        }

        public final int hashCode() {
            return -1707205093;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "Transport";
        }
    }

    public final boolean a() {
        return (this instanceof Http) && ((Http) this).a == 422;
    }
}
