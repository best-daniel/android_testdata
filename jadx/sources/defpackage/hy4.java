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
public final class hy4 {
    public static final hy4 b;
    public static final hy4 c;
    public static final hy4[] d;
    public static final /* synthetic */ hy4[] e;
    public final int a;

    /* JADX INFO: Fake field, exist only in values array */
    hy4 EF0;

    static {
        fl6 fl6Var = fl6.DOUBLE;
        hy4 hy4Var = new hy4("DOUBLE", 0, 0, 1, fl6Var);
        fl6 fl6Var2 = fl6.FLOAT;
        hy4 hy4Var2 = new hy4("FLOAT", 1, 1, 1, fl6Var2);
        fl6 fl6Var3 = fl6.LONG;
        hy4 hy4Var3 = new hy4("INT64", 2, 2, 1, fl6Var3);
        hy4 hy4Var4 = new hy4("UINT64", 3, 3, 1, fl6Var3);
        fl6 fl6Var4 = fl6.INT;
        hy4 hy4Var5 = new hy4("INT32", 4, 4, 1, fl6Var4);
        hy4 hy4Var6 = new hy4("FIXED64", 5, 5, 1, fl6Var3);
        hy4 hy4Var7 = new hy4("FIXED32", 6, 6, 1, fl6Var4);
        fl6 fl6Var5 = fl6.BOOLEAN;
        hy4 hy4Var8 = new hy4("BOOL", 7, 7, 1, fl6Var5);
        fl6 fl6Var6 = fl6.STRING;
        hy4 hy4Var9 = new hy4("STRING", 8, 8, 1, fl6Var6);
        fl6 fl6Var7 = fl6.MESSAGE;
        hy4 hy4Var10 = new hy4("MESSAGE", 9, 9, 1, fl6Var7);
        fl6 fl6Var8 = fl6.BYTE_STRING;
        hy4 hy4Var11 = new hy4("BYTES", 10, 10, 1, fl6Var8);
        hy4 hy4Var12 = new hy4("UINT32", 11, 11, 1, fl6Var4);
        fl6 fl6Var9 = fl6.ENUM;
        hy4 hy4Var13 = new hy4("ENUM", 12, 12, 1, fl6Var9);
        hy4 hy4Var14 = new hy4("SFIXED32", 13, 13, 1, fl6Var4);
        hy4 hy4Var15 = new hy4("SFIXED64", 14, 14, 1, fl6Var3);
        hy4 hy4Var16 = new hy4("SINT32", 15, 15, 1, fl6Var4);
        hy4 hy4Var17 = new hy4("SINT64", 16, 16, 1, fl6Var3);
        hy4 hy4Var18 = new hy4("GROUP", 17, 17, 1, fl6Var7);
        hy4 hy4Var19 = new hy4("DOUBLE_LIST", 18, 18, 2, fl6Var);
        hy4 hy4Var20 = new hy4("FLOAT_LIST", 19, 19, 2, fl6Var2);
        hy4 hy4Var21 = new hy4("INT64_LIST", 20, 20, 2, fl6Var3);
        hy4 hy4Var22 = new hy4("UINT64_LIST", 21, 21, 2, fl6Var3);
        hy4 hy4Var23 = new hy4("INT32_LIST", 22, 22, 2, fl6Var4);
        hy4 hy4Var24 = new hy4("FIXED64_LIST", 23, 23, 2, fl6Var3);
        hy4 hy4Var25 = new hy4("FIXED32_LIST", 24, 24, 2, fl6Var4);
        hy4 hy4Var26 = new hy4("BOOL_LIST", 25, 25, 2, fl6Var5);
        hy4 hy4Var27 = new hy4("STRING_LIST", 26, 26, 2, fl6Var6);
        hy4 hy4Var28 = new hy4("MESSAGE_LIST", 27, 27, 2, fl6Var7);
        hy4 hy4Var29 = new hy4("BYTES_LIST", 28, 28, 2, fl6Var8);
        hy4 hy4Var30 = new hy4("UINT32_LIST", 29, 29, 2, fl6Var4);
        hy4 hy4Var31 = new hy4("ENUM_LIST", 30, 30, 2, fl6Var9);
        hy4 hy4Var32 = new hy4("SFIXED32_LIST", 31, 31, 2, fl6Var4);
        hy4 hy4Var33 = new hy4("SFIXED64_LIST", 32, 32, 2, fl6Var3);
        hy4 hy4Var34 = new hy4("SINT32_LIST", 33, 33, 2, fl6Var4);
        hy4 hy4Var35 = new hy4("SINT64_LIST", 34, 34, 2, fl6Var3);
        hy4 hy4Var36 = new hy4("DOUBLE_LIST_PACKED", 35, 35, 3, fl6Var);
        b = hy4Var36;
        hy4 hy4Var37 = new hy4("FLOAT_LIST_PACKED", 36, 36, 3, fl6Var2);
        hy4 hy4Var38 = new hy4("INT64_LIST_PACKED", 37, 37, 3, fl6Var3);
        hy4 hy4Var39 = new hy4("UINT64_LIST_PACKED", 38, 38, 3, fl6Var3);
        hy4 hy4Var40 = new hy4("INT32_LIST_PACKED", 39, 39, 3, fl6Var4);
        hy4 hy4Var41 = new hy4("FIXED64_LIST_PACKED", 40, 40, 3, fl6Var3);
        hy4 hy4Var42 = new hy4("FIXED32_LIST_PACKED", 41, 41, 3, fl6Var4);
        hy4 hy4Var43 = new hy4("BOOL_LIST_PACKED", 42, 42, 3, fl6Var5);
        hy4 hy4Var44 = new hy4("UINT32_LIST_PACKED", 43, 43, 3, fl6Var4);
        hy4 hy4Var45 = new hy4("ENUM_LIST_PACKED", 44, 44, 3, fl6Var9);
        hy4 hy4Var46 = new hy4("SFIXED32_LIST_PACKED", 45, 45, 3, fl6Var4);
        hy4 hy4Var47 = new hy4("SFIXED64_LIST_PACKED", 46, 46, 3, fl6Var3);
        hy4 hy4Var48 = new hy4("SINT32_LIST_PACKED", 47, 47, 3, fl6Var4);
        hy4 hy4Var49 = new hy4("SINT64_LIST_PACKED", 48, 48, 3, fl6Var3);
        c = hy4Var49;
        e = new hy4[]{hy4Var, hy4Var2, hy4Var3, hy4Var4, hy4Var5, hy4Var6, hy4Var7, hy4Var8, hy4Var9, hy4Var10, hy4Var11, hy4Var12, hy4Var13, hy4Var14, hy4Var15, hy4Var16, hy4Var17, hy4Var18, hy4Var19, hy4Var20, hy4Var21, hy4Var22, hy4Var23, hy4Var24, hy4Var25, hy4Var26, hy4Var27, hy4Var28, hy4Var29, hy4Var30, hy4Var31, hy4Var32, hy4Var33, hy4Var34, hy4Var35, hy4Var36, hy4Var37, hy4Var38, hy4Var39, hy4Var40, hy4Var41, hy4Var42, hy4Var43, hy4Var44, hy4Var45, hy4Var46, hy4Var47, hy4Var48, hy4Var49, new hy4("GROUP_LIST", 49, 49, 2, fl6Var7), new hy4("MAP", 50, 50, 4, fl6.VOID)};
        hy4[] hy4VarArrValues = values();
        d = new hy4[hy4VarArrValues.length];
        for (hy4 hy4Var50 : hy4VarArrValues) {
            d[hy4Var50.a] = hy4Var50;
        }
    }

    public hy4(String str, int i, int i2, int i3, fl6 fl6Var) {
        super(str, i);
        this.a = i2;
        int iB = hh3.B(i3);
        if (iB == 1 || iB == 3) {
            Class cls = fl6Var.a;
        }
        if (i3 == 1) {
            fl6Var.ordinal();
        }
    }

    public static hy4 valueOf(String str) {
        return (hy4) Enum.valueOf(hy4.class, str);
    }

    public static hy4[] values() {
        return (hy4[]) e.clone();
    }
}
