package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.j;
import com.pickle.client.R;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class f44 extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler k2;
    public boolean t2;
    public Dialog v2;
    public boolean w2;
    public boolean x2;
    public boolean y2;
    public final i6 l2 = new i6(this, 7);
    public final b44 m2 = new b44(this);
    public final c44 n2 = new c44(0, this);
    public int o2 = 0;
    public int p2 = 0;
    public boolean q2 = true;
    public boolean r2 = true;
    public int s2 = -1;
    public final d44 u2 = new d44(0, this);
    public boolean z2 = false;

    @Override // androidx.fragment.app.Fragment
    public final LayoutInflater A(Bundle bundle) {
        LayoutInflater layoutInflaterA = super.A(bundle);
        boolean z = this.r2;
        if (z && !this.t2) {
            if (z && !this.z2) {
                try {
                    this.t2 = true;
                    Dialog dialogS = S(bundle);
                    this.v2 = dialogS;
                    if (this.r2) {
                        T(dialogS, this.o2);
                        Context contextI = i();
                        if (contextI instanceof Activity) {
                            this.v2.setOwnerActivity((Activity) contextI);
                        }
                        this.v2.setCancelable(this.q2);
                        this.v2.setOnCancelListener(this.m2);
                        this.v2.setOnDismissListener(this.n2);
                        this.z2 = true;
                    } else {
                        this.v2 = null;
                    }
                    this.t2 = false;
                } catch (Throwable th) {
                    this.t2 = false;
                    throw th;
                }
            }
            if (j.I(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.v2;
            if (dialog != null) {
                return layoutInflaterA.cloneInContext(dialog.getContext());
            }
        } else if (j.I(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.r2) {
                Log.d("FragmentManager", "mShowsDialog = false: ".concat(str));
                return layoutInflaterA;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: ".concat(str));
        }
        return layoutInflaterA;
    }

    @Override // androidx.fragment.app.Fragment
    public final void D(Bundle bundle) {
        Dialog dialog = this.v2;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.o2;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.p2;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.q2;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.r2;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.s2;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void E() {
        this.R1 = true;
        Dialog dialog = this.v2;
        if (dialog != null) {
            this.w2 = false;
            dialog.show();
            View decorView = this.v2.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void F() {
        this.R1 = true;
        Dialog dialog = this.v2;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void H(Bundle bundle) {
        Bundle bundle2;
        this.R1 = true;
        if (this.v2 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.v2.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.Fragment
    public final void I(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.I(layoutInflater, viewGroup, bundle);
        if (this.T1 != null || this.v2 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.v2.onRestoreInstanceState(bundle2);
    }

    public final void R(boolean z, boolean z2) {
        if (this.x2) {
            return;
        }
        this.x2 = true;
        this.y2 = false;
        Dialog dialog = this.v2;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.v2.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.k2.getLooper()) {
                    onDismiss(this.v2);
                } else {
                    this.k2.post(this.l2);
                }
            }
        }
        this.w2 = true;
        if (this.s2 >= 0) {
            j jVarK = k();
            int i = this.s2;
            if (i < 0) {
                oq3.n(oe9.j(i, "Bad id: "));
                return;
            } else {
                jVarK.w(new n85(jVarK, i), z);
                this.s2 = -1;
                return;
            }
        }
        mo0 mo0Var = new mo0(k());
        mo0Var.p = true;
        mo0Var.h(this);
        if (z) {
            mo0Var.d(true);
        } else {
            mo0Var.d(false);
        }
    }

    public Dialog S(Bundle bundle) {
        if (j.I(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new m23(L(), this.p2);
    }

    public void T(Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    @Override // androidx.fragment.app.Fragment
    public final i48 d() {
        return new e44(this, new z75(this));
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.w2) {
            return;
        }
        if (j.I(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        R(true, true);
    }

    @Override // androidx.fragment.app.Fragment
    public final void s() {
        this.R1 = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void u(Context context) {
        super.u(context);
        this.d2.f(this.u2);
        if (this.y2) {
            return;
        }
        this.x2 = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void v(Bundle bundle) {
        super.v(bundle);
        this.k2 = new Handler();
        this.r2 = this.K1 == 0;
        if (bundle != null) {
            this.o2 = bundle.getInt("android:style", 0);
            this.p2 = bundle.getInt("android:theme", 0);
            this.q2 = bundle.getBoolean("android:cancelable", true);
            this.r2 = bundle.getBoolean("android:showsDialog", this.r2);
            this.s2 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void y() {
        this.R1 = true;
        Dialog dialog = this.v2;
        if (dialog != null) {
            this.w2 = true;
            dialog.setOnDismissListener(null);
            this.v2.dismiss();
            if (!this.x2) {
                onDismiss(this.v2);
            }
            this.v2 = null;
            this.z2 = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void z() {
        this.R1 = true;
        if (!this.y2 && !this.x2) {
            this.x2 = true;
        }
        this.d2.i(this.u2);
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
