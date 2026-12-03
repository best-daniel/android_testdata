package defpackage;

import android.content.Context;
import androidx.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dt7 implements ft7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ b c;

    public /* synthetic */ dt7(Context context, b bVar, int i) {
        this.a = i;
        this.b = context;
        this.c = bVar;
    }

    @Override // defpackage.ft7
    public final int a(Object obj) {
        int i = this.a;
        b bVar = this.c;
        Context context = this.b;
        at7 at7Var = (at7) obj;
        switch (i) {
            case 0:
                String str = at7Var.b;
                return ((str.equals(bVar.p) || str.equals(gt7.c(bVar))) && at7Var.c(context, bVar, false) && at7Var.d(bVar)) ? 1 : 0;
            default:
                return at7Var.e(context, bVar) ? 1 : 0;
        }
    }
}
