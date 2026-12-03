package android.gov.nist.javax.sdp.parser;

import defpackage.a27;
import defpackage.b27;
import defpackage.s3a;
import defpackage.z88;
import defpackage.zc0;
import java.text.ParseException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class AttributeFieldParser extends SDPParser {
    public AttributeFieldParser(String str) {
        this.lexer = new a27(str);
    }

    public zc0 attributeField() throws ParseException {
        z88 z88Var;
        try {
            zc0 zc0Var = new zc0();
            this.lexer.n(97);
            this.lexer.i();
            this.lexer.n(61);
            this.lexer.i();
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
            zc0Var.c = z88Var;
            z88Var.e = ":";
            this.lexer.i();
            return zc0Var;
        } catch (Exception e) {
            e.printStackTrace();
            throw new ParseException(e.getMessage(), 0);
        }
    }

    @Override // android.gov.nist.javax.sdp.parser.SDPParser
    public s3a parse() {
        return attributeField();
    }
}
