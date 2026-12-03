package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import com.pickle.client.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bx implements Window.Callback {
    public final Window.Callback a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ gx e;

    public bx(gx gxVar, Window.Callback callback) {
        this.e = gxVar;
        if (callback != null) {
            this.a = callback;
        } else {
            oq3.n("Window callback may not be null");
            throw null;
        }
    }

    public final void a(Window.Callback callback) {
        try {
            this.b = true;
            callback.onContentChanged();
        } finally {
            this.b = false;
        }
    }

    public final boolean b(int i, Menu menu) {
        return this.a.onMenuOpened(i, menu);
    }

    public final void c(int i, Menu menu) {
        this.a.onPanelClosed(i, menu);
    }

    public final void d(List list, Menu menu, int i) {
        dzc.a(this.a, list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.c;
        Window.Callback callback = this.a;
        if (z) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.e.u(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        fx fxVar;
        boolean zF;
        rv7 rv7Var;
        boolean zPerformShortcut;
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            gx gxVar = this.e;
            gxVar.A();
            hzc hzcVar = gxVar.B1;
            if (hzcVar == null) {
                fxVar = gxVar.Z1;
                if (fxVar != null || !gxVar.F(fxVar, keyEvent.getKeyCode(), keyEvent)) {
                    if (gxVar.Z1 == null) {
                        fx fxVarZ = gxVar.z(0);
                        gxVar.G(fxVarZ, keyEvent);
                        zF = gxVar.F(fxVarZ, keyEvent.getKeyCode(), keyEvent);
                        fxVarZ.k = false;
                        if (zF) {
                        }
                    }
                    return false;
                }
                fx fxVar2 = gxVar.Z1;
                if (fxVar2 != null) {
                    fxVar2.l = true;
                    return true;
                }
            } else {
                gzc gzcVar = hzcVar.i;
                if (gzcVar == null || (rv7Var = gzcVar.d) == null) {
                    zPerformShortcut = false;
                } else {
                    rv7Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    zPerformShortcut = rv7Var.performShortcut(keyCode, keyEvent, 0);
                }
                if (!zPerformShortcut) {
                    fxVar = gxVar.Z1;
                    if (fxVar != null) {
                        if (gxVar.Z1 == null) {
                            fx fxVarZ2 = gxVar.z(0);
                            gxVar.G(fxVarZ2, keyEvent);
                            zF = gxVar.F(fxVarZ2, keyEvent.getKeyCode(), keyEvent);
                            fxVarZ2.k = false;
                            if (zF) {
                            }
                        }
                        return false;
                    }
                    if (gxVar.Z1 == null) {
                        fx fxVarZ3 = gxVar.z(0);
                        gxVar.G(fxVarZ3, keyEvent);
                        zF = gxVar.F(fxVarZ3, keyEvent.getKeyCode(), keyEvent);
                        fxVarZ3.k = false;
                        if (zF) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.b) {
            this.a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof rv7)) {
            return this.a.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        return this.a.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.a.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        b(i, menu);
        if (i == 108) {
            gx gxVar = this.e;
            gxVar.A();
            hzc hzcVar = gxVar.B1;
            if (hzcVar != null) {
                ArrayList arrayList = hzcVar.m;
                if (true != hzcVar.l) {
                    hzcVar.l = true;
                    if (arrayList.size() > 0) {
                        arrayList.get(0).getClass();
                        lb8.a();
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.d) {
            this.a.onPanelClosed(i, menu);
            return;
        }
        c(i, menu);
        gx gxVar = this.e;
        if (i != 108) {
            if (i == 0) {
                fx fxVarZ = gxVar.z(i);
                if (fxVarZ.m) {
                    gxVar.s(fxVarZ, false);
                    return;
                }
                return;
            }
            return;
        }
        gxVar.A();
        hzc hzcVar = gxVar.B1;
        if (hzcVar != null) {
            ArrayList arrayList = hzcVar.m;
            if (hzcVar.l) {
                hzcVar.l = false;
                if (arrayList.size() <= 0) {
                    return;
                }
                arrayList.get(0).getClass();
                lb8.a();
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        ezc.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        rv7 rv7Var = menu instanceof rv7 ? (rv7) menu : null;
        if (i == 0 && rv7Var == null) {
            return false;
        }
        if (rv7Var != null) {
            rv7Var.L1 = true;
        }
        boolean zOnPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (rv7Var != null) {
            rv7Var.L1 = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        rv7 rv7Var = this.e.z(0).h;
        if (rv7Var != null) {
            d(list, rv7Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return czc.a(this.a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.a.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        ViewGroup viewGroup;
        gx gxVar = this.e;
        Context context = gxVar.y1;
        if (i != 0) {
            return czc.b(this.a, callback, i);
        }
        ny7 ny7Var = new ny7();
        ny7Var.b = context;
        ny7Var.a = callback;
        ny7Var.c = new ArrayList();
        ny7Var.d = new t6b(0);
        ya yaVar = gxVar.H1;
        if (yaVar != null) {
            yaVar.a();
        }
        c96 c96Var = new c96(gxVar, ny7Var);
        gxVar.A();
        hzc hzcVar = gxVar.B1;
        int i2 = 1;
        if (hzcVar != null) {
            gzc gzcVar = hzcVar.i;
            if (gzcVar != null) {
                gzcVar.a();
            }
            hzcVar.c.setHideOnContentScrollEnabled(false);
            hzcVar.f.e();
            gzc gzcVar2 = new gzc(hzcVar, hzcVar.f.getContext(), c96Var);
            rv7 rv7Var = gzcVar2.d;
            rv7Var.w();
            try {
                boolean zB = ((ny7) gzcVar2.e.b).B(gzcVar2, rv7Var);
                rv7Var.v();
                if (zB) {
                    hzcVar.i = gzcVar2;
                    gzcVar2.h();
                    hzcVar.f.c(gzcVar2);
                    hzcVar.a(true);
                } else {
                    gzcVar2 = null;
                }
                gxVar.H1 = gzcVar2;
            } catch (Throwable th) {
                rv7Var.v();
                throw th;
            }
        }
        if (gxVar.H1 == null) {
            cuc cucVar = gxVar.L1;
            if (cucVar != null) {
                cucVar.b();
            }
            ya yaVar2 = gxVar.H1;
            if (yaVar2 != null) {
                yaVar2.a();
            }
            if (gxVar.I1 == null) {
                if (gxVar.V1) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        df3 df3Var = new df3(context, 0);
                        df3Var.getTheme().setTo(themeNewTheme);
                        context = df3Var;
                    }
                    gxVar.I1 = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    gxVar.J1 = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    gxVar.J1.setContentView(gxVar.I1);
                    gxVar.J1.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    gxVar.I1.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    gxVar.J1.setHeight(-2);
                    gxVar.K1 = new ww(gxVar, i2);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) gxVar.N1.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        gxVar.A();
                        hzc hzcVar2 = gxVar.B1;
                        Context contextB = hzcVar2 != null ? hzcVar2.b() : null;
                        if (contextB != null) {
                            context = contextB;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                        gxVar.I1 = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (gxVar.I1 != null) {
                cuc cucVar2 = gxVar.L1;
                if (cucVar2 != null) {
                    cucVar2.b();
                }
                gxVar.I1.e();
                Context context2 = gxVar.I1.getContext();
                ActionBarContextView actionBarContextView = gxVar.I1;
                dkb dkbVar = new dkb();
                dkbVar.c = context2;
                dkbVar.d = actionBarContextView;
                dkbVar.e = c96Var;
                rv7 rv7Var2 = new rv7(actionBarContextView.getContext());
                rv7Var2.z1 = 1;
                dkbVar.X = rv7Var2;
                rv7Var2.e = dkbVar;
                if (((ny7) c96Var.b).B(dkbVar, rv7Var2)) {
                    dkbVar.h();
                    gxVar.I1.c(dkbVar);
                    gxVar.H1 = dkbVar;
                    boolean z = gxVar.M1 && (viewGroup = gxVar.N1) != null && viewGroup.isLaidOut();
                    ActionBarContextView actionBarContextView2 = gxVar.I1;
                    if (z) {
                        actionBarContextView2.setAlpha(0.0f);
                        cuc cucVarA = rsc.a(gxVar.I1);
                        cucVarA.a(1.0f);
                        gxVar.L1 = cucVarA;
                        cucVarA.d(new xw(gxVar, i2));
                    } else {
                        actionBarContextView2.setAlpha(1.0f);
                        gxVar.I1.setVisibility(0);
                        if (gxVar.I1.getParent() instanceof View) {
                            View view = (View) gxVar.I1.getParent();
                            WeakHashMap weakHashMap = rsc.a;
                            view.requestApplyInsets();
                        }
                    }
                    if (gxVar.J1 != null) {
                        gxVar.z1.getDecorView().post(gxVar.K1);
                    }
                } else {
                    gxVar.H1 = null;
                }
            }
            gxVar.I();
            gxVar.H1 = gxVar.H1;
        }
        gxVar.I();
        ya yaVar3 = gxVar.H1;
        if (yaVar3 != null) {
            return ny7Var.v(yaVar3);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
