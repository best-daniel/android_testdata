package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b0e {
    public static final b0e c;
    public static final b0e d;
    public static final /* synthetic */ b0e[] e;
    public final c0e a;
    public final int b;

    /* JADX INFO: Fake field, exist only in values array */
    b0e EF1;

    /* JADX INFO: Fake field, exist only in values array */
    b0e EF2;

    static {
        b0e b0eVar = new b0e("DOUBLE", 0, c0e.d, 1);
        b0e b0eVar2 = new b0e("FLOAT", 1, c0e.c, 5);
        c0e c0eVar = c0e.b;
        b0e b0eVar3 = new b0e("INT64", 2, c0eVar, 0);
        c = b0eVar3;
        b0e b0eVar4 = new b0e("UINT64", 3, c0eVar, 0);
        c0e c0eVar2 = c0e.a;
        b0e b0eVar5 = new b0e("INT32", 4, c0eVar2, 0);
        b0e b0eVar6 = new b0e("FIXED64", 5, c0eVar, 1);
        b0e b0eVar7 = new b0e("FIXED32", 6, c0eVar2, 5);
        b0e b0eVar8 = new b0e("BOOL", 7, c0e.e, 0);
        b0e b0eVar9 = new b0e("STRING", 8, c0e.f, 2);
        c0e c0eVar3 = c0e.Y;
        b0e b0eVar10 = new b0e("GROUP", 9, c0eVar3, 3);
        d = b0eVar10;
        e = new b0e[]{b0eVar, b0eVar2, b0eVar3, b0eVar4, b0eVar5, b0eVar6, b0eVar7, b0eVar8, b0eVar9, b0eVar10, new b0e("MESSAGE", 10, c0eVar3, 2), new b0e("BYTES", 11, c0e.g, 2), new b0e("UINT32", 12, c0eVar2, 0), new b0e("ENUM", 13, c0e.X, 0), new b0e("SFIXED32", 14, c0eVar2, 5), new b0e("SFIXED64", 15, c0eVar, 1), new b0e("SINT32", 16, c0eVar2, 0), new b0e("SINT64", 17, c0eVar, 0)};
    }

    public b0e(String str, int i, c0e c0eVar, int i2) {
        super(str, i);
        this.a = c0eVar;
        this.b = i2;
    }

    public static b0e[] values() {
        return (b0e[]) e.clone();
    }
}
