package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ih implements AdapterView.OnItemClickListener {
    public final /* synthetic */ mh a;
    public final /* synthetic */ jh b;

    public ih(jh jhVar, mh mhVar) {
        this.b = jhVar;
        this.a = mhVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        jh jhVar = this.b;
        DialogInterface.OnClickListener onClickListener = jhVar.o;
        mh mhVar = this.a;
        onClickListener.onClick(mhVar.b, i);
        if (jhVar.q) {
            return;
        }
        mhVar.b.dismiss();
    }
}
