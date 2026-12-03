package com.pickle.client.app.auth;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import com.google.android.play.core.integrity.StandardIntegrityException;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import defpackage.b1;
import defpackage.db6;
import defpackage.fb6;
import defpackage.fv3;
import defpackage.in7;
import defpackage.kf3;
import defpackage.lj;
import defpackage.mj;
import defpackage.mwc;
import defpackage.nj;
import defpackage.oj;
import defpackage.oq3;
import defpackage.pj;
import defpackage.q84;
import defpackage.qj;
import defpackage.sbf;
import defpackage.wye;
import defpackage.x21;
import defpackage.x40;
import defpackage.xub;
import defpackage.yk5;
import defpackage.zh3;
import defpackage.zob;
import defpackage.zq1;
import defpackage.zwa;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.spec.ECGenParameterSpec;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final Set f = x40.O(new Integer[]{-5, -7});
    public static final Set g = x40.O(new Integer[]{-1, -2, -6, -9, -14, -15});
    public static final byte[] h;
    public final Context a;
    public final Long b;
    public final xub c;
    public volatile PrivateKey d;
    public final Object e;

    static {
        byte[] bytes = "pickle.app.key.control".getBytes(zq1.a);
        bytes.getClass();
        h = bytes;
    }

    public a(Context context, zwa zwaVar) {
        String str;
        zwaVar.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        int iOrdinal = zwaVar.ordinal();
        if (iOrdinal == 0) {
            str = "779715102257";
        } else if (iOrdinal == 1) {
            str = "293334706619";
        } else {
            if (iOrdinal != 2) {
                x21.d();
                throw null;
            }
            str = "857164824177";
        }
        this.b = zob.x(10, str);
        this.c = new xub(new b1(this, 4));
        this.e = new Object();
    }

    public static byte[] b(PrivateKey privateKey, byte[] bArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initSign(privateKey);
        signature.update(bArr);
        byte[] bArrSign = signature.sign();
        bArrSign.getClass();
        return bArrSign;
    }

    public static KeyPair c(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(str, 4).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("SHA-256").build();
        keyGenParameterSpecBuild.getClass();
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
        keyPairGenerator.initialize(keyGenParameterSpecBuild);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        keyPairGenerateKeyPair.getClass();
        return keyPairGenerateKeyPair;
    }

    public static final byte[] f(a aVar, boolean z) throws AppKeyVendorError.Failed, NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException {
        PublicKey publicKey;
        byte[] encoded;
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Key key = keyStore.getKey("pickle.app.key", null);
        PrivateKey privateKey = key instanceof PrivateKey ? (PrivateKey) key : null;
        if (privateKey == null) {
            if (!z || Build.VERSION.SDK_INT >= 31) {
                return null;
            }
            throw new AppKeyVendorError.Failed(7, null, null);
        }
        aVar.d = privateKey;
        Certificate certificate = keyStore.getCertificate("pickle.app.key");
        if (certificate == null || (publicKey = certificate.getPublicKey()) == null || (encoded = publicKey.getEncoded()) == null) {
            throw new AppKeyVendorError.Failed(7, null, null);
        }
        return encoded;
    }

    public final boolean a() {
        boolean z;
        synchronized (this.e) {
            try {
                try {
                    try {
                        try {
                            try {
                                PrivateKey privateKey = c("pickle.app.key.control").getPrivate();
                                privateKey.getClass();
                                b(privateKey, h);
                                try {
                                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                                    keyStore.load(null);
                                    keyStore.deleteEntry("pickle.app.key.control");
                                    z = true;
                                } catch (AppKeyVendorError e) {
                                    throw e;
                                } catch (Exception e2) {
                                    throw new AppKeyVendorError.Failed(6, e2, null);
                                }
                            } catch (AppKeyVendorError unused) {
                                KeyStore keyStore2 = KeyStore.getInstance("AndroidKeyStore");
                                keyStore2.load(null);
                                keyStore2.deleteEntry("pickle.app.key.control");
                                z = false;
                                return z;
                            }
                        } catch (AppKeyVendorError unused2) {
                        }
                    } catch (AppKeyVendorError e3) {
                        throw e3;
                    } catch (Exception e4) {
                        try {
                            throw new AppKeyVendorError.Failed(6, e4, null);
                        } catch (AppKeyVendorError unused3) {
                            z = false;
                            return z;
                        }
                    }
                } catch (AppKeyVendorError e5) {
                    throw e5;
                } catch (Exception e6) {
                    throw new AppKeyVendorError.Failed(6, e6, null);
                }
            } catch (Throwable th) {
                try {
                    try {
                        KeyStore keyStore3 = KeyStore.getInstance("AndroidKeyStore");
                        keyStore3.load(null);
                        keyStore3.deleteEntry("pickle.app.key.control");
                    } catch (AppKeyVendorError unused4) {
                    }
                    throw th;
                } catch (AppKeyVendorError e7) {
                    throw e7;
                } catch (Exception e8) {
                    throw new AppKeyVendorError.Failed(6, e8, null);
                }
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x007d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084  */
    /* JADX WARN: Code duplicated, block: B:43:0x008e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00be  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00da  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, kf3 kf3Var) throws AppKeyVendorError.Unsupported, AppKeyVendorError.Failed, AppKeyVendorError.ActionRequired {
        mj mjVar;
        a aVar;
        Exception exc;
        StandardIntegrityException standardIntegrityException;
        String simpleName;
        lj ljVar;
        int errorCode;
        if (kf3Var instanceof mj) {
            mjVar = (mj) kf3Var;
            int i = mjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                mjVar.c = i - Integer.MIN_VALUE;
            } else {
                mjVar = new mj(this, kf3Var);
            }
        } else {
            mjVar = new mj(this, kf3Var);
        }
        Object objG = mjVar.a;
        int i2 = mjVar.c;
        try {
            if (i2 == 0) {
                mwc.g(objG);
                Long l = this.b;
                if (l == null) {
                    throw new AppKeyVendorError.Unsupported("unsupported", null, "", null);
                }
                try {
                    aVar = this;
                    try {
                        oj ojVar = new oj(aVar, l.longValue(), str, null);
                        mjVar.c = 1;
                        objG = sbf.g(60000L, ojVar, mjVar);
                        zh3 zh3Var = zh3.a;
                        if (objG == zh3Var) {
                            return zh3Var;
                        }
                    } catch (Exception e) {
                        e = e;
                        exc = e;
                        if (exc instanceof StandardIntegrityException) {
                            standardIntegrityException = (StandardIntegrityException) exc;
                        } else {
                            standardIntegrityException = null;
                        }
                        if (standardIntegrityException != null) {
                            simpleName = exc.getClass().getSimpleName();
                        } else {
                            simpleName = exc.getClass().getSimpleName();
                        }
                        Log.w("AndroidAppKeyVendor", "play_integrity_error code=".concat(simpleName));
                        if (standardIntegrityException == null) {
                            throw new AppKeyVendorError.Failed(4, exc, simpleName);
                        }
                        if (standardIntegrityException.isRemediable()) {
                        }
                        errorCode = standardIntegrityException.getErrorCode();
                        if (f.contains(Integer.valueOf(errorCode))) {
                            throw new AppKeyVendorError.Unsupported("unsupported", exc, simpleName, ljVar);
                        }
                        if (g.contains(Integer.valueOf(errorCode))) {
                            throw new AppKeyVendorError.ActionRequired("action_required", exc, simpleName, ljVar);
                        }
                        throw new AppKeyVendorError.Failed("failed", exc, simpleName, ljVar);
                    }
                } catch (Exception e2) {
                    e = e2;
                    aVar = this;
                    exc = e;
                    if (exc instanceof StandardIntegrityException) {
                        standardIntegrityException = (StandardIntegrityException) exc;
                    } else {
                        standardIntegrityException = null;
                    }
                    if (standardIntegrityException != null) {
                        simpleName = exc.getClass().getSimpleName();
                    } else {
                        simpleName = exc.getClass().getSimpleName();
                    }
                    Log.w("AndroidAppKeyVendor", "play_integrity_error code=".concat(simpleName));
                    if (standardIntegrityException == null) {
                        throw new AppKeyVendorError.Failed(4, exc, simpleName);
                    }
                    if (standardIntegrityException.isRemediable()) {
                    }
                    errorCode = standardIntegrityException.getErrorCode();
                    if (f.contains(Integer.valueOf(errorCode))) {
                        throw new AppKeyVendorError.Unsupported("unsupported", exc, simpleName, ljVar);
                    }
                    if (g.contains(Integer.valueOf(errorCode))) {
                        throw new AppKeyVendorError.ActionRequired("action_required", exc, simpleName, ljVar);
                    }
                    throw new AppKeyVendorError.Failed("failed", exc, simpleName, ljVar);
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                try {
                    mwc.g(objG);
                    aVar = this;
                } catch (Exception e3) {
                    exc = e3;
                    aVar = this;
                    if (exc instanceof StandardIntegrityException) {
                        standardIntegrityException = (StandardIntegrityException) exc;
                    } else {
                        standardIntegrityException = null;
                    }
                    if (standardIntegrityException != null || (simpleName = String.valueOf(standardIntegrityException.getErrorCode())) == null) {
                        simpleName = exc.getClass().getSimpleName();
                    }
                    Log.w("AndroidAppKeyVendor", "play_integrity_error code=".concat(simpleName));
                    if (standardIntegrityException == null) {
                        throw new AppKeyVendorError.Failed(4, exc, simpleName);
                    }
                    ljVar = standardIntegrityException.isRemediable() ? new lj(aVar, standardIntegrityException) : null;
                    errorCode = standardIntegrityException.getErrorCode();
                    if (f.contains(Integer.valueOf(errorCode))) {
                        throw new AppKeyVendorError.Unsupported("unsupported", exc, simpleName, ljVar);
                    }
                    if (g.contains(Integer.valueOf(errorCode))) {
                        throw new AppKeyVendorError.ActionRequired("action_required", exc, simpleName, ljVar);
                    }
                    throw new AppKeyVendorError.Failed("failed", exc, simpleName, ljVar);
                }
            }
            StandardIntegrityManager.StandardIntegrityToken standardIntegrityToken = (StandardIntegrityManager.StandardIntegrityToken) objG;
            if (standardIntegrityToken == null) {
                throw new AppKeyVendorError.Failed(5, null, "timeout");
            }
            String str2 = standardIntegrityToken.token();
            str2.getClass();
            return new fb6(str2, new nj(aVar, standardIntegrityToken));
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v8, types: [byte[]] */
    public final byte[] e(boolean z) throws Exception {
        try {
            try {
                try {
                    this = f(this, z);
                    return this;
                } catch (Exception e) {
                    if (e instanceof AppKeyVendorError) {
                        try {
                            if (this.a()) {
                                try {
                                    return f(this, z);
                                } catch (AppKeyVendorError e2) {
                                    throw e2;
                                } catch (Exception e3) {
                                    throw new AppKeyVendorError.Failed(6, e3, null);
                                }
                            }
                        } catch (Exception e4) {
                            if (e4 instanceof AppKeyVendorError) {
                                throw new AppKeyVendorError.Invalidated((AppKeyVendorError) e4);
                            }
                            throw e4;
                        }
                    }
                    throw e;
                }
            } catch (Exception e5) {
                throw new AppKeyVendorError.Failed(6, e5, null);
            }
        } catch (AppKeyVendorError e6) {
            throw e6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum g(Activity activity, StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse standardIntegrityResponse, kf3 kf3Var) {
        pj pjVar;
        if (kf3Var instanceof pj) {
            pjVar = (pj) kf3Var;
            int i = pjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                pjVar.c = i - Integer.MIN_VALUE;
            } else {
                pjVar = new pj(this, kf3Var);
            }
        } else {
            pjVar = new pj(this, kf3Var);
        }
        Object objG = pjVar.a;
        int i2 = pjVar.c;
        db6 db6Var = db6.FAILED;
        try {
            if (i2 == 0) {
                mwc.g(objG);
                StandardIntegrityManager.StandardIntegrityDialogRequest standardIntegrityDialogRequestBuild = StandardIntegrityManager.StandardIntegrityDialogRequest.builder().setActivity(activity).setTypeCode(4).setStandardIntegrityResponse(standardIntegrityResponse).build();
                fv3 fv3Var = q84.a;
                yk5 yk5Var = in7.a.f;
                qj qjVar = new qj(this, standardIntegrityDialogRequestBuild, null);
                pjVar.c = 1;
                objG = wye.g(yk5Var, qjVar, pjVar);
                zh3 zh3Var = zh3.a;
                if (objG == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objG);
            }
            Integer num = (Integer) objG;
            if (num != null && num.intValue() == 3) {
                return db6.SUCCESSFUL;
            }
            if (num != null && num.intValue() == 2) {
                return db6.CANCELLED;
            }
            return (num != null && num.intValue() == 0) ? db6.UNAVAILABLE : db6Var;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.w("AndroidAppKeyVendor", "play_integrity_dialog_error error=".concat(e2.getClass().getSimpleName()));
            return db6Var;
        }
    }

    public final byte[] h(byte[] bArr) throws Exception {
        bArr.getClass();
        try {
            try {
                try {
                    PrivateKey privateKey = this.d;
                    if (privateKey == null) {
                        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                        keyStore.load(null);
                        Key key = keyStore.getKey("pickle.app.key", null);
                        privateKey = key instanceof PrivateKey ? (PrivateKey) key : null;
                        if (privateKey == null) {
                            throw new AppKeyVendorError.Failed(7, null, null);
                        }
                        this.d = privateKey;
                    }
                    return b(privateKey, bArr);
                } catch (AppKeyVendorError e) {
                    this.d = null;
                    throw e;
                }
            } catch (AppKeyVendorError e2) {
                throw e2;
            } catch (Exception e3) {
                throw new AppKeyVendorError.Failed(6, e3, null);
            }
        } catch (Exception e4) {
            if (e4 instanceof AppKeyVendorError) {
                try {
                    try {
                        if (a()) {
                            try {
                                PrivateKey privateKey2 = this.d;
                                if (privateKey2 == null) {
                                    KeyStore keyStore2 = KeyStore.getInstance("AndroidKeyStore");
                                    keyStore2.load(null);
                                    Key key2 = keyStore2.getKey("pickle.app.key", null);
                                    privateKey2 = key2 instanceof PrivateKey ? (PrivateKey) key2 : null;
                                    if (privateKey2 == null) {
                                        throw new AppKeyVendorError.Failed(7, null, null);
                                    }
                                    this.d = privateKey2;
                                }
                                return b(privateKey2, bArr);
                            } catch (AppKeyVendorError e5) {
                                throw e5;
                            } catch (Exception e6) {
                                throw new AppKeyVendorError.Failed(6, e6, null);
                            }
                        }
                    } catch (Exception e7) {
                        if (e7 instanceof AppKeyVendorError) {
                            throw new AppKeyVendorError.Invalidated((AppKeyVendorError) e7);
                        }
                        throw e7;
                    }
                } catch (AppKeyVendorError e8) {
                    this.d = null;
                    throw e8;
                }
            }
            throw e4;
        }
    }
}
