package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioDeviceInfo;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dx extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dx(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((a5) obj).B();
                break;
            case 1:
                id0 id0Var = (id0) obj;
                if (!isInitialStickyBroadcast()) {
                    id0Var.h(fd0.b(context, intent, (ad0) id0Var.k, (AudioDeviceInfo) id0Var.j, id0Var.f()));
                }
                break;
            case 2:
                context.getClass();
                intent.getClass();
                ji0 ji0Var = (ji0) obj;
                Boolean bool = (Boolean) ji0Var.i;
                if (bool != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    if (!ji0Var.h()) {
                        ((Function1) ji0Var.d).invoke(2);
                    } else {
                        ji0Var.f(zBooleanValue);
                    }
                }
                break;
            case 3:
                ((Executor) ((yd8) obj).c).execute(new dn7(11, this, context));
                break;
            default:
                context.getClass();
                intent.getClass();
                i46 i46Var = (i46) obj;
                clb clbVar = (clb) i46Var.b;
                Boolean boolValueOf = Boolean.valueOf(i46Var.i());
                clbVar.getClass();
                clbVar.k(null, boolValueOf);
                break;
        }
    }
}
