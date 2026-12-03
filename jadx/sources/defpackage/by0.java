package defpackage;

import java.security.AccessController;
import java.security.Provider;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class by0 extends Provider {
    public static final String[] A1;
    public static final String[] X;
    public static final String[] Y;
    public static final String[] Z;
    public static final String b;
    public static final HashMap c;
    public static final Class d;
    public static final String[] e;
    public static final String[] f;
    public static final ok3[] g;
    public static final String[] y1;
    public static final String[] z1;
    public final ConcurrentHashMap a;

    static {
        Class<?> clsLoadClass;
        Logger.getLogger(by0.class.getName());
        b = "BouncyCastle Security Provider v1.86";
        new ThreadLocal();
        new ThreadLocal();
        new HashSet();
        new HashMap();
        c = new HashMap();
        try {
            ClassLoader classLoader = by0.class.getClassLoader();
            clsLoadClass = classLoader != null ? classLoader.loadClass("java.security.cert.PKIXRevocationChecker") : (Class) AccessController.doPrivileged(new xx0("java.security.cert.PKIXRevocationChecker", 1));
        } catch (ClassNotFoundException unused) {
            clsLoadClass = null;
        }
        d = clsLoadClass;
        e = new String[]{"PBEPBKDF1", "PBEPBKDF2", "PBEPKCS12", "TLSKDF", "SCRYPT", "ARGON2", "HKDF"};
        f = new String[]{"SipHash", "SipHash128", "Poly1305"};
        int i = 2;
        g = new ok3[]{new bf("AES", 2), new bf("ARC4", 2), new bf("ARIA", 2), new bf("Blowfish", 2), new bf("Camellia", 2), new bf("CAST5", 2), new bf("CAST6", 2), new bf("ChaCha", 2), new bf("DES", 2), new bf("DESede", 2), new bf("GOST28147", 2), new bf("Grainv1", 2), new bf("Grain128", 2), new bf("HC128", i), new bf("HC256", i), new bf("IDEA", i), new bf("LEA", i), new bf("Noekeon", i), new bf("RC2", i), new bf("RC5", i), new bf("RC6", i), new bf("Rijndael", i), new bf("Salsa20", i), new bf("SEED", i), new bf("Serpent", i), new bf("Shacal2", i), new bf("Skipjack", i), new bf("SM4", i), new bf("TEA", i), new bf("Twofish", i), new bf("Threefish", i), new bf("VMPC", i), new bf("VMPCKSA3", i), new bf("XTEA", i), new bf("XSalsa20", i), new bf("XChaCha", i), new bf("OpenSSLPBKDF", i), new bf("DSTU7624", i), new bf("GOST3412_2015", i), new bf("Zuc", i)};
        X = new String[]{"X509", "IES", "COMPOSITE", "EXTERNAL", "CompositeSignatures", "NoSig"};
        Y = new String[]{"DSA", "DH", "EC", "RSA", "GOST", "ECGOST", "ElGamal", "DSTU4145", "GM", "EdEC", "LMS", "XMSS", "NTRU", "Falcon", "CONTEXT", "SLHDSA", "MLDSA", "MLKEM", "CMCE", "FrodoKEM", "CompositeKEMs"};
        Z = new String[]{"GOST3411", "Keccak", "MD2", "MD4", "MD5", "SHA1", "RIPEMD128", "RIPEMD160", "RIPEMD256", "RIPEMD320", "SHA224", "SHA256", "SHA384", "SHA512", "SHA3", "Skein", "SM3", "Tiger", "Whirlpool", "Blake2b", "Blake2s", "DSTU7564", "Haraka", "Blake3"};
        y1 = new String[]{"BC", "BCFKS", "PKCS12"};
        z1 = new String[]{"DRBG"};
        A1 = new String[]{"HKDF", "PBKDF2", "SCRYPT"};
    }

    public by0() {
        super("BC", 1.86d, b);
        this.a = new ConcurrentHashMap();
        AccessController.doPrivileged(new zx0(0, this));
    }

    public static void e(m0 m0Var, l70 l70Var) {
        HashMap map = c;
        synchronized (map) {
            map.put(m0Var, l70Var);
        }
    }

    public static void g(String str, String[] strArr) {
        for (int i = 0; i != strArr.length; i++) {
            h(str, strArr[i]);
        }
    }

    public static void h(String str, String str2) {
        Class<?> clsLoadClass;
        String strM = oe9.m(str, str2, "$Mappings");
        try {
            ClassLoader classLoader = by0.class.getClassLoader();
            clsLoadClass = classLoader != null ? classLoader.loadClass(strM) : (Class) AccessController.doPrivileged(new xx0(strM, 1));
        } catch (ClassNotFoundException unused) {
            clsLoadClass = null;
        }
        if (clsLoadClass == null) {
            return;
        }
        try {
            if (clsLoadClass.newInstance() != null) {
                throw new ClassCastException();
            }
            throw null;
        } catch (Exception e2) {
            throw new InternalError("cannot create instance of " + str + str2 + "$Mappings : " + e2);
        }
    }

    @Override // java.security.Provider
    public final Provider.Service getService(String str, String str2) {
        Provider.Service service;
        String str3 = str + "." + pob.d(str2);
        Provider.Service service2 = (Provider.Service) this.a.get(str3);
        if (service2 != null) {
            return service2;
        }
        synchronized (this) {
            try {
                service = (Provider.Service) (!this.a.containsKey(str3) ? AccessController.doPrivileged(new ay0(this, str, str2, str3)) : this.a.get(str3));
            } catch (Throwable th) {
                throw th;
            }
        }
        return service;
    }
}
