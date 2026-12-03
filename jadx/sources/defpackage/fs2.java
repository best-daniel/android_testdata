package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fs2 extends vbf {
    public final /* synthetic */ int E;
    public final /* synthetic */ Class F;
    public final /* synthetic */ Executable G;

    public /* synthetic */ fs2(Executable executable, Class cls, int i) {
        this.E = i;
        this.G = executable;
        this.F = cls;
    }

    @Override // defpackage.vbf
    public final Object f() {
        int i = this.E;
        Executable executable = this.G;
        switch (i) {
            case 0:
                return ((Constructor) executable).newInstance(null);
            default:
                return ((Method) executable).invoke(null, this.F, Object.class);
        }
    }

    public final String toString() {
        int i = this.E;
        Class cls = this.F;
        switch (i) {
            case 0:
                break;
        }
        return cls.getName();
    }
}
