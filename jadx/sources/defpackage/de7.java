package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class de7 extends etc {
    public static final p85 c = new p85(1);
    public final qhb a = new qhb(0);
    public boolean b = false;

    @Override // defpackage.etc
    public final void onCleared() {
        super.onCleared();
        qhb qhbVar = this.a;
        int iG = qhbVar.g();
        for (int i = 0; i < iG; i++) {
            be7 be7Var = (be7) qhbVar.h(i);
            v8d v8dVar = be7Var.l;
            v8dVar.c();
            v8dVar.c = true;
            ce7 ce7Var = be7Var.n;
            if (ce7Var != null) {
                be7Var.i(ce7Var);
            }
            be7 be7Var2 = v8dVar.a;
            if (be7Var2 == null) {
                oq3.j("No listener register");
                return;
            }
            if (be7Var2 != be7Var) {
                oq3.n("Attempting to unregister the wrong listener");
                return;
            }
            v8dVar.a = null;
            if (ce7Var != null) {
                boolean z = ce7Var.b;
            }
            v8dVar.d = true;
            v8dVar.b = false;
            v8dVar.c = false;
            v8dVar.e = false;
        }
        int i2 = qhbVar.d;
        Object[] objArr = qhbVar.c;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        qhbVar.d = 0;
        qhbVar.a = false;
    }
}
