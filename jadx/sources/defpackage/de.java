package defpackage;

import com.google.crypto.tink.shaded.protobuf.a;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class de extends g1 {
    public static final o99 e = new o99(yd.class, new oq3(7));
    public static final o99 f = new o99(bo5.class, new ms4(24));
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de() {
        super(ao5.class, new be(11, um7.class));
        this.d = 1;
    }

    public static ls6 I(int i, int i2) {
        ze zeVarZ = af.z();
        zeVarZ.h();
        ((af) zeVarZ.b).B(i);
        df dfVarZ = ef.z();
        dfVarZ.h();
        ((ef) dfVarZ.b).A();
        ef efVar = (ef) dfVarZ.d();
        zeVarZ.h();
        ((af) zeVarZ.b).C(efVar);
        return new ls6((af) zeVarZ.d(), i2);
    }

    public static ls6 J(int i, int i2, int i3) {
        re reVarA = se.A();
        te teVarZ = ue.z();
        teVarZ.h();
        ((ue) teVarZ.b).A();
        ue ueVar = (ue) teVarZ.d();
        reVarA.h();
        ((se) reVarA.b).C(ueVar);
        reVarA.h();
        ((se) reVarA.b).B(i);
        se seVar = (se) reVarA.d();
        co5 co5VarA = do5.A();
        fo5 fo5VarA = go5.A();
        fo5VarA.h();
        ((go5) fo5VarA.b).B(zl5.SHA256);
        fo5VarA.h();
        ((go5) fo5VarA.b).C(i2);
        go5 go5Var = (go5) fo5VarA.d();
        co5VarA.h();
        ((do5) co5VarA.b).D(go5Var);
        co5VarA.h();
        ((do5) co5VarA.b).C(32);
        do5 do5Var = (do5) co5VarA.d();
        le leVarZ = me.z();
        leVarZ.h();
        ((me) leVarZ.b).B(seVar);
        leVarZ.h();
        ((me) leVarZ.b).C(do5Var);
        return new ls6((me) leVarZ.d(), i3);
    }

    public static ls6 K(int i, int i2, zl5 zl5Var, int i3) {
        co5 co5VarA = do5.A();
        fo5 fo5VarA = go5.A();
        fo5VarA.h();
        ((go5) fo5VarA.b).B(zl5Var);
        fo5VarA.h();
        ((go5) fo5VarA.b).C(i2);
        go5 go5Var = (go5) fo5VarA.d();
        co5VarA.h();
        ((do5) co5VarA.b).D(go5Var);
        co5VarA.h();
        ((do5) co5VarA.b).C(i);
        return new ls6((do5) co5VarA.d(), i3);
    }

    public static ls6 L(int i, int i2) {
        lf lfVarY = mf.y();
        lfVarY.h();
        ((mf) lfVarY.b).A(i);
        return new ls6((mf) lfVarY.d(), i2);
    }

    public static ls6 M(int i, int i2) {
        uf ufVarY = vf.y();
        ufVarY.h();
        ((vf) ufVarY.b).A(i);
        return new ls6((vf) ufVarY.d(), i2);
    }

    public static void N(he heVar) {
        if (heVar.y() < 10) {
            s16.m("tag size too short");
        } else {
            if (heVar.y() <= 16) {
                return;
            }
            s16.m("tag size too long");
        }
    }

    public static void O(go5 go5Var) {
        if (go5Var.z() < 10) {
            s16.m("tag size too small");
            return;
        }
        int iOrdinal = go5Var.y().ordinal();
        if (iOrdinal == 1) {
            if (go5Var.z() <= 20) {
                return;
            }
            s16.m("tag size too big");
            return;
        }
        if (iOrdinal == 2) {
            if (go5Var.z() <= 48) {
                return;
            }
            s16.m("tag size too big");
            return;
        }
        if (iOrdinal == 3) {
            if (go5Var.z() <= 32) {
                return;
            }
            s16.m("tag size too big");
        } else if (iOrdinal == 4) {
            if (go5Var.z() <= 64) {
                return;
            }
            s16.m("tag size too big");
        } else if (iOrdinal != 5) {
            s16.m("unknown hash type");
        } else {
            if (go5Var.z() <= 28) {
                return;
            }
            s16.m("tag size too big");
        }
    }

    @Override // defpackage.g1
    public final void H(a aVar) throws GeneralSecurityException {
        switch (this.d) {
            case 0:
                xd xdVar = (xd) aVar;
                mnc.f(xdVar.z());
                if (xdVar.x().size() != 32) {
                    s16.m("AesCmacKey size wrong, must be 32 bytes");
                } else {
                    N(xdVar.y());
                }
                break;
            case 1:
                ao5 ao5Var = (ao5) aVar;
                mnc.f(ao5Var.A());
                if (ao5Var.y().size() < 16) {
                    s16.m("key too short");
                } else {
                    O(ao5Var.z());
                }
                break;
            case 2:
                ke keVar = (ke) aVar;
                mnc.f(keVar.z());
                be[] beVarArr = {new be(2, oe.class)};
                HashMap map = new HashMap();
                be beVar = beVarArr[0];
                boolean zContainsKey = map.containsKey(beVar.a);
                Class cls = beVar.a;
                if (!zContainsKey) {
                    map.put(cls, beVar);
                    Class cls2 = beVarArr[0].a;
                    Collections.unmodifiableMap(map);
                    qe qeVarX = keVar.x();
                    mnc.f(qeVarX.A());
                    mnc.a(qeVarX.y().size());
                    ue ueVarZ = qeVarX.z();
                    if (ueVarZ.y() >= 12 && ueVarZ.y() <= 16) {
                        be[] beVarArr2 = {new be(11, um7.class)};
                        HashMap map2 = new HashMap();
                        be beVar2 = beVarArr2[0];
                        boolean zContainsKey2 = map2.containsKey(beVar2.a);
                        Class cls3 = beVar2.a;
                        if (!zContainsKey2) {
                            map2.put(cls3, beVar2);
                            Class cls4 = beVarArr2[0].a;
                            Collections.unmodifiableMap(map2);
                            ao5 ao5VarY = keVar.y();
                            mnc.f(ao5VarY.A());
                            if (ao5VarY.y().size() < 16) {
                                s16.m("key too short");
                            } else {
                                O(ao5VarY.z());
                            }
                        } else {
                            oq3.n(hh3.i(cls3, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                        }
                    } else {
                        s16.m("invalid IV size");
                    }
                } else {
                    oq3.n(hh3.i(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                }
                break;
            case 3:
                xe xeVar = (xe) aVar;
                mnc.f(xeVar.z());
                mnc.a(xeVar.x().size());
                if (xeVar.y().y() != 12 && xeVar.y().y() != 16) {
                    s16.m("invalid IV size; acceptable values have 12 or 16 bytes");
                    break;
                }
                break;
            case 4:
                jf jfVar = (jf) aVar;
                mnc.f(jfVar.y());
                mnc.a(jfVar.x().size());
                break;
            case 5:
                sf sfVar = (sf) aVar;
                mnc.f(sfVar.y());
                mnc.a(sfVar.x().size());
                break;
            case 6:
                bo1 bo1Var = (bo1) aVar;
                mnc.f(bo1Var.y());
                if (bo1Var.x().size() != 32) {
                    s16.m("invalid ChaCha20Poly1305Key: incorrect key length");
                    break;
                }
                break;
            case 7:
                bi4 bi4Var = (bi4) aVar;
                mnc.f(bi4Var.z());
                qye.h(bi4Var.y());
                break;
            case 8:
                qi4 qi4Var = (qi4) aVar;
                mnc.f(qi4Var.z());
                if (qi4Var.y().size() != 32) {
                    s16.m("invalid Ed25519 public key: incorrect key length");
                    break;
                }
                break;
            case 9:
                mnc.f(((yt6) aVar).y());
                break;
            case 10:
                mnc.f(((du6) aVar).y());
                break;
            case 11:
                z2a z2aVar = (z2a) aVar;
                mnc.f(z2aVar.B());
                mnc.c(new BigInteger(1, z2aVar.z().i()).bitLength());
                mnc.d(new BigInteger(1, z2aVar.y().i()));
                qye.g(z2aVar.A().y());
                break;
            case 12:
                h3a h3aVar = (h3a) aVar;
                mnc.f(h3aVar.B());
                mnc.c(new BigInteger(1, h3aVar.z().i()).bitLength());
                mnc.d(new BigInteger(1, h3aVar.y().i()));
                qye.i(h3aVar.A());
                break;
            default:
                m3d m3dVar = (m3d) aVar;
                mnc.f(m3dVar.y());
                if (m3dVar.x().size() != 32) {
                    s16.m("invalid XChaCha20Poly1305Key: incorrect key length");
                    break;
                }
                break;
        }
    }

    @Override // defpackage.g1
    public int h() {
        switch (this.d) {
            case 1:
                return 2;
            case 2:
                return 2;
            case 4:
                return 2;
            case 7:
                return 2;
            case 11:
                return 2;
            default:
                return super.h();
        }
    }

    @Override // defpackage.g1
    public final String r() {
        switch (this.d) {
            case 0:
                return "type.googleapis.com/google.crypto.tink.AesCmacKey";
            case 1:
                return "type.googleapis.com/google.crypto.tink.HmacKey";
            case 2:
                return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
            case 3:
                return "type.googleapis.com/google.crypto.tink.AesEaxKey";
            case 4:
                return "type.googleapis.com/google.crypto.tink.AesGcmKey";
            case 5:
                return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
            case 6:
                return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
            case 7:
                return "type.googleapis.com/google.crypto.tink.EcdsaPublicKey";
            case 8:
                return "type.googleapis.com/google.crypto.tink.Ed25519PublicKey";
            case 9:
                return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
            case 10:
                return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
            case 11:
                return "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey";
            case 12:
                return "type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey";
            default:
                return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
        }
    }

    @Override // defpackage.g1
    public y0 u() {
        switch (this.d) {
            case 0:
                return new ce(ae.class);
            case 1:
                return new ce(this, (byte) 0, false);
            case 2:
                return new ce(this);
            case 3:
                return new ce(this, (byte) 0);
            case 4:
                return new ce(this, (char) 0);
            case 5:
                return new ce(this, 0);
            case 6:
                return new ce(this, (short) 0);
            case 7:
            case 8:
            case 11:
            case 12:
            default:
                return super.u();
            case 9:
                return new ce(this, (byte) 0, (byte) 0);
            case 10:
                return new ce(this, (byte) 0, (char) 0);
            case 13:
                return new ce(this, (byte) 0, 0);
        }
    }

    @Override // defpackage.g1
    public final vq6 v() {
        int i = this.d;
        vq6 vq6Var = vq6.REMOTE;
        vq6 vq6Var2 = vq6.ASYMMETRIC_PUBLIC;
        vq6 vq6Var3 = vq6.SYMMETRIC;
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return vq6Var3;
            case 7:
            case 8:
                return vq6Var2;
            case 9:
            case 10:
                return vq6Var;
            case 11:
            case 12:
                return vq6Var2;
            default:
                return vq6Var3;
        }
    }

    @Override // defpackage.g1
    public final a x(c51 c51Var) {
        switch (this.d) {
            case 0:
                return xd.B(c51Var, jv4.a());
            case 1:
                return ao5.C(c51Var, jv4.a());
            case 2:
                return ke.B(c51Var, jv4.a());
            case 3:
                return xe.B(c51Var, jv4.a());
            case 4:
                return jf.A(c51Var, jv4.a());
            case 5:
                return sf.A(c51Var, jv4.a());
            case 6:
                return bo1.A(c51Var, jv4.a());
            case 7:
                return bi4.D(c51Var, jv4.a());
            case 8:
                return qi4.B(c51Var, jv4.a());
            case 9:
                return yt6.A(c51Var, jv4.a());
            case 10:
                return du6.A(c51Var, jv4.a());
            case 11:
                return z2a.D(c51Var, jv4.a());
            case 12:
                return h3a.D(c51Var, jv4.a());
            default:
                return m3d.A(c51Var, jv4.a());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ de(Class cls, be[] beVarArr, int i) {
        super(cls, beVarArr);
        this.d = i;
    }
}
