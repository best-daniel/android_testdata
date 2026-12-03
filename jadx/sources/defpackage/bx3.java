package defpackage;

import android.opengl.EGLDisplay;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil$GlException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bx3 implements cqc {
    public final /* synthetic */ int a;
    public final /* synthetic */ ix3 b;

    public /* synthetic */ bx3(ix3 ix3Var, int i) {
        this.a = i;
        this.b = ix3Var;
    }

    @Override // defpackage.cqc
    public final void run() throws VideoFrameProcessingException {
        int i = this.a;
        ix3 ix3Var = this.b;
        switch (i) {
            case 0:
                EGLDisplay eGLDisplay = ix3Var.e;
                we5 we5Var = ix3Var.c;
                boolean z = ix3Var.d;
                ArrayList arrayList = ix3Var.l;
                try {
                    try {
                        ix3Var.f.f();
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((df5) arrayList.get(i2)).release();
                        }
                        ix3Var.k.release();
                        break;
                    } catch (Exception e) {
                        q8f.q("DefaultFrameProcessor", "Error releasing shader program", e);
                        break;
                    }
                    if (z) {
                        try {
                            return;
                        } catch (GlUtil$GlException e2) {
                            return;
                        }
                    }
                    return;
                } finally {
                    if (z) {
                        try {
                            we5Var.s(eGLDisplay);
                        } catch (GlUtil$GlException e3) {
                            q8f.q("DefaultFrameProcessor", "Error releasing GL objects", e3);
                        }
                        break;
                    }
                }
            case 1:
                a05 a05Var = ix3Var.k;
                String str = mmc.a;
                throw null;
            case 2:
                ix3Var.c();
                return;
            default:
                int i3 = ix3.y;
                ix3Var.c();
                return;
        }
    }
}
