package com.pickle.client.app.auth;

import defpackage.eb6;
import defpackage.lj;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AppKeyVendorError extends Exception {
    public final String a;
    public final eb6 b;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class ActionRequired extends AppKeyVendorError {
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Failed extends AppKeyVendorError {
        public Failed(int i, Exception exc, String str) {
            super("failed", (i & 1) != 0 ? null : exc, (i & 2) != 0 ? "" : str, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Invalidated extends AppKeyVendorError {
        public Invalidated(AppKeyVendorError appKeyVendorError) {
            super("invalidated", appKeyVendorError, "", null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Unsupported extends AppKeyVendorError {
    }

    public AppKeyVendorError(String str, Throwable th, String str2, lj ljVar) {
        super(str, th);
        this.a = str2;
        this.b = ljVar;
    }
}
