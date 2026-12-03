package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b44 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ f44 a;

    public b44(f44 f44Var) {
        this.a = f44Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        f44 f44Var = this.a;
        Dialog dialog = f44Var.v2;
        if (dialog != null) {
            f44Var.onCancel(dialog);
        }
    }
}
