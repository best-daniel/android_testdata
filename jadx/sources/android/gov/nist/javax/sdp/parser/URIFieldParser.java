package android.gov.nist.javax.sdp.parser;

import defpackage.a27;
import defpackage.s3a;
import defpackage.xgc;
import java.text.ParseException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class URIFieldParser extends SDPParser {
    public URIFieldParser(String str) {
        this.lexer = new a27(str);
    }

    @Override // android.gov.nist.javax.sdp.parser.SDPParser
    public s3a parse() {
        return uriField();
    }

    public xgc uriField() throws ParseException {
        try {
            this.lexer.n(117);
            this.lexer.i();
            this.lexer.n(61);
            this.lexer.i();
            xgc xgcVar = new xgc();
            xgcVar.d = this.lexer.l().trim();
            xgcVar.c = null;
            return xgcVar;
        } catch (Exception unused) {
            throw this.lexer.k();
        }
    }
}
