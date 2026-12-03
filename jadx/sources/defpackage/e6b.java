package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.a;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e6b extends a {
    public final x23 A;
    public final Bundle B;
    public final Integer C;
    public final boolean z;

    public e6b(Context context, Looper looper, x23 x23Var, Bundle bundle, ah5 ah5Var, bh5 bh5Var) {
        super(context, looper, 44, x23Var, ah5Var, bh5Var);
        this.z = true;
        this.A = x23Var;
        this.B = bundle;
        this.C = (Integer) x23Var.g;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof z7d ? (z7d) iInterfaceQueryLocalInterface : new z7d(iBinder, "com.google.android.gms.signin.internal.ISignInService", 1);
    }

    @Override // com.google.android.gms.common.internal.a
    public final Bundle e() {
        x23 x23Var = this.A;
        boolean zEquals = this.c.getPackageName().equals((String) x23Var.d);
        Bundle bundle = this.B;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) x23Var.d);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.a
    public final int f() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String i() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String j() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean o() {
        return this.z;
    }
}
