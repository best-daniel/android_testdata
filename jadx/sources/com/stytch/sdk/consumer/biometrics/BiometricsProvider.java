package com.stytch.sdk.consumer.biometrics;

import androidx.fragment.app.g;
import defpackage.g8a;
import defpackage.jf3;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface BiometricsProvider {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class DefaultImpls {
        public static /* synthetic */ Object showBiometricPromptForAuthentication$default(BiometricsProvider biometricsProvider, g gVar, Biometrics.PromptData promptData, byte[] bArr, int i, jf3 jf3Var, int i2, Object obj) {
            if (obj != null) {
                g8a.r("Super calls with default arguments not supported in this target, function: showBiometricPromptForAuthentication");
                return null;
            }
            if ((i2 & 2) != 0) {
                promptData = null;
            }
            return biometricsProvider.showBiometricPromptForAuthentication(gVar, promptData, bArr, i, jf3Var);
        }

        public static /* synthetic */ Object showBiometricPromptForRegistration$default(BiometricsProvider biometricsProvider, g gVar, Biometrics.PromptData promptData, int i, jf3 jf3Var, int i2, Object obj) {
            if (obj != null) {
                g8a.r("Super calls with default arguments not supported in this target, function: showBiometricPromptForRegistration");
                return null;
            }
            if ((i2 & 2) != 0) {
                promptData = null;
            }
            return biometricsProvider.showBiometricPromptForRegistration(gVar, promptData, i, jf3Var);
        }
    }

    int areBiometricsAvailable(g gVar, int i);

    void ensureSecretKeyIsAvailable(int i);

    Object showBiometricPromptForAuthentication(g gVar, Biometrics.PromptData promptData, byte[] bArr, int i, jf3<? super Cipher> jf3Var);

    Object showBiometricPromptForRegistration(g gVar, Biometrics.PromptData promptData, int i, jf3<? super Cipher> jf3Var);
}
