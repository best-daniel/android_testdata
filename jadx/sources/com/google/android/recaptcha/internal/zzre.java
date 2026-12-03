package com.google.android.recaptcha.internal;

import defpackage.qq6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzre extends IllegalArgumentException {
    public zzre(int i, int i2) {
        super(qq6.h("Unpaired surrogate at index ", i, i2, " of "));
    }
}
