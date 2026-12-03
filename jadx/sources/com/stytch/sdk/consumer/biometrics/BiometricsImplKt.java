package com.stytch.sdk.consumer.biometrics;

import defpackage.kv2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class BiometricsImplKt {
    public static final String LAST_USED_BIOMETRIC_REGISTRATION_ID = "last_used_biometric_registration_id";
    public static final String PRIVATE_KEY_KEY = "biometrics_private_key";
    public static final String CIPHER_IV_KEY = "biometrics_cipher_iv";
    public static final String ALLOW_DEVICE_CREDENTIALS_KEY = "biometric_allow_device_credentials";
    private static final List<String> KEYS_REQUIRED_FOR_REGISTRATION = kv2.n(LAST_USED_BIOMETRIC_REGISTRATION_ID, PRIVATE_KEY_KEY, CIPHER_IV_KEY, ALLOW_DEVICE_CREDENTIALS_KEY);

    public static final List<String> getKEYS_REQUIRED_FOR_REGISTRATION() {
        return KEYS_REQUIRED_FOR_REGISTRATION;
    }
}
