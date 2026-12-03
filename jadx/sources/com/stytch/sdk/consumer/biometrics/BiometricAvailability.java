package com.stytch.sdk.consumer.biometrics;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.iqf;
import defpackage.pq4;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public abstract class BiometricAvailability {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class AvailableNoRegistrations extends BiometricAvailability {
        public static final int $stable = 0;
        public static final AvailableNoRegistrations INSTANCE = new AvailableNoRegistrations();

        private AvailableNoRegistrations() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AvailableNoRegistrations);
        }

        public int hashCode() {
            return 1069458490;
        }

        public String toString() {
            return "AvailableNoRegistrations";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class AvailableRegistered extends BiometricAvailability {
        public static final int $stable = 0;
        public static final AvailableRegistered INSTANCE = new AvailableRegistered();

        private AvailableRegistered() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AvailableRegistered);
        }

        public int hashCode() {
            return 1068805185;
        }

        public String toString() {
            return "AvailableRegistered";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class RegistrationRevoked extends BiometricAvailability {
        public static final int $stable = 0;
        public static final RegistrationRevoked INSTANCE = new RegistrationRevoked();

        private RegistrationRevoked() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RegistrationRevoked);
        }

        public int hashCode() {
            return -4837957;
        }

        public String toString() {
            return "RegistrationRevoked";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class UserAuthenticationRequired extends BiometricAvailability {
        public static final int $stable = 0;
        public static final UserAuthenticationRequired INSTANCE = new UserAuthenticationRequired();

        private UserAuthenticationRequired() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof UserAuthenticationRequired);
        }

        public int hashCode() {
            return 1703093516;
        }

        public String toString() {
            return "UserAuthenticationRequired";
        }
    }

    public /* synthetic */ BiometricAvailability(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Unavailable extends BiometricAvailability {
        public static final int $stable = 0;
        public static final Companion Companion = new Companion(null);
        private final Reason reason;

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public enum Reason {
            BIOMETRIC_KEY_GENERATION_FAILED("Biometric key generation failed."),
            BIOMETRIC_ERROR_NO_HARDWARE("No biometric features available on this device."),
            BIOMETRIC_ERROR_HW_UNAVAILABLE("Biometric features are currently unavailable."),
            BIOMETRIC_ERROR_NONE_ENROLLED("No biometrics currently enrolled on device."),
            BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED("A security vulnerability has been discovered with one or more hardware sensors."),
            BIOMETRIC_ERROR_UNSUPPORTED("The requested biometrics options are incompatible with the current Android version."),
            BIOMETRIC_STATUS_UNKNOWN("Unable to determine whether the user can authenticate.");

            private static final /* synthetic */ pq4 $ENTRIES = iqf.b(values());
            private final String message;

            Reason(String str) {
                this.message = str;
            }

            public static pq4 getEntries() {
                return $ENTRIES;
            }

            public final String getMessage() {
                return this.message;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unavailable(Reason reason) {
            super(null);
            reason.getClass();
            this.reason = reason;
        }

        public static /* synthetic */ Unavailable copy$default(Unavailable unavailable, Reason reason, int i, Object obj) {
            if ((i & 1) != 0) {
                reason = unavailable.reason;
            }
            return unavailable.copy(reason);
        }

        public final Reason component1() {
            return this.reason;
        }

        public final Unavailable copy(Reason reason) {
            reason.getClass();
            return new Unavailable(reason);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Unavailable) && this.reason == ((Unavailable) obj).reason;
        }

        public final Reason getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Unavailable(reason=" + this.reason + ")";
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Unavailable fromReason(int i) {
                Reason reason;
                if (i == -2) {
                    reason = Reason.BIOMETRIC_ERROR_UNSUPPORTED;
                } else if (i == -1) {
                    reason = Reason.BIOMETRIC_STATUS_UNKNOWN;
                } else if (i == 1) {
                    reason = Reason.BIOMETRIC_ERROR_HW_UNAVAILABLE;
                } else if (i == 15) {
                    reason = Reason.BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED;
                } else if (i != 11) {
                    reason = i != 12 ? Reason.BIOMETRIC_STATUS_UNKNOWN : Reason.BIOMETRIC_ERROR_NO_HARDWARE;
                } else {
                    reason = Reason.BIOMETRIC_ERROR_NONE_ENROLLED;
                }
                return new Unavailable(reason);
            }

            private Companion() {
            }
        }
    }

    private BiometricAvailability() {
    }
}
