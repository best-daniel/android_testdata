package defpackage;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class csb extends f44 {
    public Dialog A2;
    public DialogInterface.OnCancelListener B2;
    public AlertDialog C2;

    @Override // defpackage.f44
    public final Dialog S(Bundle bundle) {
        Dialog dialog = this.A2;
        if (dialog != null) {
            return dialog;
        }
        this.r2 = false;
        AlertDialog alertDialog = this.C2;
        if (alertDialog != null) {
            return alertDialog;
        }
        Context contextI = i();
        brf.h(contextI);
        AlertDialog alertDialogCreate = new AlertDialog.Builder(contextI).create();
        this.C2 = alertDialogCreate;
        return alertDialogCreate;
    }

    @Override // defpackage.f44, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.B2;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
