package defpackage;

import android.animation.Animator;
import android.content.Context;
import android.content.SharedPreferences;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.PopupWindow;
import androidx.fragment.app.j;
import androidx.media3.common.util.GlUtil$GlException;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.serialization.KSerializer;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class hs3 implements z61, l91, ip3, we5, rm9, li1, hg3, rb5, k70, fg4, hm4, d69 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public hs3(int i) {
        this.a = i;
        switch (i) {
            case 13:
                this.b = new woc(0);
                this.c = new woc(0);
                break;
            case 14:
                this.b = new HashMap();
                this.c = new h9d(21);
                break;
            case 19:
                int i2 = i66.c;
                this.c = new x7b(-2);
                this.b = new x56(4);
                break;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                break;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                this.b = new HashMap();
                this.c = zt2.b;
                break;
            default:
                this.b = EGL14.EGL_NO_CONTEXT;
                this.c = new ArrayList();
                break;
        }
    }

    public static zt2 u(zt2 zt2Var, List list) {
        zt2Var.getClass();
        Map map = zt2Var.a;
        HashMap map2 = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                map2.remove(str);
            }
        }
        return new zt2(map2);
    }

    @Override // defpackage.ip3
    public kp3 B() {
        return new ms3((Context) this.b, ((pm7) this.c).B());
    }

    public t3c a(List list) {
        hj4 hj4Var;
        Exception e;
        try {
            int size = list.size();
            int i = 0;
            hj4Var = null;
            while (i < size) {
                try {
                    hj4 hj4Var2 = (hj4) list.get(i);
                    try {
                        hj4Var2.a((nk0) this.c);
                        i++;
                        hj4Var = hj4Var2;
                    } catch (Exception e2) {
                        e = e2;
                        hj4Var = hj4Var2;
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                        sb2.append(((w0) ((nk0) this.c).f).u());
                        sb2.append(", composition=");
                        sb2.append(((nk0) this.c).f());
                        sb2.append(", selection=");
                        nk0 nk0Var = (nk0) this.c;
                        sb2.append((Object) p5c.h(faf.d(nk0Var.b, nk0Var.c)));
                        sb2.append("):");
                        sb.append(sb2.toString());
                        sb.append('\n');
                        jv2.U(list, sb, "\n", new ze2(hj4Var, this), 60);
                        throw new RuntimeException(sb.toString(), e);
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            }
            nk0 nk0Var2 = (nk0) this.c;
            nk0Var2.getClass();
            su suVar = new su(((w0) nk0Var2.f).toString());
            nk0 nk0Var3 = (nk0) this.c;
            long jD = faf.d(nk0Var3.b, nk0Var3.c);
            p5c p5cVar = p5c.g(((t3c) this.b).b) ? null : new p5c(jD);
            t3c t3cVar = new t3c(suVar, p5cVar != null ? p5cVar.a : faf.d(p5c.e(jD), p5c.f(jD)), ((nk0) this.c).f());
            this.b = t3cVar;
            return t3cVar;
        } catch (Exception e4) {
            hj4Var = null;
            e = e4;
        }
    }

    @Override // defpackage.z61
    public Type b() {
        return (Type) this.b;
    }

    public wh4 c() throws GeneralSecurityException {
        ECPoint eCPoint;
        ai4 ai4Var = (ai4) this.b;
        if (ai4Var == null) {
            s16.m("Cannot build without a ecdsa public key");
            return null;
        }
        d26 d26Var = (d26) this.c;
        if (d26Var == null) {
            s16.m("Cannot build without a private value");
            return null;
        }
        BigInteger bigInteger = (BigInteger) d26Var.b;
        ECPoint eCPoint2 = ai4Var.f;
        rh4 rh4Var = ai4Var.e.d;
        BigInteger order = rh4Var.b.getOrder();
        if (bigInteger.signum() <= 0 || bigInteger.compareTo(order) >= 0) {
            s16.m("Invalid private value");
            return null;
        }
        ECParameterSpec eCParameterSpec = rh4Var.b;
        if (!rk4.f(eCParameterSpec, rk4.a) && !rk4.f(eCParameterSpec, rk4.b) && !rk4.f(eCParameterSpec, rk4.c)) {
            s16.m("spec must be NIST P256, P384 or P521");
            return null;
        }
        if (bigInteger.signum() != 1) {
            s16.m("k must be positive");
            return null;
        }
        if (bigInteger.compareTo(eCParameterSpec.getOrder()) >= 0) {
            s16.m("k must be smaller than the order of the generator");
            return null;
        }
        EllipticCurve curve = eCParameterSpec.getCurve();
        ECPoint generator = eCParameterSpec.getGenerator();
        rk4.b(generator, curve);
        BigInteger a = eCParameterSpec.getCurve().getA();
        BigInteger bigIntegerD = rk4.d(curve);
        qk4 qk4VarG = rk4.g(ECPoint.POINT_INFINITY, bigIntegerD);
        qk4 qk4VarG2 = rk4.g(generator, bigIntegerD);
        for (int iBitLength = bigInteger.bitLength(); iBitLength >= 0; iBitLength--) {
            if (bigInteger.testBit(iBitLength)) {
                qk4VarG = rk4.a(qk4VarG, qk4VarG2, a, bigIntegerD);
                qk4VarG2 = rk4.c(qk4VarG2, a, bigIntegerD);
            } else {
                qk4VarG2 = rk4.a(qk4VarG, qk4VarG2, a, bigIntegerD);
                qk4VarG = rk4.c(qk4VarG, a, bigIntegerD);
            }
        }
        if (qk4VarG.c.equals(BigInteger.ZERO)) {
            eCPoint = ECPoint.POINT_INFINITY;
        } else {
            BigInteger bigIntegerModInverse = qk4VarG.c.modInverse(bigIntegerD);
            BigInteger bigIntegerMod = bigIntegerModInverse.multiply(bigIntegerModInverse).mod(bigIntegerD);
            eCPoint = new ECPoint(qk4VarG.a.multiply(bigIntegerMod).mod(bigIntegerD), qk4VarG.b.multiply(bigIntegerMod).mod(bigIntegerD).multiply(bigIntegerModInverse).mod(bigIntegerD));
        }
        rk4.b(eCPoint, curve);
        if (eCPoint.equals(eCPoint2)) {
            return new wh4();
        }
        s16.m("Invalid private value");
        return null;
    }

    @Override // defpackage.hg3
    public Object d(Object obj) {
        ResponseBody responseBody = (ResponseBody) obj;
        responseBody.getClass();
        r26 r26Var = (r26) this.c;
        KSerializer kSerializer = (KSerializer) this.b;
        String strH = responseBody.h();
        strH.getClass();
        return ((ym6) r26Var.b).b(strH, kSerializer);
    }

    @Override // defpackage.d69
    public e69 e(e69 e69Var) {
        orf orfVar;
        switch (this.a) {
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                gc5 gc5Var = (gc5) this.b;
                bo4 bo4Var = e69Var instanceof bo4 ? (bo4) e69Var : null;
                if (bo4Var != null && bo4Var.a == gc5Var && bo4Var.b != null) {
                    return bo4Var;
                }
                hh4 hh4VarP = ((hh4) this.c).p((zof) gc5Var.b.b);
                bo4 bo4Var2 = new bo4();
                bo4Var2.a = gc5Var;
                bo4Var2.b = hh4VarP;
                return bo4Var2;
            default:
                pg4 pg4Var = (pg4) this.b;
                i15 i15Var = e69Var instanceof i15 ? (i15) e69Var : null;
                int iG = rrf.g(pg4Var);
                int i = iG > 250 ? 6 : 5;
                int i2 = 1 << i;
                if (i15Var != null && (orfVar = i15Var.b) != null && orfVar.b() >= i2) {
                    return i15Var;
                }
                int i3 = ((iG + i) - 1) / i;
                int i4 = i + 1;
                hh4[] hh4VarArr = new hh4[i4];
                hh4VarArr[0] = (hh4) this.c;
                for (int i5 = 1; i5 < i; i5++) {
                    hh4VarArr[i5] = hh4VarArr[i5 - 1].t(i3);
                }
                hh4VarArr[i] = hh4VarArr[0].r(hh4VarArr[1]);
                pg4Var.p(hh4VarArr, 0, i4, null);
                hh4[] hh4VarArr2 = new hh4[i2];
                hh4VarArr2[0] = hh4VarArr[0];
                for (int i6 = i - 1; i6 >= 0; i6--) {
                    hh4 hh4Var = hh4VarArr[i6];
                    int i7 = 1 << i6;
                    for (int i8 = i7; i8 < i2; i8 += i7 << 1) {
                        hh4VarArr2[i8] = hh4VarArr2[i8 - i7].a(hh4Var);
                    }
                }
                pg4Var.p(hh4VarArr2, 0, i2, null);
                i15 i15Var2 = new i15();
                i15Var2.a = null;
                i15Var2.b = null;
                i15Var2.c = -1;
                i15Var2.b = pg4Var.b(hh4VarArr2, i2);
                i15Var2.a = hh4VarArr[i];
                i15Var2.c = i;
                return i15Var2;
        }
    }

    @Override // defpackage.l91
    public void f(x61 x61Var, Throwable th) {
        ((is3) this.c).a.execute(new l1(this, (l91) this.b, th));
    }

    @Override // defpackage.we5
    public EGLContext g(EGLDisplay eGLDisplay, int i, int[] iArr) throws GlUtil$GlException {
        EGLContext eGLContextL = u2f.l((EGLContext) this.b, eGLDisplay, i, iArr);
        ((ArrayList) this.c).add(eGLContextL);
        return eGLContextL;
    }

    @Override // defpackage.z61
    public Object h(ci8 ci8Var) {
        Executor executor = (Executor) this.c;
        return executor == null ? ci8Var : new is3(executor, ci8Var);
    }

    @Override // defpackage.rm9
    public void i(String str) {
        str.getClass();
        ArrayList arrayList = (ArrayList) this.c;
        arrayList.remove(str);
        arrayList.add(0, str);
        ((SharedPreferences) this.b).edit().putString("pref_key_recent_emoji", jv2.V(arrayList, ",", null, null, null, 62)).commit();
    }

    @Override // defpackage.rb5
    public void j(Throwable th) {
        int i = ((xsb) this.b).f;
        if (i == 2 && (th instanceof CancellationException)) {
            s9f.g("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
            return;
        }
        s9f.s("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + m7f.a(i), th);
    }

    @Override // defpackage.k70
    public c96 k() {
        BigInteger bigInteger = ((qg4) this.b).d;
        int iBitLength = bigInteger.bitLength();
        int i = iBitLength >>> 2;
        while (true) {
            BigInteger bigIntegerA = is0.a(iBitLength, (SecureRandom) this.c);
            if (bigIntegerA.compareTo(fg4.u) >= 0 && bigIntegerA.compareTo(bigInteger) < 0) {
                int i2 = 0;
                if ((bigIntegerA.signum() == 0 ? 0 : bigIntegerA.shiftLeft(1).add(bigIntegerA).xor(bigIntegerA).bitCount()) >= i) {
                    return new c96(19, new kh4(new h15(i2).c(((qg4) this.b).c, bigIntegerA), (qg4) this.b), new jh4(bigIntegerA, (qg4) this.b));
                }
            }
        }
    }

    @Override // defpackage.hm4
    public Object l() {
        return (tic) this.b;
    }

    @Override // defpackage.we5
    public EGLSurface m(EGLDisplay eGLDisplay, Object obj, int i, boolean z) throws GlUtil$GlException {
        int[] iArr;
        int[] iArr2 = u2f.e;
        if (i == 3 || i == 10) {
            iArr = u2f.a;
        } else {
            if (i != 7 && i != 6) {
                oq3.n(oe9.j(i, "Unsupported color transfer: "));
                return null;
            }
            iArr = u2f.b;
            if (!z) {
                if (i == 6) {
                    if (!u2f.v()) {
                        throw new GlUtil$GlException("BT.2020 PQ OpenGL output isn't supported.");
                    }
                    iArr2 = u2f.c;
                } else {
                    if (!u2f.w("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                        throw new GlUtil$GlException("BT.2020 HLG OpenGL output isn't supported.");
                    }
                    iArr2 = u2f.d;
                }
            }
        }
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, u2f.u(eGLDisplay, iArr), obj, iArr2, 0);
        u2f.f("Error creating a new EGL surface");
        return eGLSurfaceEglCreateWindowSurface;
    }

    @Override // defpackage.we5
    public ff5 n(int i, int i2, int i3) throws GlUtil$GlException {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        u2f.g();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        u2f.g();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        u2f.g();
        return new ff5(i, iArr[0], i2, i3);
    }

    @Override // defpackage.l91
    public void o(x61 x61Var, zu9 zu9Var) {
        ((is3) this.c).a.execute(new l1(6, this, (l91) this.b, zu9Var));
    }

    @Override // defpackage.li1
    public void onCancel() {
        ((Animator) this.b).end();
        if (j.I(2)) {
            Log.v("FragmentManager", "Animator from operation " + ((uhb) this.c) + " has been canceled.");
        }
    }

    @Override // defpackage.rb5
    public void onSuccess(Object obj) {
        ftb ftbVar = (ftb) obj;
        ftbVar.getClass();
        ((gtb) ((v7) this.c).b).b(ftbVar);
    }

    @Override // defpackage.we5
    public EGLSurface p(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return u2f.m(eGLContext, eGLDisplay);
    }

    @Override // defpackage.hm4
    public boolean q(CharSequence charSequence, int i, int i2, ofc ofcVar) {
        if ((ofcVar.c & 4) > 0) {
            return true;
        }
        if (((tic) this.b) == null) {
            this.b = new tic(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((tsf) this.c).getClass();
        ((tic) this.b).setSpan(new pfc(ofcVar), i, i2, 33);
        return true;
    }

    @Override // defpackage.rm9
    public Object r() {
        return (ArrayList) this.c;
    }

    @Override // defpackage.we5
    public void s(EGLDisplay eGLDisplay) throws GlUtil$GlException {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            u2f.o((EGLContext) arrayList.get(i), eGLDisplay);
        }
        EGL14.eglReleaseThread();
        u2f.f("Error releasing thread");
        EGL14.eglTerminate(eGLDisplay);
        u2f.f("Error terminating display");
    }

    public void t() {
        this.b = null;
        this.c = null;
    }

    public String v() {
        return ((String) this.c).concat("/bundle.json");
    }

    public iw4 w(Object... objArr) {
        Constructor constructorA;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    constructorA = ((rr3) this.b).a();
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.c).set(true);
                    constructorA = null;
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating extension", e);
                }
            }
            constructorA = null;
        }
        if (constructorA == null) {
            return null;
        }
        try {
            return (iw4) constructorA.newInstance(objArr);
        } catch (Exception e2) {
            ms4.k("Unexpected error creating extractor", e2);
            return null;
        }
    }

    public void x(zt2 zt2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() != null) {
                lb8.a();
                return;
            } else {
                List list = (List) entry.getValue();
                if (!u(zt2Var, list).equals(u((zt2) this.c, list))) {
                    throw null;
                }
            }
        }
        this.c = zt2Var;
    }

    public void y(String str) {
        c84 c84Var;
        synchronized (this) {
            try {
                Object obj = ((HashMap) this.b).get(str);
                arf.c(obj, "Argument must not be null");
                c84Var = (c84) obj;
                int i = c84Var.b;
                if (i < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + c84Var.b);
                }
                int i2 = i - 1;
                c84Var.b = i2;
                if (i2 == 0) {
                    c84 c84Var2 = (c84) ((HashMap) this.b).remove(str);
                    if (!c84Var2.equals(c84Var)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + c84Var + ", but actually removed: " + c84Var2 + ", safeKey: " + str);
                    }
                    h9d h9dVar = (h9d) this.c;
                    synchronized (((ArrayDeque) h9dVar.b)) {
                        try {
                            if (((ArrayDeque) h9dVar.b).size() < 10) {
                                ((ArrayDeque) h9dVar.b).offer(c84Var2);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        c84Var.a.unlock();
    }

    public void z() {
        sz4.h(new File(v()));
        sz4.h(new File(((String) this.c).concat("/etag.txt")));
    }

    public /* synthetic */ hs3(int i, boolean z) {
        this.a = i;
    }

    public /* synthetic */ hs3(Object obj, Object obj2, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    public hs3(Context context, am4 am4Var, View view) {
        this.a = 21;
        this.b = view;
        this.c = new PopupWindow((View) am4Var, -2, -2, false);
    }

    public /* synthetic */ hs3(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public hs3(Context context, int i) {
        ArrayList arrayList;
        this.a = i;
        switch (i) {
            case 3:
                this.b = context.getApplicationContext();
                this.c = new rr3(13);
                break;
            case 7:
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.emoji2.emojipicker.preferences", 0);
                this.b = sharedPreferences;
                String string = sharedPreferences.getString("pref_key_recent_emoji", null);
                if (string != null) {
                    arrayList = new ArrayList(sob.Y(string, new String[]{","}, 6));
                } else {
                    arrayList = new ArrayList();
                }
                this.c = arrayList;
                break;
            default:
                pm7 pm7Var = new pm7(21);
                this.b = context.getApplicationContext();
                this.c = pm7Var;
                break;
        }
    }

    public hs3(EditText editText) {
        this.a = 20;
        this.b = editText;
        om4 om4Var = new om4(editText);
        this.c = om4Var;
        editText.addTextChangedListener(om4Var);
        if (kl4.b == null) {
            synchronized (kl4.a) {
                try {
                    if (kl4.b == null) {
                        kl4 kl4Var = new kl4();
                        try {
                            kl4.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, kl4.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        kl4.b = kl4Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        editText.setEditableFactory(kl4.b);
    }

    public hs3(String str) {
        this.a = 26;
        this.c = null;
        this.b = str;
    }

    public hs3(Set set) {
        this.a = 19;
        crf.q(!set.isEmpty());
        crf.o("trackTypes must only contain TRACK_TYPE_AUDIO and/or TRACK_TYPE_VIDEO.", kj4.e.containsAll(set));
        this.c = i66.p(set);
        this.b = new x56(4);
    }

    public hs3(List list) {
        this.a = 19;
        int i = i66.c;
        this.c = new x7b(-2);
        x56 x56Var = new x56(4);
        x56Var.d(list);
        this.b = x56Var;
    }

    public hs3(lx3 lx3Var) {
        this.a = 9;
        this.c = lx3Var;
    }

    public hs3(rr3 rr3Var) {
        this.a = 5;
        this.b = rr3Var;
        this.c = new AtomicBoolean(false);
    }
}
