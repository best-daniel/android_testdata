package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.recaptchabase.ExecuteResult;
import com.google.android.gms.recaptchabase.InitResult;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d5f extends e7d {
    public final /* synthetic */ int b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d5f(int i, TaskCompletionSource taskCompletionSource) {
        super(9);
        this.b = i;
        this.c = taskCompletionSource;
    }

    @Override // defpackage.e7d
    public final void m(Status status, ExecuteResult executeResult) {
        switch (this.b) {
            case 0:
                status.getClass();
                r7f.f(status, executeResult, this.c);
                break;
        }
    }

    @Override // defpackage.e7d
    public final void n(Status status, InitResult initResult) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                r7f.f(status, initResult, this.c);
                break;
        }
    }

    private final void o(Status status, ExecuteResult executeResult) {
    }

    private final void p(Status status, InitResult initResult) {
    }
}
