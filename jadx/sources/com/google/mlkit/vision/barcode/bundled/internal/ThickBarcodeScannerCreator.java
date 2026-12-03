package com.google.mlkit.vision.barcode.bundled.internal;

import android.content.Context;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzba;
import defpackage.d16;
import defpackage.dh8;
import defpackage.mwd;
import defpackage.t9d;
import defpackage.wud;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class ThickBarcodeScannerCreator extends mwd {
    public ThickBarcodeScannerCreator() {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    @Override // defpackage.cxd
    public wud newBarcodeScanner(d16 d16Var, zzba zzbaVar) {
        return new t9d((Context) dh8.p(d16Var), zzbaVar);
    }
}
