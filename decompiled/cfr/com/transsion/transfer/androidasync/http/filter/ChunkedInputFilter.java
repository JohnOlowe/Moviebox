/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.filter;

import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.http.filter.ChunkedDataException;
import com.transsion.transfer.androidasync.http.filter.ChunkedInputFilter$State;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.t;

public class ChunkedInputFilter
extends t {
    private int g = 0;
    private int h = 0;
    private ChunkedInputFilter$State i;
    ByteBufferList j;

    public ChunkedInputFilter() {
        Object object;
        this.i = object = ChunkedInputFilter$State.CHUNK_LEN;
        this.j = object;
    }

    private boolean O(char c9, char c10) {
        if (c9 != c10) {
            Object object;
            this.i = object = ChunkedInputFilter$State.ERROR;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(c10);
            stringBuilder.append(" was expected, got ");
            stringBuilder.append(c9);
            String string2 = stringBuilder.toString();
            object = new ChunkedDataException(string2);
            this.M((Exception)object);
            return false;
        }
        return true;
    }

    private boolean P(char c9) {
        return this.O(c9, '\r');
    }

    private boolean Q(char c9) {
        return this.O(c9, '\n');
    }

    /*
     * Exception decompiling
     */
    public void F(p var1_1, ByteBufferList var2_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 10[TRYBLOCK] [10 : 143->146)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    protected void M(Exception exception) {
        ChunkedInputFilter$State chunkedInputFilter$State;
        Object object;
        if (exception == null && (object = this.i) != (chunkedInputFilter$State = ChunkedInputFilter$State.COMPLETE)) {
            object = "chunked input ended before final chunk";
            exception = new ChunkedDataException((String)object);
        }
        super.M(exception);
    }
}

