package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a21 {
    public final /* synthetic */ int a;
    public int b;

    public /* synthetic */ a21(int i, int i2) {
        this.a = i2;
        this.b = i;
    }

    public static String f(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    public void d(int i) {
        this.b = i | this.b;
    }

    public boolean g(int i) {
        return (this.b & i) == i;
    }

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public String toString() {
        switch (this.a) {
            case 2:
                return f(this.b);
            default:
                return super.toString();
        }
    }
}
