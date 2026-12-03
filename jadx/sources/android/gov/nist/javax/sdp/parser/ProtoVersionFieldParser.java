package android.gov.nist.javax.sdp.parser;

import defpackage.a27;
import defpackage.ie9;
import defpackage.s3a;
import java.text.ParseException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class ProtoVersionFieldParser extends SDPParser {
    public ProtoVersionFieldParser(String str) {
        this.lexer = new a27(str);
    }

    @Override // android.gov.nist.javax.sdp.parser.SDPParser
    public s3a parse() {
        return protoVersionField();
    }

    public ie9 protoVersionField() throws ParseException {
        try {
            this.lexer.n(118);
            this.lexer.i();
            this.lexer.n(61);
            this.lexer.i();
            ie9 ie9Var = new ie9();
            this.lexer.n(4095);
            ie9Var.c = Integer.parseInt(this.lexer.d.b);
            this.lexer.i();
            return ie9Var;
        } catch (Exception unused) {
            throw this.lexer.k();
        }
    }
}
