package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.speech.RecognitionListener;
import android.speech.RecognitionService;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f70 implements RecognitionListener {
    public final RecognitionService.Callback a;

    public f70(RecognitionService.Callback callback) {
        this.a = callback;
    }

    @Override // android.speech.RecognitionListener
    public final void onBeginningOfSpeech() {
        try {
            this.a.beginningOfSpeech();
        } catch (Throwable unused) {
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onBufferReceived(byte[] bArr) {
        try {
            RecognitionService.Callback callback = this.a;
            if (bArr == null) {
                bArr = new byte[0];
            }
            callback.bufferReceived(bArr);
        } catch (Throwable unused) {
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onEndOfSegmentedSession() {
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                this.a.endOfSegmentedSession();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onEndOfSpeech() {
        try {
            this.a.endOfSpeech();
        } catch (Throwable unused) {
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onError(int i) {
        try {
            this.a.error(i);
        } catch (Throwable unused) {
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onLanguageDetection(Bundle bundle) {
        bundle.getClass();
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                this.a.languageDetection(bundle);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onPartialResults(Bundle bundle) {
        try {
            RecognitionService.Callback callback = this.a;
            if (bundle == null) {
                bundle = new Bundle();
            }
            callback.partialResults(bundle);
        } catch (Throwable unused) {
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onReadyForSpeech(Bundle bundle) {
        try {
            RecognitionService.Callback callback = this.a;
            if (bundle == null) {
                bundle = new Bundle();
            }
            callback.readyForSpeech(bundle);
        } catch (Throwable unused) {
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onResults(Bundle bundle) {
        try {
            RecognitionService.Callback callback = this.a;
            if (bundle == null) {
                bundle = new Bundle();
            }
            callback.results(bundle);
        } catch (Throwable unused) {
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onRmsChanged(float f) {
        try {
            this.a.rmsChanged(f);
        } catch (Throwable unused) {
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onSegmentResults(Bundle bundle) {
        bundle.getClass();
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                this.a.segmentResults(bundle);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onEvent(int i, Bundle bundle) {
    }
}
