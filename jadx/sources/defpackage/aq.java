package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class aq implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ fq b;

    public /* synthetic */ aq(fq fqVar, int i) {
        this.a = i;
        this.b = fqVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        fq fqVar = this.b;
        switch (i) {
            case 0:
                ma5 ma5Var = (ma5) obj;
                View view = fqVar.a;
                Handler handler = view.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    ma5Var.invoke();
                } else {
                    Handler handler2 = view.getHandler();
                    if (handler2 != null) {
                        handler2.post(new kk(2, ma5Var));
                    }
                }
                return iicVar;
            case 1:
                ActionMode actionMode = fqVar.h;
                if (actionMode != null) {
                    actionMode.invalidate();
                }
                return iicVar;
            case 2:
                ActionMode actionMode2 = fqVar.h;
                if (actionMode2 != null) {
                    actionMode2.invalidateContentRect();
                }
                return iicVar;
            default:
                fqVar.e.e();
                return new fc(fqVar, 4);
        }
    }
}
