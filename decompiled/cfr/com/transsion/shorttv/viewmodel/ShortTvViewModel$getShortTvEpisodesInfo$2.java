/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ShortTvViewModel$getShortTvEpisodesInfo$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $selectEp;
    final /* synthetic */ int $start;
    final /* synthetic */ String $subjectId;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$getShortTvEpisodesInfo$2(int n8, ShortTvViewModel shortTvViewModel, String string2, int n9, Continuation continuation) {
        this.$start = n8;
        this.this$0 = shortTvViewModel;
        this.$subjectId = string2;
        this.$selectEp = n9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        int n8 = this.$start;
        ShortTvViewModel shortTvViewModel = this.this$0;
        String string2 = this.$subjectId;
        int n9 = this.$selectEp;
        object = new ShortTvViewModel$getShortTvEpisodesInfo$2(n8, shortTvViewModel, string2, n9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$getShortTvEpisodesInfo$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$getShortTvEpisodesInfo$2)object).invokeSuspend(object2);
    }

    /*
     * Exception decompiling
     */
    public final Object invokeSuspend(Object var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 1[TRYBLOCK] [1 : 145->149)] java.lang.Throwable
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
}

