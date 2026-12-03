package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gff extends aq0 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gff(int i) {
        super(6);
        this.b = i;
    }

    @Override // defpackage.aq0
    public final Object l(Object obj) {
        switch (this.b) {
            case 0:
                gz7 gz7VarC = gz7.c();
                return new tef(gz7VarC.b(), (f4b) gz7VarC.a(f4b.class), new lef(gz7.c().b(), (def) obj));
            case 1:
                gz7 gz7VarC2 = gz7.c();
                Context contextB = gz7.c().b();
                ArrayList arrayList = new ArrayList();
                oo6 oo6Var = new oo6(24);
                h51 h51Var = h51.e;
                wdc.b(contextB);
                wdc.a().c(h51Var);
                h51.d.contains(new un4("json"));
                arrayList.add(oo6Var);
                return new pmf(gz7VarC2.b(), (f4b) gz7VarC2.a(f4b.class));
            default:
                asf asfVar = (asf) obj;
                gz7 gz7VarC3 = gz7.c();
                return new gsf(gz7VarC3.b(), (f4b) gz7VarC3.a(f4b.class), new csf(gz7.c().b(), asfVar), asfVar.a);
        }
    }
}
