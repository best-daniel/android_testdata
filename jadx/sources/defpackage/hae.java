package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hae extends kde {
    public boolean b;
    public final f7e c;
    public final p8e d;
    public final e2e[] e;

    public hae(f7e f7eVar, p8e p8eVar, e2e[] e2eVarArr) {
        crf.c("error must not be OK", !f7eVar.g());
        this.c = f7eVar;
        this.d = p8eVar;
        this.e = e2eVarArr;
    }

    @Override // defpackage.kde, defpackage.o8e
    public final void d(q8e q8eVar) {
        crf.o("already started", !this.b);
        this.b = true;
        int i = 0;
        while (true) {
            e2e[] e2eVarArr = this.e;
            if (i >= e2eVarArr.length) {
                q8eVar.d(this.c, this.d, new y5e());
                return;
            } else {
                e2e e2eVar = e2eVarArr[i];
                i++;
            }
        }
    }

    @Override // defpackage.kde, defpackage.o8e
    public final void j(ebe ebeVar) {
        ebeVar.a(this.c, "error");
        ebeVar.a(this.d, "progress");
    }
}
