package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e11 {
    public static final double b0;
    public static final long c0;
    public static final Set d0;
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public float F;
    public double G;
    public double H;
    public boolean I;
    public double J;
    public double K;
    public double L;
    public double M;
    public long N;
    public ekb O;
    public final cb9 P;
    public WebView Q;
    public final LinkedHashSet R;
    public xwc S;
    public boolean T;
    public boolean U;
    public boolean V;
    public xz0 W;
    public boolean X;
    public boolean Y;
    public final r01 Z;
    public final Context a;
    public final ScaleGestureDetector a0;
    public final ol5 b;
    public final float c;
    public final float d;
    public final cf3 e;
    public final y01 f;
    public final View g;
    public final q01 h;
    public final w01 i;
    public y1 j;
    public tz0 k;
    public boolean l;
    public float m;
    public float n;
    public ValueAnimator o;
    public String p;
    public boolean q;
    public boolean r;
    public boolean s;
    public Double t;
    public Double u;
    public boolean v;
    public List w;
    public ekb x;
    public float y;
    public float z;

    static {
        double dSqrt = Math.sqrt(333.3333333333333d);
        b0 = dSqrt;
        c0 = (long) ((9.2334d / dSqrt) * 1000.0d);
        d0 = sob.j0("~!@#$%^&*()_+{}|:\"<>?");
    }

    public e11(Context context, ol5 ol5Var) {
        cb9 cb9VarB;
        context.getClass();
        ol5Var.getClass();
        this.a = context;
        this.b = ol5Var;
        this.c = context.getResources().getDisplayMetrics().density;
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
        xrb xrbVarB = f6f.b();
        fv3 fv3Var = q84.a;
        this.e = qkf.a(jkf.u(xrbVarB, in7.a.f));
        y01 y01Var = new y01(this, context);
        this.f = y01Var;
        View view = new View(context);
        this.g = view;
        q01 q01Var = new q01(this, context);
        this.h = q01Var;
        w01 w01Var = new w01(context);
        w01Var.e = "";
        this.i = w01Var;
        this.y = 1.0f;
        this.z = 1.0f;
        if (owc.b("MULTI_PROFILE")) {
            cb9VarB = n08.A().B("browser-live-view");
        } else {
            Log.i("BrowserLiveViewerController", "multi-profile unsupported: live view shares the default WebView profile and keeps its cookies on teardown");
            cb9VarB = null;
        }
        this.P = cb9VarB;
        this.Q = e();
        this.R = new LinkedHashSet();
        int i = 2;
        int i2 = 1;
        if ((context.getApplicationInfo().flags & 2) != 0) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        view.setBackgroundColor(-16777216);
        view.setAlpha(1.0f);
        w01Var.a = new d01(this, i);
        w01Var.b = new wz0(this, i2);
        w01Var.c = new wz0(this, i);
        y01Var.addView(this.Q, new ViewGroup.LayoutParams(-1, -1));
        y01Var.addView(view);
        y01Var.addView(q01Var);
        y01Var.addView(w01Var);
        r01 r01Var = new r01();
        r01Var.a = x01.a;
        this.Z = r01Var;
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(context, new d11(this));
        scaleGestureDetector.setQuickScaleEnabled(false);
        this.a0 = scaleGestureDetector;
    }

    public static long d(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        float x = 0.0f;
        float y = 0.0f;
        for (int i = 0; i < pointerCount; i++) {
            x += motionEvent.getX(i);
            y += motionEvent.getY(i);
        }
        return (((long) Float.floatToRawIntBits(x / motionEvent.getPointerCount())) << 32) | (((long) Float.floatToRawIntBits(y / motionEvent.getPointerCount())) & 4294967295L);
    }

    public final void a() {
        this.Q.setScaleX(this.y);
        this.Q.setScaleY(this.y);
        this.Q.setTranslationX(-this.A);
        this.Q.setTranslationY(-this.B);
    }

    public final void b() {
        r01 r01Var = this.Z;
        ekb ekbVar = r01Var.x;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        r01Var.x = null;
    }

    public final void c() {
        y01 y01Var = this.f;
        float width = y01Var.getWidth();
        float fMax = Math.max(0.0f, y01Var.getHeight() - this.m);
        float fMax2 = Math.max(0.0f, (width - (this.Q.getMeasuredWidth() * this.y)) / 2.0f);
        float fMax3 = Math.max(0.0f, (fMax - (this.Q.getMeasuredHeight() * this.y)) / 2.0f);
        this.C = fMax2;
        this.D = fMax3;
        this.E = fMax2;
        this.F = fMax3 + this.m;
        this.A = pj1.c(this.A, -fMax2, Math.max(-fMax2, ((this.Q.getMeasuredWidth() * this.y) - y01Var.getWidth()) + this.E));
        float f = this.B;
        float f2 = this.D;
        this.B = pj1.c(f, -f2, Math.max(-f2, ((this.Q.getMeasuredHeight() * this.y) - y01Var.getHeight()) + this.F));
    }

    public final WebView e() {
        WebView webView = new WebView(this.a);
        if (this.P != null) {
            lwc.c(webView, "browser-live-view");
        }
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setAllowFileAccess(false);
        webView.getSettings().setAllowContentAccess(false);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        webView.getSettings().setSupportZoom(false);
        webView.getSettings().setBuiltInZoomControls(false);
        webView.getSettings().setSupportMultipleWindows(true);
        webView.getSettings().setCacheMode(-1);
        webView.setVerticalScrollBarEnabled(false);
        webView.setHorizontalScrollBarEnabled(false);
        webView.setOverScrollMode(2);
        webView.setBackgroundColor(-16777216);
        webView.setPivotX(0.0f);
        webView.setPivotY(0.0f);
        webView.setWebViewClient(new s01(this, 0));
        webView.setWebChromeClient(new t01());
        return webView;
    }

    public final void f() {
        b();
        r01 r01Var = this.Z;
        if (r01Var.g) {
            h();
            t(0, "mouseup");
        } else if (r01Var.h) {
            h();
        }
        r01Var.g = false;
        r01Var.h = false;
    }

    public final Object g(String str, kf3 kf3Var) {
        ji1 ji1Var = new ji1(1, kxe.j(kf3Var));
        ji1Var.u();
        this.R.add(ji1Var);
        ji1Var.w(new pr0(1, this, ji1Var));
        this.Q.evaluateJavascript(str, new z01(this, ji1Var));
        return ji1Var.s();
    }

    public final void h() {
        ekb ekbVar = this.O;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.O = null;
        if (this.I) {
            this.N = SystemClock.uptimeMillis();
            t(null, "mousemove");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(kf3 kf3Var) {
        a11 a11Var;
        if (kf3Var instanceof a11) {
            a11Var = (a11) kf3Var;
            int i = a11Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                a11Var.c = i - Integer.MIN_VALUE;
            } else {
                a11Var = new a11(this, kf3Var);
            }
        } else {
            a11Var = new a11(this, kf3Var);
        }
        Object objG = a11Var.a;
        int i2 = a11Var.c;
        if (i2 == 0) {
            mwc.g(objG);
            if (this.Q.getUrl() == null) {
                return Boolean.FALSE;
            }
            a11Var.c = 1;
            objG = g("(() => { const v = document.querySelector('video'); return !!(v && v.srcObject && v.readyState >= 2 && !v.paused); })()", a11Var);
            Object obj = zh3.a;
            if (objG == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objG);
        }
        return Boolean.valueOf(rg6.d(objG, "true"));
    }

    public final void j(String str, boolean z) {
        str.getClass();
        if (z || !rg6.d(this.p, str) || this.Q.getUrl() == null) {
            this.p = str;
            int i = 1;
            this.q = true;
            this.r = true;
            u(false);
            if (this.T) {
                this.Q.loadUrl(str);
                return;
            }
            this.V = true;
            if (this.S != null || this.U) {
                return;
            }
            ywc ywcVar = (ywc) ywc.f.getValue();
            pk pkVar = new pk(0, this, e11.class, "networkGranted", "networkGranted()V", 0, 4);
            ywcVar.getClass();
            wwc wwcVar = new wwc(pkVar);
            ywcVar.b.add(wwcVar);
            ywcVar.a();
            this.S = new xwc(ywcVar, wwcVar, i);
        }
    }

    public final void k(double d, double d2) {
        double d3 = this.L;
        if (d3 <= 0.0d || this.M <= 0.0d) {
            return;
        }
        double d4 = this.G + d;
        double d5 = this.J;
        this.G = pj1.b(d4, d5, d5 + d3);
        double d6 = this.H + d2;
        double d7 = this.K;
        double dB = pj1.b(d6, d7, d7 + this.M);
        this.H = dB;
        this.I = true;
        double d8 = this.G;
        float f = this.c;
        double d9 = f;
        double d10 = this.y;
        float f2 = ((float) ((d8 * d9) * d10)) - this.A;
        float f3 = ((float) ((dB * d9) * d10)) - this.B;
        float f4 = f * 48.0f;
        y01 y01Var = this.f;
        int width = y01Var.getWidth();
        int height = y01Var.getHeight();
        float fMin = this.A;
        float fMin2 = this.B;
        if (f2 < f4) {
            fMin = Math.max(-this.C, fMin - (f4 - f2));
        } else {
            float f5 = width - f4;
            if (f2 > f5) {
                fMin = Math.min(Math.max(-this.C, ((this.Q.getMeasuredWidth() * this.y) - y01Var.getWidth()) + this.E), (f2 - f5) + this.A);
            }
        }
        if (f3 < f4) {
            fMin2 = Math.max(-this.D, this.B - (f4 - f3));
        } else {
            float f6 = height - f4;
            if (f3 > f6) {
                fMin2 = Math.min(Math.max(-this.D, ((this.Q.getMeasuredHeight() * this.y) - y01Var.getHeight()) + this.F), (f3 - f6) + this.B);
            }
        }
        if (fMin != this.A || fMin2 != this.B) {
            this.A = fMin;
            this.B = fMin2;
            a();
        }
        q();
    }

    public final void l() {
        this.T = true;
        if (this.V) {
            this.V = false;
            String str = this.p;
            if (str != null) {
                this.Q.loadUrl(str);
            }
        }
        xz0 xz0Var = this.W;
        this.W = null;
        if (xz0Var != null) {
            xz0Var.invoke();
        }
    }

    public final double m(float f) {
        return (f + this.A) / (this.c * this.y);
    }

    public final double n(float f) {
        return (f + this.B) / (this.c * this.y);
    }

    public final void o(double d, double d2) {
        double d3 = this.L;
        if (d3 <= 0.0d || this.M <= 0.0d) {
            return;
        }
        double d4 = this.J;
        this.G = pj1.b(d, d4, d4 + d3);
        double d5 = this.K;
        this.H = pj1.b(d2, d5, d5 + this.M);
        this.I = true;
        q();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object p(kf3 kf3Var) {
        b11 b11Var;
        j48 j48Var;
        List listB;
        if (kf3Var instanceof b11) {
            b11Var = (b11) kf3Var;
            int i = b11Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                b11Var.d = i - Integer.MIN_VALUE;
            } else {
                b11Var = new b11(this, kf3Var);
            }
        } else {
            b11Var = new b11(this, kf3Var);
        }
        Object obj = b11Var.b;
        int i2 = b11Var.d;
        u01 u01Var = null;
        u01Var = null;
        u01Var = null;
        u01Var = null;
        u01Var = null;
        iic iicVar = iic.a;
        if (i2 == 0) {
            mwc.g(obj);
            if (this.Q.getUrl() != null) {
                j48 j48Var2 = u01.g;
                b11Var.a = j48Var2;
                b11Var.d = 1;
                Object objG = g("(() => { const v = document.querySelector('video'); if (!v) { return null; } if (v.paused) { void v.play(); } const r = v.getBoundingClientRect(); return [v.videoWidth, v.videoHeight, r.left, r.top, r.width, r.height]; })()", b11Var);
                Object obj2 = zh3.a;
                if (objG == obj2) {
                    return obj2;
                }
                j48Var = j48Var2;
                obj = objG;
            }
            return iicVar;
        }
        if (i2 != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j48Var = b11Var.a;
        mwc.g(obj);
        String str = (String) obj;
        j48Var.getClass();
        boolean z = false;
        if (str != null) {
            jp6.Companion.getClass();
            jp6 jp6VarB = ep6.b(str);
            if (jp6VarB != null && (listB = jp6VarB.b()) != null && listB.size() == 6) {
                ArrayList arrayList = new ArrayList(kv2.d(listB, 10));
                Iterator it = listB.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        Object[] objArr = ((Number) arrayList.get(0)).doubleValue() > 0.0d && ((Number) arrayList.get(1)).doubleValue() > 0.0d;
                        u01Var = new u01(objArr != false ? (Double) arrayList.get(0) : null, objArr == true ? (Double) arrayList.get(1) : null, ((Number) arrayList.get(2)).doubleValue(), ((Number) arrayList.get(3)).doubleValue(), ((Number) arrayList.get(4)).doubleValue(), ((Number) arrayList.get(5)).doubleValue());
                        break;
                    }
                    Double dC = ((jp6) it.next()).c();
                    if (dC == null) {
                        break;
                    }
                    arrayList.add(dC);
                }
            }
        }
        if (u01Var != null) {
            Double d = u01Var.a;
            Double d2 = u01Var.b;
            if (d != null && d2 != null && (!rg6.c(d, this.t) || !rg6.c(d2, this.u))) {
                this.t = d;
                this.u = d2;
                this.f.requestLayout();
                return iicVar;
            }
            double d3 = u01Var.c;
            this.J = d3;
            double d4 = u01Var.d;
            this.K = d4;
            double d5 = u01Var.e;
            this.L = d5;
            double d6 = u01Var.f;
            this.M = d6;
            if (this.t != null && d5 > 0.0d && d6 > 0.0d) {
                z = true;
            }
            if (z && !this.I) {
                this.G = (d5 / 2.0d) + d3;
                this.H = (d6 / 2.0d) + d4;
                this.I = true;
                q();
            }
            if (z) {
                u(true);
            }
        }
        return iicVar;
    }

    public final void q() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        jf3 jf3Var = null;
        if (jUptimeMillis - this.N >= 16) {
            this.N = jUptimeMillis;
            t(null, "mousemove");
        } else if (this.O == null) {
            this.O = wye.e(this.e, null, null, new c11(this, jf3Var, 0), 3);
        }
    }

    public final void r() {
        b();
        r01 r01Var = this.Z;
        r01Var.getClass();
        r01Var.a = x01.a;
        r01Var.g = false;
        r01Var.h = false;
        r01Var.s = false;
        r01Var.t = false;
        VelocityTracker velocityTracker = r01Var.w;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        r01Var.w = null;
    }

    public final void s(String str, String str2, int i, boolean z, boolean z2) {
        if (this.Q.getUrl() == null) {
            return;
        }
        String string = tn6.c(str).toString();
        int iCodePointAt = z ? str.codePointAt(0) : 0;
        String strH = z ? ch0.h(iCodePointAt, "}));", ch0.n(" t.dispatchEvent(new KeyboardEvent('keypress', {...base, keyCode: ", iCodePointAt, ", charCode: ", iCodePointAt, ", which: ")) : "";
        String str3 = z2 ? " const shift = {key: 'Shift', code: 'ShiftLeft', keyCode: 16, which: 16, location: 1, shiftKey: true, bubbles: true, cancelable: true}; t.dispatchEvent(new KeyboardEvent('keydown', shift));" : "";
        String str4 = z2 ? " t.dispatchEvent(new KeyboardEvent('keyup', {...shift, shiftKey: false}));" : "";
        StringBuilder sbO = ch0.o("(() => { const t = document.querySelector('textarea'); if (!t) { return; }", str3, " const base = {key: ", string, ", code: '");
        sbO.append(str2);
        sbO.append("', keyCode: ");
        sbO.append(i);
        sbO.append(", which: ");
        sbO.append(i);
        sbO.append(", shiftKey: ");
        sbO.append(z2);
        sbO.append(", bubbles: true, cancelable: true}; t.dispatchEvent(new KeyboardEvent('keydown', base));");
        this.Q.evaluateJavascript(qq6.j(sbO, strH, " t.dispatchEvent(new KeyboardEvent('keyup', base));", str4, " })()"), null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    /* JADX WARN: Code duplicated, block: B:16:0x0027  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029  */
    public final void t(Integer num, String str) {
        int i;
        if (this.Q.getUrl() == null || !this.I) {
            return;
        }
        if (str.equals("mousedown") && num != null) {
            i = 2;
            if (num.intValue() != 2) {
                if (str.equals("mousedown")) {
                    i = 1;
                } else {
                    i = 0;
                }
            }
        } else if (str.equals("mousedown")) {
            i = 1;
        } else {
            i = 0;
        }
        this.Q.evaluateJavascript(String.format(Locale.ROOT, "(() => { const x = %.1f, y = %.1f; const t = document.elementFromPoint(x, y) || document.body; t.dispatchEvent(new MouseEvent('%s', {clientX: x, clientY: y, button: %d, buttons: %d, bubbles: true, cancelable: true})); })()", Arrays.copyOf(new Object[]{Double.valueOf(this.G), Double.valueOf(this.H), str, Integer.valueOf(num != null ? num.intValue() : 0), Integer.valueOf(i)}, 5)), null);
    }

    public final void u(boolean z) {
        if (this.l == z) {
            return;
        }
        this.l = z;
        this.g.animate().alpha(z ? 0.0f : 1.0f).setDuration(200L).setInterpolator(new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f)).start();
        y1 y1Var = this.j;
        if (y1Var != null) {
            y1Var.invoke(Boolean.valueOf(z));
        }
    }
}
