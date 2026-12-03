package defpackage;

import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ee7 extends ae7 {
    public final a37 a;
    public final de7 b;

    public ee7(a37 a37Var, otc otcVar) {
        this.a = a37Var;
        this.b = (de7) new pm7(otcVar, de7.c).M(yo9.a(de7.class));
    }

    public final void a(String str, PrintWriter printWriter) {
        de7 de7Var = this.b;
        if (de7Var.a.g() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String strConcat = str.concat("    ");
            for (int i = 0; i < de7Var.a.g(); i++) {
                be7 be7Var = (be7) de7Var.a.h(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(de7Var.a.d(i));
                printWriter.print(": ");
                printWriter.println(be7Var.toString());
                printWriter.print(strConcat);
                printWriter.print("mId=");
                printWriter.print(0);
                printWriter.print(" mArgs=");
                printWriter.println((Object) null);
                printWriter.print(strConcat);
                printWriter.print("mLoader=");
                printWriter.println(be7Var.l);
                v8d v8dVar = be7Var.l;
                String strConcat2 = strConcat.concat("  ");
                v8dVar.getClass();
                printWriter.print(strConcat2);
                printWriter.print("mId=");
                printWriter.print(0);
                printWriter.print(" mListener=");
                printWriter.println(v8dVar.a);
                if (v8dVar.b || v8dVar.e) {
                    printWriter.print(strConcat2);
                    printWriter.print("mStarted=");
                    printWriter.print(v8dVar.b);
                    printWriter.print(" mContentChanged=");
                    printWriter.print(v8dVar.e);
                    printWriter.print(" mProcessingChange=");
                    printWriter.println(false);
                }
                if (v8dVar.c || v8dVar.d) {
                    printWriter.print(strConcat2);
                    printWriter.print("mAbandoned=");
                    printWriter.print(v8dVar.c);
                    printWriter.print(" mReset=");
                    printWriter.println(v8dVar.d);
                }
                if (v8dVar.g != null) {
                    printWriter.print(strConcat2);
                    printWriter.print("mTask=");
                    printWriter.print(v8dVar.g);
                    printWriter.print(" waiting=");
                    v8dVar.g.getClass();
                    printWriter.println(false);
                }
                if (v8dVar.h != null) {
                    printWriter.print(strConcat2);
                    printWriter.print("mCancellingTask=");
                    printWriter.print(v8dVar.h);
                    printWriter.print(" waiting=");
                    v8dVar.h.getClass();
                    printWriter.println(false);
                }
                if (be7Var.n != null) {
                    printWriter.print(strConcat);
                    printWriter.print("mCallbacks=");
                    printWriter.println(be7Var.n);
                    ce7 ce7Var = be7Var.n;
                    String strConcat3 = strConcat.concat("  ");
                    ce7Var.getClass();
                    printWriter.print(strConcat3);
                    printWriter.print("mDeliveredData=");
                    printWriter.println(ce7Var.b);
                }
                printWriter.print(strConcat);
                printWriter.print("mData=");
                v8d v8dVar2 = be7Var.l;
                Object objD = be7Var.d();
                v8dVar2.getClass();
                StringBuilder sb = new StringBuilder(64);
                amf.a(objD, sb);
                sb.append("}");
                printWriter.println(sb.toString());
                printWriter.print(strConcat);
                printWriter.print("mStarted=");
                printWriter.println(be7Var.c > 0);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        amf.a(this.a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
