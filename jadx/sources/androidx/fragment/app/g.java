package androidx.fragment.app;

import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.result.IntentSenderRequest;
import defpackage.ae7;
import defpackage.c37;
import defpackage.e85;
import defpackage.ee7;
import defpackage.g23;
import defpackage.g27;
import defpackage.h27;
import defpackage.nd3;
import defpackage.o85;
import defpackage.oq3;
import defpackage.px3;
import defpackage.r9a;
import defpackage.ti8;
import defpackage.y3b;
import defpackage.z85;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g extends g23 {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final c37 mFragmentLifecycleRegistry;
    final e85 mFragments;
    boolean mResumed;
    boolean mStopped;

    public g(int i) {
        super(0);
        this.mFragments = new e85(new f(this));
        this.mFragmentLifecycleRegistry = new c37(this, true);
        this.mStopped = true;
        f();
    }

    public static boolean g(j jVar) {
        boolean zG = false;
        for (Fragment fragment : jVar.c.x()) {
            if (fragment != null) {
                f fVar = fragment.G1;
                if ((fVar == null ? null : fVar.X) != null) {
                    zG |= g(fragment.h());
                }
                z85 z85Var = fragment.c2;
                h27 h27Var = h27.d;
                h27 h27Var2 = h27.c;
                if (z85Var != null) {
                    z85Var.b();
                    if (z85Var.d.d.compareTo(h27Var) >= 0) {
                        fragment.c2.d.i(h27Var2);
                        zG = true;
                    }
                }
                if (fragment.b2.d.compareTo(h27Var) >= 0) {
                    fragment.b2.i(h27Var2);
                    zG = true;
                }
            }
        }
        return zG;
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.a.g.f.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                new ee7(this, getViewModelStore()).a(str2, printWriter);
            }
            this.mFragments.a.g.v(str, fileDescriptor, printWriter, strArr);
        }
    }

    public final void f() {
        getSavedStateRegistry().c(LIFECYCLE_TAG, new r9a() { // from class: androidx.fragment.app.c
            @Override // defpackage.r9a
            public final Bundle a() {
                g gVar = this.a;
                gVar.markFragmentsCreated();
                gVar.mFragmentLifecycleRegistry.g(g27.ON_STOP);
                return new Bundle();
            }
        });
        final int i = 0;
        addOnConfigurationChangedListener(new nd3(this) { // from class: androidx.fragment.app.d
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // defpackage.nd3
            public final void accept(Object obj) {
                int i2 = i;
                g gVar = this.b;
                switch (i2) {
                    case 0:
                        gVar.mFragments.a();
                        break;
                    default:
                        gVar.mFragments.a();
                        break;
                }
            }
        });
        final int i2 = 1;
        addOnNewIntentListener(new nd3(this) { // from class: androidx.fragment.app.d
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // defpackage.nd3
            public final void accept(Object obj) {
                int i3 = i2;
                g gVar = this.b;
                switch (i3) {
                    case 0:
                        gVar.mFragments.a();
                        break;
                    default:
                        gVar.mFragments.a();
                        break;
                }
            }
        });
        addOnContextAvailableListener(new ti8() { // from class: androidx.fragment.app.e
            @Override // defpackage.ti8
            public final void a(g23 g23Var) {
                f fVar = this.a.mFragments.a;
                fVar.g.b(fVar, fVar, null);
            }
        });
    }

    public j getSupportFragmentManager() {
        return this.mFragments.a.g;
    }

    @Deprecated
    public ae7 getSupportLoaderManager() {
        return new ee7(this, getViewModelStore());
    }

    public void markFragmentsCreated() {
        while (g(getSupportFragmentManager())) {
        }
    }

    @Override // defpackage.g23, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.mFragments.a();
        super.onActivityResult(i, i2, intent);
    }

    @Override // defpackage.g23, defpackage.f23, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.g(g27.ON_CREATE);
        o85 o85Var = this.mFragments.a.g;
        o85Var.G = false;
        o85Var.H = false;
        o85Var.N.f = false;
        o85Var.t(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.a.g.k();
        this.mFragmentLifecycleRegistry.g(g27.ON_DESTROY);
    }

    @Override // defpackage.g23, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return this.mFragments.a.g.i();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.a.g.t(5);
        this.mFragmentLifecycleRegistry.g(g27.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // defpackage.g23, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.mFragments.a();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.a();
        super.onResume();
        this.mResumed = true;
        this.mFragments.a.g.y(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.g(g27.ON_RESUME);
        o85 o85Var = this.mFragments.a.g;
        o85Var.G = false;
        o85Var.H = false;
        o85Var.N.f = false;
        o85Var.t(7);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.a();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            o85 o85Var = this.mFragments.a.g;
            o85Var.G = false;
            o85Var.H = false;
            o85Var.N.f = false;
            o85Var.t(4);
        }
        this.mFragments.a.g.y(true);
        this.mFragmentLifecycleRegistry.g(g27.ON_START);
        o85 o85Var2 = this.mFragments.a.g;
        o85Var2.G = false;
        o85Var2.H = false;
        o85Var2.N.f = false;
        o85Var2.t(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        o85 o85Var = this.mFragments.a.g;
        o85Var.H = true;
        o85Var.N.f = true;
        o85Var.t(4);
        this.mFragmentLifecycleRegistry.g(g27.ON_STOP);
    }

    public void setEnterSharedElementCallback(y3b y3bVar) {
        setEnterSharedElementCallback((SharedElementCallback) null);
    }

    public void setExitSharedElementCallback(y3b y3bVar) {
        setExitSharedElementCallback((SharedElementCallback) null);
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i, Bundle bundle) {
        if (i == -1) {
            startActivityForResult(intent, -1, bundle);
        } else {
            fragment.Q(intent, i, bundle);
        }
    }

    @Deprecated
    public void startIntentSenderFromFragment(Fragment fragment, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        Intent intent2;
        if (i == -1) {
            startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
            return;
        }
        if (fragment.G1 == null) {
            oq3.j(px3.i("Fragment ", fragment, " not attached to Activity"));
            return;
        }
        if (j.I(2)) {
            Log.v("FragmentManager", "Fragment " + fragment + " received the following in startIntentSenderForResult() requestCode: " + i + " IntentSender: " + intentSender + " fillInIntent: " + intent + " options: " + bundle);
        }
        j jVarK = fragment.k();
        if (jVarK.C == null) {
            f fVar = jVarK.u;
            if (i == -1) {
                fVar.d.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
                return;
            } else {
                fVar.getClass();
                oq3.j("Starting intent sender with a requestCode requires a FragmentActivity host");
                return;
            }
        }
        if (bundle != null) {
            if (intent == null) {
                intent2 = new Intent();
                intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            } else {
                intent2 = intent;
            }
            if (j.I(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent2 + " for fragment " + fragment);
            }
            intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        } else {
            intent2 = intent;
        }
        intentSender.getClass();
        IntentSenderRequest intentSenderRequest = new IntentSenderRequest(intentSender, intent2, i2, i3);
        jVarK.E.addLast(new FragmentManager$LaunchedFragmentInfo(fragment.e, i));
        if (j.I(2)) {
            Log.v("FragmentManager", "Fragment " + fragment + "is launching an IntentSender for result ");
        }
        jVarK.C.a(intentSenderRequest, null);
    }

    public void supportFinishAfterTransition() {
        finishAfterTransition();
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateMenu();
    }

    public void supportPostponeEnterTransition() {
        postponeEnterTransition();
    }

    public void supportStartPostponedEnterTransition() {
        startPostponedEnterTransition();
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i) {
        startActivityFromFragment(fragment, intent, i, (Bundle) null);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i) {
    }

    public g() {
        this.mFragments = new e85(new f(this));
        this.mFragmentLifecycleRegistry = new c37(this, true);
        this.mStopped = true;
        f();
    }
}
