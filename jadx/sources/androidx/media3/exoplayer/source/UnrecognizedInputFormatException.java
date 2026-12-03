package androidx.media3.exoplayer.source;

import androidx.media3.common.ParserException;
import defpackage.b66;
import defpackage.up9;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class UnrecognizedInputFormatException extends ParserException {
    public final b66 c;

    public UnrecognizedInputFormatException(String str, up9 up9Var) {
        super(str, null, false, 1);
        this.c = b66.q(up9Var);
    }

    @Override // androidx.media3.common.ParserException, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        b66 b66Var = this.c;
        if (b66Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + b66Var;
    }
}
