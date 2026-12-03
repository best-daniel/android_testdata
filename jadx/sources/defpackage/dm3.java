package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dm3 extends fm3 {
    public static final dm3 c = new dm3("", 0);
    public static final dm3 d = new dm3("", 1);
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dm3(Comparable comparable, int i) {
        super(comparable);
        this.b = i;
    }

    @Override // defpackage.fm3
    /* JADX INFO: renamed from: a */
    public int compareTo(fm3 fm3Var) {
        switch (this.b) {
            case 0:
                return fm3Var == this ? 0 : 1;
            case 1:
                return fm3Var == this ? 0 : -1;
            default:
                return super.compareTo(fm3Var);
        }
    }

    @Override // defpackage.fm3
    public final void b(StringBuilder sb) {
        switch (this.b) {
            case 0:
                throw new AssertionError();
            case 1:
                sb.append("(-∞");
                return;
            default:
                sb.append('[');
                sb.append(this.a);
                return;
        }
    }

    @Override // defpackage.fm3
    public final void c(StringBuilder sb) {
        switch (this.b) {
            case 0:
                sb.append("+∞)");
                return;
            case 1:
                throw new AssertionError();
            default:
                sb.append(this.a);
                sb.append(')');
                return;
        }
    }

    @Override // defpackage.fm3, java.lang.Comparable
    public int compareTo(Object obj) {
        switch (this.b) {
            case 0:
                return ((fm3) obj) == this ? 0 : 1;
            case 1:
                return ((fm3) obj) == this ? 0 : -1;
            default:
                return super.compareTo(obj);
        }
    }

    @Override // defpackage.fm3
    public Comparable d() {
        switch (this.b) {
            case 0:
                throw new IllegalStateException("range unbounded on this side");
            case 1:
                throw new IllegalStateException("range unbounded on this side");
            default:
                return super.d();
        }
    }

    @Override // defpackage.fm3
    public final boolean e(Comparable comparable) {
        switch (this.b) {
            case 0:
                return false;
            case 1:
                return true;
            default:
                nl9 nl9Var = nl9.c;
                return this.a.compareTo(comparable) <= 0;
        }
    }

    @Override // defpackage.fm3
    public final int hashCode() {
        switch (this.b) {
            case 0:
                return System.identityHashCode(this);
            case 1:
                return System.identityHashCode(this);
            default:
                return this.a.hashCode();
        }
    }

    public final String toString() {
        switch (this.b) {
            case 0:
                return "+∞";
            case 1:
                return "-∞";
            default:
                return "\\" + this.a + "/";
        }
    }
}
