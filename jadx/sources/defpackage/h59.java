package defpackage;

import android.view.MotionEvent;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h59 extends mv6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ i59 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h59(i59 i59Var, int i) {
        super(1);
        this.a = i;
        this.b = i59Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        i59 i59Var = this.b;
        switch (i) {
            case 0:
                MotionEvent motionEvent = (MotionEvent) obj;
                er erVar = i59Var.b;
                if (erVar != null) {
                    erVar.invoke(motionEvent);
                    return iicVar;
                }
                rg6.l("onTouchEvent");
                throw null;
            default:
                MotionEvent motionEvent2 = (MotionEvent) obj;
                er erVar2 = i59Var.b;
                if (erVar2 != null) {
                    erVar2.invoke(motionEvent2);
                    return iicVar;
                }
                rg6.l("onTouchEvent");
                throw null;
        }
    }
}
