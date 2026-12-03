package defpackage;

import android.R;
import android.content.res.TypedArray;
import android.os.Message;
import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c9 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c9(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        int i = this.a;
        Message messageObtain = null;
        messageObtain = null;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ya) obj).a();
                break;
            case 1:
                mh mhVar = (mh) obj;
                if (view == mhVar.i && (message3 = mhVar.k) != null) {
                    messageObtain = Message.obtain(message3);
                } else if (view == mhVar.l && (message2 = mhVar.n) != null) {
                    messageObtain = Message.obtain(message2);
                } else if (view == mhVar.o && (message = mhVar.q) != null) {
                    messageObtain = Message.obtain(message);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                mhVar.E.obtainMessage(1, mhVar.b).sendToTarget();
                break;
            case 2:
                tx0 tx0Var = (tx0) obj;
                if (tx0Var.y1 && tx0Var.isShowing()) {
                    if (!tx0Var.A1) {
                        TypedArray typedArrayObtainStyledAttributes = tx0Var.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                        tx0Var.z1 = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                        tx0Var.A1 = true;
                    }
                    if (tx0Var.z1) {
                        tx0Var.cancel();
                    }
                    break;
                }
                break;
            case 3:
                j9c j9cVar = ((Toolbar) obj).c2;
                zv7 zv7Var = j9cVar != null ? j9cVar.b : null;
                if (zv7Var != null) {
                    zv7Var.collapseActionView();
                }
                break;
            case 4:
                ((kpf) obj).dismiss();
                break;
            default:
                ((ppf) obj).dismiss();
                break;
        }
    }
}
