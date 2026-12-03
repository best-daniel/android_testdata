package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 h20[], still in use, count: 1, list:
  (r0v1 h20[]) from 0x0042: CONSTRUCTOR (r0v1 h20[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:67) call: qq4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class h20 {
    KO("ko"),
    EN("en"),
    /* JADX INFO: Fake field, exist only in values array */
    JA("ja"),
    TR("tr"),
    ZH_HANT("zh-Hant");

    public static final /* synthetic */ qq4 Z;
    public static final g20 b;
    public static volatile h20 c;
    public static volatile h20 d;
    public final String a;

    static {
        h20 h20Var = EN;
        Z = new qq4(h20VarArr);
        b = new g20();
        c = h20Var;
    }

    public h20(String str) {
        super(str, i);
        this.a = str;
    }

    public static h20 valueOf(String str) {
        return (h20) Enum.valueOf(h20.class, str);
    }

    public static h20[] values() {
        return (h20[]) Y.clone();
    }
}
