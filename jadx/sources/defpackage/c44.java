package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import com.google.android.libraries.places.widget.internal.autocomplete.ui.BaseAutocompleteImplFragment;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c44 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Fragment b;

    public /* synthetic */ c44(int i, Fragment fragment) {
        this.a = i;
        this.b = fragment;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.a;
        Fragment fragment = this.b;
        switch (i) {
            case 0:
                f44 f44Var = (f44) fragment;
                Dialog dialog = f44Var.v2;
                if (dialog != null) {
                    f44Var.onDismiss(dialog);
                }
                break;
            default:
                ((BaseAutocompleteImplFragment) fragment).y2 = false;
                break;
        }
    }
}
