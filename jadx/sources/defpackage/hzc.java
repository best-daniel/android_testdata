package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hzc implements f9 {
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public lr3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public gzc i;
    public gzc j;
    public c96 k;
    public boolean l;
    public final ArrayList m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public duc t;
    public boolean u;
    public boolean v;
    public final fzc w;
    public final fzc x;
    public final lpc y;
    public static final AccelerateInterpolator z = new AccelerateInterpolator();
    public static final DecelerateInterpolator A = new DecelerateInterpolator();

    public hzc(Activity activity, boolean z2) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.s = true;
        this.w = new fzc(this, 0);
        this.x = new fzc(this, 1);
        this.y = new lpc(this, 3);
        View decorView = activity.getWindow().getDecorView();
        c(decorView);
        if (z2) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z2) {
        cuc cucVarI;
        cuc cucVarI2;
        boolean z3 = this.r;
        if (z2) {
            if (!z3) {
                this.r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                f(false);
            }
        } else if (z3) {
            this.r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            f(false);
        }
        boolean zIsLaidOut = this.d.isLaidOut();
        lr3 lr3Var = this.e;
        if (!zIsLaidOut) {
            if (z2) {
                ((p9c) lr3Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((p9c) lr3Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z2) {
            p9c p9cVar = (p9c) lr3Var;
            cucVarI = rsc.a(p9cVar.a);
            cucVarI.a(0.0f);
            cucVarI.c(100L);
            cucVarI.d(new o9c(p9cVar, 4));
            cucVarI2 = this.f.i(0, 200L);
        } else {
            p9c p9cVar2 = (p9c) lr3Var;
            cuc cucVarA = rsc.a(p9cVar2.a);
            cucVarA.a(1.0f);
            cucVarA.c(200L);
            cucVarA.d(new o9c(p9cVar2, 0));
            cucVarI = this.f.i(8, 100L);
            cucVarI2 = cucVarA;
        }
        duc ducVar = new duc();
        ArrayList arrayList = ducVar.a;
        arrayList.add(cucVarI);
        View view = (View) cucVarI.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) cucVarI2.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(cucVarI2);
        ducVar.b();
    }

    public final Context b() {
        Context context = this.b;
        if (context != null) {
            return context;
        }
        TypedValue typedValue = new TypedValue();
        this.a.getTheme().resolveAttribute(com.pickle.client.R.attr.actionBarWidgetTheme, typedValue, true);
        int i = typedValue.resourceId;
        if (i != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this.a, i);
            this.b = contextThemeWrapper;
            return contextThemeWrapper;
        }
        Context context2 = this.a;
        this.b = context2;
        return context2;
    }

    public final void c(View view) {
        lr3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.pickle.client.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.pickle.client.R.id.action_bar);
        if (callbackFindViewById instanceof lr3) {
            wrapper = (lr3) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(com.pickle.client.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.pickle.client.R.id.action_bar_container);
        this.d = actionBarContainer;
        lr3 lr3Var = this.e;
        if (lr3Var == null || this.f == null || actionBarContainer == null) {
            oq3.j(hzc.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((p9c) lr3Var).a.getContext();
        this.a = context;
        if ((((p9c) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        e(context.getResources().getBoolean(com.pickle.client.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(null, hj9.a, com.pickle.client.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.g) {
                oq3.j("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.v = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = rsc.a;
            actionBarContainer2.setElevation(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void d(boolean z2) {
        if (this.h) {
            return;
        }
        int i = z2 ? 4 : 0;
        p9c p9cVar = (p9c) this.e;
        int i2 = p9cVar.b;
        this.h = true;
        p9cVar.a((i & 4) | (i2 & (-5)));
    }

    public final void e(boolean z2) {
        if (z2) {
            this.d.setTabContainer(null);
            ((p9c) this.e).getClass();
        } else {
            ((p9c) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((p9c) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
    }

    public final void f(boolean z2) {
        int i = 1;
        boolean z3 = this.r || !(this.p || this.q);
        boolean z4 = this.s;
        lpc lpcVar = this.y;
        View view = this.g;
        if (!z3) {
            if (z4) {
                this.s = false;
                duc ducVar = this.t;
                if (ducVar != null) {
                    ducVar.a();
                }
                int i2 = this.n;
                fzc fzcVar = this.w;
                if (i2 != 0 || (!this.u && !z2)) {
                    fzcVar.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                duc ducVar2 = new duc();
                float f = -this.d.getHeight();
                if (z2) {
                    int[] iArr = {0, 0};
                    this.d.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                cuc cucVarA = rsc.a(this.d);
                cucVarA.e(f);
                View view2 = (View) cucVarA.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(lpcVar != null ? new gw(i, lpcVar, view2) : null);
                }
                boolean z5 = ducVar2.e;
                ArrayList arrayList = ducVar2.a;
                if (!z5) {
                    arrayList.add(cucVarA);
                }
                if (this.o && view != null) {
                    cuc cucVarA2 = rsc.a(view);
                    cucVarA2.e(f);
                    if (!ducVar2.e) {
                        arrayList.add(cucVarA2);
                    }
                }
                boolean z6 = ducVar2.e;
                if (!z6) {
                    ducVar2.c = z;
                }
                if (!z6) {
                    ducVar2.b = 250L;
                }
                if (!z6) {
                    ducVar2.d = fzcVar;
                }
                this.t = ducVar2;
                ducVar2.b();
                return;
            }
            return;
        }
        if (z4) {
            return;
        }
        this.s = true;
        duc ducVar3 = this.t;
        if (ducVar3 != null) {
            ducVar3.a();
        }
        this.d.setVisibility(0);
        int i3 = this.n;
        fzc fzcVar2 = this.x;
        if (i3 == 0 && (this.u || z2)) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z2) {
                int[] iArr2 = {0, 0};
                this.d.getLocationInWindow(iArr2);
                f2 -= iArr2[1];
            }
            this.d.setTranslationY(f2);
            duc ducVar4 = new duc();
            cuc cucVarA3 = rsc.a(this.d);
            cucVarA3.e(0.0f);
            View view3 = (View) cucVarA3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(lpcVar != null ? new gw(i, lpcVar, view3) : null);
            }
            boolean z7 = ducVar4.e;
            ArrayList arrayList2 = ducVar4.a;
            if (!z7) {
                arrayList2.add(cucVarA3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                cuc cucVarA4 = rsc.a(view);
                cucVarA4.e(0.0f);
                if (!ducVar4.e) {
                    arrayList2.add(cucVarA4);
                }
            }
            boolean z8 = ducVar4.e;
            if (!z8) {
                ducVar4.c = A;
            }
            if (!z8) {
                ducVar4.b = 250L;
            }
            if (!z8) {
                ducVar4.d = fzcVar2;
            }
            this.t = ducVar4;
            ducVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            fzcVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = rsc.a;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }

    public hzc(Dialog dialog) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.s = true;
        this.w = new fzc(this, 0);
        this.x = new fzc(this, 1);
        this.y = new lpc(this, 3);
        c(dialog.getWindow().getDecorView());
    }
}
