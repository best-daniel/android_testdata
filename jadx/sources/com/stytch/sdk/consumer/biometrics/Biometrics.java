package com.stytch.sdk.consumer.biometrics;

import androidx.fragment.app.g;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.network.models.BiometricsAuthData;
import defpackage.ch0;
import defpackage.g8a;
import defpackage.hh3;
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
public interface Biometrics {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class DefaultImpls {
        public static /* synthetic */ BiometricAvailability areBiometricsAvailable$default(Biometrics biometrics, g gVar, boolean z, int i, Object obj) {
            if (obj != null) {
                g8a.r("Super calls with default arguments not supported in this target, function: areBiometricsAvailable");
                return null;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            return biometrics.areBiometricsAvailable(gVar, z);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class PromptData {
        public static final int $stable = 0;
        private final String negativeButtonText;
        private final String subTitle;
        private final String title;

        public PromptData(String str, String str2, String str3) {
            ih1.x(str, str2, str3);
            this.title = str;
            this.subTitle = str2;
            this.negativeButtonText = str3;
        }

        public static /* synthetic */ PromptData copy$default(PromptData promptData, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = promptData.title;
            }
            if ((i & 2) != 0) {
                str2 = promptData.subTitle;
            }
            if ((i & 4) != 0) {
                str3 = promptData.negativeButtonText;
            }
            return promptData.copy(str, str2, str3);
        }

        public final String component1() {
            return this.title;
        }

        public final String component2() {
            return this.subTitle;
        }

        public final String component3() {
            return this.negativeButtonText;
        }

        public final PromptData copy(String str, String str2, String str3) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            return new PromptData(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PromptData)) {
                return false;
            }
            PromptData promptData = (PromptData) obj;
            return rg6.d(this.title, promptData.title) && rg6.d(this.subTitle, promptData.subTitle) && rg6.d(this.negativeButtonText, promptData.negativeButtonText);
        }

        public final String getNegativeButtonText() {
            return this.negativeButtonText;
        }

        public final String getSubTitle() {
            return this.subTitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.negativeButtonText.hashCode() + ksb.h(this.title.hashCode() * 31, 31, this.subTitle);
        }

        public String toString() {
            String str = this.title;
            String str2 = this.subTitle;
            return ch0.l(ch0.o("PromptData(title=", str, ", subTitle=", str2, ", negativeButtonText="), this.negativeButtonText, ")");
        }
    }

    BiometricAvailability areBiometricsAvailable(g gVar, boolean z);

    Object authenticate(AuthenticateParameters authenticateParameters, jf3<? super StytchResult<BiometricsAuthData>> jf3Var);

    void authenticate(AuthenticateParameters authenticateParameters, Function1 function1);

    CompletableFuture<StytchResult<BiometricsAuthData>> authenticateCompletable(AuthenticateParameters authenticateParameters);

    boolean isRegistrationAvailable(g gVar);

    boolean isUsingKeystore();

    Object register(RegisterParameters registerParameters, jf3<? super StytchResult<BiometricsAuthData>> jf3Var);

    void register(RegisterParameters registerParameters, Function1 function1);

    CompletableFuture<StytchResult<BiometricsAuthData>> registerCompletable(RegisterParameters registerParameters);

    Object removeRegistration(jf3<? super Boolean> jf3Var);

    void removeRegistration(Function1 function1);

    CompletableFuture<Boolean> removeRegistrationCompletable();

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class AuthenticateParameters {
        public static final int $stable = 8;
        private final g context;
        private final PromptData promptData;
        private final int sessionDurationMinutes;

        public /* synthetic */ AuthenticateParameters(g gVar, int i, PromptData promptData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(gVar, (i2 & 2) != 0 ? oe9.g(StytchClient.INSTANCE) : i, (i2 & 4) != 0 ? null : promptData);
        }

        public static /* synthetic */ AuthenticateParameters copy$default(AuthenticateParameters authenticateParameters, g gVar, int i, PromptData promptData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                gVar = authenticateParameters.context;
            }
            if ((i2 & 2) != 0) {
                i = authenticateParameters.sessionDurationMinutes;
            }
            if ((i2 & 4) != 0) {
                promptData = authenticateParameters.promptData;
            }
            return authenticateParameters.copy(gVar, i, promptData);
        }

        public final g component1() {
            return this.context;
        }

        public final int component2() {
            return this.sessionDurationMinutes;
        }

        public final PromptData component3() {
            return this.promptData;
        }

