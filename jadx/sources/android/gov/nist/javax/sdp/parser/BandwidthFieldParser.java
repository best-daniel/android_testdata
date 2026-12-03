package android.gov.nist.javax.sdp.parser;

import defpackage.a27;
import defpackage.s3a;
import defpackage.xo0;
import defpackage.z88;
import java.text.ParseException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class BandwidthFieldParser extends SDPParser {
    public BandwidthFieldParser(String str) {
        this.lexer = new a27(str);
    }

    public xo0 bandwidthField() throws ParseException {
        try {
            this.lexer.n(98);
            this.lexer.i();
            this.lexer.n(61);
            this.lexer.i();
            xo0 xo0Var = new xo0();
            z88 z88VarNameValue = nameValue(':');
            String str = z88VarNameValue.g;
            xo0Var.d = Integer.parseInt(((String) z88VarNameValue.e()).trim());
            xo0Var.c = str;
            this.lexer.i();
            return xo0Var;
        } catch (Exception e) {
            e.printStackTrace();
            throw new ParseException(String.valueOf(this.lexer.a), this.lexer.c);
        }
    }

    @Override // android.gov.nist.javax.sdp.parser.SDPParser
    public s3a parse() {
        return bandwidthField();
    }
}
