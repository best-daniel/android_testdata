package defpackage;

import java.util.LinkedHashMap;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v16 i28[], still in use, count: 1, list:
  (r1v16 i28[]) from 0x0183: CONSTRUCTOR (r2v16 qq4) = (r1v16 i28[]) A[MD:(java.lang.Enum[]):void (m)] (LINE:388) call: qq4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class i28 {
    AppearOffset("appear_offset"),
    AppearScale("appear_scale"),
    AppearSlide("appear_slide"),
    Bounce("bounce"),
    /* JADX INFO: Fake field, exist only in values array */
    Check("check"),
    /* JADX INFO: Fake field, exist only in values array */
    Curve("curve"),
    /* JADX INFO: Fake field, exist only in values array */
    Ellipsis("ellipsis"),
    /* JADX INFO: Fake field, exist only in values array */
    Fidget("fidget"),
    HapticLoop("haptic_loop"),
    HapticSwell("haptic_swell"),
    /* JADX INFO: Fake field, exist only in values array */
    HideOnScroll("hide_on_scroll"),
    Hover("hover"),
    Materialize("materialize"),
    Orbit("orbit"),
    /* JADX INFO: Fake field, exist only in values array */
    Parallax("parallax"),
    /* JADX INFO: Fake field, exist only in values array */
    Ripple("phase"),
    Press("press"),
    Pulse("pulse"),
    /* JADX INFO: Fake field, exist only in values array */
    Ripple("ripple"),
    /* JADX INFO: Fake field, exist only in values array */
    SendRise("send_rise"),
    Shake("shake"),
    /* JADX INFO: Fake field, exist only in values array */
    Shimmer("shimmer"),
    /* JADX INFO: Fake field, exist only in values array */
    Spinner("spinner"),
    /* JADX INFO: Fake field, exist only in values array */
    Stagger("stagger"),
    /* JADX INFO: Fake field, exist only in values array */
    Tear("tear"),
    /* JADX INFO: Fake field, exist only in values array */
    Typing("typing"),
    /* JADX INFO: Fake field, exist only in values array */
    Waveform("waveform");

    public static final /* synthetic */ qq4 E1;
    public static final oo6 b;
    public static final LinkedHashMap c;
    public final String a;

    static {
        qq4 qq4Var = new qq4(i28VarArr);
        E1 = qq4Var;
        b = new oo6(3);
        int iD = kq7.d(kv2.d(qq4Var, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iD < 16 ? 16 : iD);
        x2 x2Var = new x2(qq4Var, 0);
        while (x2Var.hasNext()) {
            Object next = x2Var.next();
            linkedHashMap.put(((i28) next).a, next);
        }
        c = linkedHashMap;
    }

    public i28(String str) {
        super(str, i);
        this.a = str;
    }

    public static i28 valueOf(String str) {
        return (i28) Enum.valueOf(i28.class, str);
    }

    public static i28[] values() {
        return (i28[]) D1.clone();
    }
}
