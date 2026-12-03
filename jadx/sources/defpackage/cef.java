package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.a;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cef extends a {
    @Override // com.google.android.gms.common.internal.a
    public final /* bridge */ /* synthetic */ IInterface a(IBinder iBinder) {
        iBinder.getClass();
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        return iInterfaceQueryLocalInterface instanceof qre ? (qre) iInterfaceQueryLocalInterface : new qre(iBinder);
    }

    @Override // com.google.android.gms.common.internal.a
    public final Feature[] d() {
        return bqf.c;
    }

    @Override // com.google.android.gms.common.internal.a
    public final int f() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String i() {
        return "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String j() {
        return "com.google.android.gms.recaptchabase.service.START";
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean k() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean p() {
        return false;
    }
}
