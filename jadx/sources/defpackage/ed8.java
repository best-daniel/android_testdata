package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ed8 {
    public static final SparseArray a;
    public static final /* synthetic */ ed8[] b;

    /* JADX INFO: Fake field, exist only in values array */
    ed8 EF1;

    static {
        ed8 ed8Var = new ed8("MOBILE", 0);
        ed8 ed8Var2 = new ed8("WIFI", 1);
        ed8 ed8Var3 = new ed8("MOBILE_MMS", 2);
        ed8 ed8Var4 = new ed8("MOBILE_SUPL", 3);
        ed8 ed8Var5 = new ed8("MOBILE_DUN", 4);
        ed8 ed8Var6 = new ed8("MOBILE_HIPRI", 5);
        ed8 ed8Var7 = new ed8("WIMAX", 6);
        ed8 ed8Var8 = new ed8("BLUETOOTH", 7);
        ed8 ed8Var9 = new ed8("DUMMY", 8);
        ed8 ed8Var10 = new ed8("ETHERNET", 9);
        ed8 ed8Var11 = new ed8("MOBILE_FOTA", 10);
        ed8 ed8Var12 = new ed8("MOBILE_IMS", 11);
        ed8 ed8Var13 = new ed8("MOBILE_CBS", 12);
        ed8 ed8Var14 = new ed8("WIFI_P2P", 13);
        ed8 ed8Var15 = new ed8("MOBILE_IA", 14);
        ed8 ed8Var16 = new ed8("MOBILE_EMERGENCY", 15);
        ed8 ed8Var17 = new ed8("PROXY", 16);
        ed8 ed8Var18 = new ed8("VPN", 17);
        ed8 ed8Var19 = new ed8("NONE", 18);
        b = new ed8[]{ed8Var, ed8Var2, ed8Var3, ed8Var4, ed8Var5, ed8Var6, ed8Var7, ed8Var8, ed8Var9, ed8Var10, ed8Var11, ed8Var12, ed8Var13, ed8Var14, ed8Var15, ed8Var16, ed8Var17, ed8Var18, ed8Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, ed8Var);
        sparseArray.put(1, ed8Var2);
        sparseArray.put(2, ed8Var3);
        sparseArray.put(3, ed8Var4);
        sparseArray.put(4, ed8Var5);
        sparseArray.put(5, ed8Var6);
        sparseArray.put(6, ed8Var7);
        sparseArray.put(7, ed8Var8);
        sparseArray.put(8, ed8Var9);
        sparseArray.put(9, ed8Var10);
        sparseArray.put(10, ed8Var11);
        sparseArray.put(11, ed8Var12);
        sparseArray.put(12, ed8Var13);
        sparseArray.put(13, ed8Var14);
        sparseArray.put(14, ed8Var15);
        sparseArray.put(15, ed8Var16);
        sparseArray.put(16, ed8Var17);
        sparseArray.put(17, ed8Var18);
        sparseArray.put(-1, ed8Var19);
    }

    public static ed8 valueOf(String str) {
        return (ed8) Enum.valueOf(ed8.class, str);
    }

    public static ed8[] values() {
        return (ed8[]) b.clone();
    }
}
