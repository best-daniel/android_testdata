package defpackage;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ata {
    public static final ksa a = uue.Z;

    public static final boolean a(t49 t49Var) {
        MotionEvent motionEventA;
        List list = t49Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((b59) list.get(i)).i != 2) {
                MotionEvent motionEventA2 = t49Var.a();
                if ((motionEventA2 == null || !motionEventA2.isFromSource(8194)) && ((motionEventA = t49Var.a()) == null || !motionEventA.isFromSource(1048584))) {
                    return false;
                }
            }
        }
        return true;
    }
}
