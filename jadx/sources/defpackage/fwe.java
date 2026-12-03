package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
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
public final class fwe {
    public static final fwe b;
    public static final fwe c;
    public static final fwe[] d;
    public static final /* synthetic */ fwe[] e;
    public final int a;

    /* JADX INFO: Fake field, exist only in values array */
    fwe EF0;

    static {
        tye tyeVar = tye.DOUBLE;
        fwe fweVar = new fwe("DOUBLE", 0, 0, 1, tyeVar);
        tye tyeVar2 = tye.FLOAT;
        fwe fweVar2 = new fwe("FLOAT", 1, 1, 1, tyeVar2);
        tye tyeVar3 = tye.LONG;
        fwe fweVar3 = new fwe("INT64", 2, 2, 1, tyeVar3);
        fwe fweVar4 = new fwe("UINT64", 3, 3, 1, tyeVar3);
        tye tyeVar4 = tye.INT;
        fwe fweVar5 = new fwe("INT32", 4, 4, 1, tyeVar4);
        fwe fweVar6 = new fwe("FIXED64", 5, 5, 1, tyeVar3);
        fwe fweVar7 = new fwe("FIXED32", 6, 6, 1, tyeVar4);
        tye tyeVar5 = tye.BOOLEAN;
        fwe fweVar8 = new fwe("BOOL", 7, 7, 1, tyeVar5);
        tye tyeVar6 = tye.STRING;
        fwe fweVar9 = new fwe("STRING", 8, 8, 1, tyeVar6);
        tye tyeVar7 = tye.MESSAGE;
        fwe fweVar10 = new fwe("MESSAGE", 9, 9, 1, tyeVar7);
        tye tyeVar8 = tye.BYTE_STRING;
        fwe fweVar11 = new fwe("BYTES", 10, 10, 1, tyeVar8);
        fwe fweVar12 = new fwe("UINT32", 11, 11, 1, tyeVar4);
        tye tyeVar9 = tye.ENUM;
        fwe fweVar13 = new fwe("ENUM", 12, 12, 1, tyeVar9);
        fwe fweVar14 = new fwe("SFIXED32", 13, 13, 1, tyeVar4);
        fwe fweVar15 = new fwe("SFIXED64", 14, 14, 1, tyeVar3);
        fwe fweVar16 = new fwe("SINT32", 15, 15, 1, tyeVar4);
        fwe fweVar17 = new fwe("SINT64", 16, 16, 1, tyeVar3);
        fwe fweVar18 = new fwe("GROUP", 17, 17, 1, tyeVar7);
        fwe fweVar19 = new fwe("DOUBLE_LIST", 18, 18, 2, tyeVar);
        fwe fweVar20 = new fwe("FLOAT_LIST", 19, 19, 2, tyeVar2);
        fwe fweVar21 = new fwe("INT64_LIST", 20, 20, 2, tyeVar3);
        fwe fweVar22 = new fwe("UINT64_LIST", 21, 21, 2, tyeVar3);
        fwe fweVar23 = new fwe("INT32_LIST", 22, 22, 2, tyeVar4);
        fwe fweVar24 = new fwe("FIXED64_LIST", 23, 23, 2, tyeVar3);
        fwe fweVar25 = new fwe("FIXED32_LIST", 24, 24, 2, tyeVar4);
        fwe fweVar26 = new fwe("BOOL_LIST", 25, 25, 2, tyeVar5);
        fwe fweVar27 = new fwe("STRING_LIST", 26, 26, 2, tyeVar6);
        fwe fweVar28 = new fwe("MESSAGE_LIST", 27, 27, 2, tyeVar7);
        fwe fweVar29 = new fwe("BYTES_LIST", 28, 28, 2, tyeVar8);
        fwe fweVar30 = new fwe("UINT32_LIST", 29, 29, 2, tyeVar4);
        fwe fweVar31 = new fwe("ENUM_LIST", 30, 30, 2, tyeVar9);
        fwe fweVar32 = new fwe("SFIXED32_LIST", 31, 31, 2, tyeVar4);
        fwe fweVar33 = new fwe("SFIXED64_LIST", 32, 32, 2, tyeVar3);
        fwe fweVar34 = new fwe("SINT32_LIST", 33, 33, 2, tyeVar4);
        fwe fweVar35 = new fwe("SINT64_LIST", 34, 34, 2, tyeVar3);
        fwe fweVar36 = new fwe("DOUBLE_LIST_PACKED", 35, 35, 3, tyeVar);
        b = fweVar36;
        fwe fweVar37 = new fwe("FLOAT_LIST_PACKED", 36, 36, 3, tyeVar2);
        fwe fweVar38 = new fwe("INT64_LIST_PACKED", 37, 37, 3, tyeVar3);
        fwe fweVar39 = new fwe("UINT64_LIST_PACKED", 38, 38, 3, tyeVar3);
        fwe fweVar40 = new fwe("INT32_LIST_PACKED", 39, 39, 3, tyeVar4);
        fwe fweVar41 = new fwe("FIXED64_LIST_PACKED", 40, 40, 3, tyeVar3);
        fwe fweVar42 = new fwe("FIXED32_LIST_PACKED", 41, 41, 3, tyeVar4);
        fwe fweVar43 = new fwe("BOOL_LIST_PACKED", 42, 42, 3, tyeVar5);
        fwe fweVar44 = new fwe("UINT32_LIST_PACKED", 43, 43, 3, tyeVar4);
        fwe fweVar45 = new fwe("ENUM_LIST_PACKED", 44, 44, 3, tyeVar9);
        fwe fweVar46 = new fwe("SFIXED32_LIST_PACKED", 45, 45, 3, tyeVar4);
        fwe fweVar47 = new fwe("SFIXED64_LIST_PACKED", 46, 46, 3, tyeVar3);
        fwe fweVar48 = new fwe("SINT32_LIST_PACKED", 47, 47, 3, tyeVar4);
        fwe fweVar49 = new fwe("SINT64_LIST_PACKED", 48, 48, 3, tyeVar3);
        c = fweVar49;
        e = new fwe[]{fweVar, fweVar2, fweVar3, fweVar4, fweVar5, fweVar6, fweVar7, fweVar8, fweVar9, fweVar10, fweVar11, fweVar12, fweVar13, fweVar14, fweVar15, fweVar16, fweVar17, fweVar18, fweVar19, fweVar20, fweVar21, fweVar22, fweVar23, fweVar24, fweVar25, fweVar26, fweVar27, fweVar28, fweVar29, fweVar30, fweVar31, fweVar32, fweVar33, fweVar34, fweVar35, fweVar36, fweVar37, fweVar38, fweVar39, fweVar40, fweVar41, fweVar42, fweVar43, fweVar44, fweVar45, fweVar46, fweVar47, fweVar48, fweVar49, new fwe("GROUP_LIST", 49, 49, 2, tyeVar7), new fwe("MAP", 50, 50, 4, tye.VOID)};
        fwe[] fweVarArrValues = values();
        d = new fwe[fweVarArrValues.length];
        for (fwe fweVar50 : fweVarArrValues) {
            d[fweVar50.a] = fweVar50;
        }
    }

    public fwe(String str, int i, int i2, int i3, tye tyeVar) {
        super(str, i);
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            Class cls = tyeVar.a;
        }
        if (i3 == 1) {
            tye tyeVar2 = tye.VOID;
            tyeVar.ordinal();
        }
    }

    public static fwe[] values() {
        return (fwe[]) e.clone();
    }
}
