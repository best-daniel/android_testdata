package com.pickle.client.platform.media;

import defpackage.urc;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class VideoTranscodeException extends Exception {
    public final urc a;

    public VideoTranscodeException(urc urcVar) {
        super(urcVar.toString());
        this.a = urcVar;
    }
}
