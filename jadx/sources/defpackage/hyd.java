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
public final class hyd {
    public static final hyd b;
    public static final hyd c;
    public static final hyd[] d;
    public static final /* synthetic */ hyd[] e;
    public final int a;

    /* JADX INFO: Fake field, exist only in values array */
    hyd EF0;

    static {
        zyd zydVar = zyd.DOUBLE;
        hyd hydVar = new hyd("DOUBLE", 0, 0, 1, zydVar);
        zyd zydVar2 = zyd.FLOAT;
        hyd hydVar2 = new hyd("FLOAT", 1, 1, 1, zydVar2);
        zyd zydVar3 = zyd.LONG;
        hyd hydVar3 = new hyd("INT64", 2, 2, 1, zydVar3);
        hyd hydVar4 = new hyd("UINT64", 3, 3, 1, zydVar3);
        zyd zydVar4 = zyd.INT;
        hyd hydVar5 = new hyd("INT32", 4, 4, 1, zydVar4);
        hyd hydVar6 = new hyd("FIXED64", 5, 5, 1, zydVar3);
        hyd hydVar7 = new hyd("FIXED32", 6, 6, 1, zydVar4);
        zyd zydVar5 = zyd.BOOLEAN;
        hyd hydVar8 = new hyd("BOOL", 7, 7, 1, zydVar5);
        zyd zydVar6 = zyd.STRING;
        hyd hydVar9 = new hyd("STRING", 8, 8, 1, zydVar6);
        zyd zydVar7 = zyd.MESSAGE;
        hyd hydVar10 = new hyd("MESSAGE", 9, 9, 1, zydVar7);
        zyd zydVar8 = zyd.BYTE_STRING;
        hyd hydVar11 = new hyd("BYTES", 10, 10, 1, zydVar8);
        hyd hydVar12 = new hyd("UINT32", 11, 11, 1, zydVar4);
        zyd zydVar9 = zyd.ENUM;
        hyd hydVar13 = new hyd("ENUM", 12, 12, 1, zydVar9);
        hyd hydVar14 = new hyd("SFIXED32", 13, 13, 1, zydVar4);
        hyd hydVar15 = new hyd("SFIXED64", 14, 14, 1, zydVar3);
        hyd hydVar16 = new hyd("SINT32", 15, 15, 1, zydVar4);
        hyd hydVar17 = new hyd("SINT64", 16, 16, 1, zydVar3);
        hyd hydVar18 = new hyd("GROUP", 17, 17, 1, zydVar7);
        hyd hydVar19 = new hyd("DOUBLE_LIST", 18, 18, 2, zydVar);
        hyd hydVar20 = new hyd("FLOAT_LIST", 19, 19, 2, zydVar2);
        hyd hydVar21 = new hyd("INT64_LIST", 20, 20, 2, zydVar3);
        hyd hydVar22 = new hyd("UINT64_LIST", 21, 21, 2, zydVar3);
        hyd hydVar23 = new hyd("INT32_LIST", 22, 22, 2, zydVar4);
        hyd hydVar24 = new hyd("FIXED64_LIST", 23, 23, 2, zydVar3);
        hyd hydVar25 = new hyd("FIXED32_LIST", 24, 24, 2, zydVar4);
        hyd hydVar26 = new hyd("BOOL_LIST", 25, 25, 2, zydVar5);
        hyd hydVar27 = new hyd("STRING_LIST", 26, 26, 2, zydVar6);
        hyd hydVar28 = new hyd("MESSAGE_LIST", 27, 27, 2, zydVar7);
        hyd hydVar29 = new hyd("BYTES_LIST", 28, 28, 2, zydVar8);
        hyd hydVar30 = new hyd("UINT32_LIST", 29, 29, 2, zydVar4);
        hyd hydVar31 = new hyd("ENUM_LIST", 30, 30, 2, zydVar9);
        hyd hydVar32 = new hyd("SFIXED32_LIST", 31, 31, 2, zydVar4);
        hyd hydVar33 = new hyd("SFIXED64_LIST", 32, 32, 2, zydVar3);
        hyd hydVar34 = new hyd("SINT32_LIST", 33, 33, 2, zydVar4);
        hyd hydVar35 = new hyd("SINT64_LIST", 34, 34, 2, zydVar3);
        hyd hydVar36 = new hyd("DOUBLE_LIST_PACKED", 35, 35, 3, zydVar);
        b = hydVar36;
        hyd hydVar37 = new hyd("FLOAT_LIST_PACKED", 36, 36, 3, zydVar2);
        hyd hydVar38 = new hyd("INT64_LIST_PACKED", 37, 37, 3, zydVar3);
        hyd hydVar39 = new hyd("UINT64_LIST_PACKED", 38, 38, 3, zydVar3);
        hyd hydVar40 = new hyd("INT32_LIST_PACKED", 39, 39, 3, zydVar4);
        hyd hydVar41 = new hyd("FIXED64_LIST_PACKED", 40, 40, 3, zydVar3);
        hyd hydVar42 = new hyd("FIXED32_LIST_PACKED", 41, 41, 3, zydVar4);
        hyd hydVar43 = new hyd("BOOL_LIST_PACKED", 42, 42, 3, zydVar5);
        hyd hydVar44 = new hyd("UINT32_LIST_PACKED", 43, 43, 3, zydVar4);
        hyd hydVar45 = new hyd("ENUM_LIST_PACKED", 44, 44, 3, zydVar9);
        hyd hydVar46 = new hyd("SFIXED32_LIST_PACKED", 45, 45, 3, zydVar4);
        hyd hydVar47 = new hyd("SFIXED64_LIST_PACKED", 46, 46, 3, zydVar3);
        hyd hydVar48 = new hyd("SINT32_LIST_PACKED", 47, 47, 3, zydVar4);
        hyd hydVar49 = new hyd("SINT64_LIST_PACKED", 48, 48, 3, zydVar3);
        c = hydVar49;
        e = new hyd[]{hydVar, hydVar2, hydVar3, hydVar4, hydVar5, hydVar6, hydVar7, hydVar8, hydVar9, hydVar10, hydVar11, hydVar12, hydVar13, hydVar14, hydVar15, hydVar16, hydVar17, hydVar18, hydVar19, hydVar20, hydVar21, hydVar22, hydVar23, hydVar24, hydVar25, hydVar26, hydVar27, hydVar28, hydVar29, hydVar30, hydVar31, hydVar32, hydVar33, hydVar34, hydVar35, hydVar36, hydVar37, hydVar38, hydVar39, hydVar40, hydVar41, hydVar42, hydVar43, hydVar44, hydVar45, hydVar46, hydVar47, hydVar48, hydVar49, new hyd("GROUP_LIST", 49, 49, 2, zydVar7), new hyd("MAP", 50, 50, 4, zyd.VOID)};
        hyd[] hydVarArrValues = values();
        d = new hyd[hydVarArrValues.length];
        for (hyd hydVar50 : hydVarArrValues) {
            d[hydVar50.a] = hydVar50;
        }
    }

    public hyd(String str, int i, int i2, int i3, zyd zydVar) {
        super(str, i);
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            Class cls = zydVar.a;
        }
        if (i3 == 1) {
            zyd zydVar2 = zyd.VOID;
            zydVar.ordinal();
        }
    }

    public static hyd[] values() {
        return (hyd[]) e.clone();
    }
}
