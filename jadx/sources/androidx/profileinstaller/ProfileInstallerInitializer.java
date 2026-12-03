package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import defpackage.j86;
import defpackage.yk6;
import defpackage.zk5;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public class ProfileInstallerInitializer implements j86 {
    @Override // defpackage.j86
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.j86
    public final Object b(Context context) {
        Choreographer.getInstance().postFrameCallback(new zk5(this, context.getApplicationContext()));
        return new yk6();
    }
}
