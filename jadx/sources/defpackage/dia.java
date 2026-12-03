package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dia implements x25 {
    public final /* synthetic */ gja a;
    public final /* synthetic */ hia b;
    public final /* synthetic */ double c;
    public final /* synthetic */ float d;

    public dia(gja gjaVar, hia hiaVar, double d, float f) {
        this.a = gjaVar;
        this.b = hiaVar;
        this.c = d;
        this.d = f;
    }

    @Override // defpackage.x25
    public final Object emit(Object obj, jf3 jf3Var) {
        int iIntValue = ((Number) obj).intValue();
        gja gjaVar = this.a;
        if (gjaVar.f() != Integer.MAX_VALUE) {
            this.b.b = ((double) (gjaVar.f() - iIntValue)) <= this.c * ((double) this.d);
        }
        return iic.a;
    }
}
