package defpackage;

import android.app.Application;
import android.app.PictureInPictureUiState;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.result.ActivityResult;
import com.pickle.client.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g23 extends f23 implements ptc, ul5, v9a, ri8, za8, gc, si8 {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private static final z13 Companion = new z13();
    private otc _viewModelStore;
    private final dc activityResultRegistry;
    private int contentLayoutId;
    private final we3 contextAwareHelper;
    private final ex6 defaultViewModelProviderFactory$delegate;
    private boolean dispatchingOnMultiWindowModeChanged;
    private boolean dispatchingOnPictureInPictureModeChanged;
    private final ex6 fullyDrawnReporter$delegate;
    private boolean hasPictureInPictureSystemFeature;
    private final wv7 menuHostHelper;
    private final AtomicInteger nextLocalRequestCode;
    private final ex6 onBackPressedDispatcher$delegate;
    private final ex6 onBackPressedInput$delegate;
    private final CopyOnWriteArrayList<nd3> onConfigurationChangedListeners;
    private final CopyOnWriteArrayList<nd3> onMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<nd3> onNewIntentListeners;
    private final CopyOnWriteArrayList<nd3> onPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<nd3> onPictureInPictureUiStateChangedListeners;
    private final CopyOnWriteArrayList<nd3> onTrimMemoryListeners;
    private final CopyOnWriteArrayList<Runnable> onUserLeaveHintListeners;
    private final c23 reportFullyDrawnExecutor;
    private final t9a savedStateRegistryController;

    public g23() {
        this.contextAwareHelper = new we3();
        this.menuHostHelper = new wv7(new u13(this, 1));
        u9a u9aVar = new u9a(this, new nd6(this, 28));
        this.savedStateRegistryController = new t9a(u9aVar);
        this.reportFullyDrawnExecutor = new d23(this);
        this.fullyDrawnReporter$delegate = new xub(new v13(this, 1));
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new e23(this);
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.onNewIntentListeners = new CopyOnWriteArrayList<>();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureUiStateChangedListeners = new CopyOnWriteArrayList<>();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList<>();
        this.onBackPressedInput$delegate = new xub(new v13(this, 2));
        if (getLifecycle() == null) {
            oq3.j("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        final int i = 0;
        getLifecycle().a(new v27(this) { // from class: x13
            public final /* synthetic */ g23 b;

            {
                this.b = this;
            }

            @Override // defpackage.v27
            public final void onStateChanged(a37 a37Var, g27 g27Var) {
                Window window;
                View viewPeekDecorView;
                int i2 = i;
                g23 g23Var = this.b;
                switch (i2) {
                    case 0:
                        if (g27Var == g27.ON_STOP && (window = g23Var.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        g23.a(g23Var, a37Var, g27Var);
                        break;
                }
            }
        });
        final int i2 = 1;
        getLifecycle().a(new v27(this) { // from class: x13
            public final /* synthetic */ g23 b;

            {
                this.b = this;
            }

            @Override // defpackage.v27
            public final void onStateChanged(a37 a37Var, g27 g27Var) {
                Window window;
                View viewPeekDecorView;
                int i3 = i2;
                g23 g23Var = this.b;
                switch (i3) {
                    case 0:
                        if (g27Var == g27.ON_STOP && (window = g23Var.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        g23.a(g23Var, a37Var, g27Var);
                        break;
                }
            }
        });
        getLifecycle().a(new en9(this, i2));
        u9aVar.a();
        ijf.e(this);
        getSavedStateRegistry().c(ACTIVITY_RESULT_TAG, new mb(this, 1));
        addOnContextAvailableListener(new ti8() { // from class: y13
            @Override // defpackage.ti8
            public final void a(g23 g23Var) {
                g23.c(this.a, g23Var);
            }
        });
        this.defaultViewModelProviderFactory$delegate = new xub(new v13(this, 3));
        this.onBackPressedDispatcher$delegate = new xub(new v13(this, 4));
    }

    public static final void a(g23 g23Var, a37 a37Var, g27 g27Var) {
        if (g27Var == g27.ON_DESTROY) {
            g23Var.contextAwareHelper.b = null;
            if (!g23Var.isChangingConfigurations()) {
                g23Var.getViewModelStore().a();
            }
            d23 d23Var = (d23) g23Var.reportFullyDrawnExecutor;
            g23 g23Var2 = d23Var.d;
            g23Var2.getWindow().getDecorView().removeCallbacks(d23Var);
            g23Var2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(d23Var);
        }
    }

    public static final void access$ensureViewModelStore(g23 g23Var) {
        if (g23Var._viewModelStore == null) {
            b23 b23Var = (b23) g23Var.getLastNonConfigurationInstance();
            if (b23Var != null) {
                g23Var._viewModelStore = b23Var.b;
            }
            if (g23Var._viewModelStore == null) {
                g23Var._viewModelStore = new otc();
            }
        }
    }

    public static final Bundle b(g23 g23Var) {
        Bundle bundle = new Bundle();
        dc dcVar = g23Var.activityResultRegistry;
        dcVar.getClass();
        LinkedHashMap linkedHashMap = dcVar.b;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(dcVar.d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(dcVar.g));
        return bundle;
    }

    public static final void c(g23 g23Var, Context context) {
        context.getClass();
        Bundle bundleA = g23Var.getSavedStateRegistry().a(ACTIVITY_RESULT_TAG);
        if (bundleA != null) {
            dc dcVar = g23Var.activityResultRegistry;
            LinkedHashMap linkedHashMap = dcVar.b;
            LinkedHashMap linkedHashMap2 = dcVar.a;
            Bundle bundle = dcVar.g;
            ArrayList<Integer> integerArrayList = bundleA.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            ArrayList<String> stringArrayList2 = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            if (stringArrayList2 != null) {
                dcVar.d.addAll(stringArrayList2);
            }
            Bundle bundle2 = bundleA.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            int size = stringArrayList.size();
            for (int i = 0; i < size; i++) {
                String str = stringArrayList.get(i);
                if (linkedHashMap.containsKey(str)) {
                    Integer num = (Integer) linkedHashMap.remove(str);
                    if (!bundle.containsKey(str)) {
                        gfc.c(linkedHashMap2).remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i);
                num2.getClass();
                int iIntValue = num2.intValue();
                String str2 = stringArrayList.get(i);
                str2.getClass();
                String str3 = str2;
                linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                dcVar.b.put(str3, Integer.valueOf(iIntValue));
            }
        }
    }

    public static final la5 d(g23 g23Var) {
        return new la5(g23Var.reportFullyDrawnExecutor, new v13(g23Var, 0));
    }

    public static final void e(g23 g23Var) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e) {
            if (!rg6.d(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e;
            }
        } catch (NullPointerException e2) {
            if (!rg6.d(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e2;
            }
        }
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        c23 c23Var = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((d23) c23Var).a(decorView);
        super.addContentView(view, layoutParams);
    }

    public void addMenuProvider(uw7 uw7Var, a37 a37Var) {
        uw7Var.getClass();
        a37Var.getClass();
        wv7 wv7Var = this.menuHostHelper;
        wv7Var.b.add(uw7Var);
        wv7Var.a.run();
        j27 lifecycle = a37Var.getLifecycle();
        HashMap map = wv7Var.c;
        vv7 vv7Var = (vv7) map.remove(uw7Var);
        if (vv7Var != null) {
            vv7Var.a.d(vv7Var.b);
            vv7Var.b = null;
        }
        map.put(uw7Var, new vv7(lifecycle, new w13(1, wv7Var, uw7Var)));
    }

    @Override // defpackage.si8
    public final void addOnConfigurationChangedListener(nd3 nd3Var) {
        nd3Var.getClass();
        this.onConfigurationChangedListeners.add(nd3Var);
    }

    public final void addOnContextAvailableListener(ti8 ti8Var) {
        ti8Var.getClass();
        we3 we3Var = this.contextAwareHelper;
        we3Var.getClass();
        g23 g23Var = we3Var.b;
        if (g23Var != null) {
            ti8Var.a(g23Var);
        }
        we3Var.a.add(ti8Var);
    }

    public final void addOnMultiWindowModeChangedListener(nd3 nd3Var) {
        nd3Var.getClass();
        this.onMultiWindowModeChangedListeners.add(nd3Var);
    }

    public final void addOnNewIntentListener(nd3 nd3Var) {
        nd3Var.getClass();
        this.onNewIntentListeners.add(nd3Var);
    }

    public final void addOnPictureInPictureModeChangedListener(nd3 nd3Var) {
        nd3Var.getClass();
        this.onPictureInPictureModeChangedListeners.add(nd3Var);
    }

    public final void addOnPictureInPictureUiStateChangedListener(nd3 nd3Var) {
        nd3Var.getClass();
        this.onPictureInPictureUiStateChangedListeners.add(nd3Var);
    }

    public final void addOnTrimMemoryListener(nd3 nd3Var) {
        nd3Var.getClass();
        this.onTrimMemoryListeners.add(nd3Var);
    }

    public final void addOnUserLeaveHintListener(Runnable runnable) {
        runnable.getClass();
        this.onUserLeaveHintListeners.add(runnable);
    }

    public final void enterPictureInPictureMode(wz8 wz8Var) {
        throw null;
    }

    @Override // defpackage.gc
    public final dc getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    @Override // defpackage.ul5
    public si3 getDefaultViewModelCreationExtras() {
        l58 l58Var = new l58(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = l58Var.a;
        if (application != null) {
            ri3 ri3Var = jtc.APPLICATION_KEY;
            Application application2 = getApplication();
            ri3Var.getClass();
            linkedHashMap.put(ri3Var, application2);
        }
        linkedHashMap.put(ijf.a, this);
        linkedHashMap.put(ijf.b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(ijf.c, extras);
        }
        return l58Var;
    }

    @Override // defpackage.ul5
    public ktc getDefaultViewModelProviderFactory() {
        return (ktc) this.defaultViewModelProviderFactory$delegate.getValue();
    }

    public la5 getFullyDrawnReporter() {
        return (la5) this.fullyDrawnReporter$delegate.getValue();
    }

    @x24
    public Object getLastCustomNonConfigurationInstance() {
        b23 b23Var = (b23) getLastNonConfigurationInstance();
        if (b23Var != null) {
            return b23Var.a;
        }
        return null;
    }

    @Override // defpackage.f23, defpackage.a37
    public j27 getLifecycle() {
        return super.getLifecycle();
    }

    @Override // defpackage.za8
    public ya8 getNavigationEventDispatcher() {
        return getOnBackPressedDispatcher().b().c;
    }

    @Override // defpackage.ri8
    public final qi8 getOnBackPressedDispatcher() {
        return (qi8) this.onBackPressedDispatcher$delegate.getValue();
    }

    @Override // defpackage.v9a
    public final s9a getSavedStateRegistry() {
        return this.savedStateRegistryController.b;
    }

    @Override // defpackage.ptc
    public otc getViewModelStore() {
        if (getApplication() == null) {
            oq3.j("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        otc otcVar = this._viewModelStore;
        if (otcVar == null) {
            b23 b23Var = (b23) getLastNonConfigurationInstance();
            if (b23Var != null) {
                this._viewModelStore = b23Var.b;
            }
            otcVar = this._viewModelStore;
            if (otcVar == null) {
                otcVar = new otc();
                this._viewModelStore = otcVar;
            }
        }
        otcVar.getClass();
        return otcVar;
    }

    public void initializeViewTreeOwners() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(R.id.report_drawn, this);
        View decorView6 = getWindow().getDecorView();
        decorView6.getClass();
        decorView6.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    @x24
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.activityResultRegistry.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    @x24
    public void onBackPressed() {
        ((p74) this.onBackPressedInput$delegate.getValue()).a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Iterator<nd3> it = this.onConfigurationChangedListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().accept(configuration);
        }
    }

    @Override // defpackage.f23, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.savedStateRegistryController.a(bundle);
        we3 we3Var = this.contextAwareHelper;
        we3Var.getClass();
        we3Var.b = this;
        Iterator it = we3Var.a.iterator();
        while (it.hasNext()) {
            ((ti8) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i = rs9.a;
        ps9.b(this);
        int i2 = this.contentLayoutId;
        if (i2 != 0) {
            setContentView(i2);
        }
        this.hasPictureInPictureSystemFeature = getPackageManager().hasSystemFeature("android.software.picture_in_picture");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        wv7 wv7Var = this.menuHostHelper;
        getMenuInflater();
        Iterator it = wv7Var.b.iterator();
        while (it.hasNext()) {
            ((j85) ((uw7) it.next())).a.j();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.menuHostHelper.a();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator<nd3> it = this.onMultiWindowModeChangedListeners.iterator();
            it.getClass();
            while (it.hasNext()) {
                it.next().accept(new y48(z));
            }
        } catch (Throwable th) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator<nd3> it = this.onNewIntentListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        menu.getClass();
        Iterator it = this.menuHostHelper.b.iterator();
        while (it.hasNext()) {
            ((j85) ((uw7) it.next())).a.p();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator<nd3> it = this.onPictureInPictureModeChangedListeners.iterator();
            it.getClass();
            while (it.hasNext()) {
                it.next().accept(new vz8(z));
            }
        } catch (Throwable th) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        dy6 dy6Var;
        pictureInPictureUiState.getClass();
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        int i = Build.VERSION.SDK_INT;
        int i2 = 5;
        if (i >= 35) {
            pictureInPictureUiState.isStashed();
            pictureInPictureUiState.isTransitioningToPip();
            dy6Var = new dy6(i2);
        } else if (i >= 31) {
            pictureInPictureUiState.isStashed();
            dy6Var = new dy6(i2);
        } else {
            dy6Var = new dy6(i2);
        }
        Iterator<nd3> it = this.onPictureInPictureUiStateChangedListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().accept(dy6Var);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = this.menuHostHelper.b.iterator();
        while (it.hasNext()) {
            ((j85) ((uw7) it.next())).a.s();
        }
        return true;
    }

    @Override // android.app.Activity
    @x24
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.activityResultRegistry.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @x24
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        b23 b23Var;
        Object objOnRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        otc otcVar = this._viewModelStore;
        if (otcVar == null && (b23Var = (b23) getLastNonConfigurationInstance()) != null) {
            otcVar = b23Var.b;
        }
        if (otcVar == null && objOnRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        b23 b23Var2 = new b23();
        b23Var2.a = objOnRetainCustomNonConfigurationInstance;
        b23Var2.b = otcVar;
        return b23Var2;
    }

    @Override // defpackage.f23, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        if (getLifecycle() instanceof c37) {
            j27 lifecycle = getLifecycle();
            lifecycle.getClass();
            ((c37) lifecycle).i(h27.c);
        }
        super.onSaveInstanceState(bundle);
        this.savedStateRegistryController.b(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator<nd3> it = this.onTrimMemoryListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it = this.onUserLeaveHintListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    public Context peekAvailableContext() {
        return this.contextAwareHelper.b;
    }

    public final <I, O> xb registerForActivityResult(final qb qbVar, final dc dcVar, final ob obVar) {
        qbVar.getClass();
        dcVar.getClass();
        obVar.getClass();
        final String str = "activity_rq#" + this.nextLocalRequestCode.getAndIncrement();
        LinkedHashMap linkedHashMap = dcVar.c;
        j27 lifecycle = getLifecycle();
        if (((c37) lifecycle).d.compareTo(h27.d) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            h27 h27Var = ((c37) lifecycle).d;
            sb.append(" is attempting to register while current state is ");
            sb.append(h27Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        dcVar.d(str);
        bc bcVar = (bc) linkedHashMap.get(str);
        if (bcVar == null) {
            bcVar = new bc(lifecycle);
        }
        v27 v27Var = new v27() { // from class: zb
            @Override // defpackage.v27
            public final void onStateChanged(a37 a37Var, g27 g27Var) {
                dc dcVar2 = dcVar;
                LinkedHashMap linkedHashMap2 = dcVar2.e;
                g27 g27Var2 = g27.ON_START;
                String str2 = str;
                if (g27Var2 != g27Var) {
                    if (g27.ON_STOP == g27Var) {
                        linkedHashMap2.remove(str2);
                        return;
                    } else {
                        if (g27.ON_DESTROY == g27Var) {
                            dcVar2.e(str2);
                            return;
                        }
                        return;
                    }
                }
                Bundle bundle = dcVar2.g;
                LinkedHashMap linkedHashMap3 = dcVar2.f;
                qb qbVar2 = qbVar;
                ob obVar2 = obVar;
                linkedHashMap2.put(str2, new ac(qbVar2, obVar2));
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    obVar2.b(obj);
                }
                ActivityResult activityResult = (ActivityResult) gze.e(bundle, str2, ActivityResult.class);
                if (activityResult != null) {
                    bundle.remove(str2);
                    obVar2.b(qbVar2.parseResult(activityResult.a, activityResult.b));
                }
            }
        };
        bcVar.a.a(v27Var);
        bcVar.b.add(v27Var);
        linkedHashMap.put(str, bcVar);
        return new cc(dcVar, str, qbVar, 0);
    }

    public void removeMenuProvider(uw7 uw7Var) {
        uw7Var.getClass();
        this.menuHostHelper.b(uw7Var);
    }

    @Override // defpackage.si8
    public final void removeOnConfigurationChangedListener(nd3 nd3Var) {
        nd3Var.getClass();
        this.onConfigurationChangedListeners.remove(nd3Var);
    }

    public final void removeOnContextAvailableListener(ti8 ti8Var) {
        ti8Var.getClass();
        we3 we3Var = this.contextAwareHelper;
        we3Var.getClass();
        we3Var.a.remove(ti8Var);
    }

    public final void removeOnMultiWindowModeChangedListener(nd3 nd3Var) {
        nd3Var.getClass();
        this.onMultiWindowModeChangedListeners.remove(nd3Var);
    }

    public final void removeOnNewIntentListener(nd3 nd3Var) {
        nd3Var.getClass();
        this.onNewIntentListeners.remove(nd3Var);
    }

    public final void removeOnPictureInPictureModeChangedListener(nd3 nd3Var) {
        nd3Var.getClass();
        this.onPictureInPictureModeChangedListeners.remove(nd3Var);
    }

    public final void removeOnPictureInPictureUiStateChangedListener(nd3 nd3Var) {
        nd3Var.getClass();
        this.onPictureInPictureUiStateChangedListeners.remove(nd3Var);
    }

    public final void removeOnTrimMemoryListener(nd3 nd3Var) {
        nd3Var.getClass();
        this.onTrimMemoryListeners.remove(nd3Var);
    }

    public final void removeOnUserLeaveHintListener(Runnable runnable) {
        runnable.getClass();
        this.onUserLeaveHintListeners.remove(runnable);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (Trace.isEnabled()) {
                dcf.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            la5 fullyDrawnReporter = getFullyDrawnReporter();
            synchronized (fullyDrawnReporter.a) {
                try {
                    fullyDrawnReporter.b = true;
                    ArrayList arrayList = fullyDrawnReporter.c;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((ma5) obj).invoke();
                    }
                    fullyDrawnReporter.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        initializeViewTreeOwners();
        c23 c23Var = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((d23) c23Var).a(decorView);
        super.setContentView(i);
    }

    public final void setPictureInPictureParams(wz8 wz8Var) {
        throw null;
    }

    @Override // android.app.Activity
    @x24
    public void startActivityForResult(Intent intent, int i) {
        intent.getClass();
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    @x24
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    @x24
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    @x24
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        c23 c23Var = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((d23) c23Var).a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        c23 c23Var = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((d23) c23Var).a(decorView);
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    @x24
    public void onMultiWindowModeChanged(boolean z) {
        if (this.dispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<nd3> it = this.onMultiWindowModeChangedListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().accept(new y48(z));
        }
    }

    @Override // android.app.Activity
    @x24
    public void onPictureInPictureModeChanged(boolean z) {
        if (this.dispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<nd3> it = this.onPictureInPictureModeChangedListeners.iterator();
        it.getClass();
        while (it.hasNext()) {
            it.next().accept(new vz8(z));
        }
    }

    public void addMenuProvider(uw7 uw7Var) {
        uw7Var.getClass();
        wv7 wv7Var = this.menuHostHelper;
        wv7Var.b.add(uw7Var);
        wv7Var.a.run();
    }

    public void addMenuProvider(uw7 uw7Var, a37 a37Var, h27 h27Var) {
        uw7Var.getClass();
        a37Var.getClass();
        h27Var.getClass();
        wv7 wv7Var = this.menuHostHelper;
        wv7Var.getClass();
        j27 lifecycle = a37Var.getLifecycle();
        HashMap map = wv7Var.c;
        vv7 vv7Var = (vv7) map.remove(uw7Var);
        if (vv7Var != null) {
            vv7Var.a.d(vv7Var.b);
            vv7Var.b = null;
        }
        map.put(uw7Var, new vv7(lifecycle, new yz0(wv7Var, h27Var, uw7Var, 2)));
    }

    public final <I, O> xb registerForActivityResult(qb qbVar, ob obVar) {
        qbVar.getClass();
        obVar.getClass();
        return registerForActivityResult(qbVar, this.activityResultRegistry, obVar);
    }

    public g23(int i) {
        this();
        this.contentLayoutId = R.layout.autocomplete_activity;
    }
}
