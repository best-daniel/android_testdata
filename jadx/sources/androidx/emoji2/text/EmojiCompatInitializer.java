package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import defpackage.a37;
import defpackage.b20;
import defpackage.fl4;
import defpackage.gl4;
import defpackage.h65;
import defpackage.j27;
import defpackage.j86;
import defpackage.nh5;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements j86 {
    @Override // defpackage.j86
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.j86
    public final Object b(Context context) {
        Object objW;
        h65 h65Var = new h65(new nh5(context, 3));
        h65Var.a = 1;
        if (fl4.j == null) {
            synchronized (fl4.i) {
                try {
                    if (fl4.j == null) {
                        fl4.j = new fl4(h65Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        b20 b20VarG = b20.G(context);
        b20VarG.getClass();
        synchronized (b20.e) {
            try {
                objW = ((HashMap) b20VarG.a).get(ProcessLifecycleInitializer.class);
                if (objW == null) {
                    objW = b20VarG.w(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        j27 lifecycle = ((a37) objW).getLifecycle();
        lifecycle.a(new gl4(this, lifecycle));
        return Boolean.TRUE;
    }
}
