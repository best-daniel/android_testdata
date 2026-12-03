package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import defpackage.b20;
import defpackage.bn4;
import defpackage.g27;
import defpackage.j86;
import defpackage.ma9;
import defpackage.na9;
import defpackage.oq3;
import defpackage.s27;
import defpackage.t27;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements j86 {
    @Override // defpackage.j86
    public final List a() {
        return bn4.a;
    }

    @Override // defpackage.j86
    public final Object b(Context context) {
        context.getClass();
        b20 b20VarG = b20.G(context);
        b20VarG.getClass();
        if (!((HashSet) b20VarG.b).contains(ProcessLifecycleInitializer.class)) {
            oq3.j("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!t27.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new s27());
        }
        na9 na9Var = na9.X;
        na9Var.getClass();
        na9Var.e = new Handler();
        na9Var.f.g(g27.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new ma9(na9Var));
        return na9Var;
    }
}
