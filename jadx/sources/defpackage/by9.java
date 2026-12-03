package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import io.livekit.android.room.a;
import io.livekit.android.room.c;
import io.livekit.android.room.d;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.functions.Function1;
import livekit.org.webrtc.FrameCryptorKeyProvider;
import livekit.org.webrtc.audio.JavaAudioDeviceModule;
import livekit.org.webrtc.h;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class by9 {
    public uy7 A;
    public Boolean B;
    public boolean C;
    public String D;
    public String E;
    public final Context a;
    public final xh3 b;
    public final pz0 c;
    public final fcc d;
    public sz e;
    public int f;
    public String g;
    public String h;
    public boolean i;
    public qx9 j;
    public ey9 k;
    public String l;
    public final c4b m;
    public final yl9 n;
    public c o;
    public final clb p;
    public final am9 q;
    public final clb r;
    public final clb s;
    public final am9 t;
    public final clb u;
    public final am9 v;
    public zh1 w;
    public a73 x;
    public int y;
    public final n78 z;

    public by9(Context context, cf3 cf3Var, pz0 pz0Var, fcc fccVar) {
        cf3Var.getClass();
        pz0Var.getClass();
        fccVar.getClass();
        this.a = context;
        this.b = cf3Var;
        this.c = pz0Var;
        this.d = fccVar;
        this.g = "";
        c4b c4bVarA = hmf.a(1, 16, d21.b);
        c4bVarA.d(null);
        this.m = c4bVarA;
        this.n = qj1.b(c4bVarA);
        clb clbVarA = anf.a(kx9.c);
        this.p = clbVarA;
        this.q = qj1.c(clbVarA);
        this.r = anf.a(Boolean.FALSE);
        clb clbVarA2 = anf.a(null);
        this.s = clbVarA2;
        this.t = qj1.c(clbVarA2);
        clb clbVarA3 = anf.a(null);
        this.u = clbVarA3;
        this.v = qj1.c(clbVarA3);
        this.z = new n78();
        this.A = uy7.a;
        this.D = "unknown";
        this.E = "unknown";
    }

    public final void a() {
        ir9 ir9Var = (ir9) this.u.getValue();
        if (ir9Var == null) {
            return;
        }
        boolean z = this.C;
        for (jbc jbcVar : ir9Var.f().values()) {
            jr9 jr9Var = jbcVar instanceof jr9 ? (jr9) jbcVar : null;
            if (jr9Var != null && jr9Var.d == pac.AUDIO && !rg6.d(jr9Var.b, "bgm") && jr9Var.m != z) {
                jr9Var.m = z;
                Object obj = jr9Var.i.get();
                ir9 ir9Var2 = obj instanceof ir9 ? (ir9) obj : null;
                if (ir9Var2 != null) {
                    s97 s97VarU = t97.u();
                    String str = ir9Var2.a;
                    s97VarU.g();
                    ((t97) s97VarU.b).v(str);
                    String str2 = jr9Var.c;
                    s97VarU.g();
                    ((t97) s97VarU.b).r(str2);
                    t97 t97Var = (t97) s97VarU.d();
                    d dVar = ir9Var2.y;
                    boolean z2 = jr9Var.m;
                    t97[] t97VarArr = {t97Var};
                    dVar.getClass();
                    List listM = x40.M(t97VarArr);
                    ArrayList arrayList = new ArrayList(kv2.d(listM, 10));
                    Iterator it = listM.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((t97) it.next()).t());
                    }
                    ArrayList arrayListH = kv2.h(arrayList);
                    pd7 pd7VarT = qd7.t();
                    List listM2 = x40.M(t97VarArr);
                    pd7VarT.g();
                    ((qd7) pd7VarT.b).r(listM2);
                    pd7VarT.g();
                    ((qd7) pd7VarT.b).s(arrayListH);
                    pd7VarT.g();
                    ((qd7) pd7VarT.b).u(z2);
                    dc7 dc7VarS = fc7.s();
                    dc7VarS.g();
                    ((fc7) dc7VarS.b).A((qd7) pd7VarT.d());
                    dVar.q((fc7) dc7VarS.d());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [jf3] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r6v0, types: [jbc, kg7] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final Object b(kf3 kf3Var) {
        vx9 vx9Var;
        ?? r6;
        kg7 kg7Var;
        vf7 vf7Var;
        vac vacVarB;
        if (kf3Var instanceof vx9) {
            vx9Var = (vx9) kf3Var;
            int i = vx9Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                vx9Var.d = i - Integer.MIN_VALUE;
            } else {
                vx9Var = new vx9(this, kf3Var);
            }
        } else {
            vx9Var = new vx9(this, kf3Var);
        }
        Object obj = vx9Var.b;
        int i2 = vx9Var.d;
        boolean z = false;
        qac qacVar = qac.d;
        ?? r5 = 0;
        r5 = 0;
        try {
            if (i2 == 0) {
                mwc.g(obj);
                c cVar = this.o;
                if (cVar == null) {
                    return Boolean.FALSE;
                }
                vf7 vf7Var2 = cVar.B;
                kg7 kg7VarU = vf7Var2.u(qacVar);
                if (kg7VarU == null) {
                    kg7Var = kg7VarU;
                    kg7Var = null;
                }
                kg7Var = kg7VarU;
                r6 = kg7Var;
                if (this.A == uy7.a) {
                    if (kg7Var != null && (vacVarB = kg7Var.b()) != null) {
                        vf7Var2.F(vacVarB, true);
                    }
                    this.B = null;
                    return Boolean.FALSE;
                }
                if (kg7Var == null) {
                    if (cVar.k() != kx9.b) {
                        return Boolean.FALSE;
                    }
                    fv3 fv3Var = q84.a;
                    wx9 wx9Var = new wx9(vf7Var2, r5, z ? 1 : 0);
                    vx9Var.a = vf7Var2;
                    vx9Var.d = 1;
                    Object objG = wye.g(fv3Var, wx9Var, vx9Var);
                    zh3 zh3Var = zh3.a;
                    if (objG == zh3Var) {
                        return zh3Var;
                    }
                    vf7Var = vf7Var2;
                }
                if (r6 == 0) {
                    return Boolean.FALSE;
                }
                r6.c(this.A == uy7.b);
                this.B = Boolean.valueOf(r6.a());
                return Boolean.TRUE;
            }
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vf7Var = vx9Var.a;
            mwc.g(obj);
            kg7 kg7VarU2 = vf7Var.u(qacVar);
            if (kg7VarU2 != null) {
                r5 = kg7VarU2;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.w("RoomController", "microphone_publish_failed ".concat(e2.getClass().getSimpleName()));
        }
        r6 = r5;
        if (r6 == 0) {
            return Boolean.FALSE;
        }
        r6.c(this.A == uy7.b);
        this.B = Boolean.valueOf(r6.a());
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(uy7 uy7Var, kf3 kf3Var) {
        xx9 xx9Var;
        uy7 uy7Var2;
        l78 l78Var;
        Throwable th;
        l78 l78Var2;
        if (kf3Var instanceof xx9) {
            xx9Var = (xx9) kf3Var;
            int i = xx9Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                xx9Var.e = i - Integer.MIN_VALUE;
            } else {
                xx9Var = new xx9(this, kf3Var);
            }
        } else {
            xx9Var = new xx9(this, kf3Var);
        }
        Object objB = xx9Var.c;
        int i2 = xx9Var.e;
        Object obj = zh3.a;
        try {
            if (i2 == 0) {
                mwc.g(objB);
                xx9Var.a = uy7Var;
                n78 n78Var = this.z;
                xx9Var.b = n78Var;
                xx9Var.e = 1;
                if (n78Var.f(xx9Var) != obj) {
                    uy7Var2 = uy7Var;
                    l78Var = n78Var;
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l78Var2 = xx9Var.b;
                try {
                    mwc.g(objB);
                    Boolean bool = (Boolean) objB;
                    bool.getClass();
                    ((n78) l78Var2).h(null);
                    return bool;
                } catch (Throwable th2) {
                    th = th2;
                    ((n78) l78Var2).h(null);
                    throw th;
                }
            }
            l78Var = xx9Var.b;
            uy7Var2 = xx9Var.a;
            mwc.g(objB);
            this.A = uy7Var2;
            xx9Var.a = null;
            xx9Var.b = l78Var;
            xx9Var.e = 2;
            objB = b(xx9Var);
            if (objB != obj) {
                l78Var2 = l78Var;
                Boolean bool2 = (Boolean) objB;
                bool2.getClass();
                ((n78) l78Var2).h(null);
                return bool2;
            }
            return obj;
        } catch (Throwable th3) {
            l78 l78Var3 = l78Var;
            th = th3;
            l78Var2 = l78Var3;
            ((n78) l78Var2).h(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:92:0x0149  */
    public final Object d(c cVar, String str, String str2, kf3 kf3Var) {
        yx9 yx9Var;
        tx9 sx9Var;
        tx9 tx9Var;
        String strE;
        long jDoubleValue;
        Double dC;
        String strE2;
        if (kf3Var instanceof yx9) {
            yx9Var = (yx9) kf3Var;
            int i = yx9Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                yx9Var.d = i - Integer.MIN_VALUE;
            } else {
                yx9Var = new yx9(this, kf3Var);
            }
        } else {
            yx9Var = new yx9(this, kf3Var);
        }
        yx9 yx9Var2 = yx9Var;
        Object obj = yx9Var2.b;
        int i2 = yx9Var2.d;
        if (i2 == 0) {
            mwc.g(obj);
            ir9 ir9Var = (ir9) cVar.h().get(new ws8(str));
            if (ir9Var != null) {
                if (ir9Var.e() != xs8.b) {
                    ir9Var = null;
                }
                if (ir9Var != null) {
                    String str3 = this.g;
                    String str4 = cVar.B.a;
                    String str5 = ir9Var.a;
                    str2.getClass();
                    str4.getClass();
                    str5.getClass();
                    if (str3.length() == 0 || str4.length() == 0 || str5.length() == 0) {
                        sx9Var = null;
                    } else {
                        jp6.Companion.getClass();
                        jp6 jp6VarB = ep6.b(str2);
                        if (jp6VarB != null) {
                            jp6 jp6VarH = jp6VarB.h("session_id");
                            if (rg6.d(jp6VarH != null ? jp6VarH.e() : null, str3)) {
                                jp6 jp6VarH2 = jp6VarB.h("participant_sid");
                                if (rg6.d(jp6VarH2 != null ? jp6VarH2.e() : null, str4)) {
                                    jp6 jp6VarH3 = jp6VarB.h("agent_sid");
                                    if (rg6.d(jp6VarH3 != null ? jp6VarH3.e() : null, str5)) {
                                        jp6 jp6VarH4 = jp6VarB.h("state");
                                        if (rg6.d(jp6VarH4 != null ? jp6VarH4.e() : null, "admitted")) {
                                            jp6 jp6VarH5 = jp6VarB.h("channel_epoch");
                                            if (jp6VarH5 == null || (strE2 = jp6VarH5.e()) == null) {
                                                sx9Var = null;
                                            } else {
                                                if (strE2.length() <= 0) {
                                                    strE2 = null;
                                                }
                                                if (strE2 == null) {
                                                    sx9Var = null;
                                                } else {
                                                    sx9Var = new rx9(new qx9(str4, str5, strE2));
                                                }
                                            }
                                        } else {
                                            jp6 jp6VarH6 = jp6VarB.h("nonce");
                                            if (jp6VarH6 == null || (strE = jp6VarH6.e()) == null) {
                                                sx9Var = null;
                                            } else {
                                                String str6 = strE.length() > 0 ? strE : null;
                                                if (str6 == null) {
                                                    sx9Var = null;
                                                } else {
                                                    jp6 jp6VarH7 = jp6VarB.h("expires_after");
                                                    if (jp6VarH7 == null || (dC = jp6VarH7.c()) == null) {
                                                        jDoubleValue = 0;
                                                    } else {
                                                        if (dC.doubleValue() % 1.0d != 0.0d) {
                                                            dC = null;
                                                        }
                                                        if (dC != null) {
                                                            jDoubleValue = (long) dC.doubleValue();
                                                        } else {
                                                            jDoubleValue = 0;
                                                        }
                                                    }
                                                    sx9Var = new sx9(str3, str4, str6, jDoubleValue);
                                                }
                                            }
                                        }
                                    } else {
                                        sx9Var = null;
                                    }
                                } else {
                                    sx9Var = null;
                                }
                            } else {
                                sx9Var = null;
                            }
                        } else {
                            sx9Var = null;
                        }
                    }
                    if (sx9Var == null) {
                        oq3.j("authorization request does not match this connection");
                        return null;
                    }
                    if (sx9Var instanceof rx9) {
                        qx9 qx9Var = ((rx9) sx9Var).a;
                        this.j = qx9Var;
                        ey9 ey9Var = this.k;
                        if (ey9Var != null) {
                            String str7 = qx9Var.c;
                            if (!str7.equals(ey9Var.b)) {
                                ey9Var.b = str7;
                                zq zqVar = ey9Var.c;
                                long[] jArr = (long[]) zqVar.c;
                                Arrays.fill(jArr, 0, jArr.length, 0L);
                                zqVar.b = 0L;
                            }
                        }
                        j();
                        return "admitted";
                    }
                    if (!(sx9Var instanceof sx9)) {
                        x21.d();
                        return null;
                    }
                    sz szVar = this.e;
                    if (szVar == null) {
                        oq3.j("authorization unavailable");
                        return null;
                    }
                    sx9 sx9Var2 = (sx9) sx9Var;
                    String str8 = sx9Var2.a;
                    String str9 = sx9Var2.b;
                    String str10 = sx9Var2.c;
                    Long l = new Long(sx9Var2.d);
                    yx9Var2.a = sx9Var;
                    yx9Var2.d = 1;
                    Object objM = szVar.m(str8, str9, str10, l, yx9Var2);
                    zh3 zh3Var = zh3.a;
                    if (objM == zh3Var) {
                        return zh3Var;
                    }
                    tx9Var = sx9Var;
                }
            }
            oq3.j("caller is not the agent");
            return null;
        }
        if (i2 != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        tx9Var = yx9Var2.a;
        mwc.g(obj);
        return ((sx9) tx9Var).c;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v7, types: [bi3, jf3, lh3] */
    /* JADX WARN: Type inference failed for: r4v8 */
    public final Object e(h1b h1bVar, kf3 kf3Var) throws Throwable {
        zx9 zx9Var;
        c cVarH;
        ag4 ag4Var;
        ey9 ey9Var;
        boolean z;
        int i;
        h1b h1bVar2;
        ?? r4;
        if (kf3Var instanceof zx9) {
            zx9Var = (zx9) kf3Var;
            int i2 = zx9Var.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zx9Var.f = i2 - Integer.MIN_VALUE;
            } else {
                zx9Var = new zx9(this, kf3Var);
            }
        } else {
            zx9Var = new zx9(this, kf3Var);
        }
        zx9 zx9Var2 = zx9Var;
        Object obj = zx9Var2.d;
        int i3 = zx9Var2.f;
        xh3 xh3Var = this.b;
        int i4 = 0;
        try {
            if (i3 == 0) {
                mwc.g(obj);
                cVarH = h();
                f();
                int i5 = this.f;
                this.g = h1bVar.d;
                String str = h1bVar.k0;
                if (str != null) {
                    c96 c96Var = new c96(0, 1);
                    FrameCryptorKeyProvider frameCryptorKeyProvider = (FrameCryptorKeyProvider) c96Var.c;
                    byte[] bytes = str.getBytes(zq1.a);
                    bytes.getClass();
                    frameCryptorKeyProvider.a(bytes, 0);
                    ag4Var = new ag4();
                    ag4Var.a = c96Var;
                    ag4Var.b = j97.GCM;
                } else {
                    ag4Var = null;
                }
                cVarH.A = ag4Var;
                if (str != null) {
                    ey9Var = this.k;
                    if (ey9Var != null) {
                        byte[] bArrJ = zob.j(str);
                        byte[] bArrJ2 = zob.j("pickle-room-data-v1");
                        Mac mac = Mac.getInstance("HmacSHA256");
                        mac.init(new SecretKeySpec(new byte[32], "HmacSHA256"));
                        byte[] bArrDoFinal = mac.doFinal(bArrJ);
                        bArrDoFinal.getClass();
                        byte[] bArrE = x40.E(bArrJ2, new byte[]{1});
                        Mac mac2 = Mac.getInstance("HmacSHA256");
                        mac2.init(new SecretKeySpec(bArrDoFinal, "HmacSHA256"));
                        byte[] bArrDoFinal2 = mac2.doFinal(bArrE);
                        bArrDoFinal2.getClass();
                        if (!MessageDigest.isEqual(bArrDoFinal2, ey9Var.a.getEncoded())) {
                            ey9Var = null;
                        }
                        if (ey9Var == null) {
                            ey9Var = new ey9(str);
                        }
                    } else {
                        ey9Var = new ey9(str);
                    }
                } else {
                    ey9Var = null;
                }
                this.k = ey9Var;
                if (this.i) {
                    z = false;
                } else {
                    z = false;
                    er5 er5Var = new er5(xh3Var.t().minusKey(pt2.f), this, cVarH, false ? 1 : 0, 21);
                    vf7 vf7Var = cVarH.B;
                    vf7Var.getClass();
                    r2a r2aVar = vf7Var.J;
                    r2aVar.getClass();
                    Map map = r2aVar.d;
                    map.getClass();
                    map.put("pickle.authorize", er5Var);
                    this.i = true;
                }
                fcc fccVar = this.d;
                fccVar.getClass();
                if (fccVar.c.compareAndSet(false, true)) {
                    cVarH.l.c("lk.transcription", new ir0(6, cVarH, fccVar));
                }
                l(kx9.a);
                try {
                    String str2 = h1bVar.b;
                    String str3 = h1bVar.c;
                    x63 x63Var = new x63(126);
                    zx9Var2.a = h1bVar;
                    zx9Var2.b = cVarH;
                    zx9Var2.c = i5;
                    zx9Var2.f = 1;
                    i = i5;
                    Object objD = qkf.d(new nu5(cVarH, x63Var, str2, str3, (jf3) null), zx9Var2);
                    zh3 zh3Var = zh3.a;
                    if (objD == zh3Var) {
                        return zh3Var;
                    }
                    h1bVar2 = h1bVar;
                    r4 = z;
                } catch (Throwable th) {
                    th = th;
                    i3 = i5;
                    if (i3 == this.f) {
                        f();
                    }
                    throw th;
                }
            } else {
                if (i3 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = zx9Var2.c;
                cVarH = zx9Var2.b;
                h1bVar2 = zx9Var2.a;
                mwc.g(obj);
                r4 = 0;
            }
            if (i != this.f) {
                throw new IOException("room connection superseded");
            }
            if (cVarH.k() == kx9.c) {
                throw new IOException("room connection ended while connecting");
            }
            zf4 zf4Var = cVarH.y;
            if (zf4Var != null) {
                zf4Var.h = true;
            }
            this.h = h1bVar2.d;
            k();
            l(kx9.b);
            wye.e(xh3Var, r4, r4, new ay9(this, r4, i4), 3);
            return iic.a;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void f() {
        this.f++;
        c cVar = this.o;
        if (cVar != null && cVar.k() != kx9.c) {
            d dVar = cVar.a.a;
            dVar.getClass();
            dc7 dc7VarS = fc7.s();
            ib7 ib7VarX = jb7.x();
            ib7VarX.g();
            ((jb7) ib7VarX.b).z();
            ib7VarX.g();
            ((jb7) ib7VarX.b).y();
            jb7 jb7Var = (jb7) ib7VarX.d();
            dc7VarS.g();
            ((fc7) dc7VarS.b).v(jb7Var);
            dVar.q((fc7) dc7VarS.d());
            cVar.l(w74.b);
        }
        g();
    }

    public final void g() {
        this.h = null;
        clb clbVar = this.r;
        if (((Boolean) clbVar.getValue()).booleanValue()) {
            i(false);
        }
        Boolean bool = Boolean.FALSE;
        clbVar.k(null, bool);
        this.B = null;
        this.j = null;
        this.u.setValue(null);
        j();
        l(kx9.c);
        a73 a73Var = this.x;
        if (a73Var != null) {
            a73Var.invoke(bool, bool);
        }
    }

    public final c h() {
        c cVar = this.o;
        if (cVar != null) {
            return cVar;
        }
        Context applicationContext = this.a.getApplicationContext();
        applicationContext.getClass();
        int i = 9;
        i77 i77Var = new i77(new c96(21, new pm7(9), new je8()));
        Context applicationContext2 = applicationContext.getApplicationContext();
        if (!(applicationContext2 instanceof Application)) {
            fi7 fi7Var = g7f.a;
            fi7 fi7Var2 = fi7.d;
            if (fi7Var2.compareTo(fi7Var) >= 0) {
                ou6.d(fi7Var2, null, "Application context was not found, this may cause memory leaks.");
            }
        }
        applicationContext2.getClass();
        ap8 ap8Var = new ap8(i77Var);
        ye9 ye9VarA = y94.a(e50.a(new tx3(new tx3(ap8Var, i), 14)));
        iwc iwcVar = new iwc(ye9VarA);
        ye9 ye9VarA2 = d7b.a(e50.a(f6f.a));
        ge0 ge0Var = new ge0(applicationContext2, 2);
        ye9 ye9VarA3 = y94.a(e50.a(new n6b(iwcVar, ye9VarA2, ye9VarA, d7b.a(e50.a(new rf0(ge0Var, 4))))));
        ye9 ye9VarA4 = y94.a(e50.a(new rf0(ge0Var, 2)));
        tx3 tx3Var = new tx3(ap8Var, 3);
        tx3 tx3Var2 = new tx3(ap8Var, 8);
        int i2 = 1;
        ge0 ge0Var2 = new ge0(new bp8(ap8Var, i2), 1);
        ge0 ge0Var3 = new ge0(ge0Var2, 0);
        ye9 ye9VarA5 = y94.a(e50.a(e9f.a));
        ye9 ye9VarA6 = y94.a(e50.a(new fe0(new tx3(ap8Var, 6), ge0Var2, ye9VarA5, y94.a(e50.a(new rf0(ge0Var, i2))))));
        ye9 ye9VarA7 = y94.a(e50.a(ajf.a));
        ye9 ye9VarA8 = y94.a(e50.a(zif.a));
        ye9 ye9VarA9 = y94.a(e50.a(new wk9(tx3Var, tx3Var2, ge0Var3, ge0Var, ye9VarA5, ye9VarA6, ye9VarA7, ye9VarA8)));
        ye9 ye9VarA10 = y94.a(e50.a(new t14(new tx3(ap8Var, 7), ye9VarA5, 6)));
        t14 t14Var = new t14(ye9VarA10, 7);
        zk9 zk9Var = new zk9(ye9VarA4, t14Var, new tx3(ap8Var, 11), 1);
        zk9 zk9Var2 = new zk9(ye9VarA4, t14Var, new tx3(ap8Var, 10), 0);
        cp8 cp8Var = new cp8();
        ye9 ye9VarA11 = y94.a(e50.a(new t14(ye9VarA4, new tx3(ap8Var, 4))));
        ye9 ye9VarA12 = y94.a(e50.a(new xk9(ye9VarA4, ye9VarA9, zk9Var, zk9Var2, cp8Var, ye9VarA5, new t14(ye9VarA11, 4))));
        ye9 ye9VarA13 = y94.a(e50.a(new t14(ye9VarA12, 8)));
        ye9 ye9VarA14 = d7b.a(e50.a(new t14(ye9VarA12, 9)));
        ye9 ye9VarA15 = y94.a(e50.a(new fe0(ye9VarA3, new ge0(new uw8(new tw8(ye9VarA13, ye9VarA14)), 2), ye9VarA14, 2)));
        ye9 ye9VarA16 = y94.a(e50.a(kxe.a));
        t14 t14Var2 = new t14();
        ye9 ye9VarA17 = e50.a(new ge0(new ng7(new x7a(ye9VarA13, ge0Var, ye9VarA10, ye9VarA16, t14Var2, ye9VarA14)), 2));
        if (t14Var2.b != null) {
            g8a.p();
            return null;
        }
        t14Var2.b = ye9VarA17;
        ge0 ge0Var4 = new ge0(new bg7(), 2);
        t14 t14Var3 = new t14(ye9VarA11, 3);
        t14 t14Var4 = new t14(new tx3(ap8Var, 5), ye9VarA9, 2);
        ge0 ge0Var5 = new ge0(new bf7(new v7(t14Var3, ye9VarA7, ye9VarA8, t14Var4, ye9VarA14, 19)), 2);
        yk9 yk9Var = new yk9(ye9VarA13);
        t14 t14Var5 = new t14(ye9VarA15, 1);
        ye9 ye9VarA18 = y94.a(e50.a(new f2a(ye9VarA15, t14Var5, 0)));
        ye9 ye9VarA19 = y94.a(e50.a(new f2a(ye9VarA15, t14Var5, 1)));
        o26 o26Var = new o26(new xf7(ye9VarA15, ye9VarA13, ge0Var, ye9VarA10, ge0Var4, t14Var2, ge0Var5, ye9VarA16, yk9Var, t14Var5, ye9VarA18, ye9VarA19), 5);
        int i3 = 0;
        ye9 ye9VarA20 = y94.a(e50.a(new fe0(y94.a(e50.a(new rf0(ge0Var, i3))), new bp8(ap8Var, i3), ge0Var2, i3)));
        uf5 uf5Var = new uf5(new vz9(ye9VarA13, 20));
        ye9 ye9VarA21 = d7b.a(e50.a(new zk9(ye9VarA5, new ge0(new rf0(ge0Var, 3), 4))));
        int i4 = 27;
        nn6 nn6Var = new nn6(new n08(i4, ye9VarA, ye9VarA2));
        z86 z86Var = new z86(new i46(i4, ye9VarA3, new ge0(new nq9(new d26(ye9VarA14, 21)), 2), new ge0(new lr9(new o26(ye9VarA14, 18)), 2)));
        a aVar = (a) ye9VarA15.get();
        h hVar = (h) ye9VarA10.get();
        sx3 sx3Var = (sx3) ye9VarA16.get();
        fv3 fv3Var = q84.a;
        erf.b(fv3Var);
        fv3 fv3Var2 = q84.a;
        ut3 ut3Var = ut3.c;
        erf.b(ut3Var);
        de0 de0Var = (de0) ye9VarA20.get();
        tt2 tt2Var = (tt2) ye9VarA5.get();
        jx2 jx2Var = (jx2) ye9VarA6.get();
        lg0 lg0Var = (lg0) t14Var3.get();
        qu6 qu6Var = new qu6(0);
        Function1 function1 = (Function1) ye9VarA21.get();
        JavaAudioDeviceModule javaAudioDeviceModule = (JavaAudioDeviceModule) ye9VarA9.get();
        ((OkHttpClient) ye9VarA.get()).getClass();
        c cVar2 = new c(applicationContext2, aVar, hVar, o26Var, sx3Var, fv3Var, ut3Var, de0Var, tt2Var, uf5Var, jx2Var, lg0Var, qu6Var, function1, javaAudioDeviceModule, nn6Var, new di8(), (ve0) t14Var4.get(), new y66(), (e2a) ye9VarA18.get(), (r2a) ye9VarA19.get(), z86Var);
        cVar2.z = true;
        cVar2.B.y = true;
        cVar2.A = null;
        this.o = cVar2;
        wye.e(this.b, null, null, new sf9(cVar2, this, null, 16), 3);
        return cVar2;
    }

    public final void i(boolean z) {
        zh1 zh1Var = this.w;
        if (zh1Var != null) {
            zh1Var.i("room_reconnect", jq7.g(new lr8("phase", new r0c("complete")), new lr8("mode", new r0c("sdk")), new lr8("succeeded", new o0c(z))));
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    public final void j() {
        c cVar = this.o;
        qx9 qx9Var = this.j;
        if (qx9Var == null || cVar == null || !rg6.d(qx9Var.a, cVar.B.a)) {
            qx9Var = null;
        } else {
            String str = qx9Var.b;
            ir9 ir9Var = (ir9) this.u.getValue();
            if (!rg6.d(str, ir9Var != null ? ir9Var.a : null)) {
                qx9Var = null;
            }
        }
        this.j = qx9Var;
        String str2 = qx9Var != null ? qx9Var.c : null;
        if (rg6.d(str2, this.l)) {
            return;
        }
        this.l = str2;
        this.m.d(str2);
    }

    public final void k() {
        for (Object obj : h().h().values()) {
            if (((ir9) obj).e() == xs8.b) {
                this.u.setValue((ir9) obj);
                j();
                a();
            }
        }
        obj = null;
        this.u.setValue((ir9) obj);
        j();
        a();
    }

    public final void l(kx9 kx9Var) {
        clb clbVar = this.p;
        kx9 kx9Var2 = (kx9) clbVar.getValue();
        if (kx9Var2 == kx9Var) {
            return;
        }
        clbVar.k(null, kx9Var);
        zh1 zh1Var = this.w;
        if (zh1Var != null) {
            zh1Var.i("room_connection_state", jq7.g(new lr8("state", new r0c(ibd.b(kx9Var))), new lr8("from", new r0c(ibd.b(kx9Var2)))));
        }
    }
}
