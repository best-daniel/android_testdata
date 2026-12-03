package defpackage;

import android.speech.RecognitionService;
import android.speech.RecognitionSupport;
import android.speech.RecognitionSupportCallback;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g70 implements RecognitionSupportCallback {
    public final /* synthetic */ RecognitionService.SupportCallback a;

    public g70(RecognitionService.SupportCallback supportCallback) {
        this.a = supportCallback;
    }

    public final void onError(int i) {
        this.a.onError(i);
    }

    public final void onSupportResult(RecognitionSupport recognitionSupport) {
        recognitionSupport.getClass();
        this.a.onSupportResult(recognitionSupport);
    }
}
