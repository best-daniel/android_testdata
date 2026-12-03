package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class csf implements bsf {
    public final ArrayList a;

    public csf(Context context, asf asfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.add(new ksf(context, asfVar));
    }

    @Override // defpackage.bsf
    public final void a(jn jnVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bsf) obj).a(jnVar);
        }
    }
}
