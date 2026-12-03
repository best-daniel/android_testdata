package com.stytch.sdk.b2b.member;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.oe9;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public abstract class MemberAuthenticationFactor {
    public static final int $stable = 0;
    private final String id;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class MfaPhoneNumber extends MemberAuthenticationFactor {
        public static final int $stable = 0;
        public static final MfaPhoneNumber INSTANCE = new MfaPhoneNumber();

        /* JADX WARN: Multi-variable type inference failed */
        private MfaPhoneNumber() {
            super(null, 1, 0 == true ? 1 : 0);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof MfaPhoneNumber);
        }

        public int hashCode() {
            return 1166100088;
        }

        public String toString() {
            return "MfaPhoneNumber";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class MfaTOTP extends MemberAuthenticationFactor {
        public static final int $stable = 0;
        public static final MfaTOTP INSTANCE = new MfaTOTP();

        /* JADX WARN: Multi-variable type inference failed */
        private MfaTOTP() {
            super(null, 1, 0 == true ? 1 : 0);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof MfaTOTP);
        }

        public int hashCode() {
            return -1564060394;
        }

        public String toString() {
            return "MfaTOTP";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class Password extends MemberAuthenticationFactor {
        public static final int $stable = 0;
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Password(String str) {
            super(str, null);
            str.getClass();
            this.id = str;
        }

        public static /* synthetic */ Password copy$default(Password password, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = password.id;
            }
            return password.copy(str);
        }

        public final String component1() {
            return this.id;
        }

        public final Password copy(String str) {
            str.getClass();
            return new Password(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Password) && rg6.d(this.id, ((Password) obj).id);
        }

        @Override // com.stytch.sdk.b2b.member.MemberAuthenticationFactor
        public String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return oe9.m("Password(id=", this.id, ")");
        }
    }

    public /* synthetic */ MemberAuthenticationFactor(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, null);
    }

    public String getId() {
        return this.id;
    }

    private MemberAuthenticationFactor(String str) {
        this.id = str;
    }

    public /* synthetic */ MemberAuthenticationFactor(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }
}
