package com.stytch.sdk.common;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class StytchLog {
    public static final int $stable = 0;
    public static final StytchLog INSTANCE = new StytchLog();

    private StytchLog() {
    }

    public final int d(String str) {
        str.getClass();
        return Log.d("StytchLog", str);
    }

    public final int e(String str) {
        str.getClass();
        return Log.e("StytchLog", "Stytch error: ".concat(str));
    }

    public final int i(String str) {
        str.getClass();
        return Log.i("StytchLog", str);
    }

    public final int v(String str) {
        str.getClass();
        return Log.v("StytchLog", str);
    }

    public final int w(String str) {
        str.getClass();
        return Log.w("StytchLog", "Stytch warning: ".concat(str));
    }
}
