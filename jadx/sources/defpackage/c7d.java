package defpackage;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c7d extends l27 implements DialogInterface.OnCancelListener {
    public volatile boolean a;
    public final AtomicReference b;
    public final q08 c;
    public final yg5 d;
    public final t40 e;
    public final ch5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7d(w27 w27Var, ch5 ch5Var) {
        super(w27Var);
        yg5 yg5Var = yg5.e;
        this.b = new AtomicReference(null);
        this.c = new q08(Looper.getMainLooper(), 1);
        this.d = yg5Var;
        this.e = new t40(0);
        this.f = ch5Var;
        this.mLifecycleFragment.a("ConnectionlessLifecycleHelper", this);
    }

    @Override // defpackage.l27
    public final void onActivityResult(int i, int i2, Intent intent) {
        AtomicReference atomicReference = this.b;
        k8d k8dVar = (k8d) atomicReference.get();
        ch5 ch5Var = this.f;
        if (i != 1) {
            if (i == 2) {
                int iC = this.d.c(getActivity(), zg5.a);
                if (iC == 0) {
                    atomicReference.set(null);
                    q08 q08Var = ch5Var.B1;
                    q08Var.sendMessage(q08Var.obtainMessage(3));
                    return;
                } else {
                    if (k8dVar == null) {
                        return;
                    }
                    if (k8dVar.b.b == 18 && iC == 18) {
                        return;
                    }
                }
            }
        } else if (i2 == -1) {
            atomicReference.set(null);
            q08 q08Var2 = ch5Var.B1;
            q08Var2.sendMessage(q08Var2.obtainMessage(3));
            return;
        } else if (i2 == 0) {
            if (k8dVar != null) {
                ConnectionResult connectionResult = new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, k8dVar.b.toString());
                int i3 = k8dVar.a;
                atomicReference.set(null);
                ch5Var.i(connectionResult, i3);
                return;
            }
            return;
        }
        if (k8dVar != null) {
            ConnectionResult connectionResult2 = k8dVar.b;
            int i4 = k8dVar.a;
            atomicReference.set(null);
            ch5Var.i(connectionResult2, i4);
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ConnectionResult connectionResult = new ConnectionResult(13, null, null);
        AtomicReference atomicReference = this.b;
        k8d k8dVar = (k8d) atomicReference.get();
        int i = k8dVar == null ? -1 : k8dVar.a;
        atomicReference.set(null);
        this.f.i(connectionResult, i);
    }

    @Override // defpackage.l27
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.b.set(bundle.getBoolean("resolving_error", false) ? new k8d(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution"), null), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // defpackage.l27
    public final void onResume() {
        super.onResume();
        if (this.e.isEmpty()) {
            return;
        }
        this.f.f(this);
    }

    @Override // defpackage.l27
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        k8d k8dVar = (k8d) this.b.get();
        if (k8dVar == null) {
            return;
        }
        ConnectionResult connectionResult = k8dVar.b;
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", k8dVar.a);
        bundle.putInt("failed_status", connectionResult.b);
        bundle.putParcelable("failed_resolution", connectionResult.c);
    }

    @Override // defpackage.l27
    public final void onStart() {
        super.onStart();
        this.a = true;
        if (this.e.isEmpty()) {
            return;
        }
        this.f.f(this);
    }

    @Override // defpackage.l27
    public final void onStop() {
        this.a = false;
        ch5 ch5Var = this.f;
        ch5Var.getClass();
        synchronized (ch5.F1) {
            try {
                if (ch5Var.y1 == this) {
                    ch5Var.y1 = null;
                    ch5Var.z1.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