        public final AuthenticateParameters copy(g gVar, int i, PromptData promptData) {
            gVar.getClass();
            return new AuthenticateParameters(gVar, i, promptData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AuthenticateParameters)) {
                return false;
            }
            AuthenticateParameters authenticateParameters = (AuthenticateParameters) obj;
            return rg6.d(this.context, authenticateParameters.context) && this.sessionDurationMinutes == authenticateParameters.sessionDurationMinutes && rg6.d(this.promptData, authenticateParameters.promptData);
        }

        public final g getContext() {
            return this.context;
        }

        public final PromptData getPromptData() {
            return this.promptData;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public int hashCode() {
            int iC = px3.c(this.sessionDurationMinutes, this.context.hashCode() * 31, 31);
            PromptData promptData = this.promptData;
            return iC + (promptData == null ? 0 : promptData.hashCode());
        }

        public String toString() {
            return "AuthenticateParameters(context=" + this.context + ", sessionDurationMinutes=" + this.sessionDurationMinutes + ", promptData=" + this.promptData + ")";
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthenticateParameters(g gVar, int i) {
            this(gVar, i, null, 4, null);
            gVar.getClass();
        }

        public AuthenticateParameters(g gVar, int i, PromptData promptData) {
            gVar.getClass();
            this.context = gVar;
            this.sessionDurationMinutes = i;
            this.promptData = promptData;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthenticateParameters(g gVar) {
            this(gVar, 0, null, 6, null);
            gVar.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class RegisterParameters {
        public static final int $stable = 8;
        private final boolean allowDeviceCredentials;
        private final boolean allowFallbackToCleartext;
        private final g context;
        private final PromptData promptData;
        private final int sessionDurationMinutes;

        public /* synthetic */ RegisterParameters(g gVar, int i, boolean z, PromptData promptData, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(gVar, (i2 & 2) != 0 ? oe9.g(StytchClient.INSTANCE) : i, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : promptData, (i2 & 16) != 0 ? false : z2);
        }

        public static /* synthetic */ RegisterParameters copy$default(RegisterParameters registerParameters, g gVar, int i, boolean z, PromptData promptData, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                gVar = registerParameters.context;
            }
            if ((i2 & 2) != 0) {
                i = registerParameters.sessionDurationMinutes;
            }
            if ((i2 & 4) != 0) {
                z = registerParameters.allowFallbackToCleartext;
            }
            if ((i2 & 8) != 0) {
                promptData = registerParameters.promptData;
            }
            if ((i2 & 16) != 0) {
                z2 = registerParameters.allowDeviceCredentials;
            }
            boolean z3 = z2;
            boolean z4 = z;
            return registerParameters.copy(gVar, i, z4, promptData, z3);
        }

        public final g component1() {
            return this.context;
        }

        public final int component2() {
            return this.sessionDurationMinutes;
        }

        public final boolean component3() {
            return this.allowFallbackToCleartext;
        }

        public final PromptData component4() {
            return this.promptData;
        }

        public final boolean component5() {
            return this.allowDeviceCredentials;
        }

        public final RegisterParameters copy(g gVar, int i, boolean z, PromptData promptData, boolean z2) {
            gVar.getClass();
            return new RegisterParameters(gVar, i, z, promptData, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RegisterParameters)) {
                return false;
            }
            RegisterParameters registerParameters = (RegisterParameters) obj;
            return rg6.d(this.context, registerParameters.context) && this.sessionDurationMinutes == registerParameters.sessionDurationMinutes && this.allowFallbackToCleartext == registerParameters.allowFallbackToCleartext && rg6.d(this.promptData, registerParameters.promptData) && this.allowDeviceCredentials == registerParameters.allowDeviceCredentials;
        }

        public final boolean getAllowDeviceCredentials() {
            return this.allowDeviceCredentials;
        }

        public final boolean getAllowFallbackToCleartext() {
            return this.allowFallbackToCleartext;
        }

        public final g getContext() {
            return this.context;
        }

        public final PromptData getPromptData() {
            return this.promptData;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public int hashCode() {
            int i = ksb.i(px3.c(this.sessionDurationMinutes, this.context.hashCode() * 31, 31), 31, this.allowFallbackToCleartext);
            PromptData promptData = this.promptData;
            return Boolean.hashCode(this.allowDeviceCredentials) + ((i + (promptData == null ? 0 : promptData.hashCode())) * 31);
        }

        public String toString() {
            g gVar = this.context;
            int i = this.sessionDurationMinutes;
            boolean z = this.allowFallbackToCleartext;
            PromptData promptData = this.promptData;
            boolean z2 = this.allowDeviceCredentials;
            StringBuilder sb = new StringBuilder("RegisterParameters(context=");
            sb.append(gVar);
            sb.append(", sessionDurationMinutes=");
            sb.append(i);
            sb.append(", allowFallbackToCleartext=");
            sb.append(z);
            sb.append(", promptData=");
            sb.append(promptData);
            sb.append(", allowDeviceCredentials=");
            return hh3.m(sb, z2, ")");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public RegisterParameters(g gVar, int i) {
            this(gVar, i, false, null, false, 28, null);
            gVar.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public RegisterParameters(g gVar, int i, boolean z) {
            this(gVar, i, z, null, false, 24, null);
            gVar.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public RegisterParameters(g gVar, int i, boolean z, PromptData promptData) {
            this(gVar, i, z, promptData, false, 16, null);
            gVar.getClass();
        }

        public RegisterParameters(g gVar, int i, boolean z, PromptData promptData, boolean z2) {
            gVar.getClass();
            this.context = gVar;
            this.sessionDurationMinutes = i;
            this.allowFallbackToCleartext = z;
            this.promptData = promptData;
            this.allowDeviceCredentials = z2;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public RegisterParameters(g gVar) {
            this(gVar, 0, false, null, false, 30, null);
            gVar.getClass();
        }
    }
}
