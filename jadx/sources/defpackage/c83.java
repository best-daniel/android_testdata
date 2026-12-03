package defpackage;

import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c83 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ gp3 b;

    public /* synthetic */ c83(gp3 gp3Var, int i) {
        this.a = i;
        this.b = gp3Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        gp3 gp3Var = this.b;
        b bVar = (b) obj;
        switch (i) {
            case 0:
                bVar.getClass();
                break;
            case 1:
                bVar.getClass();
                break;
            default:
                bVar.getClass();
                break;
        }
        return gp3Var.a(bVar);
    }
}
