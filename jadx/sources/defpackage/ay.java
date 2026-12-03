package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ay implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ay(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Object item;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                dy dyVar = (dy) obj;
                b bVar = dyVar.S1;
                bVar.setSelection(i);
                if (bVar.getOnItemClickListener() != null) {
                    bVar.performItemClick(view, i, dyVar.P1.getItemId(i));
                }
                dyVar.dismiss();
                break;
            default:
                yq7 yq7Var = (yq7) obj;
                i67 i67Var = yq7Var.e;
                if (i < 0) {
                    item = !i67Var.N1.isShowing() ? null : i67Var.c.getSelectedItem();
                } else {
                    item = yq7Var.getAdapter().getItem(i);
                }
                yq7Var.b(item);
                AdapterView.OnItemClickListener onItemClickListener = yq7Var.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i < 0) {
                        view = !i67Var.N1.isShowing() ? null : i67Var.c.getSelectedView();
                        i = !i67Var.N1.isShowing() ? -1 : i67Var.c.getSelectedItemPosition();
                        j = !i67Var.N1.isShowing() ? Long.MIN_VALUE : i67Var.c.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(i67Var.c, view, i, j);
                }
                i67Var.dismiss();
                break;
        }
    }
}
