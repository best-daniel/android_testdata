package android.gov.nist.javax.sdp.parser;

import defpackage.a27;
import defpackage.g86;
import defpackage.s3a;
import java.text.ParseException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class InformationFieldParser extends SDPParser {
    public InformationFieldParser(String str) {
        this.lexer = new a27(str);
    }

    public g86 informationField() throws ParseException {
        try {
            this.lexer.n(105);
            this.lexer.i();
            this.lexer.n(61);
            this.lexer.i();
            g86 g86Var = new g86();
            g86Var.c = this.lexer.l().trim();
            return g86Var;
        } catch (Exception unused) {
            throw new ParseException(String.valueOf(this.lexer.a), this.lexer.c);
        }
    }

    @Override // android.gov.nist.javax.sdp.parser.SDPParser
    public s3a parse() {
        return informationField();
    }
}
