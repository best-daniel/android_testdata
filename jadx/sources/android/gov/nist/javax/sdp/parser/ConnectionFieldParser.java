package android.gov.nist.javax.sdp.parser;

import android.javax.sdp.SdpException;
import defpackage.a27;
import defpackage.b27;
import defpackage.hp5;
import defpackage.ob3;
import defpackage.pb3;
import defpackage.s3a;
import java.text.ParseException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class ConnectionFieldParser extends SDPParser {
    public ConnectionFieldParser(String str) {
        this.lexer = new a27(str);
    }

    public ob3 connectionAddress(String str) {
        ob3 ob3Var = new ob3();
        int iIndexOf = str.indexOf("/");
        if (iIndexOf == -1) {
            ob3Var.c = new hp5(str);
            return ob3Var;
        }
        ob3Var.c = new hp5(str.substring(0, iIndexOf));
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf("/", i);
        if (iIndexOf2 == -1) {
            ob3Var.d = Integer.parseInt(str.substring(i).trim());
            return ob3Var;
        }
        ob3Var.d = Integer.parseInt(str.substring(i, iIndexOf2).trim());
        ob3Var.e = Integer.parseInt(str.substring(iIndexOf2 + 1).trim());
        return ob3Var;
    }

    public pb3 connectionField() throws ParseException {
        try {
            this.lexer.n(99);
            this.lexer.i();
            this.lexer.n(61);
            this.lexer.i();
            pb3 pb3Var = new pb3();
            this.lexer.n(4095);
            this.lexer.i();
            b27 b27Var = this.lexer;
            pb3Var.c = b27Var.d.b;
            b27Var.n(4095);
            this.lexer.i();
            b27 b27Var2 = this.lexer;
            String str = b27Var2.d.b;
            if (str == null) {
                throw new SdpException("the type is null");
            }
            pb3Var.d = str;
            b27Var2.i();
            pb3Var.e = connectionAddress(this.lexer.l().trim());
            return pb3Var;
        } catch (Exception unused) {
            throw new ParseException(String.valueOf(this.lexer.a), this.lexer.c);
        }
    }

    @Override // android.gov.nist.javax.sdp.parser.SDPParser
    public s3a parse() {
        return connectionField();
    }
}
