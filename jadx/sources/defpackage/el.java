package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class el extends mv6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ fl b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ el(fl flVar, int i) {
        super(1);
        this.a = i;
        this.b = flVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        fl flVar = this.b;
        switch (i) {
            case 0:
                View view = flVar.d;
                return Boolean.valueOf(view.getParent().requestSendAccessibilityEvent(view, (AccessibilityEvent) obj));
            default:
                cja cjaVar = (cja) obj;
                if (cjaVar.b.contains(cjaVar)) {
                    pp8 snapshotObserver = flVar.d.getSnapshotObserver();
                    snapshotObserver.a.d(cjaVar, flVar.a2, new rk(2, cjaVar, flVar));
                }
                return iic.a;
        }
    }
}
