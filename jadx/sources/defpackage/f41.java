package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.a;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f41 implements iu9 {
    public static final pm7 e = new pm7(11);
    public final Context a;
    public final ArrayList b;
    public final pm7 c = e;
    public final b85 d;

    public f41(Context context, ArrayList arrayList, ou0 ou0Var, wx6 wx6Var) {
        this.a = context.getApplicationContext();
        this.b = arrayList;
        this.d = new b85(4, ou0Var, wx6Var);
    }

    public static int d(pe5 pe5Var, int i, int i2) {
        int iMin = Math.min(pe5Var.g / i2, pe5Var.f / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            StringBuilder sbN = ch0.n("Downsampling GIF, sampleSize: ", iMax, ", target dimens: [", i, "x");
            sbN.append(i2);
            sbN.append("], actual dimens: [");
            sbN.append(pe5Var.f);
            sbN.append("x");
            sbN.append(pe5Var.g);
            sbN.append("]");
            Log.v("BufferGifDecoder", sbN.toString());
        }
        return iMax;
    }

    @Override // defpackage.iu9
    public final fu9 a(Object obj, int i, int i2, tm8 tm8Var) {
        qe5 qe5Var;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        pm7 pm7Var = this.c;
        synchronized (pm7Var) {
            try {
                qe5 qe5Var2 = (qe5) ((ArrayDeque) pm7Var.a).poll();
                if (qe5Var2 == null) {
                    qe5Var2 = new qe5();
                }
                qe5Var = qe5Var2;
                qe5Var.b = null;
                Arrays.fill(qe5Var.a, (byte) 0);
                qe5Var.c = new pe5();
                qe5Var.d = 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                qe5Var.b = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                qe5Var.b.order(ByteOrder.LITTLE_ENDIAN);
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            return c(byteBuffer, i, i2, qe5Var, tm8Var);
        } finally {
            this.c.W(qe5Var);
        }
    }

    @Override // defpackage.iu9
    public final boolean b(Object obj, tm8 tm8Var) {
        return !((Boolean) tm8Var.c(re5.b)).booleanValue() && use.c(this.b, (ByteBuffer) obj) == ImageHeaderParser$ImageType.GIF;
    }

    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:568)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:594)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    public final je5 c(ByteBuffer byteBuffer, int i, int i2, qe5 qe5Var, tm8 tm8Var) {
        StringBuilder sb;
        int i3 = di7.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            pe5 pe5VarB = qe5Var.b();
            if (pe5VarB.c > 0 && pe5VarB.b == 0) {
                Bitmap.Config config = tm8Var.c(re5.a) == uq3.b ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                gkb gkbVar = new gkb(this.d, pe5VarB, byteBuffer, d(pe5VarB, i, i2));
                gkbVar.c(config);
                gkbVar.k = (gkbVar.k + 1) % gkbVar.l.c;
                Bitmap bitmapB = gkbVar.b();
                if (bitmapB == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb = new StringBuilder("Decoded GIF from stream in ");
                        sb.append(di7.a(jElapsedRealtimeNanos));
                        Log.v("BufferGifDecoder", sb.toString());
                        return null;
                    }
                    return null;
                }
                je5 je5Var = new je5(new ie5(new pt(new oe5(a.a(this.a), gkbVar, i, i2, bitmapB), 1)), 0);
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + di7.a(jElapsedRealtimeNanos));
                }
                return je5Var;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                sb = new StringBuilder("Decoded GIF from stream in ");
                sb.append(di7.a(jElapsedRealtimeNanos));
                Log.v("BufferGifDecoder", sb.toString());
                return null;
            }
            return null;
        } catch (Throwable th) {
            if (!Log.isLoggable("BufferGifDecoder", 2)) {
                throw th;
            }
            Log.v("BufferGifDecoder", "Decoded GIF from stream in " + di7.a(jElapsedRealtimeNanos));
            throw th;
        }
    }
}
