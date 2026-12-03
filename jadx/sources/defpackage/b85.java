package defpackage;

import android.animation.Animator;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.AssetManager;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextPaint;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResult;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.j;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.a;
import com.linecorp.linesdk.auth.LineLoginResult;
import com.linecorp.linesdk.auth.internal.LineAuthenticationActivity;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class b85 implements hra, qh8, o50, uqb, ob, cy7, dy7, af9 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public b85(int i) {
        this.a = i;
        switch (i) {
            case 11:
                this.b = new HashMap();
                break;
            case 15:
                this.b = new HashSet();
                this.c = new HashMap();
                break;
            case 18:
                Float fValueOf = Float.valueOf(0.0f);
                xec xecVar = mof.a;
                this.c = new gu(xecVar, fValueOf, (mu) xecVar.a.invoke(fValueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
                break;
            case 20:
                this.b = new HashSet();
                break;
            default:
                this.b = new mj5(null);
                this.c = new HashMap();
                break;
        }
    }

    public Object A(p59 p59Var) {
        HashMap map = (HashMap) this.c;
        mj5 mj5Var = (mj5) map.get(p59Var);
        if (mj5Var == null) {
            mj5Var = new mj5(p59Var);
            map.put(p59Var, mj5Var);
        } else {
            p59Var.a();
        }
        mj5 mj5Var2 = mj5Var.d;
        mj5Var2.c = mj5Var.c;
        mj5Var.c.d = mj5Var2;
        mj5 mj5Var3 = (mj5) this.b;
        mj5Var.d = mj5Var3;
        mj5 mj5Var4 = mj5Var3.c;
        mj5Var.c = mj5Var4;
        mj5Var4.d = mj5Var;
        mj5Var.d.c = mj5Var;
        ArrayList arrayList = mj5Var.b;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return mj5Var.b.remove(size - 1);
        }
        return null;
    }

    public js7 B() {
        return (js7) ((tbb) ((y68) this.c)).getValue();
    }

    public synchronized Map C() {
        Map mapUnmodifiableMap;
        mapUnmodifiableMap = (Map) this.c;
        if (mapUnmodifiableMap == null) {
            mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = mapUnmodifiableMap;
        }
        return mapUnmodifiableMap;
    }

    public wq6 D(c51 c51Var) throws GeneralSecurityException {
        g1 g1Var = (g1) this.b;
        try {
            y0 y0VarU = g1Var.u();
            a aVarG = y0VarU.g(c51Var);
            y0VarU.h(aVarG);
            a aVarA = y0VarU.a(aVarG);
            uq6 uq6VarB = wq6.B();
            String strR = g1Var.r();
            uq6VarB.h();
            ((wq6) uq6VarB.b).D(strR);
            z41 z41VarF = aVarA.f();
            uq6VarB.h();
            ((wq6) uq6VarB.b).E(z41VarF);
            vq6 vq6VarV = g1Var.v();
            uq6VarB.h();
            ((wq6) uq6VarB.b).C(vq6VarV);
            return (wq6) uq6VarB.d();
        } catch (InvalidProtocolBufferException e) {
            throw new GeneralSecurityException("Unexpected proto", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object E(yx5 yx5Var, wz5 wz5Var, au5 au5Var, kf3 kf3Var) {
        gr5 gr5Var;
        wz5 wz5Var2;
        yx5 yx5Var2;
        jp6 jp6VarC;
        fx5 fx5Var;
        au5 au5Var2 = au5Var;
        if (kf3Var instanceof gr5) {
            gr5Var = (gr5) kf3Var;
            int i = gr5Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                gr5Var.f = i - Integer.MIN_VALUE;
            } else {
                gr5Var = new gr5(this, kf3Var);
            }
        } else {
            gr5Var = new gr5(this, kf3Var);
        }
        Object objG = gr5Var.d;
        int i2 = gr5Var.f;
        jf3 jf3Var = null;
        if (i2 == 0) {
            mwc.g(objG);
            fv3 fv3Var = q84.a;
            hr5 hr5Var = new hr5(au5Var2, jf3Var, 0);
            gr5Var.a = yx5Var;
            gr5Var.b = wz5Var;
            gr5Var.c = au5Var2;
            gr5Var.f = 1;
            objG = wye.g(fv3Var, hr5Var, gr5Var);
            zh3 zh3Var = zh3.a;
            if (objG == zh3Var) {
                return zh3Var;
            }
            wz5Var2 = wz5Var;
            yx5Var2 = yx5Var;
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            au5Var2 = gr5Var.c;
            wz5 wz5Var3 = gr5Var.b;
            yx5 yx5Var3 = gr5Var.a;
            mwc.g(objG);
            yx5Var2 = yx5Var3;
            wz5Var2 = wz5Var3;
        }
        au5 au5Var3 = au5Var2;
        String str = (String) objG;
        try {
            i08 i08Var = wu5.d;
            AssetManager assets = ((tr5) this.c).getContext().getAssets();
            assets.getClass();
            i08Var.E(assets);
            wz5Var2.getClass();
            au5Var3.getClass();
            List list = au5Var3.h;
            if (wz5Var2 instanceof tz5) {
                fx5Var = new fx5(null, null, null, true, au5Var3.r, 199);
            } else {
                byte[] bArr = au5Var3.n;
                if (bArr != null) {
                    jp6.Companion.getClass();
                    jp6VarC = ep6.c(bArr);
                } else {
                    jp6VarC = null;
                }
                Integer num = au5Var3.i;
                int iIntValue = num != null ? num.intValue() : 5242880;
                Integer num2 = au5Var3.l;
                int iIntValue2 = num2 != null ? num2.intValue() : 5242880;
                Integer num3 = au5Var3.j;
                int iMin = Math.min(num3 != null ? num3.intValue() : 2048, 16384);
                Integer num4 = au5Var3.m;
                int iMin2 = Math.min(num4 != null ? num4.intValue() : 2048, 16384);
                xu5 xu5Var = au5Var3.c;
                if (xu5Var == null) {
                    xu5Var = xu5.VIEWER;
                }
                int iOrdinal = xu5Var.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    ex5 ex5Var = ex5.KEPT;
                    dx5 dx5Var = new dx5(ex5Var, list, iIntValue, iMin);
                    dx5 dx5Var2 = new dx5(ex5Var, au5Var3.k, iIntValue2, iMin2);
                    boolean z = au5Var3.o;
                    boolean z2 = au5Var3.p;
                    boolean z3 = au5Var3.q;
                    eq5 eq5Var = au5Var3.u;
                    boolean z4 = eq5Var.a;
                    Integer num5 = eq5Var.c;
                    fx5Var = new fx5(dx5Var, dx5Var2, jp6VarC, z, z2, z3, z4, num5 != null ? num5.intValue() : 8388608, au5Var3.r);
                } else {
                    int i3 = 2;
                    if (iOrdinal != 2) {
                        x21.d();
                        return null;
                    }
                    fx5Var = new fx5(new dx5(ex5.SILENT, list, iIntValue, iMin), new dx5(iIntValue2, iMin2, i3), jp6VarC, au5Var3.o, false, 496);
                }
            }
            return new lr5(yx5Var2, wz5Var2, au5Var3, fx5Var, str);
        } catch (IOException unused) {
            return null;
        }
    }

    public boolean F(String str, LinkedHashMap linkedHashMap) {
        if (!((Set) this.b).contains(str)) {
            return false;
        }
        ((SnapshotStateList) this.c).add(new bc8(str, linkedHashMap));
        return true;
    }

    public void G(p59 p59Var, Object obj) {
        HashMap map = (HashMap) this.c;
        mj5 mj5Var = (mj5) map.get(p59Var);
        if (mj5Var == null) {
            mj5Var = new mj5(p59Var);
            mj5Var.d = mj5Var;
            mj5 mj5Var2 = (mj5) this.b;
            mj5Var.d = mj5Var2.d;
            mj5Var.c = mj5Var2;
            mj5Var2.d = mj5Var;
            mj5Var.d.c = mj5Var;
            map.put(p59Var, mj5Var);
        } else {
            p59Var.a();
        }
        ArrayList arrayList = mj5Var.b;
        if (arrayList == null) {
            arrayList = new ArrayList();
            mj5Var.b = arrayList;
        }
        arrayList.add(obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Enum H(kf3 kf3Var) {
        ir5 ir5Var;
        if (kf3Var instanceof ir5) {
            ir5Var = (ir5) kf3Var;
            int i = ir5Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ir5Var.c = i - Integer.MIN_VALUE;
            } else {
                ir5Var = new ir5(this, kf3Var);
            }
        } else {
            ir5Var = new ir5(this, kf3Var);
        }
        Object objA = ir5Var.a;
        int i2 = ir5Var.c;
        if (i2 == 0) {
            mwc.g(objA);
            Context context = ((tr5) this.c).getContext();
            context.getClass();
            qx5 qx5Var = new qx5(context);
            ir5Var.c = 1;
            objA = qx5Var.a(ir5Var);
            zh3 zh3Var = zh3.a;
            if (objA == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objA);
        }
        int iOrdinal = ((nx5) objA).ordinal();
        if (iOrdinal == 0) {
            return null;
        }
        if (iOrdinal == 1) {
            return vr5.UNSUPPORTED;
        }
        if (iOrdinal == 2) {
            return vr5.BROKEN;
        }
        x21.d();
        return null;
    }

    public Object I() {
        mj5 mj5Var = (mj5) this.b;
        mj5 mj5Var2 = mj5Var.d;
        while (true) {
            boolean zEquals = mj5Var2.equals(mj5Var);
            Object obj = mj5Var2.a;
            if (zEquals) {
                return null;
            }
            ArrayList arrayList = mj5Var2.b;
            int size = arrayList != null ? arrayList.size() : 0;
            Object objRemove = size > 0 ? mj5Var2.b.remove(size - 1) : null;
            if (objRemove != null) {
                return objRemove;
            }
            mj5 mj5Var3 = mj5Var2.d;
            mj5Var3.c = mj5Var2.c;
            mj5Var2.c.d = mj5Var3;
            ((HashMap) this.c).remove(obj);
            ((p59) obj).a();
            mj5Var2 = mj5Var2.d;
        }
    }

    public void J(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!((HashSet) this.b).remove(mediaCodec) || (loudnessCodecController = (LoudnessCodecController) this.c) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    public void K(int i) {
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) this.c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.c = null;
        }
        LoudnessCodecController loudnessCodecControllerCreate = LoudnessCodecController.create(i, n74.a, new wl7());
        this.c = loudnessCodecControllerCreate;
        Iterator it = ((HashSet) this.b).iterator();
        while (it.hasNext()) {
            if (!loudnessCodecControllerCreate.addMediaCodec((MediaCodec) it.next())) {
                it.remove();
            }
        }
    }

    public void L() {
        ekb ekbVar = (ekb) this.b;
        mu muVar = null;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.c = new gu(mof.a, Float.valueOf(0.0f), muVar, 60);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void M(float f, p24 p24Var, xh3 xh3Var) {
        if (f <= p24Var.k0(1.0f)) {
            return;
        }
        abb abbVarP = xze.p();
        jf3 jf3Var = null;
        Object[] objArr = 0;
        Function1 function1E = abbVarP != null ? abbVarP.e() : null;
        abb abbVarT = xze.t(abbVarP);
        try {
            float fFloatValue = ((Number) ((tbb) ((gu) this.c).b).getValue()).floatValue();
            ekb ekbVar = (ekb) this.b;
            if (ekbVar != null) {
                ekbVar.cancel(null);
            }
            gu guVar = (gu) this.c;
            if (guVar.f) {
                this.c = kid.e(guVar, fFloatValue - f, 0.0f, 30);
            } else {
                this.c = new gu(mof.a, Float.valueOf(-f), objArr == true ? 1 : 0, 60);
            }
            this.b = wye.e(xh3Var, null, null, new m64(this, jf3Var, 17), 3);
        } finally {
            xze.v(abbVarP, abbVarT, function1E);
        }
    }

    @Override // defpackage.uqb
    public void a(tqb tqbVar) {
        c68 c68Var = (c68) this.c;
        c68Var.a();
        i68 i68Var = (i68) tqbVar.b;
        Object[] objArr = i68Var.b;
        long[] jArr = i68Var.c;
        int i = i68Var.e;
        while (i != Integer.MAX_VALUE) {
            int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
            Object obj = objArr[i];
            Object objB = ((hz6) this.b).b(obj);
            int iE = c68Var.e(0, objB);
            if (iE == 7) {
                tqbVar.remove(obj);
            } else {
                c68Var.h(iE + 1, objB);
            }
            i = i2;
        }
    }

    @Override // defpackage.ob
    public void b(Object obj) {
        LineLoginResult lineLoginResultB;
        ActivityResult activityResult = (ActivityResult) obj;
        ji1 ji1Var = (ji1) this.c;
        activityResult.getClass();
        Object obj2 = ((oo9) this.b).a;
        if (obj2 == null) {
            rg6.l("launcher");
            throw null;
        }
        ((xb) obj2).b();
        if (ji1Var.t() instanceof of8) {
            Intent intent = activityResult.b;
            if (intent == null) {
                lineLoginResultB = LineLoginResult.b("Callback intent is null");
            } else {
                int i = LineAuthenticationActivity.d;
                lineLoginResultB = (LineLoginResult) intent.getParcelableExtra("authentication_result");
                if (lineLoginResultB == null) {
                    lineLoginResultB = LineLoginResult.b("Authentication result is not found.");
                }
            }
            ji1Var.resumeWith(lineLoginResultB);
        }
    }

    @Override // defpackage.uqb
    public boolean c(Object obj, Object obj2) {
        hz6 hz6Var = (hz6) this.b;
        return rg6.d(hz6Var.b(obj), hz6Var.b(obj2));
    }

    @Override // defpackage.hra
    public int d(int i) {
        TextPaint textPaint = (TextPaint) this.c;
        CharSequence charSequence = (CharSequence) this.b;
        int textRunCursor = textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
        if (textRunCursor == -1 || ((TextPaint) this.c).getTextRunCursor(charSequence, 0, charSequence.length(), false, textRunCursor, 0) == -1) {
            return -1;
        }
        return textRunCursor;
    }

    public void e(yy8 yy8Var) {
        ((ConcurrentHashMap) this.b).put(((bo7) this.c).b(yy8Var), yy8Var);
    }

    public void f(zy8 zy8Var) {
        ((ConcurrentHashMap) this.b).put(((co7) this.c).a(zy8Var), zy8Var);
    }

    @Override // defpackage.hra
    public int g(int i) {
        TextPaint textPaint = (TextPaint) this.c;
        CharSequence charSequence = (CharSequence) this.b;
        int textRunCursor = textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
        if (textRunCursor == -1 || ((TextPaint) this.c).getTextRunCursor(charSequence, 0, charSequence.length(), false, textRunCursor, 2) == -1) {
            return -1;
        }
        return textRunCursor;
    }

    @Override // defpackage.ze9
    public Object get() {
        return new by7((Context) ((vz9) this.b).b, (zr2) ((pm7) this.c).get());
    }

    @Override // defpackage.hra
    public int h(int i) {
        TextPaint textPaint = (TextPaint) this.c;
        CharSequence charSequence = (CharSequence) this.b;
        return textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
    }

    @Override // defpackage.hra
    public int i(int i) {
        TextPaint textPaint = (TextPaint) this.c;
        CharSequence charSequence = (CharSequence) this.b;
        return textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
    }

    public void j(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.j(true);
        }
        for (h85 h85Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                h85Var.getClass();
            } else {
                b85 b85Var = h85Var.a;
            }
        }
    }

    public void k(boolean z) {
        j jVar = (j) this.c;
        Context context = jVar.u.e;
        Fragment fragment = jVar.w;
        if (fragment != null) {
            fragment.k().m.k(true);
        }
        for (h85 h85Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                h85Var.getClass();
            } else {
                b85 b85Var = h85Var.a;
            }
        }
    }

    public void l(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.l(true);
        }
        for (h85 h85Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                h85Var.getClass();
            } else {
                b85 b85Var = h85Var.a;
            }
        }
    }

    public void m(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.m(true);
        }
        for (h85 h85Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                h85Var.getClass();
            } else {
                b85 b85Var = h85Var.a;
            }
        }
    }

    public void n(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.n(true);
        }
        for (h85 h85Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                h85Var.getClass();
            } else {
                b85 b85Var = h85Var.a;
            }
        }
    }

    public void o(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.o(true);
        }
        for (h85 h85Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                h85Var.getClass();
            } else {
                b85 b85Var = h85Var.a;
            }
        }
    }

    @Override // defpackage.qh8
    public int originalToTransformed(int i) {
        List list = (List) this.b;
        int i2 = 0;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() < i && (i2 = i2 + 1) < 0) {
                    kv2.r();
                    throw null;
                }
            }
        }
        return i + i2;
    }

    public void p(boolean z) {
        j jVar = (j) this.c;
        Context context = jVar.u.e;
        Fragment fragment = jVar.w;
        if (fragment != null) {
            fragment.k().m.p(true);
        }
        for (h85 h85Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                h85Var.getClass();
            } else {
                b85 b85Var = h85Var.a;
            }
        }
    }

    public void q(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.q(true);
        }
        for (h85 h85Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                h85Var.getClass();
            } else {
                b85 b85Var = h85Var.a;
            }
        }
    }

    @Override // defpackage.o50
    public q50 r(jj4 jj4Var, Looper looper, p50 p50Var, ss4 ss4Var) {
        return new w26((Context) this.b, jj4Var, p50Var, (mp3) this.c, ss4Var.b);
    }

    public void s(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.s(true);
        }
        for (h85 h85Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                h85Var.getClass();
            } else {
                b85 b85Var = h85Var.a;
            }
        }
    }

    public void t(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.t(true);
        }
        for (h85 h85Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                h85Var.getClass();
            } else {
                b85 b85Var = h85Var.a;
            }
        }
    }

    public String toString() {
        switch (this.a) {
            case 8:
                StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
                mj5 mj5Var = (mj5) this.b;
                mj5 mj5Var2 = mj5Var.c;
                boolean z = false;
                while (!mj5Var2.equals(mj5Var)) {
                    sb.append('{');
                    sb.append(mj5Var2.a);
                    sb.append(':');
                    ArrayList arrayList = mj5Var2.b;
                    sb.append(arrayList != null ? arrayList.size() : 0);
                    sb.append("}, ");
                    mj5Var2 = mj5Var2.c;
                    z = true;
                }
                if (z) {
                    sb.delete(sb.length() - 2, sb.length());
                }
                sb.append(" )");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.qh8
    public int transformedToOriginal(int i) {
        int i2 = 0;
        while (i2 < ((String) this.c).length()) {
            int i3 = i2 + 1;
            if (originalToTransformed(i3) > i) {
                break;
            }
            i2 = i3;
        }
        return i2;
    }

    public void u(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.u(true);
        }
        for (h85 h85Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                h85Var.getClass();
            } else {
                b85 b85Var = h85Var.a;
            }
        }
    }

    public void v(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.v(true);
        }
        for (h85 h85Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                h85Var.getClass();
            } else {
                b85 b85Var = h85Var.a;
            }
        }
    }

    public void w(Fragment fragment, View view, boolean z) {
        Fragment fragment2 = ((j) this.c).w;
        if (fragment2 != null) {
            fragment2.k().m.w(fragment, view, true);
        }
        for (h85 h85Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                h85Var.getClass();
            } else {
                b85 b85Var = h85Var.a;
                j jVar = (j) this.c;
                if (fragment == ((Fragment) b85Var.b)) {
                    b85 b85Var2 = jVar.m;
                    synchronized (((CopyOnWriteArrayList) b85Var2.b)) {
                        try {
                            int size = ((CopyOnWriteArrayList) b85Var2.b).size();
                            for (int i = 0; i < size; i++) {
                                if (((h85) ((CopyOnWriteArrayList) b85Var2.b).get(i)).a == b85Var) {
                                    ((CopyOnWriteArrayList) b85Var2.b).remove(i);
                                    break;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    u85.k(view, (FrameLayout) b85Var.c);
                } else {
                    continue;
                }
            }
        }
    }

    public void x(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.x(true);
        }
        for (h85 h85Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                h85Var.getClass();
            } else {
                b85 b85Var = h85Var.a;
            }
        }
    }

    public byte[] y(byte[] bArr) {
        int length = bArr.length;
        lm7 lm7Var = (lm7) this.c;
        int i = lm7Var.j;
        d26 d26Var = lm7Var.a;
        if (length != i) {
            oq3.n("encapsulation wrong length");
            return null;
        }
        nm7 nm7Var = (nm7) this.b;
        int i2 = lm7Var.i;
        byte[] encoded = nm7Var.getEncoded();
        byte[] bArr2 = new byte[64];
        lm7 lm7Var2 = (lm7) d26Var.b;
        int i3 = lm7Var2.b;
        o26 o26Var = new o26(i3);
        o26 o26Var2 = new o26(i3);
        short[] sArr = new short[256];
        d26 d26Var2 = new d26(16, (byte) 0);
        short[] sArr2 = (short[]) d26Var2.b;
        d26[] d26VarArr = (d26[]) o26Var.b;
        int i4 = 8;
        if (d26VarArr.length == 4) {
            int i5 = 0;
            int i6 = 0;
            while (i5 < d26VarArr.length) {
                int i7 = i5;
                int i8 = 0;
                while (i8 < 32) {
                    int i9 = bArr[i6] & 255;
                    int i10 = i8;
                    int i11 = bArr[i6 + 1] & 255;
                    short s = (short) (i9 | (((short) i11) << 8));
                    int i12 = i11 >> 3;
                    int i13 = bArr[i6 + 2] & 255;
                    short s2 = (short) (i12 | (((short) i13) << 5));
                    int i14 = (i13 >> 6) | (((short) (bArr[i6 + 3] & 255)) << 2);
                    int i15 = bArr[i6 + 4] & 255;
                    short s3 = (short) (i14 | ((short) (i15 << 10)));
                    int i16 = i15 >> 1;
                    int i17 = bArr[i6 + 5] & 255;
                    short s4 = (short) (i16 | (((short) i17) << 7));
                    int i18 = i17 >> 4;
                    int i19 = bArr[i6 + 6] & 255;
                    short s5 = (short) (i18 | (((short) i19) << 4));
                    int i20 = (i19 >> 7) | (((short) (bArr[i6 + 7] & 255)) << 1);
                    int i21 = bArr[i6 + 8] & 255;
                    short s6 = (short) (i20 | ((short) (i21 << 9)));
                    int i22 = i21 >> 2;
                    int i23 = bArr[i6 + 9] & 255;
                    short s7 = (short) (i22 | (((short) i23) << 6));
                    short s8 = (short) ((i23 >> 5) | (((short) (bArr[i6 + 10] & 255)) << 3));
                    short[] sArr3 = new short[i4];
                    sArr3[0] = s;
                    sArr3[1] = s2;
                    sArr3[2] = s3;
                    sArr3[3] = s4;
                    sArr3[4] = s5;
                    sArr3[5] = s6;
                    sArr3[6] = s7;
                    sArr3[7] = s8;
                    i6 += 11;
                    int i24 = 0;
                    while (i24 < 8) {
                        int i25 = i24;
                        ((short[]) d26VarArr[i7].b)[(i10 * 8) + i24] = (short) ((((sArr3[i25] & 2047) * 3329) + 1024) >> 11);
                        i24 = i25 + 1;
                    }
                    i8 = i10 + 1;
                    i4 = 8;
                }
                i5 = i7 + 1;
                i4 = 8;
            }
        } else {
            int i26 = 0;
            int i27 = 0;
            while (i26 < d26VarArr.length) {
                int i28 = i26;
                int i29 = 0;
                while (i29 < 64) {
                    int i30 = bArr[i27] & 255;
                    int i31 = bArr[i27 + 1] & 255;
                    short s9 = (short) (i30 | ((short) (i31 << 8)));
                    int i32 = i31 >> 2;
                    int i33 = bArr[i27 + 2] & 255;
                    short s10 = (short) (i32 | ((short) (i33 << 6)));
                    int i34 = i33 >> 4;
                    int i35 = bArr[i27 + 3] & 255;
                    short s11 = (short) (i34 | ((short) (i35 << 4)));
                    short s12 = (short) ((i35 >> 6) | ((short) ((bArr[i27 + 4] & 255) << 2)));
                    int i36 = i27;
                    short[] sArr4 = {s9, s10, s11, s12};
                    int i37 = i36 + 5;
                    int i38 = 0;
                    for (int i39 = 4; i38 < i39; i39 = 4) {
                        int i40 = i38;
                        ((short[]) d26VarArr[i28].b)[(i29 * 4) + i38] = (short) ((((sArr4[i40] & 1023) * 3329) + 512) >> 10);
                        i38 = i40 + 1;
                    }
                    i29++;
                    i27 = i37;
                }
                i26 = i28 + 1;
            }
        }
        int i41 = lm7Var2.e;
        if (i3 == 4) {
            int i42 = 0;
            while (i42 < 32) {
                int i43 = bArr[i41] & 255;
                byte b = (byte) i43;
                int i44 = bArr[i41 + 1] & 255;
                byte b2 = (byte) ((i43 >> 5) | (i44 << 3));
                int i45 = i41;
                byte b3 = (byte) (i44 >> 2);
                int i46 = bArr[i45 + 2] & 255;
                byte b4 = (byte) ((i44 >> 7) | (i46 << 1));
                int i47 = i46 >> 4;
                int i48 = bArr[i45 + 3] & 255;
                byte b5 = (byte) (i47 | (i48 << 4));
                byte b6 = (byte) (i48 >> 1);
                int i49 = i48 >> 6;
                int i50 = bArr[i45 + 4] & 255;
                byte b7 = (byte) (i49 | (i50 << 2));
                byte b8 = (byte) (i50 >> 3);
                int i51 = i42;
                byte[] bArr3 = {b, b2, b3, b4, b5, b6, b7, b8};
                int i52 = i45 + 5;
                int i53 = 0;
                for (int i54 = 8; i53 < i54; i54 = 8) {
                    sArr[(i51 * 8) + i53] = (short) ((((bArr3[i53] & 31) * 3329) + 16) >> 5);
                    i53++;
                }
                i42 = i51 + 1;
                i41 = i52;
            }
        } else {
            for (int i55 = 0; i55 < 128; i55++) {
                int i56 = i55 * 2;
                byte b9 = bArr[i41];
                sArr[i56] = (short) (((((short) (b9 & 15)) * 3329) + 8) >> 4);
                sArr[i56 + 1] = (short) (((((short) ((b9 & 255) >> 4)) * 3329) + 8) >> 4);
                i41++;
            }
        }
        o26Var2.n(encoded, 0);
        o26Var.F();
        o26.E(d26Var2, o26Var2, o26Var, lm7Var2);
        d26Var2.y();
        for (int i57 = 0; i57 < 256; i57++) {
            sArr2[i57] = (short) (sArr[i57] - sArr2[i57]);
        }
        d26Var2.D();
        d26Var2.m();
        for (int i58 = 0; i58 < 32; i58++) {
            bArr2[i58] = 0;
            for (int i59 = 0; i59 < 8; i59++) {
                short s13 = sArr2[(i58 * 8) + i59];
                bArr2[i58] = (byte) (((byte) ((((s13 - 2497) & (832 - s13)) >>> 31) << i59)) | bArr2[i58]);
            }
        }
        System.arraycopy(encoded, i2 - 64, bArr2, 32, 32);
        byte[] bArr4 = new byte[64];
        lm7.d(bArr2, bArr4);
        byte[] bArrQ = d26Var.q(lm7Var.h, encoded, bArr2, bArr4);
        int length2 = bArrQ.length ^ bArr.length;
        for (int i60 = 0; i60 != bArrQ.length; i60++) {
            length2 |= bArr[i60] ^ bArrQ[i60];
        }
        int i61 = length2 & 255;
        int i62 = 32;
        byte[] bArr5 = new byte[32];
        j4a j4aVar = new j4a(256);
        j4aVar.update(encoded, i2 - 32, 32);
        j4aVar.update(bArr, 0, lm7Var.j);
        j4aVar.n(bArr5, 0, 32);
        int i63 = (0 - i61) >> 24;
        int i64 = 0;
        while (i64 != i62) {
            bArr4[i64] = (byte) ((bArr5[i64] & i63) | (bArr4[i64] & (~i63)));
            i64++;
            i62 = 32;
        }
        return hrd.l(bArr4, 0, i62);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    public CctBackendFactory z(String str) {
        Bundle bundle;
        Object obj;
        Map map = (Map) this.c;
        if (map == null) {
            Context context = (Context) this.b;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                } else {
                    ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                    if (serviceInfo == null) {
                        Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                    } else {
                        bundle = serviceInfo.metaData;
                    }
                    if (bundle == null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap map2 = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            obj = bundle.get(str2);
                            if (!(obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String strTrim = str3.trim();
                                    if (!strTrim.isEmpty()) {
                                        map2.put(strTrim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = map2;
                    }
                    this.c = map;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            bundle = null;
            if (bundle == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                map = Collections.EMPTY_MAP;
            } else {
                HashMap map3 = new HashMap();
                while (r6.hasNext()) {
                    obj = bundle.get(str2);
                    if (!(obj instanceof String)) {
                    }
                }
                map = map3;
            }
            this.c = map;
        }
        String str4 = (String) map.get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e2);
            return null;
        } catch (InstantiationException e3) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e5);
            return null;
        }
    }

    public b85(nm7 nm7Var) {
        this.a = 21;
        this.b = nm7Var;
        this.c = lm7.c((mm7) nm7Var.b);
    }

    public /* synthetic */ b85(Object obj, int i) {
        this.a = i;
        this.b = obj;
        this.c = null;
    }

    public /* synthetic */ b85(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public b85(lw6 lw6Var, js7 js7Var) {
        this.a = 14;
        this.b = lw6Var;
        this.c = androidx.compose.runtime.j.f(js7Var);
    }

    public b85(g1 g1Var, Class cls) {
        this.a = 16;
        if (!((Map) g1Var.b).keySet().contains(cls) && !Void.class.equals(cls)) {
            oq3.n(ch0.j("Given internalKeyMananger ", g1Var.toString(), " does not support primitive class ", cls.getName()));
            throw null;
        }
        this.b = g1Var;
        this.c = cls;
    }

    public b85(g48 g48Var, ls2 ls2Var, ky7 ky7Var) {
        this.a = 29;
        c96 c96Var = new c96(ls2Var, ky7Var, new pz0(18));
        this.b = g48Var;
        this.c = c96Var;
    }

    public b85(bf bfVar, pm7 pm7Var, jy7 jy7Var) {
        this.a = 28;
        pz0 pz0Var = new pz0(17);
        b20 b20Var = new b20();
        b20Var.a = pm7Var;
        b20Var.b = pz0Var;
        b20Var.c = new ConcurrentHashMap();
        this.b = bfVar;
        this.c = b20Var;
    }

    public b85(co7 co7Var) {
        this.a = 24;
        this.b = new ConcurrentHashMap();
        this.c = co7Var;
    }

    public b85(j jVar) {
        this.a = 1;
        this.b = new CopyOnWriteArrayList();
        this.c = jVar;
    }

    public b85(bo7 bo7Var) {
        this.a = 23;
        this.b = new ConcurrentHashMap();
        this.c = bo7Var;
    }

    public b85(ekb ekbVar, ny7 ny7Var) {
        this.a = 22;
        ny7Var.getClass();
        this.b = ekbVar;
        this.c = ny7Var;
    }

    public b85(hz6 hz6Var) {
        this.a = 17;
        this.b = hz6Var;
        c68 c68Var = yg8.a;
        this.c = new c68();
    }

    public b85(Animator animator) {
        this.a = 0;
        this.b = null;
        this.c = animator;
    }

    public b85(ArrayList arrayList, ArrayList arrayList2) {
        this.a = 5;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public b85(int i, int i2) {
        this.a = 5;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public b85(int i, int i2, int i3) {
        this.a = 5;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public b85(u85 u85Var, Fragment fragment, FrameLayout frameLayout) {
        this.a = 2;
        this.b = fragment;
        this.c = frameLayout;
    }

    public b85(Set set) {
        this.a = 13;
        this.b = set;
        this.c = new SnapshotStateList();
    }

    public b85(tr5 tr5Var) {
        this.a = 10;
        this.c = tr5Var;
    }
}
