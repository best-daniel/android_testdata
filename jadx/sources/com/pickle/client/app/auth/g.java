package com.pickle.client.app.auth;

import defpackage.x21;
import defpackage.zwa;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    public static String a(zwa zwaVar) {
        String str;
        zwaVar.getClass();
        int iOrdinal = zwaVar.ordinal();
        if (iOrdinal == 0) {
            str = "41aae57a320049f89503212f8452b399";
        } else if (iOrdinal == 1) {
            str = "28ae56710c867db3f382d1cb0fd40b3f";
        } else {
            if (iOrdinal != 2) {
                x21.d();
                return null;
            }
            str = "aefdeeb62200a21a1f4ed8d2c2c0ccef";
        }
        if (str.length() > 0) {
            return str;
        }
        return null;
    }
}
