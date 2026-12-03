package com.stytch.sdk.ui.b2b.screens.totpEntry;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.oe9;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TOTPEntryScreenAction {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class GoToTOTPEnrollment extends TOTPEntryScreenAction {
        public static final int $stable = 0;
        public static final GoToTOTPEnrollment INSTANCE = new GoToTOTPEnrollment();

        private GoToTOTPEnrollment() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof GoToTOTPEnrollment);
        }

        public int hashCode() {
            return 126046539;
        }

        public String toString() {
            return "GoToTOTPEnrollment";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class TextMeACode extends TOTPEntryScreenAction {
        public static final int $stable = 0;
        public static final TextMeACode INSTANCE = new TextMeACode();

        private TextMeACode() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof TextMeACode);
        }

        public int hashCode() {
            return -626645636;
        }

        public String toString() {
            return "TextMeACode";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class UseRecoveryCode extends TOTPEntryScreenAction {
        public static final int $stable = 0;
        public static final UseRecoveryCode INSTANCE = new UseRecoveryCode();

        private UseRecoveryCode() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof UseRecoveryCode);
        }

        public int hashCode() {
            return -1917892356;
        }

        public String toString() {
            return "UseRecoveryCode";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class ValidateCode extends TOTPEntryScreenAction {
        public static final int $stable = 0;
        private final String code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ValidateCode(String str) {
            super(null);
            str.getClass();
            this.code = str;
        }

        public static /* synthetic */ ValidateCode copy$default(ValidateCode validateCode, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = validateCode.code;
            }
            return validateCode.copy(str);
        }

        public final String component1() {
            return this.code;
        }

        public final ValidateCode copy(String str) {
            str.getClass();
            return new ValidateCode(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ValidateCode) && rg6.d(this.code, ((ValidateCode) obj).code);
        }

        public final String getCode() {
            return this.code;
        }

        public int hashCode() {
            return this.code.hashCode();
        }

        public String toString() {
            return oe9.m("ValidateCode(code=", this.code, ")");
        }
    }

    public /* synthetic */ TOTPEntryScreenAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private TOTPEntryScreenAction() {
    }
}
