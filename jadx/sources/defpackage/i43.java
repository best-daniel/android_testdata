package defpackage;

import android.os.CancellationSignal;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i43 extends mv6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CancellationSignal b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i43(CancellationSignal cancellationSignal, int i) {
        super(1);
        this.a = i;
        this.b = cancellationSignal;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        CancellationSignal cancellationSignal = this.b;
        switch (i) {
            case 0:
                if (((Throwable) obj) != null) {
                    cancellationSignal.cancel();
                }
                break;
            case 1:
                cancellationSignal.cancel();
                break;
            case 2:
                cancellationSignal.cancel();
                break;
            default:
                cancellationSignal.cancel();
                break;
        }
        return iicVar;
    }
}
