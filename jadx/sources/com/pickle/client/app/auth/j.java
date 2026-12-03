package com.pickle.client.app.auth;

import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import defpackage.gk7;
import defpackage.kv2;
import defpackage.x40;
import defpackage.zob;
import defpackage.zq1;
import java.io.File;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class j {
    public static final j a = new j();
    public static final List b = kv2.n("login_session.", "app_attestation.");
    public static final byte[] c;

    static {
        byte[] bytes = "pickle.login.wrap.control".getBytes(zq1.a);
        bytes.getClass();
        c = bytes;
    }

    public static byte[] a(SecretKey secretKey, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, secretKey, new GCMParameterSpec(128, bArr, 0, 12));
        byte[] bArrDoFinal = cipher.doFinal(bArr, 12, bArr.length - 12);
        bArrDoFinal.getClass();
        return bArrDoFinal;
    }

    public static byte[] b(SecretKey secretKey, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, secretKey);
        byte[] iv = cipher.getIV();
        iv.getClass();
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        bArrDoFinal.getClass();
        return x40.E(iv, bArrDoFinal);
    }

    public static SecretKey c(boolean z) throws SealUnavailableException {
        try {
            Key key = e().getKey("pickle.login.wrap", null);
            SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
            if (secretKey == null && z && Build.VERSION.SDK_INT < 31) {
                throw new SealUnavailableException(null);
            }
            return secretKey;
        } catch (Exception e) {
            throw new SealUnavailableException(e);
        }
    }

    public static SecretKey d(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        secretKeyGenerateKey.getClass();
        return secretKeyGenerateKey;
    }

    public static KeyStore e() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        return keyStore;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public static Object h(Function1 function1, boolean z) throws Exception {
        boolean zEquals;
        SecretKey secretKeyC;
        Object objInvoke = null;
        try {
            SecretKey secretKeyC2 = c(z);
            if (secretKeyC2 == null) {
                return null;
            }
            try {
                objInvoke = function1.invoke(secretKeyC2);
                return objInvoke;
            } catch (Exception e) {
                throw new SealUnavailableException(e);
            }
        } catch (Exception e2) {
            try {
                try {
                    if (e2 instanceof SealUnavailableException) {
                        try {
                            try {
                                SecretKey secretKeyD = d("pickle.login.wrap.control");
                                byte[] bArr = c;
                                zEquals = Arrays.equals(a(secretKeyD, b(secretKeyD, bArr)), bArr);
                                try {
                                    e().deleteEntry("pickle.login.wrap.control");
                                } catch (Exception unused) {
                                }
                            } catch (Exception unused2) {
                                zEquals = false;
                                if (zEquals) {
                                    try {
                                        secretKeyC = c(z);
                                        if (secretKeyC == null) {
                                            return objInvoke;
                                        }
                                        try {
                                            objInvoke = function1.invoke(secretKeyC);
                                            return objInvoke;
                                        } catch (Exception e3) {
                                            throw new SealUnavailableException(e3);
                                        }
                                    } catch (Exception e4) {
                                        if (e4 instanceof SealUnavailableException) {
                                            throw new SealKeyInvalidatedException("seal key invalidated", (SealUnavailableException) e4);
                                        }
                                        throw e4;
                                    }
                                }
                                throw e2;
                            }
                        } catch (Exception unused3) {
                            e().deleteEntry("pickle.login.wrap.control");
                            zEquals = false;
                            if (zEquals) {
                                secretKeyC = c(z);
                                if (secretKeyC == null) {
                                    return objInvoke;
                                }
                                objInvoke = function1.invoke(secretKeyC);
                                return objInvoke;
                            }
                            throw e2;
                        } catch (Throwable th) {
                            try {
                                e().deleteEntry("pickle.login.wrap.control");
                            } catch (Exception unused4) {
                            }
                            throw th;
                        }
                        if (zEquals) {
                            secretKeyC = c(z);
                            if (secretKeyC == null) {
                                return objInvoke;
                            }
                            objInvoke = function1.invoke(secretKeyC);
                            return objInvoke;
                        }
                    }
                    throw e2;
                } catch (SealKeyInvalidatedException unused5) {
                    e().deleteEntry("pickle.login.wrap");
                    Log.w("LoginSessionController", "seal_key_discarded");
                    return objInvoke;
                }
            } catch (Exception e5) {
                throw new SealUnavailableException(e5);
            }
        }
    }

    public final synchronized byte[] f(byte[] bArr) {
        if (bArr.length < 28) {
            return null;
        }
        return (byte[]) h(new gk7(bArr, 0), true);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0050 A[Catch: all -> 0x005b, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0004, B:8:0x000b, B:10:0x0010, B:12:0x001d, B:14:0x0021, B:17:0x0028, B:18:0x002c, B:20:0x0032, B:23:0x0040, B:24:0x0043, B:26:0x0050), top: B:34:0x0004 }] */
    public final synchronized byte[] g(File file, byte[] bArr) {
        boolean z;
        List list;
        byte[] bArrB;
        if (file != null) {
            String[] list2 = file.list();
            if (list2 != null) {
                z = false;
                loop0: for (String str : list2) {
                    str.getClass();
                    if (zob.k(str, ".bin", false) && ((list = b) == null || !list.isEmpty())) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                continue;
                            } else if (zob.t(str, (String) it.next(), false)) {
                            }
                        }
                    }
                }
                bArrB = (byte[]) h(new gk7(bArr, 1), z);
                if (bArrB == null) {
                    bArrB = b(d("pickle.login.wrap"), bArr);
                }
            }
            z = true;
            bArrB = (byte[]) h(new gk7(bArr, 1), z);
            if (bArrB == null) {
                bArrB = b(d("pickle.login.wrap"), bArr);
            }
        } else {
            z = true;
            bArrB = (byte[]) h(new gk7(bArr, 1), z);
            if (bArrB == null) {
                bArrB = b(d("pickle.login.wrap"), bArr);
            }
        }
        throw th;
        return bArrB;
    }
}
