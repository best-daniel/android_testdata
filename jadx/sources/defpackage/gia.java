package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gia {
    public final ma5 a;
    public final ma5 b;
    public final boolean c;

    public gia(boolean z, ma5 ma5Var, ma5 ma5Var2) {
        this.a = ma5Var;
        this.b = ma5Var2;
        this.c = z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScrollAxisRange(value=");
        sb.append(((Number) this.a.invoke()).floatValue());
        sb.append(", maxValue=");
        sb.append(((Number) this.b.invoke()).floatValue());
        sb.append(", reverseScrolling=");
        return oe9.o(sb, this.c, ')');
    }
}
