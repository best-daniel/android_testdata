package defpackage;

import com.google.crypto.tink.shaded.protobuf.a;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Signature;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPublicKeySpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class be {
    public final Class a;
    public final /* synthetic */ int b;

    public be(int i, Class cls) {
        this.b = i;
        this.a = cls;
    }

    public final Object a(a aVar) throws GeneralSecurityException {
        switch (this.b) {
            case 0:
                xd xdVar = (xd) aVar;
                return new g99(new i46(xdVar.x().i()), xdVar.y().y());
            case 1:
                ke keVar = (ke) aVar;
                be[] beVarArr = {new be(2, oe.class)};
                HashMap map = new HashMap();
                for (be beVar : beVarArr) {
                    boolean zContainsKey = map.containsKey(beVar.a);
                    Class cls = beVar.a;
                    if (zContainsKey) {
                        oq3.n(hh3.i(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                        return null;
                    }
                    map.put(cls, beVar);
                }
                if (beVarArr.length > 0) {
                    Class cls2 = beVarArr[0].a;
                }
                Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                qe qeVarX = keVar.x();
                be beVar2 = (be) mapUnmodifiableMap.get(oe.class);
                if (beVar2 != null) {
                    oe oeVar = (oe) beVar2.a(qeVarX);
                    be[] beVarArr2 = {new be(11, um7.class)};
                    HashMap map2 = new HashMap();
                    for (be beVar3 : beVarArr2) {
                        boolean zContainsKey2 = map2.containsKey(beVar3.a);
                        Class cls3 = beVar3.a;
                        if (zContainsKey2) {
                            oq3.n(hh3.i(cls3, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                        } else {
                            map2.put(cls3, beVar3);
                        }
                    }
                    if (beVarArr2.length > 0) {
                        Class cls4 = beVarArr2[0].a;
                    }
                    Map mapUnmodifiableMap2 = Collections.unmodifiableMap(map2);
                    ao5 ao5VarY = keVar.y();
                    be beVar4 = (be) mapUnmodifiableMap2.get(um7.class);
                    if (beVar4 != null) {
                        return new wn4(oeVar, (um7) beVar4.a(ao5VarY), keVar.y().z().z());
                    }
                    s16.v("Requested primitive class ", um7.class.getCanonicalName(), " not supported.");
                } else {
                    s16.v("Requested primitive class ", oe.class.getCanonicalName(), " not supported.");
                }
                return null;
            case 2:
                qe qeVar = (qe) aVar;
                return new oe(qeVar.y().i(), qeVar.z().y());
            case 3:
                xe xeVar = (xe) aVar;
                return new ve(xeVar.x().i(), xeVar.y().y());
            case 4:
                return new gf(((jf) aVar).x().i(), 0);
            case 5:
                return new qf(((sf) aVar).x().i());
            case 6:
                return new gf(((bo1) aVar).x().i(), 2);
            case 7:
                xh4 xh4Var = (xh4) aVar;
                ECPrivateKey eCPrivateKey = (ECPrivateKey) ((KeyFactory) gp4.g.a.z("EC")).generatePrivate(new ECPrivateKeySpec(zve.g(xh4Var.x().i()), opf.a(qye.e(xh4Var.y().y().x()))));
                ECPublicKey eCPublicKeyB = opf.b(qye.e(xh4Var.y().y().x()), xh4Var.y().A().i(), xh4Var.y().B().i());
                int iG = qye.g(xh4Var.y().y().A());
                int iF = qye.f(xh4Var.y().y().z());
                z41 z41Var = ota.a;
                jn jnVar = new jn(eCPrivateKey, iG, iF);
                jn jnVar2 = new jn(eCPublicKeyB, iG, iF);
                try {
                    z41 z41Var2 = ota.a;
                    jnVar2.K(jnVar.D(z41Var2.i()), z41Var2.i());
                    return new jn(eCPrivateKey, qye.g(xh4Var.y().y().A()), qye.f(xh4Var.y().y().z()));
                } catch (GeneralSecurityException e) {
                    throw new GeneralSecurityException("ECDSA signing with private key followed by verifying with public key failed. The key may be corrupted.", e);
                }
            case 8:
                bi4 bi4Var = (bi4) aVar;
                return new jn(opf.b(qye.e(bi4Var.y().x()), bi4Var.A().i(), bi4Var.B().i()), qye.g(bi4Var.y().A()), qye.f(bi4Var.y().z()));
            case 9:
                byte[] bArrI = ((ni4) aVar).x().i();
                qff qffVar = new qff();
                if (!ksb.b(1)) {
                    s16.m("Can not use Ed25519 in FIPS-mode.");
                } else {
                    if (bArrI.length == 32) {
                        qze.h(qze.f(bArrI));
                        return qffVar;
                    }
                    oq3.n("Given private key's length is not 32");
                }
                return null;
            case 10:
                byte[] bArrI2 = ((qi4) aVar).y().i();
                mnf mnfVar = new mnf(23);
                if (!ksb.b(1)) {
                    x21.q(new GeneralSecurityException("Can not use Ed25519 in FIPS-mode."));
                } else {
                    if (bArrI2.length == 32) {
                        f51.a(bArrI2);
                        return mnfVar;
                    }
                    oq3.n("Given public key's length is not 32.");
                }
                return null;
            case 11:
                ao5 ao5Var = (ao5) aVar;
                zl5 zl5VarY = ao5Var.z().y();
                SecretKeySpec secretKeySpec = new SecretKeySpec(ao5Var.y().i(), "HMAC");
                int iZ = ao5Var.z().z();
                int iOrdinal = zl5VarY.ordinal();
                if (iOrdinal == 1) {
                    return new g99(new tqf("HMACSHA1", secretKeySpec), iZ);
                }
                if (iOrdinal == 2) {
                    return new g99(new tqf("HMACSHA384", secretKeySpec), iZ);
                }
                if (iOrdinal == 3) {
                    return new g99(new tqf("HMACSHA256", secretKeySpec), iZ);
                }
                if (iOrdinal == 4) {
                    return new g99(new tqf("HMACSHA512", secretKeySpec), iZ);
                }
                if (iOrdinal == 5) {
                    return new g99(new tqf("HMACSHA224", secretKeySpec), iZ);
                }
                s16.m("unknown hash");
                return null;
            case 12:
                String strY = ((yt6) aVar).x().y();
                return au6.a(strY).c(strY);
            case 13:
                du6 du6Var = (du6) aVar;
                String strZ = du6Var.x().z();
                return new bu6(du6Var.x().y(), au6.a(strZ).c(strZ));
            case 14:
                x2a x2aVar = (x2a) aVar;
                gp4 gp4Var = gp4.g;
                KeyFactory keyFactory = (KeyFactory) gp4Var.a.z("RSA");
                RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyFactory.generatePrivate(new RSAPrivateCrtKeySpec(new BigInteger(1, x2aVar.C().z().i()), new BigInteger(1, x2aVar.C().y().i()), new BigInteger(1, x2aVar.y().i()), new BigInteger(1, x2aVar.B().i()), new BigInteger(1, x2aVar.D().i()), new BigInteger(1, x2aVar.z().i()), new BigInteger(1, x2aVar.A().i()), new BigInteger(1, x2aVar.x().i())));
                v2a v2aVarA = x2aVar.C().A();
                RSAPublicKey rSAPublicKey = (RSAPublicKey) keyFactory.generatePublic(new RSAPublicKeySpec(new BigInteger(1, x2aVar.C().z().i()), new BigInteger(1, x2aVar.C().y().i())));
                int iG2 = qye.g(v2aVarA.y());
                z41 z41Var3 = ota.a;
                if (ksb.c(2)) {
                    mnc.e(iG2);
                    mnc.c(rSAPrivateCrtKey.getModulus().bitLength());
                    mnc.d(rSAPrivateCrtKey.getPublicExponent());
                    mnc.e(iG2);
                    String strConcat = px3.v(iG2).concat("withRSA");
                    RSAPublicKey rSAPublicKey2 = (RSAPublicKey) ((KeyFactory) gp4Var.a.z("RSA")).generatePublic(new RSAPublicKeySpec(rSAPrivateCrtKey.getModulus(), rSAPrivateCrtKey.getPublicExponent()));
                    the theVar = new the(rSAPublicKey, iG2);
                    try {
                        z41 z41Var4 = ota.a;
                        byte[] bArrI3 = z41Var4.i();
                        gp4 gp4Var2 = gp4.d;
                        Signature signature = (Signature) gp4Var2.a.z(strConcat);
                        signature.initSign(rSAPrivateCrtKey);
                        signature.update(bArrI3);
                        byte[] bArrSign = signature.sign();
                        Signature signature2 = (Signature) gp4Var2.a.z(strConcat);
                        signature2.initVerify(rSAPublicKey2);
                        signature2.update(bArrI3);
                        if (!signature2.verify(bArrSign)) {
                            throw new RuntimeException("Security bug: RSA signature computation error");
                        }
                        theVar.p(bArrSign, z41Var4.i());
                        int iG3 = qye.g(v2aVarA.y());
                        qu6 qu6Var = new qu6(8);
                        if (ksb.c(2)) {
                            mnc.e(iG3);
                            mnc.c(rSAPrivateCrtKey.getModulus().bitLength());
                            mnc.d(rSAPrivateCrtKey.getPublicExponent());
                            mnc.e(iG3);
                            return qu6Var;
                        }
                        s16.m("Can not use RSA PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
                    } catch (GeneralSecurityException e2) {
                        throw new GeneralSecurityException("RSA PKCS1 signing with private key followed by verifying with public key failed. The key may be corrupted.", e2);
                    }
                } else {
                    s16.m("Can not use RSA PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
                }
                return null;
            case 15:
                z2a z2aVar = (z2a) aVar;
                return new the((RSAPublicKey) ((KeyFactory) gp4.g.a.z("RSA")).generatePublic(new RSAPublicKeySpec(new BigInteger(1, z2aVar.z().i()), new BigInteger(1, z2aVar.y().i()))), qye.g(z2aVar.A().y()));
            case 16:
                f3a f3aVar = (f3a) aVar;
                KeyFactory keyFactory2 = (KeyFactory) gp4.g.a.z("RSA");
                RSAPrivateCrtKey rSAPrivateCrtKey2 = (RSAPrivateCrtKey) keyFactory2.generatePrivate(new RSAPrivateCrtKeySpec(new BigInteger(1, f3aVar.C().z().i()), new BigInteger(1, f3aVar.C().y().i()), new BigInteger(1, f3aVar.y().i()), new BigInteger(1, f3aVar.B().i()), new BigInteger(1, f3aVar.D().i()), new BigInteger(1, f3aVar.z().i()), new BigInteger(1, f3aVar.A().i()), new BigInteger(1, f3aVar.x().i())));
                d3a d3aVarA = f3aVar.C().A();
                RSAPublicKey rSAPublicKey3 = (RSAPublicKey) keyFactory2.generatePublic(new RSAPublicKeySpec(new BigInteger(1, f3aVar.C().z().i()), new BigInteger(1, f3aVar.C().y().i())));
                int iG4 = qye.g(d3aVarA.A());
                int iG5 = qye.g(d3aVarA.y());
                int iZ2 = d3aVarA.z();
                z41 z41Var5 = ota.a;
                i3a i3aVar = new i3a(rSAPrivateCrtKey2, iG4, iG5, iZ2);
                c62 c62Var = new c62(rSAPublicKey3, iG4, iG5, iZ2);
                try {
                    z41 z41Var6 = ota.a;
                    c62Var.j(i3aVar.c(z41Var6.i()), z41Var6.i());
                    return new i3a(rSAPrivateCrtKey2, qye.g(d3aVarA.A()), qye.g(d3aVarA.y()), d3aVarA.z());
                } catch (GeneralSecurityException e3) {
                    throw new GeneralSecurityException("RSA PSS signing with private key followed by verifying with public key failed. The key may be corrupted.", e3);
                }
            case 17:
                h3a h3aVar = (h3a) aVar;
                RSAPublicKey rSAPublicKey4 = (RSAPublicKey) ((KeyFactory) gp4.g.a.z("RSA")).generatePublic(new RSAPublicKeySpec(new BigInteger(1, h3aVar.z().i()), new BigInteger(1, h3aVar.y().i())));
                d3a d3aVarA2 = h3aVar.A();
                return new c62(rSAPublicKey4, qye.g(d3aVarA2.A()), qye.g(d3aVarA2.y()), d3aVarA2.z());
            default:
                return new gf(((m3d) aVar).x().i(), 3);
        }
    }
}
