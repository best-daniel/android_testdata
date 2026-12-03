package android.gov.nist.javax.sdp.parser;

import defpackage.a27;
import defpackage.b27;
import defpackage.nt7;
import defpackage.oua;
import defpackage.s3a;
import java.text.ParseException;
import java.util.Vector;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class MediaFieldParser extends SDPParser {
    public MediaFieldParser(String str) {
        this.lexer = new a27(str);
    }

    public nt7 mediaField() {
        char cH;
        try {
            try {
                nt7 nt7Var = new nt7();
                this.lexer.n(109);
                this.lexer.i();
                this.lexer.n(61);
                this.lexer.i();
                this.lexer.n(4095);
                b27 b27Var = this.lexer;
                nt7Var.c = b27Var.d.b;
                b27Var.i();
                this.lexer.n(4095);
                nt7Var.d = Integer.parseInt(this.lexer.d.b);
                this.lexer.i();
                if (this.lexer.c() && this.lexer.h(1) == '\n') {
                    dbg_leave("mediaField");
                    return nt7Var;
                }
                if (this.lexer.h(0) == '/') {
                    this.lexer.a(1);
                    this.lexer.n(4095);
                    nt7Var.e = Integer.parseInt(this.lexer.d.b);
                    this.lexer.i();
                }
                this.lexer.n(4095);
                String str = this.lexer.d.b;
                while (this.lexer.h(0) == '/') {
                    this.lexer.a(1);
                    this.lexer.n(4095);
                    str = str + "/" + this.lexer.d.b;
                }
                nt7Var.f = str;
                this.lexer.i();
                Vector vector = new Vector();
                while (this.lexer.c() && (cH = this.lexer.h(0)) != '\n' && cH != '\r') {
                    this.lexer.i();
                    this.lexer.n(4095);
                    b27 b27Var2 = this.lexer;
                    oua ouaVar = b27Var2.d;
                    b27Var2.i();
                    String strTrim = ouaVar.b.trim();
                    if (!strTrim.equals("")) {
                        vector.add(strTrim);
                    }
                }
                nt7Var.g = vector;
                dbg_leave("mediaField");
                return nt7Var;
            } catch (Exception e) {
                e.printStackTrace();
                throw new ParseException(String.valueOf(this.lexer.a), this.lexer.c);
            }
        } catch (Throwable th) {
            dbg_leave("mediaField");
            throw th;
        }
    }

    @Override // android.gov.nist.javax.sdp.parser.SDPParser
    public s3a parse() {
        return mediaField();
    }
}
