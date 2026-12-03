package defpackage;

import android.view.ActionMode;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fq implements z1c {
    public final View a;
    public final Function1 b;
    public final ma5 c;
    public final j78 d = new j78();
    public final bcb e = new bcb(new aq(this, 0));
    public final aq f = new aq(this, 1);
    public final aq g = new aq(this, 2);
    public ActionMode h;
    public l1 i;
    public Runnable j;

    public fq(View view, Function1 function1, ma5 ma5Var) {
        this.a = view;
        this.b = function1;
        this.c = ma5Var;
    }

    @Override // defpackage.z1c
    public final Object a(r1c r1cVar, utb utbVar) {
        jf3 jf3Var = null;
        ea eaVar = new ea(this, r1cVar, jf3Var, 4);
        j78 j78Var = this.d;
        j78Var.getClass();
        Object objD = qkf.d(new aw(f78.a, j78Var, eaVar, jf3Var, 12), utbVar);
        return objD == zh3.a ? objD : iic.a;
    }
}
