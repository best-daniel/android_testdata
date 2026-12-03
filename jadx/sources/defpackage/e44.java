package defpackage;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e44 extends i48 {
    public final /* synthetic */ z75 d;
    public final /* synthetic */ f44 e;

    public e44(f44 f44Var, z75 z75Var) {
        this.e = f44Var;
        this.d = z75Var;
    }

    @Override // defpackage.i48
    public final View f(int i) {
        z75 z75Var = this.d;
        if (z75Var.g()) {
            return z75Var.f(i);
        }
        Dialog dialog = this.e.v2;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @Override // defpackage.i48
    public final boolean g() {
        return this.d.g() || this.e.z2;
    }
}
