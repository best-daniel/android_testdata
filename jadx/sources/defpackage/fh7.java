package defpackage;

import android.location.Location;
import com.pickle.client.platform.location.b;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fh7 implements Function1 {
    public final /* synthetic */ ji1 a;
    public final /* synthetic */ boolean b;

    public fh7(ji1 ji1Var, boolean z) {
        this.a = ji1Var;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        xg7 xg7VarB;
        Location location = (Location) obj;
        if (location != null) {
            List list = b.v;
            xg7VarB = m9f.b(location, this.b);
        } else {
            xg7VarB = null;
        }
        this.a.resumeWith(xg7VarB);
        return iic.a;
    }
}
