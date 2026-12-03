package defpackage;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ag8 {
    public final CharSequence a;
    public final long b;
    public final wx8 c;
    public final Bundle d = new Bundle();

    public ag8(String str, long j, wx8 wx8Var) {
        this.a = str;
        this.b = j;
        this.c = wx8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ag8 ag8Var = (ag8) arrayList.get(i);
            wx8 wx8Var = ag8Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = ag8Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", ag8Var.b);
            bundle.putCharSequence("sender", wx8Var.a);
            bundle.putParcelable("sender_person", zf8.a(dpf.c(wx8Var)));
            bundle.putBundle("extras", ag8Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }
}
