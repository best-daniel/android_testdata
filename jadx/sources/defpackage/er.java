package defpackage;

import android.view.MotionEvent;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class er extends mv6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ wsc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ er(wsc wscVar, int i) {
        super(1);
        this.a = i;
        this.b = wscVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zDispatchTouchEvent;
        int i = this.a;
        iic iicVar = iic.a;
        wsc wscVar = this.b;
        switch (i) {
            case 0:
                mp8 mp8Var = (mp8) obj;
                zk zkVar = mp8Var instanceof zk ? (zk) mp8Var : null;
                if (zkVar != null) {
                    zkVar.getAndroidViewsHandler$ui().removeViewInLayout(wscVar);
                    gfc.c(zkVar.getAndroidViewsHandler$ui().getLayoutNodeToHolder()).remove(zkVar.getAndroidViewsHandler$ui().getHolderToLayoutNode().remove(wscVar));
                    wscVar.setImportantForAccessibility(0);
                }
                wscVar.removeAllViewsInLayout();
                return iicVar;
            case 1:
                wscVar.H1 = (Function1) obj;
                return iicVar;
            default:
                MotionEvent motionEvent = (MotionEvent) obj;
                switch (motionEvent.getActionMasked()) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        zDispatchTouchEvent = wscVar.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        zDispatchTouchEvent = wscVar.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(zDispatchTouchEvent);
        }
    }
}
