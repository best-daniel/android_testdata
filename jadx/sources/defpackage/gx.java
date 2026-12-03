package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.b;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gx extends vw implements pv7, LayoutInflater.Factory2 {
    public static final t6b u2 = new t6b(0);
    public static final int[] v2 = {R.attr.windowBackground};
    public static final boolean w2 = !"robolectric".equals(Build.FINGERPRINT);
    public bx A1;
    public hzc B1;
    public fsb C1;
    public CharSequence D1;
    public ActionBarOverlayLayout E1;
    public vz9 F1;
    public uf5 G1;
    public ya H1;
    public ActionBarContextView I1;
    public PopupWindow J1;
    public ww K1;
    public boolean M1;
    public ViewGroup N1;
    public TextView O1;
    public View P1;
    public boolean Q1;
    public boolean R1;
    public boolean S1;
    public boolean T1;
    public boolean U1;
    public boolean V1;
    public boolean W1;
    public boolean X1;
    public fx[] Y1;
    public final Object Z;
    public fx Z1;
    public boolean a2;
    public boolean b2;
    public boolean c2;
    public boolean d2;
    public Configuration e2;
    public int f2;
    public int g2;
    public int h2;
    public boolean i2;
    public cx j2;
    public cx k2;
    public boolean l2;
    public int m2;
    public boolean o2;
    public Rect p2;
    public Rect q2;
    public ry r2;
    public OnBackInvokedDispatcher s2;
    public OnBackInvokedCallback t2;
    public final Context y1;
    public Window z1;
    public cuc L1 = null;
    public final ww n2 = new ww(this, 0);

    public gx(Context context, Window window, nw nwVar, Object obj) {
        kw kwVar = null;
        this.f2 = -100;
        this.y1 = context;
        this.Z = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof kw)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    kwVar = (kw) context;
                    break;
                }
            }
            if (kwVar != null) {
                this.f2 = ((gx) kwVar.h()).f2;
            }
        }
        if (this.f2 == -100) {
            String name = this.Z.getClass().getName();
            t6b t6bVar = u2;
            Integer num = (Integer) t6bVar.get(name);
            if (num != null) {
                this.f2 = num.intValue();
                t6bVar.remove(this.Z.getClass().getName());
            }
        }
        if (window != null) {
            n(window);
        }
        kx.c();
    }

    public static rg7 o(Context context) {
        rg7 rg7Var;
        rg7 rg7Var2;
        if (Build.VERSION.SDK_INT >= 33 || (rg7Var = vw.c) == null) {
            return null;
        }
        rg7 rg7VarB = zw.b(context.getApplicationContext().getResources().getConfiguration());
        if (rg7Var.a.a.isEmpty()) {
            rg7Var2 = rg7.b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < rg7VarB.c() + rg7Var.c()) {
                Locale localeB = i < rg7Var.c() ? rg7Var.b(i) : rg7VarB.b(i - rg7Var.c());
                if (localeB != null) {
                    linkedHashSet.add(localeB);
                }
                i++;
            }
            rg7Var2 = new rg7(new sg7(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return rg7Var2.a.a.isEmpty() ? rg7VarB : rg7Var2;
    }

    public static Configuration t(Context context, int i, rg7 rg7Var, Configuration configuration, boolean z) {
        int i2;
        if (i == 1) {
            i2 = 16;
        } else if (i != 2) {
            i2 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i2 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (rg7Var != null) {
            zw.d(configuration2, rg7Var);
        }
        return configuration2;
    }

    public final void A() {
        hzc hzcVar;
        w();
        if (this.S1 && (hzcVar = this.B1) == null) {
            Object obj = this.Z;
            if (obj instanceof Activity) {
                hzcVar = new hzc((Activity) obj, this.T1);
                this.B1 = hzcVar;
            } else if (obj instanceof Dialog) {
                hzcVar = new hzc((Dialog) obj);
                this.B1 = hzcVar;
            }
            if (hzcVar != null) {
                hzcVar.d(this.o2);
            }
        }
    }

    public final void B(int i) {
        this.m2 = (1 << i) | this.m2;
        if (this.l2) {
            return;
        }
        View decorView = this.z1.getDecorView();
        WeakHashMap weakHashMap = rsc.a;
        decorView.postOnAnimation(this.n2);
        this.l2 = true;
    }

    public final int C(Context context, int i) {
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            oq3.j("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return 0;
                        }
                        cx cxVar = this.k2;
                        if (cxVar == null) {
                            cxVar = new cx(this, context);
                            this.k2 = cxVar;
                        }
                        return cxVar.l();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return y(context).l();
                }
            }
            return i;
        }
        return -1;
    }

    public final boolean D() {
        lr3 lr3Var;
        j9c j9cVar;
        boolean z = this.a2;
        this.a2 = false;
        fx fxVarZ = z(0);
        if (!fxVarZ.m) {
            ya yaVar = this.H1;
            if (yaVar != null) {
                yaVar.a();
                return true;
            }
            A();
            hzc hzcVar = this.B1;
            if (hzcVar == null || (lr3Var = hzcVar.e) == null || (j9cVar = ((p9c) lr3Var).a.c2) == null || j9cVar.b == null) {
                return false;
            }
            j9c j9cVar2 = ((p9c) lr3Var).a.c2;
            zv7 zv7Var = j9cVar2 == null ? null : j9cVar2.b;
            if (zv7Var != null) {
                zv7Var.collapseActionView();
            }
        } else if (!z) {
            s(fxVarZ, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x016f, code lost:
    
        if (r6.getCount() > 0) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E(defpackage.fx r18, android.view.KeyEvent r19) {
        /*
            Method dump skipped, instruction units count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx.E(fx, android.view.KeyEvent):void");
    }

    public final boolean F(fx fxVar, int i, KeyEvent keyEvent) {
        rv7 rv7Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((fxVar.k || G(fxVar, keyEvent)) && (rv7Var = fxVar.h) != null) {
            return rv7Var.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00ce A[PHI: r6
      0x00ce: PHI (r6v2 rv7) = (r6v1 rv7), (r6v8 rv7) binds: [B:31:0x004c, B:57:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:79:0x010a  */
    public final boolean G(fx fxVar, KeyEvent keyEvent) {
        rv7 rv7Var;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        vz9 vz9Var;
        Resources.Theme themeNewTheme;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.d2) {
            boolean z = fxVar.k;
            int i = fxVar.a;
            if (z) {
                return true;
            }
            fx fxVar2 = this.Z1;
            if (fxVar2 != null && fxVar2 != fxVar) {
                s(fxVar2, false);
            }
            Window.Callback callback = this.z1.getCallback();
            if (callback != null) {
                fxVar.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.E1) != null) {
                actionBarOverlayLayout4.k();
                ((p9c) actionBarOverlayLayout4.e).l = true;
            }
            if (fxVar.g == null) {
                rv7 rv7Var2 = fxVar.h;
                if (rv7Var2 == null || fxVar.o) {
                    if (rv7Var2 == null) {
                        Context context = this.y1;
                        if ((i == 0 || i == 108) && this.E1 != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(com.pickle.client.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(com.pickle.client.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(com.pickle.client.R.attr.actionBarWidgetTheme, typedValue, true);
                                themeNewTheme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (themeNewTheme == null) {
                                    themeNewTheme = context.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                }
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                            }
                            if (themeNewTheme != null) {
                                df3 df3Var = new df3(context, 0);
                                df3Var.getTheme().setTo(themeNewTheme);
                                context = df3Var;
                            }
                        }
                        rv7 rv7Var3 = new rv7(context);
                        rv7Var3.e = this;
                        rv7 rv7Var4 = fxVar.h;
                        if (rv7Var3 != rv7Var4) {
                            if (rv7Var4 != null) {
                                rv7Var4.r(fxVar.i);
                            }
                            fxVar.h = rv7Var3;
                            a67 a67Var = fxVar.i;
                            if (a67Var != null) {
                                rv7Var3.b(a67Var, rv7Var3.a);
                            }
                        }
                        rv7Var2 = fxVar.h;
                        if (rv7Var2 != null) {
                            if (z2 && (actionBarOverlayLayout2 = this.E1) != null) {
                                vz9Var = this.F1;
                                if (vz9Var == null) {
                                    vz9Var = new vz9(this, 7);
                                    this.F1 = vz9Var;
                                }
                                actionBarOverlayLayout2.l(rv7Var2, vz9Var);
                            }
                            fxVar.h.w();
                            if (callback.onCreatePanelMenu(i, fxVar.h)) {
                                fxVar.o = false;
                            } else {
                                rv7Var = fxVar.h;
                                if (rv7Var != null) {
                                    if (rv7Var != null) {
                                        rv7Var.r(fxVar.i);
                                    }
                                    fxVar.h = null;
                                }
                                if (z2 && (actionBarOverlayLayout = this.E1) != null) {
                                    actionBarOverlayLayout.l(null, this.F1);
                                }
                            }
                        }
                    } else {
                        if (z2) {
                            vz9Var = this.F1;
                            if (vz9Var == null) {
                                vz9Var = new vz9(this, 7);
                                this.F1 = vz9Var;
                            }
                            actionBarOverlayLayout2.l(rv7Var2, vz9Var);
                        }
                        fxVar.h.w();
                        if (callback.onCreatePanelMenu(i, fxVar.h)) {
                            rv7Var = fxVar.h;
                            if (rv7Var != null) {
                                if (rv7Var != null) {
                                    rv7Var.r(fxVar.i);
                                }
                                fxVar.h = null;
                            }
                            if (z2) {
                                actionBarOverlayLayout.l(null, this.F1);
                            }
                        } else {
                            fxVar.o = false;
                        }
                    }
                }
                fxVar.h.w();
                Bundle bundle = fxVar.p;
                if (bundle != null) {
                    fxVar.h.s(bundle);
                    fxVar.p = null;
                }
                if (!callback.onPreparePanel(0, fxVar.g, fxVar.h)) {
                    if (z2 && (actionBarOverlayLayout3 = this.E1) != null) {
                        actionBarOverlayLayout3.l(null, this.F1);
                    }
                    fxVar.h.v();
                    return false;
                }
                fxVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                fxVar.h.v();
            }
            fxVar.k = true;
            fxVar.l = false;
            this.Z1 = fxVar;
            return true;
        }
        return false;
    }

    public final void H() {
        if (this.M1) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void I() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.s2 != null && (z(0).m || this.H1 != null)) {
                z = true;
            }
            if (z && this.t2 == null) {
                this.t2 = ax.b(this.s2, this);
            } else {
                if (z || (onBackInvokedCallback = this.t2) == null) {
                    return;
                }
                ax.c(this.s2, onBackInvokedCallback);
                this.t2 = null;
            }
        }
    }

    @Override // defpackage.vw
    public final void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.y1);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof gx) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // defpackage.vw
    public final void b() {
        if (this.B1 != null) {
            A();
            this.B1.getClass();
            B(0);
        }
    }

    @Override // defpackage.vw
    public final void d() {
        String strE;
        this.b2 = true;
        m(false, true);
        x();
        Object obj = this.Z;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strE = olf.e(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                strE = null;
            }
            if (strE != null) {
                hzc hzcVar = this.B1;
                if (hzcVar == null) {
                    this.o2 = true;
                } else {
                    hzcVar.d(true);
                }
            }
            synchronized (vw.X) {
                vw.f(this);
                vw.g.add(new WeakReference(this));
            }
        }
        this.e2 = new Configuration(this.y1.getResources().getConfiguration());
        this.c2 = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // defpackage.vw
    public final void e() {
        if (this.Z instanceof Activity) {
            synchronized (vw.X) {
                vw.f(this);
            }
        }
        if (this.l2) {
            this.z1.getDecorView().removeCallbacks(this.n2);
        }
        this.d2 = true;
        if (this.f2 != -100) {
            Object obj = this.Z;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                u2.put(this.Z.getClass().getName(), Integer.valueOf(this.f2));
            } else {
                u2.remove(this.Z.getClass().getName());
            }
        } else {
            u2.remove(this.Z.getClass().getName());
        }
        cx cxVar = this.j2;
        if (cxVar != null) {
            cxVar.d();
        }
        cx cxVar2 = this.k2;
        if (cxVar2 != null) {
            cxVar2.d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // defpackage.pv7
    public final boolean g(rv7 rv7Var, MenuItem menuItem) {
        fx fxVar;
        Window.Callback callback = this.z1.getCallback();
        if (callback != null && !this.d2) {
            rv7 rv7VarK = rv7Var.k();
            fx[] fxVarArr = this.Y1;
            int length = fxVarArr != null ? fxVarArr.length : 0;
            for (int i = 0; i < length; i++) {
                fxVar = fxVarArr[i];
                if (fxVar != null && fxVar.h == rv7VarK) {
                    if (fxVar != null) {
                        return callback.onMenuItemSelected(fxVar.a, menuItem);
                    }
                }
            }
            fxVar = null;
            if (fxVar != null) {
                return callback.onMenuItemSelected(fxVar.a, menuItem);
            }
        }
        return false;
    }

    @Override // defpackage.vw
    public final boolean h(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.W1 && i == 108) {
            return false;
        }
        if (this.S1 && i == 1) {
            this.S1 = false;
        }
        if (i == 1) {
            H();
            this.W1 = true;
            return true;
        }
        if (i == 2) {
            H();
            this.Q1 = true;
            return true;
        }
        if (i == 5) {
            H();
            this.R1 = true;
            return true;
        }
        if (i == 10) {
            H();
            this.U1 = true;
            return true;
        }
        if (i == 108) {
            H();
            this.S1 = true;
            return true;
        }
        if (i != 109) {
            return this.z1.requestFeature(i);
        }
        H();
        this.T1 = true;
        return true;
    }

    @Override // defpackage.vw
    public final void i(int i) {
        w();
        ViewGroup viewGroup = (ViewGroup) this.N1.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.y1).inflate(i, viewGroup);
        this.A1.a(this.z1.getCallback());
    }

    @Override // defpackage.vw
    public final void j(View view) {
        w();
        ViewGroup viewGroup = (ViewGroup) this.N1.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.A1.a(this.z1.getCallback());
    }

    @Override // defpackage.vw
    public final void k(View view, ViewGroup.LayoutParams layoutParams) {
        w();
        ViewGroup viewGroup = (ViewGroup) this.N1.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.A1.a(this.z1.getCallback());
    }

    @Override // defpackage.vw
    public final void l(CharSequence charSequence) {
        this.D1 = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = this.E1;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        hzc hzcVar = this.B1;
        if (hzcVar == null) {
            TextView textView = this.O1;
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        p9c p9cVar = (p9c) hzcVar.e;
        if (p9cVar.g) {
            return;
        }
        Toolbar toolbar = p9cVar.a;
        p9cVar.h = charSequence;
        if ((p9cVar.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (p9cVar.g) {
                rsc.k(toolbar.getRootView(), charSequence);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00da  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean m(boolean z, boolean z2) {
        int i;
        boolean z3;
        if (this.d2) {
            return false;
        }
        int i2 = this.f2;
        if (i2 == -100) {
            i2 = vw.b;
        }
        Context context = this.y1;
        int iC = C(context, i2);
        rg7 rg7VarO = Build.VERSION.SDK_INT < 33 ? o(context) : null;
        if (!z2 && rg7VarO != null) {
            rg7VarO = zw.b(context.getResources().getConfiguration());
        }
        Configuration configurationT = t(context, iC, rg7VarO, null, false);
        boolean z4 = this.i2;
        boolean z5 = true;
        Object obj = this.Z;
        if (z4 || !(obj instanceof Activity)) {
            this.i2 = true;
            i = this.h2;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), 269221888);
                    if (activityInfo != null) {
                        this.h2 = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                    this.h2 = 0;
                }
                this.i2 = true;
                i = this.h2;
            }
        }
        Configuration configuration = this.e2;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i3 = configuration.uiMode & 48;
        int i4 = configurationT.uiMode & 48;
        rg7 rg7VarB = zw.b(configuration);
        rg7 rg7VarB2 = rg7VarO == null ? null : zw.b(configurationT);
        int i5 = i3 != i4 ? 512 : 0;
        if (rg7VarB2 != null && !rg7VarB.equals(rg7VarB2)) {
            i5 |= 8196;
        }
        if (((~i) & i5) != 0 && z && this.b2 && ((w2 || this.c2) && (obj instanceof Activity))) {
            Activity activity = (Activity) obj;
            if (activity.isChild()) {
                z3 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i5 & 8192) != 0) {
                    activity.getWindow().getDecorView().setLayoutDirection(configurationT.getLayoutDirection());
                }
                activity.recreate();
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || i5 == 0) {
            z5 = z3;
        } else {
            boolean z6 = (i5 & i) == i5;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i4;
            if (rg7VarB2 != null) {
                zw.d(configuration2, rg7VarB2);
            }
            resources.updateConfiguration(configuration2, null);
            int i6 = this.g2;
            if (i6 != 0) {
                context.setTheme(i6);
                context.getTheme().applyStyle(this.g2, true);
            }
            if (z6 && (obj instanceof Activity)) {
                Activity activity2 = (Activity) obj;
                if (activity2 instanceof a37) {
                    if (((c37) ((a37) activity2).getLifecycle()).d.compareTo(h27.c) >= 0) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.c2 && !this.d2) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        if (rg7VarB2 != null) {
            zw.c(zw.b(context.getResources().getConfiguration()));
        }
        if (i2 == 0) {
            y(context).E();
        } else {
            cx cxVar = this.j2;
            if (cxVar != null) {
                cxVar.d();
            }
        }
        cx cxVar2 = this.k2;
        if (i2 == 3) {
            if (cxVar2 == null) {
                cxVar2 = new cx(this, context);
                this.k2 = cxVar2;
            }
            cxVar2.E();
        } else if (cxVar2 != null) {
            cxVar2.d();
        }
        return z5;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0074  */
    public final void n(Window window) {
        Drawable drawableE;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.z1 != null) {
            oq3.j("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof bx) {
            oq3.j("AppCompat has already installed itself into the Window");
            return;
        }
        bx bxVar = new bx(this, callback);
        this.A1 = bxVar;
        window.setCallback(bxVar);
        Context context = this.y1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, v2);
        if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawableE = null;
        } else {
            kx kxVarA = kx.a();
            synchronized (kxVarA) {
                drawableE = kxVarA.a.e(context, resourceId, true);
            }
        }
        if (drawableE != null) {
            window.setBackgroundDrawable(drawableE);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.z1 = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.s2) != null) {
            return;
        }
        Object obj = this.Z;
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.t2) != null) {
            ax.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.t2 = null;
        }
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.s2 = ax.a(activity);
            } else {
                this.s2 = null;
            }
        } else {
            this.s2 = null;
        }
        I();
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View rxVar;
        ry ryVar = this.r2;
        View view2 = null;
        if (ryVar == null) {
            int[] iArr = hj9.j;
            Context context2 = this.y1;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(116);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                ryVar = new ry();
                this.r2 = ryVar;
            } else {
                try {
                    ryVar = (ry) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                    this.r2 = ryVar;
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    ryVar = new ry();
                    this.r2 = ryVar;
                }
            }
        }
        int i = ioc.a;
        ryVar.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, hj9.x, 0, 0);
        byte b = 4;
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes2.recycle();
        Context df3Var = (resourceId == 0 || ((context instanceof df3) && ((df3) context).a == resourceId)) ? context : new df3(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b = -1;
                }
                break;
            case -658531749:
                b = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                rxVar = new rx(df3Var, attributeSet);
                break;
            case 1:
                rxVar = new pw(df3Var, attributeSet);
                break;
            case 2:
                rxVar = new ox(df3Var, attributeSet);
                break;
            case 3:
                rxVar = ryVar.e(df3Var, attributeSet);
                break;
            case 4:
                rxVar = new nx(df3Var, attributeSet, com.pickle.client.R.attr.imageButtonStyle);
                break;
            case 5:
                rxVar = new tx(df3Var, attributeSet);
                break;
            case 6:
                rxVar = new b(df3Var, attributeSet);
                break;
            case 7:
                rxVar = ryVar.d(df3Var, attributeSet);
                break;
            case 8:
                rxVar = new py(df3Var, attributeSet);
                break;
            case 9:
                rxVar = new AppCompatImageView(df3Var, attributeSet);
                break;
            case 10:
                rxVar = ryVar.a(df3Var, attributeSet);
                break;
            case 11:
                rxVar = ryVar.c(df3Var, attributeSet);
                break;
            case 12:
                rxVar = new mx(df3Var, attributeSet);
                break;
            case 13:
                rxVar = ryVar.b(df3Var, attributeSet);
                break;
            default:
                rxVar = null;
                break;
        }
        if (rxVar == null && context != df3Var) {
            Object[] objArr = ryVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = df3Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = ry.d;
                        if (i2 < 3) {
                            View viewF = ryVar.f(df3Var, str, strArr[i2]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i2++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewF2 = ryVar.f(df3Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            rxVar = view2;
        }
        if (rxVar != null) {
            Context context3 = rxVar.getContext();
            if ((context3 instanceof ContextWrapper) && rxVar.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, ry.c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    rxVar.setOnClickListener(new qy(rxVar, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
        }
        return rxVar;
    }

    public final void p(int i, fx fxVar, rv7 rv7Var) {
        if (rv7Var == null) {
            if (fxVar == null && i >= 0) {
                fx[] fxVarArr = this.Y1;
                if (i < fxVarArr.length) {
                    fxVar = fxVarArr[i];
                }
            }
            if (fxVar != null) {
                rv7Var = fxVar.h;
            }
        }
        if ((fxVar == null || fxVar.m) && !this.d2) {
            bx bxVar = this.A1;
            Window.Callback callback = this.z1.getCallback();
            bxVar.getClass();
            try {
                bxVar.d = true;
                callback.onPanelClosed(i, rv7Var);
            } finally {
                bxVar.d = false;
            }
        }
    }

    public final void q(rv7 rv7Var) {
        ua uaVar;
        if (this.X1) {
            return;
        }
        this.X1 = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.E1;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((p9c) actionBarOverlayLayout.e).a.a;
        if (actionMenuView != null && (uaVar = actionMenuView.K1) != null) {
            uaVar.f();
            ra raVar = uaVar.H1;
            if (raVar != null && raVar.b()) {
                raVar.i.dismiss();
            }
        }
        Window.Callback callback = this.z1.getCallback();
        if (callback != null && !this.d2) {
            callback.onPanelClosed(108, rv7Var);
        }
        this.X1 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r6.j() != false) goto L20;
     */
    @Override // defpackage.pv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r(defpackage.rv7 r6) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx.r(rv7):void");
    }

    public final void s(fx fxVar, boolean z) {
        ex exVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ua uaVar;
        if (z && fxVar.a == 0 && (actionBarOverlayLayout = this.E1) != null) {
            actionBarOverlayLayout.k();
            ActionMenuView actionMenuView = ((p9c) actionBarOverlayLayout.e).a.a;
            if (actionMenuView != null && (uaVar = actionMenuView.K1) != null && uaVar.j()) {
                q(fxVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.y1.getSystemService("window");
        if (windowManager != null && fxVar.m && (exVar = fxVar.e) != null) {
            windowManager.removeView(exVar);
            if (z) {
                p(fxVar.a, fxVar, null);
            }
        }
        fxVar.k = false;
        fxVar.l = false;
        fxVar.m = false;
        fxVar.f = null;
        fxVar.n = true;
        if (this.Z1 == fxVar) {
            this.Z1 = null;
        }
        if (fxVar.a == 0) {
            I();
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0140 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:89:0x0115  */
    /* JADX WARN: Code duplicated, block: B:93:0x011f  */
    /* JADX WARN: Code duplicated, block: B:95:0x012d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0131  */
    /* JADX WARN: Code duplicated, block: B:99:0x0139  */
    public final boolean u(KeyEvent keyEvent) {
        int keyCode;
        fx fxVarZ;
        ActionBarOverlayLayout actionBarOverlayLayout;
        Context context;
        boolean z;
        boolean z2;
        boolean zG;
        AudioManager audioManager;
        Toolbar toolbar;
        ActionMenuView actionMenuView;
        ua uaVar;
        ua uaVar2;
        ua uaVar3;
        fx fxVarZ2;
        Object obj = this.Z;
        if (((obj instanceof yq6) || (obj instanceof ix)) && this.z1.getDecorView() != null) {
            WeakHashMap weakHashMap = rsc.a;
        }
        if (keyEvent.getKeyCode() == 82) {
            bx bxVar = this.A1;
            Window.Callback callback = this.z1.getCallback();
            bxVar.getClass();
            try {
                bxVar.c = true;
                boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                bxVar.c = false;
                if (!zDispatchKeyEvent) {
                    keyCode = keyEvent.getKeyCode();
                    if (keyEvent.getAction() == 0) {
                        if (keyCode != 4) {
                            this.a2 = (keyEvent.getFlags() & 128) != 0;
                            return false;
                        }
                        if (keyCode == 82) {
                            if (keyEvent.getRepeatCount() == 0) {
                                fxVarZ2 = z(0);
                                if (!fxVarZ2.m) {
                                    G(fxVarZ2, keyEvent);
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (keyCode != 4) {
                        if (keyCode == 82) {
                            if (this.H1 == null) {
                                fxVarZ = z(0);
                                actionBarOverlayLayout = this.E1;
                                context = this.y1;
                                if (actionBarOverlayLayout != null) {
                                    actionBarOverlayLayout.k();
                                    toolbar = ((p9c) actionBarOverlayLayout.e).a;
                                    if (toolbar.getVisibility() == 0 || (actionMenuView = toolbar.a) == null || !actionMenuView.J1 || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                        z = fxVarZ.m;
                                        if (!z || fxVarZ.l) {
                                            s(fxVarZ, true);
                                            z2 = z;
                                        } else {
                                            if (fxVarZ.k) {
                                                if (fxVarZ.o) {
                                                    fxVarZ.k = false;
                                                    zG = G(fxVarZ, keyEvent);
                                                } else {
                                                    zG = true;
                                                }
                                                if (zG) {
                                                    E(fxVarZ, keyEvent);
                                                    z2 = true;
                                                }
                                            }
                                            z2 = false;
                                        }
                                    } else {
                                        ActionBarOverlayLayout actionBarOverlayLayout2 = this.E1;
                                        actionBarOverlayLayout2.k();
                                        ActionMenuView actionMenuView2 = ((p9c) actionBarOverlayLayout2.e).a.a;
                                        if (actionMenuView2 == null || (uaVar2 = actionMenuView2.K1) == null || !uaVar2.j()) {
                                            if (!this.d2 && G(fxVarZ, keyEvent)) {
                                                ActionBarOverlayLayout actionBarOverlayLayout3 = this.E1;
                                                actionBarOverlayLayout3.k();
                                                ActionMenuView actionMenuView3 = ((p9c) actionBarOverlayLayout3.e).a.a;
                                                if (actionMenuView3 != null && (uaVar = actionMenuView3.K1) != null && uaVar.l()) {
                                                    z2 = true;
                                                }
                                            }
                                            z2 = false;
                                        } else {
                                            ActionBarOverlayLayout actionBarOverlayLayout4 = this.E1;
                                            actionBarOverlayLayout4.k();
                                            ActionMenuView actionMenuView4 = ((p9c) actionBarOverlayLayout4.e).a.a;
                                            if (actionMenuView4 == null || (uaVar3 = actionMenuView4.K1) == null || !uaVar3.f()) {
                                                z2 = false;
                                            } else {
                                                z2 = true;
                                            }
                                        }
                                    }
                                } else {
                                    z = fxVarZ.m;
                                    if (z) {
                                    }
                                    s(fxVarZ, true);
                                    z2 = z;
                                }
                                if (z2) {
                                    audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                    if (audioManager != null) {
                                        audioManager.playSoundEffect(0);
                                        return true;
                                    }
                                    Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (D()) {
                        return false;
                    }
                }
            } catch (Throwable th) {
                bxVar.c = false;
                throw th;
            }
        } else {
            keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode != 4) {
                    this.a2 = (keyEvent.getFlags() & 128) != 0;
                    return false;
                }
                if (keyCode == 82) {
                    if (keyEvent.getRepeatCount() == 0) {
                        fxVarZ2 = z(0);
                        if (!fxVarZ2.m) {
                            G(fxVarZ2, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.H1 == null) {
                        fxVarZ = z(0);
                        actionBarOverlayLayout = this.E1;
                        context = this.y1;
                        if (actionBarOverlayLayout != null) {
                            actionBarOverlayLayout.k();
                            toolbar = ((p9c) actionBarOverlayLayout.e).a;
                            if (toolbar.getVisibility() == 0) {
                                z = fxVarZ.m;
                                if (z) {
                                }
                                s(fxVarZ, true);
                                z2 = z;
                            } else {
                                z = fxVarZ.m;
                                if (z) {
                                }
                                s(fxVarZ, true);
                                z2 = z;
                            }
                        } else {
                            z = fxVarZ.m;
                            if (z) {
                            }
                            s(fxVarZ, true);
                            z2 = z;
                        }
                        if (z2) {
                            audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                            if (audioManager != null) {
                                audioManager.playSoundEffect(0);
                                return true;
                            }
                            Log.w("AppCompatDelegate", "Couldn't get audio manager");
                            return true;
                        }
                    }
                }
                return false;
            }
            if (D()) {
                return false;
            }
        }
        return true;
    }

    public final void v(int i) {
        fx fxVarZ = z(i);
        if (fxVarZ.h != null) {
            Bundle bundle = new Bundle();
            fxVarZ.h.t(bundle);
            if (bundle.size() > 0) {
                fxVarZ.p = bundle;
            }
            fxVarZ.h.w();
            fxVarZ.h.clear();
        }
        fxVarZ.o = true;
        fxVarZ.n = true;
        if ((i == 108 || i == 0) && this.E1 != null) {
            fx fxVarZ2 = z(0);
            fxVarZ2.k = false;
            G(fxVarZ2, null);
        }
    }

    public final void w() {
        ViewGroup viewGroup;
        if (this.M1) {
            return;
        }
        Context context = this.y1;
        int[] iArr = hj9.j;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            oq3.j("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            h(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            h(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            h(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            h(10);
        }
        this.V1 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        x();
        this.z1.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i = 5;
        if (this.W1) {
            viewGroup = this.U1 ? (ViewGroup) layoutInflaterFrom.inflate(com.pickle.client.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.pickle.client.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.V1) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.pickle.client.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.T1 = false;
            this.S1 = false;
        } else if (this.S1) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.pickle.client.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new df3(context, typedValue.resourceId) : context).inflate(com.pickle.client.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(com.pickle.client.R.id.decor_content_parent);
            this.E1 = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.z1.getCallback());
            if (this.T1) {
                this.E1.j(109);
            }
            if (this.Q1) {
                this.E1.j(2);
            }
            if (this.R1) {
                this.E1.j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sb = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
            sb.append(this.S1);
            sb.append(", windowActionBarOverlay: ");
            sb.append(this.T1);
            sb.append(", android:windowIsFloating: ");
            sb.append(this.V1);
            sb.append(", windowActionModeOverlay: ");
            sb.append(this.U1);
            sb.append(", windowNoTitle: ");
            oq3.n(hh3.m(sb, this.W1, " }"));
            return;
        }
        yn7 yn7Var = new yn7(this, i);
        WeakHashMap weakHashMap = rsc.a;
        ksc.c(viewGroup, yn7Var);
        if (this.E1 == null) {
            this.O1 = (TextView) viewGroup.findViewById(com.pickle.client.R.id.title);
        }
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.pickle.client.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.z1.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.z1.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new h9d(this, i));
        this.N1 = viewGroup;
        Object obj = this.Z;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.D1;
        if (!TextUtils.isEmpty(title)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.E1;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(title);
            } else {
                hzc hzcVar = this.B1;
                if (hzcVar != null) {
                    p9c p9cVar = (p9c) hzcVar.e;
                    if (!p9cVar.g) {
                        Toolbar toolbar = p9cVar.a;
                        p9cVar.h = title;
                        if ((p9cVar.b & 8) != 0) {
                            toolbar.setTitle(title);
                            if (p9cVar.g) {
                                rsc.k(toolbar.getRootView(), title);
                            }
                        }
                    }
                } else {
                    TextView textView = this.O1;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.N1.findViewById(R.id.content);
        View decorView = this.z1.getDecorView();
        contentFrameLayout2.g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.M1 = true;
        fx fxVarZ = z(0);
        if (this.d2 || fxVarZ.h != null) {
            return;
        }
        B(108);
    }

    public final void x() {
        if (this.z1 == null) {
            Object obj = this.Z;
            if (obj instanceof Activity) {
                n(((Activity) obj).getWindow());
            }
        }
        if (this.z1 != null) {
            return;
        }
        oq3.j("We have not been given a Window");
    }

    public final a5 y(Context context) {
        cx cxVar = this.j2;
        if (cxVar == null) {
            yaa yaaVar = yaa.e;
            if (yaaVar == null) {
                Context applicationContext = context.getApplicationContext();
                yaaVar = new yaa(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                yaa.e = yaaVar;
            }
            cxVar = new cx(this, yaaVar);
            this.j2 = cxVar;
        }
        return cxVar;
    }

    public final fx z(int i) {
        fx[] fxVarArr = this.Y1;
        if (fxVarArr == null || fxVarArr.length <= i) {
            fx[] fxVarArr2 = new fx[i + 1];
            if (fxVarArr != null) {
                System.arraycopy(fxVarArr, 0, fxVarArr2, 0, fxVarArr.length);
            }
            this.Y1 = fxVarArr2;
            fxVarArr = fxVarArr2;
        }
        fx fxVar = fxVarArr[i];
        if (fxVar != null) {
            return fxVar;
        }
        fx fxVar2 = new fx();
        fxVar2.a = i;
        fxVar2.n = false;
        fxVarArr[i] = fxVar2;
        return fxVar2;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
