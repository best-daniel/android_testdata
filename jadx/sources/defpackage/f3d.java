package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f3d {
    public pg4 a;
    public d3d b;

    public abstract pg4 a();

    public abstract d3d b();

    public final synchronized pg4 c() {
        pg4 pg4VarA;
        pg4VarA = this.a;
        if (pg4VarA == null) {
            pg4VarA = a();
            this.a = pg4VarA;
        }
        return pg4VarA;
    }

    public final synchronized d3d d() {
        d3d d3dVarB;
        d3dVarB = this.b;
        if (d3dVarB == null) {
            d3dVarB = b();
            this.b = d3dVarB;
        }
        return d3dVarB;
    }
}
