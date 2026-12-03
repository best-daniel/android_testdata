package defpackage;

import androidx.media3.decoder.DecoderException;
import androidx.media3.extractor.text.SubtitleDecoderException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e24 extends v6b implements mrb {
    public final srb n;

    public e24(srb srbVar) {
        super(new orb[2], new un1[2]);
        int i = this.g;
        gr3[] gr3VarArr = this.e;
        crf.q(i == gr3VarArr.length);
        for (gr3 gr3Var : gr3VarArr) {
            gr3Var.o(1024);
        }
        this.n = srbVar;
    }

    @Override // defpackage.v6b
    public final gr3 f() {
        return new orb(1);
    }

    @Override // defpackage.v6b
    public final hr3 g() {
        return new un1(this);
    }

    @Override // defpackage.v6b
    public final DecoderException h(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    @Override // defpackage.v6b
    public final DecoderException i(gr3 gr3Var, hr3 hr3Var, boolean z) {
        orb orbVar = (orb) gr3Var;
        un1 un1Var = (un1) hr3Var;
        try {
            ByteBuffer byteBuffer = orbVar.e;
            byteBuffer.getClass();
            byte[] bArrArray = byteBuffer.array();
            int iLimit = byteBuffer.limit();
            srb srbVar = this.n;
            if (z) {
                srbVar.reset();
            }
            lrb lrbVarF = srbVar.f(bArrArray, 0, iLimit);
            long j = orbVar.g;
            long j2 = orbVar.Z;
            un1Var.c = j;
            un1Var.e = lrbVarF;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            un1Var.f = j;
            un1Var.d = false;
            return null;
        } catch (SubtitleDecoderException e) {
            return e;
        }
    }

    @Override // defpackage.mrb
    public final void b(long j) {
    }
}
