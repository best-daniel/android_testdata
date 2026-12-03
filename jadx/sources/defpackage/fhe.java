package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fhe extends u7e {
    public static final z11 o = new z11();
    public final z71 h;
    public final String i;
    public final ige j;
    public final String k;
    public final ehe l;
    public final lpc m;
    public final r1e n;

    public fhe(z71 z71Var, y5e y5eVar, uge ugeVar, khe kheVar, tqf tqfVar, Object obj, int i, int i2, String str, String str2, ige igeVar, nge ngeVar, u1e u1eVar) {
        super(new whe(), igeVar, ngeVar, y5eVar, u1eVar);
        this.m = new lpc(this, 9);
        this.j = igeVar;
        this.h = z71Var;
        this.k = str;
        this.i = str2;
        this.n = kheVar.t;
        Object obj2 = z71Var.c;
        this.l = new ehe(this, i, igeVar, obj, ugeVar, tqfVar, kheVar, i2);
    }

    @Override // defpackage.w7e
    public final /* synthetic */ ehe m() {
        return this.l;
    }
}
