package com.pickle.client.platform.audio;

import defpackage.oe9;
import defpackage.qq6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BgmLibraryStore$DownloadError extends Exception {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class HashMismatch extends BgmLibraryStore$DownloadError {
        public static final HashMismatch a = new HashMismatch("hash mismatch");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HashMismatch);
        }

        public final int hashCode() {
            return -1406746175;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "HashMismatch";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Http extends BgmLibraryStore$DownloadError {
        public final int a;

        public Http(int i) {
            super(oe9.j(i, "http "));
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
    public static final class NoToken extends BgmLibraryStore$DownloadError {
        public static final NoToken a = new NoToken("no participant token");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NoToken);
        }

        public final int hashCode() {
            return -1049293613;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "NoToken";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Offline extends BgmLibraryStore$DownloadError {
        public static final Offline a = new Offline("offline");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Offline);
        }

        public final int hashCode() {
            return -402919938;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "Offline";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Storage extends BgmLibraryStore$DownloadError {
        public static final Storage a = new Storage("storage");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Storage);
        }

        public final int hashCode() {
            return -738581866;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "Storage";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Transport extends BgmLibraryStore$DownloadError {
        public static final Transport a = new Transport("transport");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Transport);
        }

        public final int hashCode() {
            return -1743438716;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "Transport";
        }
    }
}
