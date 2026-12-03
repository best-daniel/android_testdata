package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class h1a implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ cy2 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long d;

    public h1a(gha ghaVar, cy2 cy2Var, long j) {
        this.a = 2;
        this.c = ghaVar;
        this.b = cy2Var;
        this.d = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ega egaVar;
        ega egaVar2;
        ega egaVar3;
        int i = this.a;
        long j = this.d;
        cy2 cy2Var = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                fha fhaVar = (fha) obj;
                return new qv2(i1a.D(cy2Var, (fhaVar == null || (egaVar = fhaVar.b) == null) ? ((c5b) obj2).b : egaVar.a(), j));
            case 1:
                fha fhaVar2 = (fha) obj;
                return new qv2(i1a.D(cy2Var, (fhaVar2 == null || (egaVar2 = fhaVar2.b) == null) ? ((c5b) obj2).b : egaVar2.a(), j));
            default:
                fha fhaVar3 = (fha) obj;
                return new qv2(i1a.D(cy2Var, (fhaVar3 == null || (egaVar3 = fhaVar3.b) == null) ? ((gha) obj2).a.b.a() : egaVar3.a(), j));
        }
    }

    public /* synthetic */ h1a(cy2 cy2Var, c5b c5bVar, long j, int i) {
        this.a = i;
        this.b = cy2Var;
        this.c = c5bVar;
        this.d = j;
    }
}
