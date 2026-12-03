package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dd8 {
    public static final SparseArray a;
    public static final /* synthetic */ dd8[] b;

    /* JADX INFO: Fake field, exist only in values array */
    dd8 EF1;

    static {
        dd8 dd8Var = new dd8("UNKNOWN_MOBILE_SUBTYPE", 0);
        dd8 dd8Var2 = new dd8("GPRS", 1);
        dd8 dd8Var3 = new dd8("EDGE", 2);
        dd8 dd8Var4 = new dd8("UMTS", 3);
        dd8 dd8Var5 = new dd8("CDMA", 4);
        dd8 dd8Var6 = new dd8("EVDO_0", 5);
        dd8 dd8Var7 = new dd8("EVDO_A", 6);
        dd8 dd8Var8 = new dd8("RTT", 7);
        dd8 dd8Var9 = new dd8("HSDPA", 8);
        dd8 dd8Var10 = new dd8("HSUPA", 9);
        dd8 dd8Var11 = new dd8("HSPA", 10);
        dd8 dd8Var12 = new dd8("IDEN", 11);
        dd8 dd8Var13 = new dd8("EVDO_B", 12);
        dd8 dd8Var14 = new dd8("LTE", 13);
        dd8 dd8Var15 = new dd8("EHRPD", 14);
        dd8 dd8Var16 = new dd8("HSPAP", 15);
        dd8 dd8Var17 = new dd8("GSM", 16);
        dd8 dd8Var18 = new dd8("TD_SCDMA", 17);
        dd8 dd8Var19 = new dd8("IWLAN", 18);
        dd8 dd8Var20 = new dd8("LTE_CA", 19);
        b = new dd8[]{dd8Var, dd8Var2, dd8Var3, dd8Var4, dd8Var5, dd8Var6, dd8Var7, dd8Var8, dd8Var9, dd8Var10, dd8Var11, dd8Var12, dd8Var13, dd8Var14, dd8Var15, dd8Var16, dd8Var17, dd8Var18, dd8Var19, dd8Var20, new dd8("COMBINED", 20)};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, dd8Var);
        sparseArray.put(1, dd8Var2);
        sparseArray.put(2, dd8Var3);
        sparseArray.put(3, dd8Var4);
        sparseArray.put(4, dd8Var5);
        sparseArray.put(5, dd8Var6);
        sparseArray.put(6, dd8Var7);
        sparseArray.put(7, dd8Var8);
        sparseArray.put(8, dd8Var9);
        sparseArray.put(9, dd8Var10);
        sparseArray.put(10, dd8Var11);
        sparseArray.put(11, dd8Var12);
        sparseArray.put(12, dd8Var13);
        sparseArray.put(13, dd8Var14);
        sparseArray.put(14, dd8Var15);
        sparseArray.put(15, dd8Var16);
        sparseArray.put(16, dd8Var17);
        sparseArray.put(17, dd8Var18);
        sparseArray.put(18, dd8Var19);
        sparseArray.put(19, dd8Var20);
    }

    public static dd8 valueOf(String str) {
        return (dd8) Enum.valueOf(dd8.class, str);
    }

    public static dd8[] values() {
        return (dd8[]) b.clone();
    }
}
