package defpackage;

import android.view.KeyEvent;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dr6 extends t08 implements cr6 {
    public Function1 C1;
    public Function1 D1;

    @Override // defpackage.cr6
    public final boolean G(KeyEvent keyEvent) {
        Function1 function1 = this.C1;
        if (function1 != null) {
            return ((Boolean) function1.invoke(new xq6(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // defpackage.cr6
    public final boolean l(KeyEvent keyEvent) {
        Function1 function1 = this.D1;
        if (function1 != null) {
            return ((Boolean) function1.invoke(new xq6(keyEvent))).booleanValue();
        }
        return false;
    }
}
