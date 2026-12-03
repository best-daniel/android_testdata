package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 aw0[], still in use, count: 1, list:
  (r0v1 aw0[]) from 0x0034: CONSTRUCTOR (r0v1 aw0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:53) call: qq4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class aw0 {
    /* JADX INFO: Fake field, exist only in values array */
    Name("name"),
    Handle("handle"),
    Bio("bio"),
    /* JADX INFO: Fake field, exist only in values array */
    Link("link");

    public static final i08 b = new i08();
    public static final /* synthetic */ qq4 f;
    public final String a;

    static {
        f = new qq4(new aw0[]{r0, r1, r2, new aw0("link")});
    }

    public aw0(String str) {
        super(str, i);
        this.a = str;
    }

    public static aw0 valueOf(String str) {
        return (aw0) Enum.valueOf(aw0.class, str);
    }

    public static aw0[] values() {
        return (aw0[]) e.clone();
    }
}
