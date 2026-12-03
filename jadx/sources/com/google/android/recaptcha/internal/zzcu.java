package com.google.android.recaptcha.internal;

import android.content.Context;
import defpackage.ms4;
import defpackage.sz4;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzcu {
    public zzcu(Context context) {
    }

    public static final byte[] zza(File file) {
        return sz4.k(file);
    }

    public static final void zzb(File file, byte[] bArr) throws IOException {
        if (!file.exists() || file.delete()) {
            sz4.n(file, bArr);
        } else {
            ms4.o("Unable to delete existing encrypted file");
        }
    }
}
