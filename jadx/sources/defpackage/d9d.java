package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.internal.a;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d9d extends BasePendingResult {
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9d(i7d i7dVar, int i) {
        super(i7dVar);
        this.k = i;
        brf.i(i7dVar, "GoogleApiClient must not be null");
        brf.i(fg0.a, "Api must not be null");
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ jv9 b(Status status) {
        int i = this.k;
        return status;
    }

    public final void f(a aVar) {
        switch (this.k) {
            case 0:
                y8d y8dVar = (y8d) aVar;
                i9d i9dVar = (i9d) y8dVar.h();
                b9d b9dVar = new b9d(this, 0);
                GoogleSignInOptions googleSignInOptions = y8dVar.z;
                Parcel parcelE = i9dVar.e();
                int i = w8d.a;
                parcelE.writeStrongBinder(b9dVar);
                w8d.c(parcelE, googleSignInOptions);
                i9dVar.f(parcelE, 102);
                break;
            default:
                y8d y8dVar2 = (y8d) aVar;
                i9d i9dVar2 = (i9d) y8dVar2.h();
                b9d b9dVar2 = new b9d(this, 1);
                GoogleSignInOptions googleSignInOptions2 = y8dVar2.z;
                Parcel parcelE2 = i9dVar2.e();
                int i2 = w8d.a;
                parcelE2.writeStrongBinder(b9dVar2);
                w8d.c(parcelE2, googleSignInOptions2);
                i9dVar2.f(parcelE2, 103);
                break;
        }
    }

    public final void g(Status status) {
        brf.a("Failed result must not be success", !status.a());
        e(b(status));
    }
}
