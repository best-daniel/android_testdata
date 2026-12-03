package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gt0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gt0(jc1 jc1Var, ic1 ic1Var, mt9 mt9Var, int i) {
        this.a = 1;
        this.c = jc1Var;
        this.d = mt9Var;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.d;
        int i2 = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                vt0 vt0Var = ((mt0) obj2).k2;
                pt0 st0Var = vt0Var.b;
                if (st0Var == null) {
                    st0Var = new st0();
                    vt0Var.b = st0Var;
                }
                st0Var.onAuthenticationError(i2, charSequence);
                break;
            case 1:
                ((jc1) obj2).d(ic1.d((mt9) obj), i2);
                break;
            case 2:
                e23 e23Var = (e23) obj2;
                Object obj3 = ((pb) obj).a;
                String str = (String) e23Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    ac acVar = (ac) e23Var.e.get(str);
                    if ((acVar != null ? acVar.a : null) == null) {
                        e23Var.g.remove(str);
                        e23Var.f.put(str, obj3);
                    } else {
                        ob obVar = acVar.a;
                        if (e23Var.d.remove(str)) {
                            obVar.b(obj3);
                        }
                    }
                    break;
                }
                break;
            case 3:
                ((e23) obj2).a(i2, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                break;
            case 4:
                ((eb9) ((r34) obj2).d).f(i2, obj);
                break;
            default:
                r67 r67Var = (r67) obj;
                for (t67 t67Var : (CopyOnWriteArraySet) obj2) {
                    if (!t67Var.d) {
                        if (i2 != -1) {
                            t67Var.b.a(i2);
                        }
                        t67Var.c = true;
                        r67Var.invoke(t67Var.a);
                    }
                }
                break;
        }
    }

    public /* synthetic */ gt0(int i, Object obj, Object obj2, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
