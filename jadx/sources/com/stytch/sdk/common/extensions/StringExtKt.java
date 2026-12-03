package com.stytch.sdk.common.extensions;

import android.util.Base64;
import defpackage.g5f;
import defpackage.jv2;
import defpackage.kv2;
import defpackage.sob;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class StringExtKt {
    private static final int HEX_RADIX = 16;

    public static final byte[] hexStringToByteArray(String str) {
        str.getClass();
        ArrayList arrayListY = sob.y(2, str);
        ArrayList arrayList = new ArrayList(kv2.d(arrayListY, 10));
        int size = arrayListY.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListY.get(i);
            i++;
            g5f.b(16);
            arrayList.add(Byte.valueOf((byte) Integer.parseInt((String) obj, 16)));
        }
        return jv2.q0(arrayList);
    }

    public static final byte[] toBase64DecodedByteArray(String str) {
        str.getClass();
        byte[] bArrDecode = Base64.decode(str, 2);
        bArrDecode.getClass();
        return bArrDecode;
    }
}
