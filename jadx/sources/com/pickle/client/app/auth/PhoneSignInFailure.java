package com.pickle.client.app.auth;

import defpackage.kv2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PhoneSignInFailure extends Exception {
    public static final List b = kv2.n(InvalidInput.c, UnsupportedCountry.c, Unavailable.c, TooManyRequests.c, InvalidCode.c, CodeExpired.c, TooManyAttempts.c, IdentityConflict.c, PhoneConflict.c, PhoneTaken.c, Failed.c);
    public final String a;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class CodeExpired extends PhoneSignInFailure {
        public static final CodeExpired c = new CodeExpired("code_expired");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CodeExpired);
        }

        public final int hashCode() {
            return -1461209055;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "CodeExpired";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Failed extends PhoneSignInFailure {
        public static final Failed c = new Failed("failed");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Failed);
        }

        public final int hashCode() {
            return 789246708;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "Failed";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class IdentityConflict extends PhoneSignInFailure {
        public static final IdentityConflict c = new IdentityConflict("identity_conflict");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IdentityConflict);
        }

        public final int hashCode() {
            return -1877145433;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "IdentityConflict";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class InvalidCode extends PhoneSignInFailure {
        public static final InvalidCode c = new InvalidCode("invalid_code");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof InvalidCode);
        }

        public final int hashCode() {
            return -200967123;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "InvalidCode";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class InvalidInput extends PhoneSignInFailure {
        public static final InvalidInput c = new InvalidInput("invalid_input");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof InvalidInput);
        }

        public final int hashCode() {
            return -1929490038;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "InvalidInput";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class PhoneConflict extends PhoneSignInFailure {
        public static final PhoneConflict c = new PhoneConflict("phone_conflict");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PhoneConflict);
        }

        public final int hashCode() {
            return -889555767;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "PhoneConflict";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class PhoneTaken extends PhoneSignInFailure {
        public static final PhoneTaken c = new PhoneTaken("phone_taken");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PhoneTaken);
        }

        public final int hashCode() {
            return 1791856432;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "PhoneTaken";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class TooManyAttempts extends PhoneSignInFailure {
        public static final TooManyAttempts c = new TooManyAttempts("too_many_attempts");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TooManyAttempts);
        }

        public final int hashCode() {
            return -1146283678;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "TooManyAttempts";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class TooManyRequests extends PhoneSignInFailure {
        public static final TooManyRequests c = new TooManyRequests("too_many_requests");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TooManyRequests);
        }

        public final int hashCode() {
            return -2082278944;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "TooManyRequests";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Unavailable extends PhoneSignInFailure {
        public static final Unavailable c = new Unavailable("unavailable");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Unavailable);
        }

        public final int hashCode() {
            return 87233529;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "Unavailable";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class UnsupportedCountry extends PhoneSignInFailure {
        public static final UnsupportedCountry c = new UnsupportedCountry("unsupported_country");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof UnsupportedCountry);
        }

        public final int hashCode() {
            return -1648436264;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "UnsupportedCountry";
        }
    }

    public PhoneSignInFailure(String str) {
        super(str);
        this.a = str;
    }
}
