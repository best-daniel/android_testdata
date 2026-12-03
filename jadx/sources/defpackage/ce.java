package defpackage;

import com.google.crypto.tink.shaded.protobuf.a;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ce extends y0 {
    public final /* synthetic */ int c = 6;

    public ce(de deVar, byte b, byte b2) {
        super(1, zt6.class);
    }

    @Override // defpackage.y0
    public final a a(a aVar) throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        switch (this.c) {
            case 0:
                ae aeVar = (ae) aVar;
                wd wdVarA = xd.A();
                wdVarA.h();
                ((xd) wdVarA.b).E();
                byte[] bArrA = kl9.a(aeVar.x());
                z41 z41VarF = c51.f(bArrA, 0, bArrA.length);
                wdVarA.h();
                ((xd) wdVarA.b).C(z41VarF);
                he heVarY = aeVar.y();
                wdVarA.h();
                ((xd) wdVarA.b).D(heVarY);
                return (xd) wdVarA.d();
            case 1:
                me meVar = (me) aVar;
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
                Collections.unmodifiableMap(map);
                se seVarX = meVar.x();
                pe peVarB = qe.B();
                ue ueVarZ = seVarX.z();
                peVarB.h();
                ((qe) peVarB.b).D(ueVarZ);
                byte[] bArrA2 = kl9.a(seVarX.y());
                z41 z41VarF2 = c51.f(bArrA2, 0, bArrA2.length);
                peVarB.h();
                ((qe) peVarB.b).C(z41VarF2);
                peVarB.h();
                ((qe) peVarB.b).E();
                qe qeVar = (qe) peVarB.d();
                be[] beVarArr2 = {new be(11, um7.class)};
                HashMap map2 = new HashMap();
                for (be beVar2 : beVarArr2) {
                    boolean zContainsKey2 = map2.containsKey(beVar2.a);
                    Class cls3 = beVar2.a;
                    if (zContainsKey2) {
                        oq3.n(hh3.i(cls3, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                        return null;
                    }
                    map2.put(cls3, beVar2);
                }
                if (beVarArr2.length > 0) {
                    Class cls4 = beVarArr2[0].a;
                }
                Collections.unmodifiableMap(map2);
                do5 do5VarY = meVar.y();
                zn5 zn5VarB = ao5.B();
                zn5VarB.h();
                ((ao5) zn5VarB.b).F();
                go5 go5VarZ = do5VarY.z();
                zn5VarB.h();
                ((ao5) zn5VarB.b).E(go5VarZ);
                byte[] bArrA3 = kl9.a(do5VarY.y());
                z41 z41VarF3 = c51.f(bArrA3, 0, bArrA3.length);
                zn5VarB.h();
                ((ao5) zn5VarB.b).D(z41VarF3);
                ao5 ao5Var = (ao5) zn5VarB.d();
                je jeVarA = ke.A();
                jeVarA.h();
                ((ke) jeVarA.b).C(qeVar);
                jeVarA.h();
                ((ke) jeVarA.b).D(ao5Var);
                jeVarA.h();
                ((ke) jeVarA.b).E();
                return (ke) jeVarA.d();
            case 2:
                af afVar = (af) aVar;
                we weVarA = xe.A();
                byte[] bArrA4 = kl9.a(afVar.x());
                z41 z41VarF4 = c51.f(bArrA4, 0, bArrA4.length);
                weVarA.h();
                ((xe) weVarA.b).C(z41VarF4);
                ef efVarY = afVar.y();
                weVarA.h();
                ((xe) weVarA.b).D(efVarY);
                weVarA.h();
                ((xe) weVarA.b).E();
                return (xe) weVarA.d();
            case 3:
                hf hfVarZ = jf.z();
                byte[] bArrA5 = kl9.a(((mf) aVar).x());
                z41 z41VarF5 = c51.f(bArrA5, 0, bArrA5.length);
                hfVarZ.h();
                ((jf) hfVarZ.b).B(z41VarF5);
                hfVarZ.h();
                ((jf) hfVarZ.b).C();
                return (jf) hfVarZ.d();
            case 4:
                rf rfVarZ = sf.z();
                byte[] bArrA6 = kl9.a(((vf) aVar).x());
                z41 z41VarF6 = c51.f(bArrA6, 0, bArrA6.length);
                rfVarZ.h();
                ((sf) rfVarZ.b).B(z41VarF6);
                rfVarZ.h();
                ((sf) rfVarZ.b).C();
                return (sf) rfVarZ.d();
            case 5:
                ao1 ao1VarZ = bo1.z();
                ao1VarZ.h();
                ((bo1) ao1VarZ.b).C();
                byte[] bArrA7 = kl9.a(32);
                z41 z41VarF7 = c51.f(bArrA7, 0, bArrA7.length);
                ao1VarZ.h();
                ((bo1) ao1VarZ.b).B(z41VarF7);
                return (bo1) ao1VarZ.d();
            case 6:
                uh4 uh4VarX = ((qh4) aVar).x();
                ECParameterSpec eCParameterSpecA = opf.a(qye.e(uh4VarX.x()));
                KeyPairGenerator keyPairGenerator = (KeyPairGenerator) gp4.f.a.z("EC");
                keyPairGenerator.initialize(eCParameterSpecA);
                KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                ECPublicKey eCPublicKey = (ECPublicKey) keyPairGenerateKeyPair.getPublic();
                ECPrivateKey eCPrivateKey = (ECPrivateKey) keyPairGenerateKeyPair.getPrivate();
                ECPoint w = eCPublicKey.getW();
                zh4 zh4VarC = bi4.C();
                zh4VarC.h();
                ((bi4) zh4VarC.b).F();
                zh4VarC.h();
                ((bi4) zh4VarC.b).E(uh4VarX);
                byte[] byteArray = w.getAffineX().toByteArray();
                z41 z41VarF8 = c51.f(byteArray, 0, byteArray.length);
                zh4VarC.h();
                ((bi4) zh4VarC.b).G(z41VarF8);
                byte[] byteArray2 = w.getAffineY().toByteArray();
                z41 z41VarF9 = c51.f(byteArray2, 0, byteArray2.length);
                zh4VarC.h();
                ((bi4) zh4VarC.b).H(z41VarF9);
                bi4 bi4Var = (bi4) zh4VarC.d();
                vh4 vh4VarA = xh4.A();
                vh4VarA.h();
                ((xh4) vh4VarA.b).E();
                vh4VarA.h();
                ((xh4) vh4VarA.b).D(bi4Var);
                byte[] byteArray3 = eCPrivateKey.getS().toByteArray();
                z41 z41VarF10 = c51.f(byteArray3, 0, byteArray3.length);
                vh4VarA.h();
                ((xh4) vh4VarA.b).C(z41VarF10);
                return (xh4) vh4VarA.d();
            case 7:
                byte[] bArrA8 = kl9.a(32);
                if (bArrA8.length != 32) {
                    oq3.n("Given secret seed length is not 32");
                    return null;
                }
                byte[] bArrH = qze.h(qze.f(bArrA8));
                pi4 pi4VarA = qi4.A();
                pi4VarA.h();
                ((qi4) pi4VarA.b).D();
                byte[] bArrCopyOf = Arrays.copyOf(bArrH, 32);
                z41 z41VarF11 = c51.f(bArrCopyOf, 0, bArrCopyOf.length);
                pi4VarA.h();
                ((qi4) pi4VarA.b).C(z41VarF11);
                qi4 qi4Var = (qi4) pi4VarA.d();
                mi4 mi4VarA = ni4.A();
                mi4VarA.h();
                ((ni4) mi4VarA.b).E();
                byte[] bArrCopyOf2 = Arrays.copyOf(bArrA8, bArrA8.length);
                z41 z41VarF12 = c51.f(bArrCopyOf2, 0, bArrCopyOf2.length);
                mi4VarA.h();
                ((ni4) mi4VarA.b).C(z41VarF12);
                mi4VarA.h();
                ((ni4) mi4VarA.b).D(qi4Var);
                return (ni4) mi4VarA.d();
            case 8:
                do5 do5Var = (do5) aVar;
                zn5 zn5VarB2 = ao5.B();
                zn5VarB2.h();
                ((ao5) zn5VarB2.b).F();
                go5 go5VarZ2 = do5Var.z();
                zn5VarB2.h();
                ((ao5) zn5VarB2.b).E(go5VarZ2);
                byte[] bArrA9 = kl9.a(do5Var.y());
                z41 z41VarF13 = c51.f(bArrA9, 0, bArrA9.length);
                zn5VarB2.h();
                ((ao5) zn5VarB2.b).D(z41VarF13);
                return (ao5) zn5VarB2.d();
            case 9:
                xt6 xt6VarZ = yt6.z();
                xt6VarZ.h();
                ((yt6) xt6VarZ.b).B((zt6) aVar);
                xt6VarZ.h();
                ((yt6) xt6VarZ.b).C();
                return (yt6) xt6VarZ.d();
            case 10:
                cu6 cu6VarZ = du6.z();
                cu6VarZ.h();
                ((du6) cu6VarZ.b).B((eu6) aVar);
                cu6VarZ.h();
                ((du6) cu6VarZ.b).C();
                return (du6) cu6VarZ.d();
            case 11:
                t2a t2aVar = (t2a) aVar;
                v2a v2aVarY = t2aVar.y();
                KeyPairGenerator keyPairGenerator2 = (KeyPairGenerator) gp4.f.a.z("RSA");
                keyPairGenerator2.initialize(new RSAKeyGenParameterSpec(t2aVar.x(), new BigInteger(1, t2aVar.z().i())));
                KeyPair keyPairGenerateKeyPair2 = keyPairGenerator2.generateKeyPair();
                RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair2.getPublic();
                RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair2.getPrivate();
                y2a y2aVarC = z2a.C();
                y2aVarC.h();
                ((z2a) y2aVarC.b).H();
                y2aVarC.h();
                ((z2a) y2aVarC.b).G(v2aVarY);
                byte[] byteArray4 = rSAPublicKey.getPublicExponent().toByteArray();
                z41 z41VarF14 = c51.f(byteArray4, 0, byteArray4.length);
                y2aVarC.h();
                ((z2a) y2aVarC.b).E(z41VarF14);
                byte[] byteArray5 = rSAPublicKey.getModulus().toByteArray();
                z41 z41VarF15 = c51.f(byteArray5, 0, byteArray5.length);
                y2aVarC.h();
                ((z2a) y2aVarC.b).F(z41VarF15);
                z2a z2aVar = (z2a) y2aVarC.d();
                w2a w2aVarF = x2a.F();
                w2aVarF.h();
                ((x2a) w2aVarF.b).O();
                w2aVarF.h();
                ((x2a) w2aVarF.b).M(z2aVar);
                byte[] byteArray6 = rSAPrivateCrtKey.getPrivateExponent().toByteArray();
                z41 z41VarF16 = c51.f(byteArray6, 0, byteArray6.length);
                w2aVarF.h();
                ((x2a) w2aVarF.b).I(z41VarF16);
                byte[] byteArray7 = rSAPrivateCrtKey.getPrimeP().toByteArray();
                z41 z41VarF17 = c51.f(byteArray7, 0, byteArray7.length);
                w2aVarF.h();
                ((x2a) w2aVarF.b).L(z41VarF17);
                byte[] byteArray8 = rSAPrivateCrtKey.getPrimeQ().toByteArray();
                z41 z41VarF18 = c51.f(byteArray8, 0, byteArray8.length);
                w2aVarF.h();
                ((x2a) w2aVarF.b).N(z41VarF18);
                byte[] byteArray9 = rSAPrivateCrtKey.getPrimeExponentP().toByteArray();
                z41 z41VarF19 = c51.f(byteArray9, 0, byteArray9.length);
                w2aVarF.h();
                ((x2a) w2aVarF.b).J(z41VarF19);
                byte[] byteArray10 = rSAPrivateCrtKey.getPrimeExponentQ().toByteArray();
                z41 z41VarF20 = c51.f(byteArray10, 0, byteArray10.length);
                w2aVarF.h();
                ((x2a) w2aVarF.b).K(z41VarF20);
                byte[] byteArray11 = rSAPrivateCrtKey.getCrtCoefficient().toByteArray();
                z41 z41VarF21 = c51.f(byteArray11, 0, byteArray11.length);
                w2aVarF.h();
                ((x2a) w2aVarF.b).H(z41VarF21);
                return (x2a) w2aVarF.d();
            case 12:
                b3a b3aVar = (b3a) aVar;
                d3a d3aVarY = b3aVar.y();
                mnc.c(b3aVar.x());
                mnc.e(qye.g(d3aVarY.A()));
                KeyPairGenerator keyPairGenerator3 = (KeyPairGenerator) gp4.f.a.z("RSA");
                keyPairGenerator3.initialize(new RSAKeyGenParameterSpec(b3aVar.x(), new BigInteger(1, b3aVar.z().i())));
                KeyPair keyPairGenerateKeyPair3 = keyPairGenerator3.generateKeyPair();
                RSAPublicKey rSAPublicKey2 = (RSAPublicKey) keyPairGenerateKeyPair3.getPublic();
                RSAPrivateCrtKey rSAPrivateCrtKey2 = (RSAPrivateCrtKey) keyPairGenerateKeyPair3.getPrivate();
                g3a g3aVarC = h3a.C();
                g3aVarC.h();
                ((h3a) g3aVarC.b).H();
                g3aVarC.h();
                ((h3a) g3aVarC.b).G(d3aVarY);
                byte[] byteArray12 = rSAPublicKey2.getPublicExponent().toByteArray();
                z41 z41VarF22 = c51.f(byteArray12, 0, byteArray12.length);
                g3aVarC.h();
                ((h3a) g3aVarC.b).E(z41VarF22);
                byte[] byteArray13 = rSAPublicKey2.getModulus().toByteArray();
                z41 z41VarF23 = c51.f(byteArray13, 0, byteArray13.length);
                g3aVarC.h();
                ((h3a) g3aVarC.b).F(z41VarF23);
                h3a h3aVar = (h3a) g3aVarC.d();
                e3a e3aVarF = f3a.F();
                e3aVarF.h();
                ((f3a) e3aVarF.b).O();
                e3aVarF.h();
                ((f3a) e3aVarF.b).M(h3aVar);
                byte[] byteArray14 = rSAPrivateCrtKey2.getPrivateExponent().toByteArray();
                z41 z41VarF24 = c51.f(byteArray14, 0, byteArray14.length);
                e3aVarF.h();
                ((f3a) e3aVarF.b).I(z41VarF24);
                byte[] byteArray15 = rSAPrivateCrtKey2.getPrimeP().toByteArray();
                z41 z41VarF25 = c51.f(byteArray15, 0, byteArray15.length);
                e3aVarF.h();
                ((f3a) e3aVarF.b).L(z41VarF25);
                byte[] byteArray16 = rSAPrivateCrtKey2.getPrimeQ().toByteArray();
                z41 z41VarF26 = c51.f(byteArray16, 0, byteArray16.length);
                e3aVarF.h();
                ((f3a) e3aVarF.b).N(z41VarF26);
                byte[] byteArray17 = rSAPrivateCrtKey2.getPrimeExponentP().toByteArray();
                z41 z41VarF27 = c51.f(byteArray17, 0, byteArray17.length);
                e3aVarF.h();
                ((f3a) e3aVarF.b).J(z41VarF27);
                byte[] byteArray18 = rSAPrivateCrtKey2.getPrimeExponentQ().toByteArray();
                z41 z41VarF28 = c51.f(byteArray18, 0, byteArray18.length);
                e3aVarF.h();
                ((f3a) e3aVarF.b).K(z41VarF28);
                byte[] byteArray19 = rSAPrivateCrtKey2.getCrtCoefficient().toByteArray();
                z41 z41VarF29 = c51.f(byteArray19, 0, byteArray19.length);
                e3aVarF.h();
                ((f3a) e3aVarF.b).H(z41VarF29);
                return (f3a) e3aVarF.d();
            default:
                l3d l3dVarZ = m3d.z();
                l3dVarZ.h();
                ((m3d) l3dVarZ.b).C();
                byte[] bArrA10 = kl9.a(32);
                z41 z41VarF30 = c51.f(bArrA10, 0, bArrA10.length);
                l3dVarZ.h();
                ((m3d) l3dVarZ.b).B(z41VarF30);
                return (m3d) l3dVarZ.d();
        }
    }

    @Override // defpackage.y0
    public Map f() {
        int i = this.c;
        zl5 zl5Var = zl5.SHA512;
        zl5 zl5Var2 = zl5.SHA256;
        switch (i) {
            case 0:
                HashMap map = new HashMap();
                zd zdVarZ = ae.z();
                zdVarZ.h();
                ((ae) zdVarZ.b).B();
                ge geVarZ = he.z();
                geVarZ.h();
                ((he) geVarZ.b).A();
                he heVar = (he) geVarZ.d();
                zdVarZ.h();
                ((ae) zdVarZ.b).C(heVar);
                map.put("AES_CMAC", new ls6((ae) zdVarZ.d(), 1));
                zd zdVarZ2 = ae.z();
                zdVarZ2.h();
                ((ae) zdVarZ2.b).B();
                ge geVarZ2 = he.z();
                geVarZ2.h();
                ((he) geVarZ2.b).A();
                he heVar2 = (he) geVarZ2.d();
                zdVarZ2.h();
                ((ae) zdVarZ2.b).C(heVar2);
                map.put("AES256_CMAC", new ls6((ae) zdVarZ2.d(), 1));
                zd zdVarZ3 = ae.z();
                zdVarZ3.h();
                ((ae) zdVarZ3.b).B();
                ge geVarZ3 = he.z();
                geVarZ3.h();
                ((he) geVarZ3.b).A();
                he heVar3 = (he) geVarZ3.d();
                zdVarZ3.h();
                ((ae) zdVarZ3.b).C(heVar3);
                map.put("AES256_CMAC_RAW", new ls6((ae) zdVarZ3.d(), 3));
                return Collections.unmodifiableMap(map);
            case 1:
                HashMap map2 = new HashMap();
                map2.put("AES128_CTR_HMAC_SHA256", de.J(16, 16, 1));
                map2.put("AES128_CTR_HMAC_SHA256_RAW", de.J(16, 16, 3));
                map2.put("AES256_CTR_HMAC_SHA256", de.J(32, 32, 1));
                map2.put("AES256_CTR_HMAC_SHA256_RAW", de.J(32, 32, 3));
                return Collections.unmodifiableMap(map2);
            case 2:
                HashMap map3 = new HashMap();
                map3.put("AES128_EAX", de.I(16, 1));
                map3.put("AES128_EAX_RAW", de.I(16, 3));
                map3.put("AES256_EAX", de.I(32, 1));
                map3.put("AES256_EAX_RAW", de.I(32, 3));
                return Collections.unmodifiableMap(map3);
            case 3:
                HashMap map4 = new HashMap();
                map4.put("AES128_GCM", de.L(16, 1));
                map4.put("AES128_GCM_RAW", de.L(16, 3));
                map4.put("AES256_GCM", de.L(32, 1));
                map4.put("AES256_GCM_RAW", de.L(32, 3));
                return Collections.unmodifiableMap(map4);
            case 4:
                HashMap map5 = new HashMap();
                map5.put("AES128_GCM_SIV", de.M(16, 1));
                map5.put("AES128_GCM_SIV_RAW", de.M(16, 3));
                map5.put("AES256_GCM_SIV", de.M(32, 1));
                map5.put("AES256_GCM_SIV_RAW", de.M(32, 3));
                return Collections.unmodifiableMap(map5);
            case 5:
                HashMap map6 = new HashMap();
                map6.put("CHACHA20_POLY1305", new ls6(eo1.x(), 1));
                map6.put("CHACHA20_POLY1305_RAW", new ls6(eo1.x(), 3));
                return Collections.unmodifiableMap(map6);
            case 6:
                HashMap map7 = new HashMap();
                pk4 pk4Var = pk4.NIST_P256;
                di4 di4Var = di4.DER;
                map7.put("ECDSA_P256", ci4.I(zl5Var2, pk4Var, di4Var, 1));
                di4 di4Var2 = di4.IEEE_P1363;
                map7.put("ECDSA_P256_IEEE_P1363", ci4.I(zl5Var2, pk4Var, di4Var2, 1));
                map7.put("ECDSA_P256_RAW", ci4.I(zl5Var2, pk4Var, di4Var2, 3));
                map7.put("ECDSA_P256_IEEE_P1363_WITHOUT_PREFIX", ci4.I(zl5Var2, pk4Var, di4Var2, 3));
                pk4 pk4Var2 = pk4.NIST_P384;
                map7.put("ECDSA_P384", ci4.I(zl5Var, pk4Var2, di4Var, 1));
                map7.put("ECDSA_P384_IEEE_P1363", ci4.I(zl5Var, pk4Var2, di4Var2, 1));
                map7.put("ECDSA_P384_SHA512", ci4.I(zl5Var, pk4Var2, di4Var, 1));
                map7.put("ECDSA_P384_SHA384", ci4.I(zl5.SHA384, pk4Var2, di4Var, 1));
                pk4 pk4Var3 = pk4.NIST_P521;
                map7.put("ECDSA_P521", ci4.I(zl5Var, pk4Var3, di4Var, 1));
                map7.put("ECDSA_P521_IEEE_P1363", ci4.I(zl5Var, pk4Var3, di4Var2, 1));
                return Collections.unmodifiableMap(map7);
            case 7:
                HashMap map8 = new HashMap();
                map8.put("ED25519", new ls6(li4.x(), 1));
                map8.put("ED25519_RAW", new ls6(li4.x(), 3));
                map8.put("ED25519WithRawOutput", new ls6(li4.x(), 3));
                return Collections.unmodifiableMap(map8);
            case 8:
                HashMap map9 = new HashMap();
                map9.put("HMAC_SHA256_128BITTAG", de.K(32, 16, zl5Var2, 1));
                map9.put("HMAC_SHA256_128BITTAG_RAW", de.K(32, 16, zl5Var2, 3));
                map9.put("HMAC_SHA256_256BITTAG", de.K(32, 32, zl5Var2, 1));
                map9.put("HMAC_SHA256_256BITTAG_RAW", de.K(32, 32, zl5Var2, 3));
                map9.put("HMAC_SHA512_128BITTAG", de.K(64, 16, zl5Var, 1));
                map9.put("HMAC_SHA512_128BITTAG_RAW", de.K(64, 16, zl5Var, 3));
                map9.put("HMAC_SHA512_256BITTAG", de.K(64, 32, zl5Var, 1));
                map9.put("HMAC_SHA512_256BITTAG_RAW", de.K(64, 32, zl5Var, 3));
                map9.put("HMAC_SHA512_512BITTAG", de.K(64, 64, zl5Var, 1));
                map9.put("HMAC_SHA512_512BITTAG_RAW", de.K(64, 64, zl5Var, 3));
                return Collections.unmodifiableMap(map9);
            case 9:
            case 10:
            default:
                return super.f();
            case 11:
                HashMap map10 = new HashMap();
                BigInteger bigInteger = RSAKeyGenParameterSpec.F4;
                map10.put("RSA_SSA_PKCS1_3072_SHA256_F4", new ls6(ci4.J(zl5Var2, 3072), 1));
                map10.put("RSA_SSA_PKCS1_3072_SHA256_F4_RAW", new ls6(ci4.J(zl5Var2, 3072), 3));
                map10.put("RSA_SSA_PKCS1_3072_SHA256_F4_WITHOUT_PREFIX", new ls6(ci4.J(zl5Var2, 3072), 3));
                map10.put("RSA_SSA_PKCS1_4096_SHA512_F4", new ls6(ci4.J(zl5Var, 4096), 1));
                map10.put("RSA_SSA_PKCS1_4096_SHA512_F4_RAW", new ls6(ci4.J(zl5Var, 4096), 3));
                return Collections.unmodifiableMap(map10);
            case 12:
                HashMap map11 = new HashMap();
                BigInteger bigInteger2 = RSAKeyGenParameterSpec.F4;
                map11.put("RSA_SSA_PSS_3072_SHA256_F4", new ls6(ci4.K(zl5Var2, zl5Var2, 32, 3072), 1));
                map11.put("RSA_SSA_PSS_3072_SHA256_F4_RAW", new ls6(ci4.K(zl5Var2, zl5Var2, 32, 3072), 3));
                map11.put("RSA_SSA_PSS_3072_SHA256_SHA256_32_F4", new ls6(ci4.K(zl5Var2, zl5Var2, 32, 3072), 1));
                map11.put("RSA_SSA_PSS_4096_SHA512_F4", new ls6(ci4.K(zl5Var, zl5Var, 64, 4096), 1));
                map11.put("RSA_SSA_PSS_4096_SHA512_F4_RAW", new ls6(ci4.K(zl5Var, zl5Var, 64, 4096), 3));
                map11.put("RSA_SSA_PSS_4096_SHA512_SHA512_64_F4", new ls6(ci4.K(zl5Var, zl5Var, 64, 4096), 1));
                return Collections.unmodifiableMap(map11);
            case 13:
                HashMap map12 = new HashMap();
                map12.put("XCHACHA20_POLY1305", new ls6(o3d.x(), 1));
                map12.put("XCHACHA20_POLY1305_RAW", new ls6(o3d.x(), 3));
                return Collections.unmodifiableMap(map12);
        }
    }

    @Override // defpackage.y0
    public final a g(c51 c51Var) {
        switch (this.c) {
            case 0:
                return ae.A(c51Var, jv4.a());
            case 1:
                return me.A(c51Var, jv4.a());
            case 2:
                return af.A(c51Var, jv4.a());
            case 3:
                return mf.z(c51Var, jv4.a());
            case 4:
                return vf.z(c51Var, jv4.a());
            case 5:
                return eo1.y(c51Var, jv4.a());
            case 6:
                return qh4.z(c51Var, jv4.a());
            case 7:
                return li4.y(c51Var, jv4.a());
            case 8:
                return do5.B(c51Var, jv4.a());
            case 9:
                return zt6.z(c51Var, jv4.a());
            case 10:
                return eu6.B(c51Var, jv4.a());
            case 11:
                return t2a.B(c51Var, jv4.a());
            case 12:
                return b3a.B(c51Var, jv4.a());
            default:
                return o3d.y(c51Var, jv4.a());
        }
    }

    @Override // defpackage.y0
    public final void h(a aVar) throws GeneralSecurityException {
        switch (this.c) {
            case 0:
                ae aeVar = (ae) aVar;
                de.N(aeVar.y());
                if (aeVar.x() != 32) {
                    s16.m("AesCmacKey size wrong, must be 32 bytes");
                    break;
                }
                break;
            case 1:
                me meVar = (me) aVar;
                be[] beVarArr = {new be(2, oe.class)};
                HashMap map = new HashMap();
                for (be beVar : beVarArr) {
                    boolean zContainsKey = map.containsKey(beVar.a);
                    Class cls = beVar.a;
                    if (zContainsKey) {
                        oq3.n(hh3.i(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                    } else {
                        map.put(cls, beVar);
                    }
                    break;
                }
                if (beVarArr.length > 0) {
                    Class cls2 = beVarArr[0].a;
                }
                Collections.unmodifiableMap(map);
                se seVarX = meVar.x();
                mnc.a(seVarX.y());
                ue ueVarZ = seVarX.z();
                if (ueVarZ.y() < 12 || ueVarZ.y() > 16) {
                    s16.m("invalid IV size");
                } else {
                    be[] beVarArr2 = {new be(11, um7.class)};
                    HashMap map2 = new HashMap();
                    for (be beVar2 : beVarArr2) {
                        boolean zContainsKey2 = map2.containsKey(beVar2.a);
                        Class cls3 = beVar2.a;
                        if (zContainsKey2) {
                            oq3.n(hh3.i(cls3, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                        } else {
                            map2.put(cls3, beVar2);
                        }
                        break;
                    }
                    if (beVarArr2.length > 0) {
                        Class cls4 = beVarArr2[0].a;
                    }
                    Collections.unmodifiableMap(map2);
                    do5 do5VarY = meVar.y();
                    if (do5VarY.y() >= 16) {
                        de.O(do5VarY.z());
                        mnc.a(meVar.x().y());
                    } else {
                        s16.m("key too short");
                    }
                }
                break;
            case 2:
                af afVar = (af) aVar;
                mnc.a(afVar.x());
                if (afVar.y().y() != 12 && afVar.y().y() != 16) {
                    s16.m("invalid IV size; acceptable values have 12 or 16 bytes");
                    break;
                }
                break;
            case 3:
                mnc.a(((mf) aVar).x());
                break;
            case 4:
                mnc.a(((vf) aVar).x());
                break;
            case 5:
                break;
            case 6:
                qye.h(((qh4) aVar).x());
                break;
            case 7:
                break;
            case 8:
                do5 do5Var = (do5) aVar;
                if (do5Var.y() >= 16) {
                    de.O(do5Var.z());
                } else {
                    s16.m("key too short");
                }
                break;
            case 9:
                break;
            case 10:
                eu6 eu6Var = (eu6) aVar;
                if (eu6Var.z().isEmpty() || !eu6Var.A()) {
                    s16.m("invalid key format: missing KEK URI or DEK template");
                }
                break;
            case 11:
                t2a t2aVar = (t2a) aVar;
                qye.g(t2aVar.y().y());
                mnc.c(t2aVar.x());
                mnc.d(new BigInteger(1, t2aVar.z().i()));
                break;
            case 12:
                b3a b3aVar = (b3a) aVar;
                qye.i(b3aVar.y());
                mnc.c(b3aVar.x());
                mnc.d(new BigInteger(1, b3aVar.z().i()));
                break;
            default:
                break;
        }
    }

    public /* synthetic */ ce(Class cls) {
        super(1, cls);
    }

    public ce(de deVar, byte b, char c) {
        super(1, eu6.class);
    }

    public ce(de deVar, char c) {
        super(1, mf.class);
    }

    public ce(de deVar, byte b) {
        super(1, af.class);
    }

    public ce(de deVar, int i) {
        super(1, vf.class);
    }

    public ce(de deVar, short s) {
        super(1, eo1.class);
    }

    public ce(de deVar, byte b, int i) {
        super(1, o3d.class);
    }

    public ce(ci4 ci4Var, byte b) {
        super(1, li4.class);
    }

    public ce(de deVar) {
        super(1, me.class);
    }

    public ce(ci4 ci4Var) {
        super(1, qh4.class);
    }

    public ce(ci4 ci4Var, char c) {
        super(1, t2a.class);
    }

    public ce(ci4 ci4Var, int i) {
        super(1, b3a.class);
    }

    public ce(de deVar, byte b, boolean z) {
        super(1, do5.class);
    }
}
