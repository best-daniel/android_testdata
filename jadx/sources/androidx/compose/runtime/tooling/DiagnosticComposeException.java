package androidx.compose.runtime.tooling;

import defpackage.j43;
import defpackage.jv2;
import defpackage.k43;
import defpackage.kv2;
import defpackage.m57;
import defpackage.ov2;
import defpackage.uq7;
import defpackage.x40;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class DiagnosticComposeException extends RuntimeException {
    public final j43 a;

    public DiagnosticComposeException(j43 j43Var) {
        this.a = j43Var;
        if (j43Var.b) {
            return;
        }
        int[] iArr = {201, 202, 204, 206, 207, 125, -127, 126665345, 200};
        List list = j43Var.a;
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            k43 k43Var = (k43) list.get(i);
            if (!x40.h(iArr, k43Var.a)) {
                if (k43Var.a == 100) {
                    int i3 = i + 2;
                    if (i3 < size && ((k43) list.get(i3)).a == 1000) {
                        break;
                    } else {
                        ov2.G(arrayList);
                    }
                } else {
                    arrayList.add(k43Var);
                }
            }
            i = i2;
        }
        int size2 = arrayList.size();
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[size2];
        for (int i4 = 0; i4 < size2; i4++) {
            stackTraceElementArr[i4] = new StackTraceElement("$$compose", "m$" + ((k43) arrayList.get(i4)).a, "SourceFile", 1);
        }
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        j43 j43Var = this.a;
        if (!j43Var.b) {
            return "Composition stack when thrown:";
        }
        StringBuilder sb = new StringBuilder("Composition stack when thrown:\n");
        m57 m57VarE = kv2.e();
        uq7 uq7VarH = jv2.H(j43Var.a);
        int iA = uq7VarH.a();
        for (int i = 0; i < iA; i++) {
            ((k43) uq7VarH.get(i)).getClass();
        }
        uq7 uq7VarH2 = jv2.H(kv2.c(m57VarE));
        int iA2 = uq7VarH2.a();
        for (int i2 = 0; i2 < iA2; i2++) {
            String str = (String) uq7VarH2.get(i2);
            sb.append("\tat ");
            sb.append(str);
            sb.append('\n');
        }
        return sb.toString();
    }
}
