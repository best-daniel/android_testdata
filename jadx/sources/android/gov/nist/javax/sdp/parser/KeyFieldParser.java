package android.gov.nist.javax.sdp.parser;

import defpackage.a27;
import defpackage.b27;
import defpackage.s3a;
import defpackage.z88;
import defpackage.zq6;
import java.text.ParseException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class KeyFieldParser extends SDPParser {
    public KeyFieldParser(String str) {
        this.lexer = new a27(str);
    }

    public zq6 keyField() throws ParseException {
        z88 z88Var;
        try {
            this.lexer.n(107);
            this.lexer.i();
            this.lexer.n(61);
            this.lexer.i();
            zq6 zq6Var = new zq6();
            b27 b27Var = this.lexer;
            int i = b27Var.c;
            try {
                String strB = b27Var.b();
                this.lexer.a(1);
                z88Var = new z88(strB.trim(), this.lexer.l().trim(), false);
            } catch (ParseException unused) {
                b27 b27Var2 = this.lexer;
                b27Var2.c = i;
                String strL = b27Var2.l();
                if (strL == null) {
                    throw new ParseException(String.valueOf(this.lexer.a), this.lexer.c);
                }
                z88Var = new z88(strL.trim(), null, false);
            }
            zq6Var.c = z88Var.g;
            zq6Var.d = (String) z88Var.e();
            this.lexer.i();
            return zq6Var;
        } catch (Exception unused2) {
            throw new ParseException(String.valueOf(this.lexer.a), this.lexer.c);
        }
    }

    @Override // android.gov.nist.javax.sdp.parser.SDPParser
    public s3a parse() {
        return keyField();
    }
}
