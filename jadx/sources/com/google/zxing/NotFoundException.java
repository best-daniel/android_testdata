package com.google.zxing;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class NotFoundException extends ReaderException {
    public static final NotFoundException c;

    static {
        NotFoundException notFoundException = new NotFoundException();
        c = notFoundException;
        notFoundException.setStackTrace(ReaderException.b);
    }

    public static NotFoundException a() {
        return ReaderException.a ? new NotFoundException() : c;
    }
}
