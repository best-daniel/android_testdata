package com.stytch.sdk.common;

import android.content.Context;
import com.stytch.sdk.common.errors.StytchChallengeSigningFailed;
import com.stytch.sdk.common.errors.StytchMissingPublicKeyError;
import com.stytch.sdk.common.extensions.ByteArrayExtKt;
import com.stytch.sdk.common.extensions.ContextExtKt;
import com.stytch.sdk.common.extensions.StringExtKt;
import defpackage.c51;
import defpackage.h9d;
import defpackage.hrd;
import defpackage.i46;
import defpackage.io8;
import defpackage.jmc;
import defpackage.kn;
import defpackage.kv2;
import defpackage.lr8;
import defpackage.m68;
import defpackage.mze;
import defpackage.n1f;
import defpackage.ny7;
import defpackage.o6b;
import defpackage.oi4;
import defpackage.oq3;
import defpackage.or6;
import defpackage.qd;
import defpackage.qp9;
import defpackage.qt6;
import defpackage.rd;
import defpackage.ri4;
import defpackage.rk3;
import defpackage.rr3;
import defpackage.rt6;
import defpackage.s16;
import defpackage.si4;
import defpackage.st6;
import defpackage.tk3;
import defpackage.v99;
import defpackage.vq6;
import defpackage.wq6;
import defpackage.x08;
import defpackage.x23;
import defpackage.x99;
import defpackage.z99;
import defpackage.zob;
import defpackage.zq1;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class EncryptionManager {
    public static final int $stable;
    public static final EncryptionManager INSTANCE = new EncryptionManager();
    private static final String KEY_ALIAS = "Stytch RSA 2048";
    public static final String KEY_PREFERENCES_FILE_NAME = "stytch_secured_pref";
    public static final String MASTER_KEY_ALIAS = "stytch_master_key";
    private static final String MASTER_KEY_URI = "android-keystore://stytch_master_key";
    private static final int MAX_KEY_GEN_ATTEMPTS = 3;
    private static qd aead;
    private static kn keysetManager;

    static {
        rd.a();
        o6b.a();
        $stable = 8;
    }

    private EncryptionManager() {
    }

    private final String convertToBase64UrlEncoded(String str) {
        return zob.q(zob.q(zob.q(ByteArrayExtKt.toBase64EncodedString(StringExtKt.hexStringToByteArray(str)), "+", "-"), "/", "_"), "=", "");
    }

    private final kn getOrGenerateNewAES256KeysetManager(Context context, KeyStore keyStore) throws KeyStoreException {
        try {
            x23 x23Var = new x23();
            x23Var.a = null;
            x23Var.b = null;
            x23Var.c = null;
            x23Var.d = null;
            x23Var.e = null;
            x23Var.f = null;
            if (context != null) {
                x23Var.a = context;
                x23Var.b = KEY_ALIAS;
                x23Var.c = KEY_PREFERENCES_FILE_NAME;
            } else {
                oq3.n("need an Android context");
            }
            x23Var.f = n1f.a();
            x23Var.d = MASTER_KEY_URI;
            return x23Var.b();
        } catch (KeyStoreException unused) {
            keyStore.deleteEntry(MASTER_KEY_ALIAS);
            ContextExtKt.clearPreferences(context, kv2.n(KEY_PREFERENCES_FILE_NAME, StorageHelperKt.STYTCH_PREFERENCES_FILE_NAME));
            return null;
        } catch (Exception unused2) {
            ContextExtKt.clearPreferences(context, kv2.n(KEY_PREFERENCES_FILE_NAME, StorageHelperKt.STYTCH_PREFERENCES_FILE_NAME));
            return null;
        }
    }

    private final String getSha256(String str) {
        byte[] bytes = str.getBytes(zq1.a);
        bytes.getClass();
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bytes);
        bArrDigest.getClass();
        String strConcat = "";
        for (byte b : bArrDigest) {
            strConcat = strConcat.concat(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1)));
        }
        return strConcat;
    }

    public final void createNewKeys(Context context, KeyStore keyStore) {
        i46 i46VarM;
        Class clsA;
        Object objC;
        Object objB;
        context.getClass();
        keyStore.getClass();
        kn orGenerateNewAES256KeysetManager = null;
        for (int i = 0; orGenerateNewAES256KeysetManager == null && i < 3; i++) {
            orGenerateNewAES256KeysetManager = getOrGenerateNewAES256KeysetManager(context, keyStore);
        }
        if (orGenerateNewAES256KeysetManager == null) {
            oq3.j("Unrecoverable error attempting to retrieve keys");
            return;
        }
        keysetManager = orGenerateNewAES256KeysetManager;
        synchronized (orGenerateNewAES256KeysetManager) {
            i46VarM = orGenerateNewAES256KeysetManager.b.m();
        }
        AtomicReference atomicReference = qp9.a;
        try {
            clsA = m68.b.a();
        } catch (GeneralSecurityException unused) {
            clsA = null;
        }
        if (clsA == null) {
            throw new GeneralSecurityException("No wrapper found for ".concat(qd.class.getName()));
        }
        List list = (List) i46VarM.b;
        or6 or6Var = or6.ENABLED;
        rt6 rt6Var = (rt6) i46VarM.d;
        int i2 = jmc.a;
        int iB = rt6Var.B();
        boolean z = true;
        int i3 = 0;
        boolean z2 = false;
        for (qt6 qt6Var : rt6Var.A()) {
            if (qt6Var.A() == or6Var) {
                if (!qt6Var.B()) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(qt6Var.y())));
                }
                if (qt6Var.z() == io8.UNKNOWN_PREFIX) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(qt6Var.y())));
                }
                if (qt6Var.A() == or6.UNKNOWN_STATUS) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(qt6Var.y())));
                }
                if (qt6Var.y() == iB) {
                    if (z2) {
                        s16.m("keyset contains multiple primary keys");
                        return;
                    }
                    z2 = true;
                }
                if (qt6Var.x().y() != vq6.ASYMMETRIC_PUBLIC) {
                    z = false;
                }
                i3++;
            }
        }
        if (i3 == 0) {
            s16.m("keyset must contain at least one ENABLED key");
            return;
        }
        if (!z2 && !z) {
            s16.m("keyset doesn't contain a valid primary key");
            return;
        }
        ny7 ny7Var = new ny7();
        ny7Var.b = new ConcurrentHashMap();
        ny7Var.a = clsA;
        ny7Var.d = x08.b;
        x08 x08Var = (x08) i46VarM.c;
        if (((ConcurrentHashMap) ny7Var.b) == null) {
            oq3.j("setAnnotations cannot be called after build");
            return;
        }
        ny7Var.d = x08Var;
        for (int i4 = 0; i4 < rt6Var.z(); i4++) {
            qt6 qt6VarY = rt6Var.y(i4);
            if (qt6VarY.A().equals(or6Var)) {
                try {
                    wq6 wq6VarX = qt6VarY.x();
                    AtomicReference atomicReference2 = qp9.a;
                    objC = qp9.c(wq6VarX.z(), wq6VarX.A(), clsA);
                } catch (GeneralSecurityException e) {
                    if (!e.getMessage().contains("No key manager found for key type ") && !e.getMessage().contains(" not supported by key manager of type ")) {
                        throw e;
                    }
                    objC = null;
                }
                if (list.get(i4) != null) {
                    try {
                        objB = qp9.b(((st6) list.get(i4)).a, clsA);
                    } catch (GeneralSecurityException unused2) {
                        objB = null;
                    }
                } else {
                    objB = null;
                }
                if (qt6VarY.y() == rt6Var.B()) {
                    ny7Var.e(objB, objC, qt6VarY, true);
                } else {
                    ny7Var.e(objB, objC, qt6VarY, false);
                }
            }
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ny7Var.b;
        if (concurrentHashMap == null) {
            oq3.j("build cannot be called twice");
            return;
        }
        x99 x99Var = (x99) ny7Var.c;
        x08 x08Var2 = (x08) ny7Var.d;
        Class cls = (Class) ny7Var.a;
        i46 i46Var = new i46(concurrentHashMap, x99Var, x08Var2, cls);
        ny7Var.b = null;
        AtomicReference atomicReference3 = qp9.a;
        HashMap map = ((v99) m68.b.a.get()).b;
        if (!map.containsKey(qd.class)) {
            rr3.i(qd.class, "No wrapper found for ");
            return;
        }
        z99 z99Var = (z99) map.get(qd.class);
        if (cls.equals(z99Var.a()) && z99Var.a().equals(cls)) {
            aead = (qd) z99Var.c(i46Var);
        } else {
            s16.m("Input primitive type of the wrapper doesn't match the type of primitives in the provided PrimitiveSet");
        }
    }

    public final String decryptString(String str) {
        qd qdVar;
        if (str == null || (qdVar = aead) == null) {
            return null;
        }
        byte[] bArrB = qdVar.b(StringExtKt.toBase64DecodedByteArray(str), null);
        bArrB.getClass();
        return new String(bArrB, zq1.a);
    }

    public final String deriveEd25519PublicKeyFromPrivateKeyBytes(byte[] bArr) throws StytchMissingPublicKeyError {
        h9d h9dVarG;
        bArr.getClass();
        try {
            byte[] bArr2 = new byte[32];
            System.arraycopy(bArr, 0, bArr2, 0, 32);
            synchronized (bArr2) {
                h9dVarG = mze.g(bArr2);
            }
            byte[] bArr3 = new byte[32];
            mze.e(h9dVarG, bArr3);
            return ByteArrayExtKt.toBase64EncodedString(bArr3);
        } catch (Exception e) {
            throw new StytchMissingPublicKeyError(e);
        }
    }

    public final String encryptCodeChallengeFromVerifier(String str) {
        str.getClass();
        return convertToBase64UrlEncoded(getSha256(str));
    }

    public final String encryptString(String str) {
        str.getClass();
        qd qdVar = aead;
        if (qdVar == null) {
            throw new Exception();
        }
        byte[] bytes = str.getBytes(zq1.a);
        bytes.getClass();
        byte[] bArrA = qdVar.a(c51.f(bytes, 0, bytes.length).i(), null);
        bArrA.getClass();
        return ByteArrayExtKt.toBase64EncodedString(bArrA);
    }

    public final String generateCodeVerifier() {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        return ByteArrayExtKt.toHexString(bArr);
    }

    public final lr8 generateEd25519KeyPair() throws StytchMissingPublicKeyError {
        ri4 ri4Var;
        try {
            SecureRandom secureRandom = new SecureRandom();
            ((rk3) tk3.d.get()).getClass();
            byte[] bArr = new byte[32];
            if (bArr.length != 32) {
                throw new IllegalArgumentException("k");
            }
            secureRandom.nextBytes(bArr);
            synchronized (bArr) {
                ri4Var = new ri4(mze.g(bArr));
            }
            String base64EncodedString = ByteArrayExtKt.toBase64EncodedString(ri4Var.getEncoded());
            byte[] bArrE = hrd.e(bArr);
            bArrE.getClass();
            return new lr8(base64EncodedString, ByteArrayExtKt.toBase64EncodedString(bArrE));
        } catch (Exception e) {
            throw new StytchMissingPublicKeyError(e);
        }
    }

    public final boolean isKeysetUsingKeystore() {
        boolean z;
        kn knVar = keysetManager;
        if (knVar != null) {
            synchronized (knVar) {
                z = knVar.a != null;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final String signEd25519Challenge(String str, String str2) throws StytchChallengeSigningFailed {
        str.getClass();
        str2.getClass();
        try {
            si4 si4Var = new si4();
            byte[] base64DecodedByteArray = StringExtKt.toBase64DecodedByteArray(str);
            oi4 oi4Var = new oi4(StringExtKt.toBase64DecodedByteArray(str2));
            ((rk3) tk3.d.get()).getClass();
            si4Var.reset();
            si4Var.write(base64DecodedByteArray, 0, base64DecodedByteArray.length);
            return ByteArrayExtKt.toBase64EncodedString(si4Var.a(oi4Var));
        } catch (Exception e) {
            throw new StytchChallengeSigningFailed(e);
        }
    }
}
