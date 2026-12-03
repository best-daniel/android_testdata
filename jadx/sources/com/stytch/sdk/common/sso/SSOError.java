package com.stytch.sdk.common.sso;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public abstract class SSOError extends Exception {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    public static final String SSO_EXCEPTION = "com.stytch.sdk.common.sso.SSOError";
    private final String message;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class NoBrowserFound extends SSOError {
        public static final int $stable = 0;
        public static final NoBrowserFound INSTANCE = new NoBrowserFound();

        private NoBrowserFound() {
            super("No supported browser was found on this device", null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NoBrowserFound);
        }

        public int hashCode() {
            return 82345730;
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "NoBrowserFound";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class NoURIFound extends SSOError {
        public static final int $stable = 0;
        public static final NoURIFound INSTANCE = new NoURIFound();

        private NoURIFound() {
            super("No OAuth URI could be found in the bundle", null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NoURIFound);
        }

        public int hashCode() {
            return 1729713982;
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "NoURIFound";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class UserCanceled extends SSOError {
        public static final int $stable = 0;
        public static final UserCanceled INSTANCE = new UserCanceled();

        private UserCanceled() {
            super("The user canceled the OAuth flow", null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof UserCanceled);
        }

        public int hashCode() {
            return 2130610347;
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "UserCanceled";
        }
    }

    private SSOError(String str) {
        super(str);
        this.message = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ SSOError(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }
}
