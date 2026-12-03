package com.google.protobuf;

import defpackage.aba;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    protected int memoizedHashCode;

    public abstract int a(aba abaVar);

    public final byte[] b() {
        try {
            int iA = ((e) this).a(null);
            byte[] bArr = new byte[iA];
            d dVar = new d(bArr, iA);
            c(dVar);
            if (iA - dVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void c(d dVar);
}
