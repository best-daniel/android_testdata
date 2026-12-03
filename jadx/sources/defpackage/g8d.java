package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g8d extends e7d implements IInterface {
    public final /* synthetic */ int b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8d(zx4 zx4Var, TaskCompletionSource taskCompletionSource, int i) {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks", 0);
        this.b = i;
        this.c = taskCompletionSource;
    }

    @Override // defpackage.e7d
    public final boolean i(int i, Parcel parcel, Parcel parcel2) {
        TaskCompletionSource taskCompletionSource = this.c;
        int i2 = this.b;
        if (i == 1) {
            Status status = (Status) o7d.a(parcel, Status.CREATOR);
            ModuleAvailabilityResponse moduleAvailabilityResponse = (ModuleAvailabilityResponse) o7d.a(parcel, ModuleAvailabilityResponse.CREATOR);
            o7d.c(parcel);
            switch (i2) {
                case 0:
                    r7f.g(status, moduleAvailabilityResponse, taskCompletionSource);
                    return true;
                default:
                    throw new UnsupportedOperationException();
            }
        }
        if (i == 2) {
            Status status2 = (Status) o7d.a(parcel, Status.CREATOR);
            ModuleInstallResponse moduleInstallResponse = (ModuleInstallResponse) o7d.a(parcel, ModuleInstallResponse.CREATOR);
            o7d.c(parcel);
            switch (i2) {
                case 1:
                    r7f.g(status2, moduleInstallResponse, taskCompletionSource);
                    return true;
                default:
                    throw new UnsupportedOperationException();
            }
        }
        if (i == 3) {
            o7d.c(parcel);
            s16.e();
            return false;
        }
        if (i != 4) {
            return false;
        }
        o7d.c(parcel);
        s16.e();
        return false;
    }
}
