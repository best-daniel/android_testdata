package defpackage;

import android.content.Context;
import androidx.fragment.app.j;
import com.bumptech.glide.a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gr9 {
    public final HashMap a;

    public gr9(Set set) {
        this.a = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            fr9 fr9Var = (fr9) it.next();
            HashMap map = this.a;
            fr9Var.getClass();
            map.put(yl3.class, fr9Var.a);
        }
    }

    public jt9 a(Context context, a aVar, j27 j27Var, j jVar, boolean z) {
        imc.e();
        imc.e();
        HashMap map = this.a;
        jt9 jt9Var = (jt9) map.get(j27Var);
        if (jt9Var != null) {
            return jt9Var;
        }
        x27 x27Var = new x27(j27Var);
        jt9 jt9Var2 = new jt9(aVar, x27Var, new yk6(), context);
        map.put(j27Var, jt9Var2);
        x27Var.c(new e37(this, j27Var));
        if (z) {
            jt9Var2.k();
        }
        return jt9Var2;
    }

    public gr9(vm6 vm6Var) {
        this.a = new HashMap();
    }

    public gr9(int i) {
        switch (i) {
            case 3:
                this.a = new HashMap();
                break;
            default:
                this.a = new HashMap();
                break;
        }
    }
}
