package defpackage;

import android.content.Context;
import android.security.keystore.StrongBoxUnavailableException;
import android.security.keystore.UserNotAuthenticatedException;
import com.pickle.client.secure.SecureBridgeError;
import io.jsonwebtoken.JwsHeader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.cert.CertPathBuilder;
import java.security.cert.CertStore;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.CollectionCertStoreParameters;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPublicKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class goa {
    public static final Set a = x40.O(new String[]{"randomBytes", "sha256", "sha384", "sha512", "hmac", "hkdf", "x25519PublicKey", "x25519", "ed25519PublicKey", "ed25519Sign", "ed25519Verify", "ecdsaVerify", "rsaVerify", "aeadSeal", "aeadOpen", "hpkeSeal", "hpkeOpen", "x509Verify", "x509PublicKey", "secureEnclaveAvailable", "secureEnclaveP256Create", "secureEnclaveP256PublicKey", "secureEnclaveP256Sign"});
    public static final SecureRandom b = new SecureRandom();

    public static byte[] a(int i, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, String str) throws SecureBridgeError {
        try {
            if (bArr2.length < 12) {
                throw new IllegalArgumentException("nonce");
            }
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(i, new SecretKeySpec(bArr, "AES"), new GCMParameterSpec(128, bArr2));
            cipher.updateAAD(bArr3);
            byte[] bArrDoFinal = cipher.doFinal(bArr4);
            bArrDoFinal.getClass();
            return bArrDoFinal;
        } catch (Exception unused) {
            g8a.m("crypto_failed", str);
            return null;
        }
    }

    public static z64 b(String str) throws SecureBridgeError {
        int iHashCode = str.hashCode();
        if (iHashCode != -903629273) {
            if (iHashCode != -903628221) {
                if (iHashCode == -903626518 && str.equals("sha512")) {
                    return new i4a();
                }
            } else if (str.equals("sha384")) {
                return new g4a();
            }
        } else if (str.equals("sha256")) {
            return new f4a();
        }
        g8a.m("invalid_argument", "unknown rsa scheme");
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x0108  */
    /* JADX WARN: Code duplicated, block: B:57:0x01af  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:61:0x01bd  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static b c(String str, eoa eoaVar, yaa yaaVar) {
        byte[] bArrSign;
        ri4 ri4Var;
        byte[] bArrA;
        byte[] bArrA2;
        lr8 lr8Var;
        KeyPair keyPairGenerateKeyPair;
        oj9 oj9VarL;
        p6b kj9Var;
        String str2;
        pg4 pg4Var;
        String str3;
        lr8 lr8Var2;
        SecureRandom secureRandom = b;
        b bVar = null;
        boolean zF = false;
        switch (str.hashCode()) {
            case -2111959984:
                if (str.equals("x509PublicKey")) {
                    PublicKey publicKey = d(eoaVar.b("certificate"), "certificate").getPublicKey();
                    if (publicKey instanceof ECPublicKey) {
                        ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
                        return new c(jq7.g(new lr8("algorithm", tn6.c("ec")), new lr8("bits", tn6.b(Integer.valueOf(eCPublicKey.getParams().getCurve().getField().getFieldSize()))), new lr8("publicKey", f(j(eCPublicKey)))));
                    }
                    if (!(publicKey instanceof RSAPublicKey)) {
                        g8a.m("crypto_failed", "certificate public key is unavailable");
                        return null;
                    }
                    lr8 lr8Var3 = new lr8("algorithm", tn6.c("rsa"));
                    RSAPublicKey rSAPublicKey = (RSAPublicKey) publicKey;
                    lr8 lr8Var4 = new lr8("bits", tn6.b(Integer.valueOf(rSAPublicKey.getModulus().bitLength())));
                    BigInteger modulus = rSAPublicKey.getModulus();
                    BigInteger publicExponent = rSAPublicKey.getPublicExponent();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    new an3(new g0(modulus), new g0(publicExponent)).n(new pm7(byteArrayOutputStream), true);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArray.getClass();
                    return new c(jq7.g(lr8Var3, lr8Var4, new lr8("publicKey", f(byteArray))));
                }
                bVar = null;
                int i = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case -1224558828:
                if (str.equals("ed25519Verify")) {
                    try {
                        ri4 ri4Var2 = new ri4(eoaVar.b("publicKey"));
                        byte[] bArrB = eoaVar.b("message");
                        byte[] bArrB2 = eoaVar.b("signature");
                        try {
                            si4 si4Var = new si4();
                            ((rk3) tk3.d.get()).getClass();
                            si4Var.reset();
                            si4Var.write(bArrB, 0, bArrB.length);
                            zF = si4Var.f(ri4Var2, bArrB2);
                            break;
                        } catch (Exception unused) {
                        }
                        return tn6.a(Boolean.valueOf(zF));
                    } catch (IllegalArgumentException unused2) {
                        g8a.m("invalid_argument", "publicKey must be a 32 byte Ed25519 public key");
                        return null;
                    }
                }
                bVar = null;
                int i2 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case -1027123033:
                if (str.equals("secureEnclaveP256Sign")) {
                    byte[] bArrB3 = eoaVar.b("key");
                    byte[] bArrB4 = eoaVar.b("message");
                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                    keyStore.load(null);
                    String str4 = new String(bArrB3, zq1.a);
                    if (!zob.t(str4, "pickle.secure.device.", false)) {
                        g8a.m("invalid_argument", "key must be a Secure Enclave key of this device");
                        return null;
                    }
                    Key key = keyStore.getKey(str4, null);
                    PrivateKey privateKey = key instanceof PrivateKey ? (PrivateKey) key : null;
                    if (privateKey == null) {
                        g8a.m("invalid_argument", "key must be a Secure Enclave key of this device");
                        return null;
                    }
                    try {
                        try {
                            Signature signature = Signature.getInstance("SHA256withECDSA");
                            signature.initSign(privateKey);
                            signature.update(bArrB4);
                            bArrSign = signature.sign();
                            bArrSign.getClass();
                            break;
                        } catch (UserNotAuthenticatedException unused3) {
                            if (!((Boolean) ((yy) yaaVar.c).invoke("")).booleanValue()) {
                                throw new SecureBridgeError("crypto_failed", "secure enclave signing failed");
                            }
                            Signature signature2 = Signature.getInstance("SHA256withECDSA");
                            signature2.initSign(privateKey);
                            signature2.update(bArrB4);
                            bArrSign = signature2.sign();
                            bArrSign.getClass();
                        }
                        return f(bArrSign);
                    } catch (SecureBridgeError e) {
                        throw e;
                    } catch (Exception unused4) {
                        g8a.m("crypto_failed", "secure enclave signing failed");
                        return null;
                    }
                }
                bVar = null;
                int i3 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case -903629273:
                if (str.equals("sha256")) {
                    byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(eoaVar.b("data"));
                    bArrDigest.getClass();
                    return f(bArrDigest);
                }
                bVar = null;
                int i4 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case -903628221:
                if (str.equals("sha384")) {
                    byte[] bArrDigest2 = MessageDigest.getInstance("SHA-384").digest(eoaVar.b("data"));
                    bArrDigest2.getClass();
                    return f(bArrDigest2);
                }
                bVar = null;
                int i5 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case -903626518:
                if (str.equals("sha512")) {
                    byte[] bArrDigest3 = MessageDigest.getInstance("SHA-512").digest(eoaVar.b("data"));
                    bArrDigest3.getClass();
                    return f(bArrDigest3);
                }
                bVar = null;
                int i6 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case -811661694:
                if (str.equals("x25519")) {
                    try {
                        try {
                            byte[] bArr = new byte[32];
                            try {
                                new q2d(eoaVar.b("privateKey")).c(new r2d(eoaVar.b("publicKey")), bArr, 0);
                                return f(bArr);
                            } catch (Exception unused5) {
                                int i7 = SecureBridgeError.c;
                                g8a.m("crypto_failed", "x25519 key agreement failed");
                                return null;
                            }
                        } catch (IllegalArgumentException unused6) {
                            g8a.m("invalid_argument", "publicKey must be a 32 byte X25519 public key");
                            return null;
                        }
                    } catch (IllegalArgumentException unused7) {
                        g8a.m("invalid_argument", "privateKey must be a 32 byte X25519 private key");
                        return null;
                    }
                }
                bVar = null;
                int i8 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case -726176408:
                if (str.equals("randomBytes")) {
                    long jF = eoaVar.f("n");
                    if (1 > jF || jF >= 1025) {
                        g8a.m("invalid_argument", "n must be 1...1024");
                        return null;
                    }
                    byte[] bArr2 = new byte[(int) jF];
                    try {
                        secureRandom.nextBytes(bArr2);
                        return f(bArr2);
                    } catch (Exception unused8) {
                        int i9 = SecureBridgeError.c;
                        g8a.m("crypto_failed", "random source unavailable");
                        return null;
                    }
                }
                bVar = null;
                int i10 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case -531925317:
                if (str.equals("ed25519PublicKey")) {
                    byte[] bArrB5 = eoaVar.b("seed");
                    try {
                        if (bArrB5.length != 32) {
                            throw new IllegalArgumentException("'buf' must have length 32");
                        }
                        byte[] bArr3 = new byte[32];
                        System.arraycopy(bArrB5, 0, bArr3, 0, 32);
                        synchronized (bArr3) {
                            ri4Var = new ri4(mze.g(bArr3));
                            break;
                        }
                        return f(ri4Var.getEncoded());
                    } catch (IllegalArgumentException unused9) {
                        g8a.m("invalid_argument", "seed must be a 32 byte Ed25519 seed");
                        return null;
                    }
                }
                bVar = null;
                int i11 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case -430686671:
                if (str.equals("aeadOpen")) {
                    byte[] bArrB6 = eoaVar.b("key");
                    byte[] bArrB7 = eoaVar.b("nonce");
                    byte[] bArrG = eoaVar.g("aad");
                    byte[] bArrB8 = eoaVar.b("ciphertext");
                    if (bArrB8.length < 16) {
                        g8a.m("invalid_argument", "ciphertext is shorter than the tag");
                        return null;
                    }
                    String strJ = eoaVar.j(JwsHeader.ALGORITHM);
                    if (strJ.equals("chacha20poly1305")) {
                        bArrA = e(false, bArrB6, bArrB7, bArrG, bArrB8, "chacha20poly1305 open failed");
                    } else {
                        if (!strJ.equals("aes256gcm")) {
                            g8a.m("invalid_argument", "alg must be chacha20poly1305 or aes256gcm");
                            return null;
                        }
                        bArrA = a(2, bArrB6, bArrB7, bArrG, bArrB8, "aes256gcm open failed");
                    }
                    return f(bArrA);
                }
                bVar = null;
                int i12 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case -430578204:
                if (str.equals("aeadSeal")) {
                    byte[] bArrB9 = eoaVar.b("key");
                    byte[] bArrB10 = eoaVar.b("nonce");
                    byte[] bArrG2 = eoaVar.g("aad");
                    byte[] bArrB11 = eoaVar.b("plaintext");
                    String strJ2 = eoaVar.j(JwsHeader.ALGORITHM);
                    if (strJ2.equals("chacha20poly1305")) {
                        bArrA2 = e(true, bArrB9, bArrB10, bArrG2, bArrB11, "chacha20poly1305 seal failed");
                    } else {
                        if (!strJ2.equals("aes256gcm")) {
                            g8a.m("invalid_argument", "alg must be chacha20poly1305 or aes256gcm");
                            return null;
                        }
                        bArrA2 = a(1, bArrB9, bArrB10, bArrG2, bArrB11, "aes256gcm seal failed");
                    }
                    return f(bArrA2);
                }
                bVar = null;
                int i13 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case -421315884:
                if (str.equals("x25519PublicKey")) {
                    try {
                        byte[] bArrE = hrd.e(new q2d(eoaVar.b("privateKey")).b().b);
                        bArrE.getClass();
                        return f(bArrE);
                    } catch (IllegalArgumentException unused10) {
                        g8a.m("invalid_argument", "privateKey must be a 32 byte X25519 private key");
                        return null;
                    }
                }
                bVar = null;
                int i14 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case -327616744:
                if (str.equals("ed25519Sign")) {
                    try {
                        oi4 oi4Var = new oi4(eoaVar.b("seed"));
                        byte[] bArrB12 = eoaVar.b("message");
                        try {
                            si4 si4Var2 = new si4();
                            ((rk3) tk3.d.get()).getClass();
                            si4Var2.reset();
                            si4Var2.write(bArrB12, 0, bArrB12.length);
                            return f(si4Var2.a(oi4Var));
                        } catch (Exception unused11) {
                            g8a.m("crypto_failed", "ed25519 signing failed");
                            return null;
                        }
                    } catch (IllegalArgumentException unused12) {
                        g8a.m("invalid_argument", "seed must be a 32 byte Ed25519 seed");
                        return null;
                    }
                }
                bVar = null;
                int i15 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case -303623358:
                if (str.equals("secureEnclaveAvailable")) {
                    return tn6.a(Boolean.valueOf(yaaVar.g()));
                }
                bVar = null;
                int i16 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case 3204293:
                if (str.equals("hkdf")) {
                    byte[] bArrB13 = eoaVar.b("ikm");
                    byte[] bArrG3 = eoaVar.g("salt");
                    byte[] bArrG4 = eoaVar.g("info");
                    long jF2 = eoaVar.f("length");
                    if (1 > jF2 || jF2 >= 16321) {
                        g8a.m("invalid_argument", "length out of range");
                        return null;
                    }
                    String strG = g(eoaVar.j("hash"));
                    int i17 = (int) jF2;
                    int digestLength = MessageDigest.getInstance(strG).getDigestLength();
                    if (bArrG3.length == 0) {
                        bArrG3 = new byte[digestLength];
                    }
                    byte[] bArrH = h(strG, bArrG3, bArrB13);
                    byte[] bArr4 = new byte[i17];
                    byte[] bArrH2 = new byte[0];
                    int i18 = 0;
                    int i19 = 1;
                    while (i18 < i17) {
                        bArrH2 = h(strG, bArrH, x40.E(x40.E(bArrH2, bArrG4), new byte[]{(byte) i19}));
                        int iMin = Math.min(bArrH2.length, i17 - i18);
                        System.arraycopy(bArrH2, 0, bArr4, i18, iMin);
                        i18 += iMin;
                        i19++;
                    }
                    return f(bArr4);
                }
                bVar = null;
                int i110 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case 3206119:
                if (str.equals("hmac")) {
                    return f(h(g(eoaVar.j("hash")), eoaVar.b("key"), eoaVar.b("data")));
                }
                bVar = null;
                int i111 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case 244912543:
                if (str.equals("x509Verify")) {
                    X509Certificate x509CertificateD = d(eoaVar.b("leaf"), "leaf");
                    List listC = eoaVar.c("intermediates");
                    ArrayList arrayList = new ArrayList(kv2.d(listC, 10));
                    Iterator it = listC.iterator();
                    while (it.hasNext()) {
                        arrayList.add(d((byte[]) it.next(), "intermediates"));
                    }
                    List listC2 = eoaVar.c("anchors");
                    ArrayList arrayList2 = new ArrayList(kv2.d(listC2, 10));
                    Iterator it2 = listC2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(d((byte[]) it2.next(), "anchors"));
                    }
                    if (arrayList2.isEmpty()) {
                        g8a.m("invalid_argument", "anchors must not be empty");
                        return null;
                    }
                    X509CertSelector x509CertSelector = new X509CertSelector();
                    x509CertSelector.setCertificate(x509CertificateD);
                    try {
                        ArrayList arrayList3 = new ArrayList(kv2.d(arrayList2, 10));
                        int size = arrayList2.size();
                        int i20 = 0;
                        while (i20 < size) {
                            Object obj = arrayList2.get(i20);
                            i20++;
                            arrayList3.add(new TrustAnchor((X509Certificate) obj, null));
                        }
                        PKIXBuilderParameters pKIXBuilderParameters = new PKIXBuilderParameters((Set<TrustAnchor>) jv2.A0(arrayList3), x509CertSelector);
                        pKIXBuilderParameters.setRevocationEnabled(false);
                        pKIXBuilderParameters.addCertStore(CertStore.getInstance("Collection", new CollectionCertStoreParameters(jv2.f0(arrayList, x509CertificateD))));
                        Double dH = eoaVar.h("atEpochS");
                        if (dH != null) {
                            pKIXBuilderParameters.setDate(new Date((long) (dH.doubleValue() * 1000.0d)));
                        }
                        CertPathBuilder.getInstance("PKIX").build(pKIXBuilderParameters);
                        lr8Var = new lr8(Boolean.TRUE, "");
                        break;
                    } catch (Exception e2) {
                        Boolean bool = Boolean.FALSE;
                        String message = e2.getMessage();
                        if (message == null) {
                            message = e2.getClass().getSimpleName();
                        }
                        lr8Var = new lr8(bool, message);
                    }
                    Boolean bool2 = (Boolean) lr8Var.a;
                    return new c(jq7.g(new lr8("ok", tn6.a(bool2)), new lr8("error", tn6.c(bool2.booleanValue() ? "" : (String) lr8Var.b))));
                }
                bVar = null;
                int i112 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case 327420262:
                if (str.equals("secureEnclaveP256Create")) {
                    boolean zD = rg6.d(eoaVar.a("userPresence"), Boolean.TRUE);
                    if (!yaaVar.g()) {
                        g8a.m("secure_enclave_unavailable", "");
                        return null;
                    }
                    byte[] bArr5 = new byte[8];
                    secureRandom.nextBytes(bArr5);
                    String strConcat = "pickle.secure.device.".concat(x40.C(bArr5, "", new foa(0), 30));
                    boolean zHasSystemFeature = ((Context) yaaVar.b).getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore");
                    KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
                    try {
                        try {
                            keyPairGenerator.initialize(yaa.J(strConcat, zHasSystemFeature, zD));
                            keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                        } catch (Exception unused13) {
                            g8a.m("crypto_failed", "secure enclave key creation failed");
                            return null;
                        }
                        break;
                    } catch (StrongBoxUnavailableException unused14) {
                        keyPairGenerator.initialize(yaa.J(strConcat, false, zD));
                        keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                    }
                    PublicKey publicKey2 = keyPairGenerateKeyPair.getPublic();
                    ECPublicKey eCPublicKey2 = publicKey2 instanceof ECPublicKey ? (ECPublicKey) publicKey2 : null;
                    if (eCPublicKey2 == null) {
                        g8a.m("crypto_failed", "secure enclave key creation failed");
                        return null;
                    }
                    byte[] bytes = strConcat.getBytes(zq1.a);
                    bytes.getClass();
                    return new c(jq7.g(new lr8("key", f(bytes)), new lr8("publicKey", f(j(eCPublicKey2)))));
                }
                bVar = null;
                int i113 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case 343904716:
                if (str.equals("hpkeOpen")) {
                    jk5 jk5Var = (jk5) i(eoaVar).b;
                    byte[] bArrB14 = eoaVar.b("recipientPrivateKey");
                    byte[] bArrB15 = eoaVar.b("enc");
                    byte[] bArrG5 = eoaVar.g("info");
                    byte[] bArrG6 = eoaVar.g("aad");
                    byte[] bArrB16 = eoaVar.b("ciphertext");
                    try {
                        return f(((g) jk5Var.a((byte) 0, jk5Var.d.a(bArrB15, jk5Var.d.b(bArrB14)), bArrG5).a).a(bArrB16.length, false, bArrG6, bArrB16));
                    } catch (Exception unused15) {
                        g8a.m("crypto_failed", "hpke open failed");
                        return null;
                    }
                }
                bVar = null;
                int i114 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case 344013183:
                if (str.equals("hpkeSeal")) {
                    jk5 jk5Var2 = (jk5) i(eoaVar).b;
                    byte[] bArrB17 = eoaVar.b("recipientPublicKey");
                    byte[] bArrG7 = eoaVar.g("info");
                    byte[] bArrG8 = eoaVar.g("aad");
                    byte[] bArrB18 = eoaVar.b("plaintext");
                    try {
                        byte[][] bArrD = jk5Var2.d.d(jk5Var2.d.c(bArrB17));
                        byte[][] bArr6 = {((g) jk5Var2.a((byte) 0, bArrD[0], bArrG7).a).a(bArrB18.length, true, bArrG8, bArrB18), hrd.e(bArrD[1])};
                        byte[] bArr7 = bArr6[1];
                        bArr7.getClass();
                        lr8 lr8Var5 = new lr8("enc", f(bArr7));
                        byte[] bArr8 = bArr6[0];
                        bArr8.getClass();
                        return new c(jq7.g(lr8Var5, new lr8("ciphertext", f(bArr8))));
                    } catch (Exception unused16) {
                        g8a.m("crypto_failed", "hpke seal failed");
                        return null;
                    }
                }
                bVar = null;
                int i115 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case 1154922124:
                if (str.equals("secureEnclaveP256PublicKey")) {
                    byte[] bArrB19 = eoaVar.b("key");
                    KeyStore keyStore2 = KeyStore.getInstance("AndroidKeyStore");
                    keyStore2.load(null);
                    String str5 = new String(bArrB19, zq1.a);
                    if (!zob.t(str5, "pickle.secure.device.", false)) {
                        g8a.m("invalid_argument", "key must be a Secure Enclave key of this device");
                        return null;
                    }
                    Certificate certificate = keyStore2.getCertificate(str5);
                    PublicKey publicKey3 = certificate != null ? certificate.getPublicKey() : null;
                    ECPublicKey eCPublicKey3 = publicKey3 instanceof ECPublicKey ? (ECPublicKey) publicKey3 : null;
                    if (eCPublicKey3 != null) {
                        return f(j(eCPublicKey3));
                    }
                    g8a.m("invalid_argument", "key must be a Secure Enclave key of this device");
                    return null;
                }
                bVar = null;
                int i116 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case 1415741145:
                if (str.equals("rsaVerify")) {
                    try {
                        q0 q0VarS = q0.s(eoaVar.b("publicKey"));
                        try {
                            try {
                                oj9VarL = oj9.l(vqb.l(q0VarS).n());
                            } catch (Exception unused17) {
                                g8a.m("invalid_argument", "publicKey must be a PKCS#1 or SPKI RSA public key");
                                return null;
                            }
                            break;
                        } catch (Exception unused18) {
                            oj9VarL = oj9.l(q0VarS);
                            break;
                        }
                        lj9 lj9Var = new lj9(false, oj9VarL.a, oj9VarL.b, 0);
                        List listX = sob.X(eoaVar.j("scheme"), new char[]{'-'}, 2);
                        if (listX.size() != 2 || (!rg6.d(listX.get(0), "pkcs1") && !rg6.d(listX.get(0), "pss"))) {
                            g8a.m("invalid_argument", "unknown rsa scheme");
                            return null;
                        }
                        z64 z64VarB = b((String) listX.get(1));
                        if (rg6.d(listX.get(0), "pss")) {
                            r26 r26Var = new r26(15, false);
                            z64 z64VarB2 = b((String) listX.get(1));
                            int iF = z64VarB.f();
                            up8 up8Var = new up8();
                            up8Var.d = r26Var;
                            up8Var.a = z64VarB;
                            up8Var.b = z64VarB;
                            up8Var.c = z64VarB2;
                            int iF2 = z64VarB.f();
                            up8Var.e = iF2;
                            up8Var.f = z64VarB2.f();
                            up8Var.g = iF;
                            byte[] bArr9 = new byte[iF];
                            up8Var.i = new byte[iF + 8 + iF2];
                            up8Var.k = (byte) -68;
                            kj9Var = up8Var;
                        } else {
                            kj9Var = new kj9(z64VarB);
                        }
                        byte[] bArrB20 = eoaVar.b("message");
                        byte[] bArrB21 = eoaVar.b("signature");
                        try {
                            kj9Var.a(lj9Var);
                            kj9Var.c(bArrB20, bArrB20.length);
                            zF = kj9Var.b(bArrB21);
                            break;
                        } catch (Exception unused19) {
                        }
                        return tn6.a(Boolean.valueOf(zF));
                    } catch (Exception unused20) {
                        int i21 = SecureBridgeError.c;
                        g8a.m("invalid_argument", "publicKey must be a PKCS#1 or SPKI RSA public key");
                        return null;
                    }
                }
                int i117 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            case 1866838509:
                if (str.equals("ecdsaVerify")) {
                    String strJ3 = eoaVar.j("curve");
                    byte[] bArrB22 = eoaVar.b("publicKey");
                    byte[] bArrB23 = eoaVar.b("message");
                    byte[] bArrB24 = eoaVar.b("signature");
                    String strI = eoaVar.i("format");
                    if (strI == null) {
                        strI = "raw";
                    }
                    boolean zEquals = strI.equals("der");
                    int iHashCode = strJ3.hashCode();
                    if (iHashCode == 3386339) {
                        if (strJ3.equals("p256")) {
                            str2 = "secp256r1";
                            d3d d3dVarE = xl3.e(str2);
                            pg4Var = d3dVarE.b.a;
                            qg4 qg4Var = new qg4(pg4Var, d3dVarE.c.l(), d3dVarE.d, d3dVarE.e, hrd.e(d3dVarE.b.b));
                            if (bArrB22.length == (((pg4Var.l() + 7) / 8) * 2) + 1) {
                            }
                            int i22 = SecureBridgeError.c;
                            if (strJ3.equals("p256")) {
                                str3 = "P-256";
                            } else if (strJ3.equals("p384")) {
                                str3 = "P-384";
                            } else {
                                str3 = "P-521";
                            }
                            g8a.m("invalid_argument", oe9.m("publicKey must be an X9.63 ", str3, " public key"));
                            return null;
                        }
                        g8a.m("invalid_argument", "curve must be p256, p384 or p521");
                        return null;
                    }
                    if (iHashCode == 3387391) {
                        if (strJ3.equals("p384")) {
                            str2 = "secp384r1";
                            d3d d3dVarE2 = xl3.e(str2);
                            pg4Var = d3dVarE2.b.a;
                            qg4 qg4Var2 = new qg4(pg4Var, d3dVarE2.c.l(), d3dVarE2.d, d3dVarE2.e, hrd.e(d3dVarE2.b.b));
                            if (bArrB22.length == (((pg4Var.l() + 7) / 8) * 2) + 1) {
                            }
                            int i23 = SecureBridgeError.c;
                            if (strJ3.equals("p256")) {
                                str3 = "P-256";
                            } else if (strJ3.equals("p384")) {
                                str3 = "P-384";
                            } else {
                                str3 = "P-521";
                            }
                            g8a.m("invalid_argument", oe9.m("publicKey must be an X9.63 ", str3, " public key"));
                            return null;
                        }
                        g8a.m("invalid_argument", "curve must be p256, p384 or p521");
                        return null;
                    }
                    if (iHashCode == 3389124 && strJ3.equals("p521")) {
                        str2 = "secp521r1";
                        d3d d3dVarE3 = xl3.e(str2);
                        pg4Var = d3dVarE3.b.a;
                        qg4 qg4Var3 = new qg4(pg4Var, d3dVarE3.c.l(), d3dVarE3.d, d3dVarE3.e, hrd.e(d3dVarE3.b.b));
                        if (bArrB22.length == (((pg4Var.l() + 7) / 8) * 2) + 1 || bArrB22[0] != 4) {
                            int i24 = SecureBridgeError.c;
                            if (strJ3.equals("p256")) {
                                str3 = "P-256";
                            } else if (strJ3.equals("p384")) {
                                str3 = "P-384";
                            } else {
                                str3 = "P-521";
                            }
                            g8a.m("invalid_argument", oe9.m("publicKey must be an X9.63 ", str3, " public key"));
                            return null;
                        }
                        try {
                            kh4 kh4Var = new kh4(pg4Var.g(bArrB22), qg4Var3);
                            byte[] bArrDigest4 = MessageDigest.getInstance(g(eoaVar.j("hash"))).digest(bArrB23);
                            bArrDigest4.getClass();
                            int iL = (pg4Var.l() + 7) / 8;
                            if (zEquals) {
                                try {
                                    t0 t0VarX = t0.x(q0.s(bArrB24));
                                    if (t0VarX.size() != 2) {
                                        lr8Var2 = null;
                                    } else {
                                        lr8Var2 = new lr8(g0.v(t0VarX.y(0)).w(), g0.v(t0VarX.y(1)).w());
                                    }
                                } catch (Exception unused21) {
                                }
                            } else if (bArrB24.length != iL * 2) {
                                lr8Var2 = null;
                            } else {
                                lr8Var2 = new lr8(new BigInteger(1, x40.q(bArrB24, 0, iL)), new BigInteger(1, x40.q(bArrB24, iL, bArrB24.length)));
                            }
                            if (lr8Var2 != null) {
                                BigInteger bigInteger = (BigInteger) lr8Var2.a;
                                BigInteger bigInteger2 = (BigInteger) lr8Var2.b;
                                try {
                                    yn7 yn7Var = new yn7(24);
                                    yn7Var.b = kh4Var;
                                    njf.a(((qg4) kh4Var.b).a);
                                    ((rk3) tk3.d.get()).getClass();
                                    zF = yn7Var.M(bArrDigest4, bigInteger, bigInteger2);
                                    break;
                                } catch (Exception unused22) {
                                }
                            }
                            return tn6.a(Boolean.valueOf(zF));
                        } catch (IllegalArgumentException unused23) {
                            int i25 = SecureBridgeError.c;
                            g8a.m("invalid_argument", oe9.m("publicKey must be an X9.63 ", strJ3.equals("p256") ? "P-256" : strJ3.equals("p384") ? "P-384" : "P-521", " public key"));
                            return null;
                        }
                    }
                    g8a.m("invalid_argument", "curve must be p256, p384 or p521");
                    return null;
                }
                int i118 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
            default:
                int i119 = SecureBridgeError.c;
                g8a.m("invalid_argument", "unknown crypto operation ".concat(str));
                return bVar;
        }
    }

    public static X509Certificate d(byte[] bArr, String str) throws SecureBridgeError {
        try {
            Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr));
            certificateGenerateCertificate.getClass();
            return (X509Certificate) certificateGenerateCertificate;
        } catch (Exception unused) {
            int i = SecureBridgeError.c;
            g8a.m("invalid_argument", str.concat(" must be a DER X.509 certificate"));
            return null;
        }
    }

    public static byte[] e(boolean z, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, String str) throws SecureBridgeError {
        try {
            zn1 zn1Var = new zn1();
            kr6 kr6Var = new kr6(bArr, bArr.length);
            i iVar = new i();
            iVar.c = kr6Var;
            iVar.b = hrd.e(bArr2);
            iVar.d = 128;
            iVar.a = hrd.e(bArr3);
            zn1Var.c(z, iVar);
            byte[] bArr5 = new byte[zn1Var.e(bArr4.length)];
            int iB = zn1Var.b(bArr4.length, bArr4, bArr5);
            return Arrays.copyOf(bArr5, iB + zn1Var.a(bArr5, iB));
        } catch (Exception unused) {
            g8a.m("crypto_failed", str);
            return null;
        }
    }

    public static d f(byte[] bArr) {
        String strEncodeToString = Base64.getUrlEncoder().withoutPadding().encodeToString(bArr);
        strEncodeToString.getClass();
        return tn6.c(strEncodeToString);
    }

    public static String g(String str) throws SecureBridgeError {
        int iHashCode = str.hashCode();
        if (iHashCode != -903629273) {
            if (iHashCode != -903628221) {
                if (iHashCode == -903626518 && str.equals("sha512")) {
                    return "SHA-512";
                }
            } else if (str.equals("sha384")) {
                return "SHA-384";
            }
        } else if (str.equals("sha256")) {
            return "SHA-256";
        }
        g8a.m("invalid_argument", "hash must be sha256, sha384 or sha512");
        return null;
    }

    public static byte[] h(String str, byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, InvalidKeyException {
        String strConcat = "Hmac".concat(zob.q(str, "-", ""));
        Mac mac = Mac.getInstance(strConcat);
        if (bArr.length == 0) {
            bArr = new byte[1];
        }
        mac.init(new SecretKeySpec(bArr, strConcat));
        byte[] bArrDoFinal = mac.doFinal(bArr2);
        bArrDoFinal.getClass();
        return bArrDoFinal;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    /* JADX WARN: Code duplicated, block: B:36:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x008f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00aa  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009f, code lost:
    
        if (r10.equals("aes128gcm") != false) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.lr8 i(defpackage.eoa r10) throws com.pickle.client.secure.SecureBridgeError {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.goa.i(eoa):lr8");
    }

    public static byte[] j(ECPublicKey eCPublicKey) {
        int fieldSize = (eCPublicKey.getParams().getCurve().getField().getFieldSize() + 7) / 8;
        byte[] bArr = {4};
        BigInteger affineX = eCPublicKey.getW().getAffineX();
        affineX.getClass();
        byte[] byteArray = affineX.toByteArray();
        if (byteArray.length > fieldSize) {
            byteArray = x40.q(byteArray, byteArray.length - fieldSize, byteArray.length);
        }
        byte[] bArrE = x40.E(bArr, x40.E(new byte[fieldSize - byteArray.length], byteArray));
        BigInteger affineY = eCPublicKey.getW().getAffineY();
        affineY.getClass();
        byte[] byteArray2 = affineY.toByteArray();
        if (byteArray2.length > fieldSize) {
            byteArray2 = x40.q(byteArray2, byteArray2.length - fieldSize, byteArray2.length);
        }
        return x40.E(bArrE, x40.E(new byte[fieldSize - byteArray2.length], byteArray2));
    }
}
