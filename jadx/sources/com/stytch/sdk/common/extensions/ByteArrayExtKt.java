package com.stytch.sdk.common.extensions;

import android.util.Base64;
import defpackage.tq0;
import defpackage.x40;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ByteArrayExtKt {
    public static final String toBase64EncodedString(byte[] bArr) {
        bArr.getClass();
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    public static final String toHexString(byte[] bArr) {
        bArr.getClass();
        return x40.C(bArr, "", new tq0(12), 30);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toHexString$lambda$0(byte b) {
        return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
    }
}
