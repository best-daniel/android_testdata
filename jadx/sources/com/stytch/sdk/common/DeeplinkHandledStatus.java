package com.stytch.sdk.common;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.errors.StytchDeeplinkError;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public interface DeeplinkHandledStatus {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class Handled implements DeeplinkHandledStatus {
        public static final int $stable = 0;
        private final DeeplinkResponse response;

        public Handled(DeeplinkResponse deeplinkResponse) {
            deeplinkResponse.getClass();
            this.response = deeplinkResponse;
        }

        public static /* synthetic */ Handled copy$default(Handled handled, DeeplinkResponse deeplinkResponse, int i, Object obj) {
            if ((i & 1) != 0) {
                deeplinkResponse = handled.response;
            }
            return handled.copy(deeplinkResponse);
        }

        public final DeeplinkResponse component1() {
            return this.response;
        }

        public final Handled copy(DeeplinkResponse deeplinkResponse) {
            deeplinkResponse.getClass();
            return new Handled(deeplinkResponse);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Handled) && rg6.d(this.response, ((Handled) obj).response);
        }

        public final DeeplinkResponse getResponse() {
            return this.response;
        }

        public int hashCode() {
            return this.response.hashCode();
        }

        public String toString() {
            return "Handled(response=" + this.response + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class ManualHandlingRequired implements DeeplinkHandledStatus {
        public static final int $stable = 8;
        private final String token;
        private final TokenType type;

        public ManualHandlingRequired(TokenType tokenType, String str) {
            tokenType.getClass();
            str.getClass();
            this.type = tokenType;
            this.token = str;
        }

        public static /* synthetic */ ManualHandlingRequired copy$default(ManualHandlingRequired manualHandlingRequired, TokenType tokenType, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                tokenType = manualHandlingRequired.type;
            }
            if ((i & 2) != 0) {
                str = manualHandlingRequired.token;
            }
            return manualHandlingRequired.copy(tokenType, str);
        }

        public final TokenType component1() {
            return this.type;
        }

        public final String component2() {
            return this.token;
        }

        public final ManualHandlingRequired copy(TokenType tokenType, String str) {
            tokenType.getClass();
            str.getClass();
            return new ManualHandlingRequired(tokenType, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ManualHandlingRequired)) {
                return false;
            }
            ManualHandlingRequired manualHandlingRequired = (ManualHandlingRequired) obj;
            return rg6.d(this.type, manualHandlingRequired.type) && rg6.d(this.token, manualHandlingRequired.token);
        }

        public final String getToken() {
            return this.token;
        }

        public final TokenType getType() {
            return this.type;
        }

        public int hashCode() {
            return this.token.hashCode() + (this.type.hashCode() * 31);
        }

        public String toString() {
            return "ManualHandlingRequired(type=" + this.type + ", token=" + this.token + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class NotHandled implements DeeplinkHandledStatus {
        public static final int $stable = 8;
        private final StytchDeeplinkError reason;

        public NotHandled(StytchDeeplinkError stytchDeeplinkError) {
            stytchDeeplinkError.getClass();
            this.reason = stytchDeeplinkError;
        }

        public static /* synthetic */ NotHandled copy$default(NotHandled notHandled, StytchDeeplinkError stytchDeeplinkError, int i, Object obj) {
            if ((i & 1) != 0) {
                stytchDeeplinkError = notHandled.reason;
            }
            return notHandled.copy(stytchDeeplinkError);
        }

        public final StytchDeeplinkError component1() {
            return this.reason;
        }

        public final NotHandled copy(StytchDeeplinkError stytchDeeplinkError) {
            stytchDeeplinkError.getClass();
            return new NotHandled(stytchDeeplinkError);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof NotHandled) && rg6.d(this.reason, ((NotHandled) obj).reason);
        }

        public final StytchDeeplinkError getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "NotHandled(reason=" + this.reason + ")";
        }
    }
}
