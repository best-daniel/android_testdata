package com.stytch.sdk.consumer.biometrics;

import android.app.KeyguardManager;
import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Bundle;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.g;
import androidx.fragment.app.j;
import com.stytch.sdk.R;
import com.stytch.sdk.common.errors.StytchBiometricAuthenticationFailed;
import defpackage.ev9;
import defpackage.i0e;
import defpackage.jf3;
import defpackage.jk3;
import defpackage.k8a;
import defpackage.kt6;
import defpackage.ktc;
import defpackage.kxe;
import defpackage.lt0;
import defpackage.mlf;
import defpackage.mo0;
import defpackage.ms2;
import defpackage.mt0;
import defpackage.nt0;
import defpackage.ny7;
import defpackage.oq3;
import defpackage.ot0;
import defpackage.otc;
import defpackage.pt0;
import defpackage.qt0;
import defpackage.si3;
import defpackage.tqf;
import defpackage.uue;
import defpackage.v7;
import defpackage.vt0;
import defpackage.xp8;
import defpackage.yo9;
import defpackage.yp8;
import defpackage.zh3;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class BiometricsProviderImpl implements BiometricsProvider {
    public static final int $stable = 8;
    private final KeyStore keyStore;

    public BiometricsProviderImpl() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        this.keyStore = keyStore;
        keyStore.load(null);
    }

    private final boolean allowedAuthenticatorsIncludeDeviceCredentials(int i) {
        return i == 32783;
    }

    private final Cipher getCipher() throws NoSuchPaddingException, NoSuchAlgorithmException {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.getClass();
        return cipher;
    }

    private final SecretKey getSecretKey(int i) {
        try {
            if (!this.keyStore.containsAlias(BiometricsProviderImplKt.BIOMETRIC_KEY_NAME)) {
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                int i2 = 3;
                KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(BiometricsProviderImplKt.BIOMETRIC_KEY_NAME, 3);
                builder.setBlockModes("CBC");
                builder.setEncryptionPaddings("PKCS7Padding");
                builder.setUserAuthenticationRequired(true);
                if (Build.VERSION.SDK_INT > 29) {
                    if (!allowedAuthenticatorsIncludeDeviceCredentials(i)) {
                        i2 = 2;
                    }
                    builder.setUserAuthenticationParameters(0, i2);
                }
                KeyGenParameterSpec keyGenParameterSpecBuild = builder.build();
                keyGenParameterSpecBuild.getClass();
                keyGenerator.init(keyGenParameterSpecBuild);
                keyGenerator.generateKey();
            }
            Key key = this.keyStore.getKey(BiometricsProviderImplKt.BIOMETRIC_KEY_NAME, null);
            key.getClass();
            return (SecretKey) key;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:93:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:96:0x01bf  */
    public final Object showBiometricPrompt(g gVar, Biometrics.PromptData promptData, Cipher cipher, int i, jf3<? super Cipher> jf3Var) {
        String string;
        String string2;
        String string3;
        String strValueOf;
        final k8a k8aVar = new k8a(kxe.j(jf3Var), zh3.b);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        pt0 pt0Var = new pt0() { // from class: com.stytch.sdk.consumer.biometrics.BiometricsProviderImpl$showBiometricPrompt$2$callback$1
            @Override // defpackage.pt0
            public void onAuthenticationError(int i2, CharSequence charSequence) {
                charSequence.getClass();
                k8aVar.resumeWith(new ev9(new StytchBiometricAuthenticationFailed(charSequence.toString())));
            }

            @Override // defpackage.pt0
            public void onAuthenticationSucceeded(qt0 qt0Var) {
                Cipher cipher2;
                qt0Var.getClass();
                v7 v7Var = qt0Var.a;
                if (v7Var == null || (cipher2 = (Cipher) v7Var.c) == null) {
                    k8aVar.resumeWith(new ev9(new StytchBiometricAuthenticationFailed(BiometricsProviderImplKt.AUTHENTICATION_FAILED)));
                } else {
                    k8aVar.resumeWith(cipher2);
                }
            }
        };
        if (promptData == null || (string = promptData.getTitle()) == null) {
            string = gVar.getString(R.string.stytch_biometric_prompt_title_default);
            string.getClass();
        }
        if (promptData == null || (string2 = promptData.getSubTitle()) == null) {
            string2 = gVar.getString(R.string.stytch_biometric_prompt_subtitle_default);
            string2.getClass();
        }
        if (allowedAuthenticatorsIncludeDeviceCredentials(i)) {
            string3 = null;
        } else if (promptData == null || (string3 = promptData.getNegativeButtonText()) == null) {
            string3 = gVar.getString(R.string.stytch_biometric_prompt_negative_default);
            string3.getClass();
        }
        if (TextUtils.isEmpty(string)) {
            oq3.n("Title must be set and non-empty.");
            return null;
        }
        if (!i0e.j(i)) {
            StringBuilder sb = new StringBuilder("Authenticator combination is unsupported on API ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append(": ");
            if (i == 15) {
                strValueOf = "BIOMETRIC_STRONG";
            } else if (i == 255) {
                strValueOf = "BIOMETRIC_WEAK";
            } else if (i == 32768) {
                strValueOf = "DEVICE_CREDENTIAL";
            } else if (i != 32783) {
                strValueOf = i != 33023 ? String.valueOf(i) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL";
            } else {
                strValueOf = "BIOMETRIC_STRONG | DEVICE_CREDENTIAL";
            }
            sb.append(strValueOf);
            throw new IllegalArgumentException(sb.toString());
        }
        boolean z = false;
        boolean zI = i != 0 ? i0e.i(i) : false;
        if (TextUtils.isEmpty(string3) && !zI) {
            oq3.n("Negative text must be set and non-empty.");
            return null;
        }
        if (!TextUtils.isEmpty(string3) && zI) {
            oq3.n("Negative text must not be set if device credential authentication is allowed.");
            return null;
        }
        tqf tqfVar = new tqf(string, string2, string3, i);
        if (gVar == null) {
            oq3.n("FragmentActivity must not be null.");
            return null;
        }
        if (executorServiceNewSingleThreadExecutor == null) {
            oq3.n("Executor must not be null.");
            return null;
        }
        j supportFragmentManager = gVar.getSupportFragmentManager();
        otc viewModelStore = gVar.getViewModelStore();
        ktc defaultViewModelProviderFactory = gVar.getDefaultViewModelProviderFactory();
        si3 defaultViewModelCreationExtras = gVar.getDefaultViewModelCreationExtras();
        viewModelStore.getClass();
        defaultViewModelProviderFactory.getClass();
        defaultViewModelCreationExtras.getClass();
        ny7 ny7Var = new ny7(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
        ms2 ms2VarA = yo9.a(vt0.class);
        String strF = ms2VarA.f();
        if (strF == null) {
            oq3.n("Local and anonymous classes can not be ViewModels");
            return null;
        }
        vt0 vt0Var = (vt0) ny7Var.x(ms2VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strF));
        vt0Var.a = executorServiceNewSingleThreadExecutor;
        vt0Var.b = pt0Var;
        v7 v7Var = new v7(cipher);
        int iE = i0e.e(tqfVar, v7Var);
        if ((iE & 255) == 255) {
            oq3.n("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
            return null;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 30 && i0e.i(iE)) {
            oq3.n("Crypto-based authentication is not supported for device credential prior to API 30.");
            return null;
        }
        if (supportFragmentManager == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (supportFragmentManager.N()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            mt0 mt0Var = (mt0) supportFragmentManager.C("androidx.biometric.BiometricFragment");
            if (mt0Var == null) {
                mt0Var = new mt0();
                Bundle bundle = new Bundle();
                bundle.putBoolean("host_activity", true);
                mt0Var.O(bundle);
                mo0 mo0Var = new mo0(supportFragmentManager);
                mo0Var.f(0, mt0Var, "androidx.biometric.BiometricFragment", 1);
                mo0Var.d(true);
                supportFragmentManager.y(true);
                supportFragmentManager.D();
            }
            mt0Var.k2.c = tqfVar;
            i0e.e(tqfVar, v7Var);
            mt0Var.k2.d = v7Var;
            if (i2 == 29) {
                Bundle bundle2 = mt0Var.f;
                Context contextI = mt0Var.i();
                if (!bundle2.getBoolean("has_fingerprint", (contextI == null || contextI.getPackageManager() == null || !xp8.a(contextI.getPackageManager())) ? false : true)) {
                    Bundle bundle3 = mt0Var.f;
                    Context contextI2 = mt0Var.i();
                    if (!bundle3.getBoolean("has_face", (contextI2 == null || contextI2.getPackageManager() == null || !yp8.a(contextI2.getPackageManager())) ? false : true)) {
                        Bundle bundle4 = mt0Var.f;
                        Context contextI3 = mt0Var.i();
                        if (contextI3 != null && contextI3.getPackageManager() != null && yp8.b(contextI3.getPackageManager())) {
                            z = true;
                        }
                        if (!bundle4.getBoolean("has_iris", z)) {
                            mt0Var.k2.i = true;
                            mt0Var.U();
                        } else if (mt0Var.k2.k) {
                            mt0Var.l2.postDelayed(new lt0(mt0Var), 600L);
                        } else {
                            mt0Var.X();
                        }
                    } else if (mt0Var.k2.k) {
                        mt0Var.l2.postDelayed(new lt0(mt0Var), 600L);
                    } else {
                        mt0Var.X();
                    }
                } else if (mt0Var.k2.k) {
                    mt0Var.l2.postDelayed(new lt0(mt0Var), 600L);
                } else {
                    mt0Var.X();
                }
            } else if (mt0Var.k2.k) {
                mt0Var.l2.postDelayed(new lt0(mt0Var), 600L);
            } else {
                mt0Var.X();
            }
        }
        return k8aVar.a();
    }

    @Override // com.stytch.sdk.consumer.biometrics.BiometricsProvider
    public int areBiometricsAvailable(g gVar, int i) {
        int i2;
        int iA;
        v7 v7Var;
        gVar.getClass();
        Context applicationContext = gVar.getApplicationContext();
        BiometricManager biometricManagerB = nt0.b(applicationContext);
        Object objInvoke = null;
        uue uueVar = Build.VERSION.SDK_INT <= 29 ? new uue() : null;
        int i3 = Build.VERSION.SDK_INT;
        int i4 = 1;
        if (i3 >= 30) {
            if (biometricManagerB != null) {
                return ot0.a(biometricManagerB, i);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        if (!i0e.j(i)) {
            return -2;
        }
        if (i == 0 || kt6.a(applicationContext) == null) {
            return 12;
        }
        if (i0e.i(i)) {
            KeyguardManager keyguardManagerA = kt6.a(applicationContext);
            return keyguardManagerA == null ? false : kt6.b(keyguardManagerA) ? 0 : 11;
        }
        if (i3 != 29) {
            if (uueVar != null) {
                return 12;
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        if ((i & 255) == 255) {
            if (biometricManagerB != null) {
                return nt0.a(biometricManagerB);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        Method methodC = nt0.c();
        if (methodC != null) {
            i2 = 12;
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                KeyGenParameterSpec.Builder builderB = jk3.b("androidxBiometric", 3);
                jk3.d(builderB);
                jk3.e(builderB);
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                jk3.c(keyGenerator, jk3.a(builderB));
                keyGenerator.generateKey();
                SecretKey secretKey = (SecretKey) keyStore.getKey("androidxBiometric", null);
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
                cipher.init(1, secretKey);
                v7Var = new v7(cipher);
            } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableKeyException | CertificateException | NoSuchPaddingException e) {
                Log.w("CryptoObjectUtils", "Failed to create fake crypto object.", e);
                v7Var = null;
            }
            BiometricPrompt.CryptoObject cryptoObjectJ = mlf.j(v7Var);
            if (cryptoObjectJ != null) {
                if (i3 == 29) {
                    try {
                        objInvoke = methodC.invoke(biometricManagerB, cryptoObjectJ);
                    } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
                        Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e2);
                    }
                }
                if (objInvoke instanceof Integer) {
                    return ((Integer) objInvoke).intValue();
                }
                Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
            }
        } else {
            i2 = 12;
        }
        if (biometricManagerB == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            iA = 1;
        } else {
            iA = nt0.a(biometricManagerB);
        }
        String str = Build.MODEL;
        if (Build.VERSION.SDK_INT < 30 && str != null) {
            for (String str2 : applicationContext.getResources().getStringArray(com.pickle.client.R.array.assume_strong_biometrics_models)) {
                if (str.equals(str2)) {
                    return iA;
                }
            }
        }
        if (iA != 0) {
            return iA;
        }
        KeyguardManager keyguardManagerA2 = kt6.a(applicationContext);
        if (keyguardManagerA2 == null ? false : kt6.b(keyguardManagerA2)) {
            if (uueVar == null) {
                Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            }
            return -1;
        }
        if (uueVar == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
        } else {
            i4 = i2;
        }
        return i4;
    }

    @Override // com.stytch.sdk.consumer.biometrics.BiometricsProvider
    public void ensureSecretKeyIsAvailable(int i) throws InvalidKeyException {
        SecretKey secretKey = getSecretKey(i);
        if (secretKey != null) {
            getCipher().init(1, secretKey);
        } else {
            oq3.j("SecretKey cannot be null");
        }
    }

    @Override // com.stytch.sdk.consumer.biometrics.BiometricsProvider
    public Object showBiometricPromptForAuthentication(g gVar, Biometrics.PromptData promptData, byte[] bArr, int i, jf3<? super Cipher> jf3Var) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = getCipher();
        cipher.init(2, getSecretKey(i), new IvParameterSpec(bArr));
        return showBiometricPrompt(gVar, promptData, cipher, i, jf3Var);
    }

    @Override // com.stytch.sdk.consumer.biometrics.BiometricsProvider
    public Object showBiometricPromptForRegistration(g gVar, Biometrics.PromptData promptData, int i, jf3<? super Cipher> jf3Var) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = getCipher();
        cipher.init(1, getSecretKey(i));
        return showBiometricPrompt(gVar, promptData, cipher, i, jf3Var);
    }
}
