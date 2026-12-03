package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bfc implements afc {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ zec c;

    public /* synthetic */ bfc(Object obj, zec zecVar, int i) {
        this.a = i;
        this.b = obj;
        this.c = zecVar;
    }

    @Override // defpackage.afc
    public final zec b(v7 v7Var, jfc jfcVar) {
        int i = this.a;
        zec zecVar = this.c;
        Object obj = this.b;
        switch (i) {
            case 0:
                if (jfcVar.a == ((Class) obj)) {
                    return zecVar;
                }
                return null;
            case 1:
                Class<?> cls = jfcVar.a;
                if (((Class) obj).isAssignableFrom(cls)) {
                    return new v40(this, cls);
                }
                return null;
            default:
                if (jfcVar.equals((jfc) obj)) {
                    return zecVar;
                }
                return null;
        }
    }

    public String toString() {
        int i = this.a;
        zec zecVar = this.c;
        Object obj = this.b;
        switch (i) {
            case 0:
                return "Factory[type=" + ((Class) obj).getName() + ",adapter=" + zecVar + "]";
            case 1:
                return "Factory[typeHierarchy=" + ((Class) obj).getName() + ",adapter=" + zecVar + "]";
            default:
                return super.toString();
        }
    }
}
