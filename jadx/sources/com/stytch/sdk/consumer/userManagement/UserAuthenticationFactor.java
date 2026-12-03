package com.stytch.sdk.consumer.userManagement;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.oe9;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public abstract class UserAuthenticationFactor {
    public static final int $stable = 0;
    private final String id;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class BiometricRegistration extends UserAuthenticationFactor {
        public static final int $stable = 0;
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BiometricRegistration(String str) {
            super(str, null);
            str.getClass();
            this.id = str;
        }

        public static /* synthetic */ BiometricRegistration copy$default(BiometricRegistration biometricRegistration, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = biometricRegistration.id;
            }
            return biometricRegistration.copy(str);
        }

        public final String component1() {
            return this.id;
        }

        public final BiometricRegistration copy(String str) {
            str.getClass();
            return new BiometricRegistration(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof BiometricRegistration) && rg6.d(this.id, ((BiometricRegistration) obj).id);
        }

        @Override // com.stytch.sdk.consumer.userManagement.UserAuthenticationFactor
        public String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return oe9.m("BiometricRegistration(id=", this.id, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class CryptoWallet extends UserAuthenticationFactor {
        public static final int $stable = 0;
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CryptoWallet(String str) {
            super(str, null);
            str.getClass();
            this.id = str;
        }

        public static /* synthetic */ CryptoWallet copy$default(CryptoWallet cryptoWallet, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cryptoWallet.id;
            }
            return cryptoWallet.copy(str);
        }

        public final String component1() {
            return this.id;
        }

        public final CryptoWallet copy(String str) {
            str.getClass();
            return new CryptoWallet(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof CryptoWallet) && rg6.d(this.id, ((CryptoWallet) obj).id);
        }

        @Override // com.stytch.sdk.consumer.userManagement.UserAuthenticationFactor
        public String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return oe9.m("CryptoWallet(id=", this.id, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class Email extends UserAuthenticationFactor {
        public static final int $stable = 0;
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Email(String str) {
            super(str, null);
            str.getClass();
            this.id = str;
        }

        public static /* synthetic */ Email copy$default(Email email, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = email.id;
            }
            return email.copy(str);
        }

        public final String component1() {
            return this.id;
        }

        public final Email copy(String str) {
            str.getClass();
            return new Email(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Email) && rg6.d(this.id, ((Email) obj).id);
        }

        @Override // com.stytch.sdk.consumer.userManagement.UserAuthenticationFactor
        public String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return oe9.m("Email(id=", this.id, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class OAuth extends UserAuthenticationFactor {
        public static final int $stable = 0;
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OAuth(String str) {
            super(str, null);
            str.getClass();
            this.id = str;
        }

        public static /* synthetic */ OAuth copy$default(OAuth oAuth, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = oAuth.id;
            }
            return oAuth.copy(str);
        }

        public final String component1() {
            return this.id;
        }

        public final OAuth copy(String str) {
            str.getClass();
            return new OAuth(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OAuth) && rg6.d(this.id, ((OAuth) obj).id);
        }

        @Override // com.stytch.sdk.consumer.userManagement.UserAuthenticationFactor
        public String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return oe9.m("OAuth(id=", this.id, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class PhoneNumber extends UserAuthenticationFactor {
        public static final int $stable = 0;
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhoneNumber(String str) {
            super(str, null);
            str.getClass();
            this.id = str;
        }

        public static /* synthetic */ PhoneNumber copy$default(PhoneNumber phoneNumber, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = phoneNumber.id;
            }
            return phoneNumber.copy(str);
        }

        public final String component1() {
            return this.id;
        }

        public final PhoneNumber copy(String str) {
            str.getClass();
            return new PhoneNumber(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PhoneNumber) && rg6.d(this.id, ((PhoneNumber) obj).id);
        }

        @Override // com.stytch.sdk.consumer.userManagement.UserAuthenticationFactor
        public String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return oe9.m("PhoneNumber(id=", this.id, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class TOTP extends UserAuthenticationFactor {
        public static final int $stable = 0;
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TOTP(String str) {
            super(str, null);
            str.getClass();
            this.id = str;
        }

        public static /* synthetic */ TOTP copy$default(TOTP totp, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = totp.id;
            }
            return totp.copy(str);
        }

        public final String component1() {
            return this.id;
        }

        public final TOTP copy(String str) {
            str.getClass();
            return new TOTP(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TOTP) && rg6.d(this.id, ((TOTP) obj).id);
        }

        @Override // com.stytch.sdk.consumer.userManagement.UserAuthenticationFactor
        public String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return oe9.m("TOTP(id=", this.id, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class WebAuthn extends UserAuthenticationFactor {
        public static final int $stable = 0;
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WebAuthn(String str) {
            super(str, null);
            str.getClass();
            this.id = str;
        }

        public static /* synthetic */ WebAuthn copy$default(WebAuthn webAuthn, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = webAuthn.id;
            }
            return webAuthn.copy(str);
        }

        public final String component1() {
            return this.id;
        }

        public final WebAuthn copy(String str) {
            str.getClass();
            return new WebAuthn(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof WebAuthn) && rg6.d(this.id, ((WebAuthn) obj).id);
        }

        @Override // com.stytch.sdk.consumer.userManagement.UserAuthenticationFactor
        public String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return oe9.m("WebAuthn(id=", this.id, ")");
        }
    }

    private UserAuthenticationFactor(String str) {
        this.id = str;
    }

    public String getId() {
        return this.id;
    }

    public /* synthetic */ UserAuthenticationFactor(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }
}
