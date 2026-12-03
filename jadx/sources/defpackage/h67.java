package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h67 implements View.OnTouchListener {
    public final /* synthetic */ i67 a;

    public h67(i67 i67Var) {
        this.a = i67Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        i67 i67Var = this.a;
        e67 e67Var = i67Var.F1;
        Handler handler = i67Var.J1;
        px pxVar = i67Var.N1;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (action == 0 && pxVar != null && pxVar.isShowing() && x >= 0 && x < pxVar.getWidth() && y >= 0 && y < pxVar.getHeight()) {
            handler.postDelayed(e67Var, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        handler.removeCallbacks(e67Var);
        return false;
    }
}
