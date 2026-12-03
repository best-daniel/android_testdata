package com.stytch.sdk.consumer.passkeys;

import android.app.Activity;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.network.models.WebAuthnAuthenticateResponseData;
import com.stytch.sdk.consumer.network.models.WebAuthnRegisterData;
import com.stytch.sdk.consumer.network.models.WebAuthnUpdateResponseData;
import defpackage.ih1;
import defpackage.jf3;
import defpackage.ksb;
import defpackage.oe9;
import defpackage.px3;
import defpackage.rg6;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface Passkeys {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class UpdateParameters {
        public static final int $stable = 0;
        private final String id;
        private final String name;

        public UpdateParameters(String str, String str2) {
            str.getClass();
            str2.getClass();
            this.id = str;
            this.name = str2;
        }

        public static /* synthetic */ UpdateParameters copy$default(UpdateParameters updateParameters, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = updateParameters.id;
            }
            if ((i & 2) != 0) {
                str2 = updateParameters.name;
            }
            return updateParameters.copy(str, str2);
        }

        public final String component1() {
            return this.id;
        }

        public final String component2() {
            return this.name;
        }

        public final UpdateParameters copy(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new UpdateParameters(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateParameters)) {
                return false;
            }
            UpdateParameters updateParameters = (UpdateParameters) obj;
            return rg6.d(this.id, updateParameters.id) && rg6.d(this.name, updateParameters.name);
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.name.hashCode() + (this.id.hashCode() * 31);
        }

        public String toString() {
            return px3.j("UpdateParameters(id=", this.id, ", name=", this.name, ")");
        }
    }

    Object authenticate(AuthenticateParameters authenticateParameters, jf3<? super StytchResult<WebAuthnAuthenticateResponseData>> jf3Var);

    void authenticate(AuthenticateParameters authenticateParameters, Function1 function1);

    CompletableFuture<StytchResult<WebAuthnAuthenticateResponseData>> authenticateCompletable(AuthenticateParameters authenticateParameters);

    boolean isSupported();

    Object register(RegisterParameters registerParameters, jf3<? super StytchResult<WebAuthnRegisterData>> jf3Var);

    void register(RegisterParameters registerParameters, Function1 function1);

    CompletableFuture<StytchResult<WebAuthnRegisterData>> registerCompletable(RegisterParameters registerParameters);

    Object update(UpdateParameters updateParameters, jf3<? super StytchResult<WebAuthnUpdateResponseData>> jf3Var);

    void update(UpdateParameters updateParameters, Function1 function1);

    CompletableFuture<StytchResult<WebAuthnUpdateResponseData>> updateCompletable(UpdateParameters updateParameters);

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class PasskeyCredentialOptions {
        public static final int $stable = 0;
        private final boolean preferImmediatelyAvailableCredentials;

        public /* synthetic */ PasskeyCredentialOptions(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }

        public static /* synthetic */ PasskeyCredentialOptions copy$default(PasskeyCredentialOptions passkeyCredentialOptions, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = passkeyCredentialOptions.preferImmediatelyAvailableCredentials;
            }
            return passkeyCredentialOptions.copy(z);
        }

        public final boolean component1() {
            return this.preferImmediatelyAvailableCredentials;
        }

        public final PasskeyCredentialOptions copy(boolean z) {
            return new PasskeyCredentialOptions(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PasskeyCredentialOptions) && this.preferImmediatelyAvailableCredentials == ((PasskeyCredentialOptions) obj).preferImmediatelyAvailableCredentials;
        }

        public final boolean getPreferImmediatelyAvailableCredentials() {
            return this.preferImmediatelyAvailableCredentials;
        }

        public int hashCode() {
            return Boolean.hashCode(this.preferImmediatelyAvailableCredentials);
        }

        public String toString() {
            return ih1.j("PasskeyCredentialOptions(preferImmediatelyAvailableCredentials=", ")", this.preferImmediatelyAvailableCredentials);
        }

        public PasskeyCredentialOptions(boolean z) {
            this.preferImmediatelyAvailableCredentials = z;
        }

        public PasskeyCredentialOptions() {
            this(false, 1, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class RegisterParameters {
        public static final int $stable = 8;
        private final Activity activity;
        private final String domain;
        private final PasskeyCredentialOptions options;

        public RegisterParameters(Activity activity, String str, PasskeyCredentialOptions passkeyCredentialOptions) {
            activity.getClass();
            str.getClass();
            passkeyCredentialOptions.getClass();
            this.activity = activity;
            this.domain = str;
            this.options = passkeyCredentialOptions;
        }

        public static /* synthetic */ RegisterParameters copy$default(RegisterParameters registerParameters, Activity activity, String str, PasskeyCredentialOptions passkeyCredentialOptions, int i, Object obj) {
            if ((i & 1) != 0) {
                activity = registerParameters.activity;
            }
            if ((i & 2) != 0) {
                str = registerParameters.domain;
            }
            if ((i & 4) != 0) {
                passkeyCredentialOptions = registerParameters.options;
            }
            return registerParameters.copy(activity, str, passkeyCredentialOptions);
        }

        public final Activity component1() {
            return this.activity;
        }

        public final String component2() {
            return this.domain;
        }

        public final PasskeyCredentialOptions component3() {
            return this.options;
        }

        public final RegisterParameters copy(Activity activity, String str, PasskeyCredentialOptions passkeyCredentialOptions) {
            activity.getClass();
            str.getClass();
            passkeyCredentialOptions.getClass();
            return new RegisterParameters(activity, str, passkeyCredentialOptions);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RegisterParameters)) {
                return false;
            }
            RegisterParameters registerParameters = (RegisterParameters) obj;
            return rg6.d(this.activity, registerParameters.activity) && rg6.d(this.domain, registerParameters.domain) && rg6.d(this.options, registerParameters.options);
        }

        public final Activity getActivity() {
            return this.activity;
        }

        public final String getDomain() {
            return this.domain;
        }

        public final PasskeyCredentialOptions getOptions() {
            return this.options;
        }

        public int hashCode() {
            return this.options.hashCode() + ksb.h(this.activity.hashCode() * 31, 31, this.domain);
        }

        public String toString() {
            return "RegisterParameters(activity=" + this.activity + ", domain=" + this.domain + ", options=" + this.options + ")";
        }

        public /* synthetic */ RegisterParameters(Activity activity, String str, PasskeyCredentialOptions passkeyCredentialOptions, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(activity, str, (i & 4) != 0 ? new PasskeyCredentialOptions(true) : passkeyCredentialOptions);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class AuthenticateParameters {
        public static final int $stable = 8;
        private final Activity activity;
        private final String domain;
        private final PasskeyCredentialOptions options;
        private final int sessionDurationMinutes;

        public /* synthetic */ AuthenticateParameters(Activity activity, String str, int i, PasskeyCredentialOptions passkeyCredentialOptions, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(activity, str, (i2 & 4) != 0 ? oe9.g(StytchClient.INSTANCE) : i, (i2 & 8) != 0 ? new PasskeyCredentialOptions(false) : passkeyCredentialOptions);
        }

        public static /* synthetic */ AuthenticateParameters copy$default(AuthenticateParameters authenticateParameters, Activity activity, String str, int i, PasskeyCredentialOptions passkeyCredentialOptions, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                activity = authenticateParameters.activity;
            }
            if ((i2 & 2) != 0) {
                str = authenticateParameters.domain;
            }
            if ((i2 & 4) != 0) {
                i = authenticateParameters.sessionDurationMinutes;
            }
            if ((i2 & 8) != 0) {
                passkeyCredentialOptions = authenticateParameters.options;
            }
            return authenticateParameters.copy(activity, str, i, passkeyCredentialOptions);
        }

        public final Activity component1() {
            return this.activity;
        }

        public final String component2() {
            return this.domain;
        }

        public final int component3() {
            return this.sessionDurationMinutes;
        }

        public final PasskeyCredentialOptions component4() {
            return this.options;
        }

        public final AuthenticateParameters copy(Activity activity, String str, int i, PasskeyCredentialOptions passkeyCredentialOptions) {
            activity.getClass();
            str.getClass();
            passkeyCredentialOptions.getClass();
            return new AuthenticateParameters(activity, str, i, passkeyCredentialOptions);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AuthenticateParameters)) {
                return false;
            }
            AuthenticateParameters authenticateParameters = (AuthenticateParameters) obj;
            return rg6.d(this.activity, authenticateParameters.activity) && rg6.d(this.domain, authenticateParameters.domain) && this.sessionDurationMinutes == authenticateParameters.sessionDurationMinutes && rg6.d(this.options, authenticateParameters.options);
        }

        public final Activity getActivity() {
            return this.activity;
        }

        public final String getDomain() {
            return this.domain;
        }

        public final PasskeyCredentialOptions getOptions() {
            return this.options;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public int hashCode() {
            return this.options.hashCode() + px3.c(this.sessionDurationMinutes, ksb.h(this.activity.hashCode() * 31, 31, this.domain), 31);
        }

        public String toString() {
            return "AuthenticateParameters(activity=" + this.activity + ", domain=" + this.domain + ", sessionDurationMinutes=" + this.sessionDurationMinutes + ", options=" + this.options + ")";
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthenticateParameters(Activity activity, String str, int i) {
            this(activity, str, i, null, 8, null);
            activity.getClass();
            str.getClass();
        }

        public AuthenticateParameters(Activity activity, String str, int i, PasskeyCredentialOptions passkeyCredentialOptions) {
            activity.getClass();
            str.getClass();
            passkeyCredentialOptions.getClass();
            this.activity = activity;
            this.domain = str;
            this.sessionDurationMinutes = i;
            this.options = passkeyCredentialOptions;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthenticateParameters(Activity activity, String str) {
            this(activity, str, 0, null, 12, null);
            activity.getClass();
            str.getClass();
        }
    }
}
