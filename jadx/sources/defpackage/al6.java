package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import androidx.datastore.core.CorruptionException;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class al6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ bl6 b;

    public /* synthetic */ al6(bl6 bl6Var, int i) {
        this.a = i;
        this.b = bl6Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        bl6 bl6Var = this.b;
        switch (i) {
            case 0:
                CorruptionException corruptionException = (CorruptionException) obj;
                corruptionException.getClass();
                Log.w(yo9.a(bl6.class).g(), "CorruptionException in " + bl6Var.a + " DataStore running in process " + Process.myPid(), corruptionException);
                return new l68(true);
            default:
                Context context = (Context) obj;
                context.getClass();
                String str = bl6Var.a;
                LinkedHashSet linkedHashSet = i4b.a;
                linkedHashSet.getClass();
                jf3 jf3Var = null;
                return kv2.m(new h4b(context, str, j4b.a, new cr9(linkedHashSet, jf3Var, 7), new q93(3, jf3Var, 2)));
        }
    }
}
