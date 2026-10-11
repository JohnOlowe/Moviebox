/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class GetInStationSubtitleListTask$download$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $ep;
    final /* synthetic */ int $episode;
    final /* synthetic */ String $ops;
    final /* synthetic */ int $resStreamType;
    final /* synthetic */ String $resourceId;
    final /* synthetic */ Function1 $resultCallback;
    final /* synthetic */ int $se;
    final /* synthetic */ String $shortTvMiniId;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ String $subjectName;
    final /* synthetic */ String $videoResourceId;
    int I$0;
    int I$1;
    int I$2;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    GetInStationSubtitleListTask$download$1(int n8, String string2, String string3, String string4, int n9, String string5, int n10, Function1 function1, String string6, int n11, String string7, Continuation continuation) {
        this.$resStreamType = n8;
        this.$subjectId = string2;
        this.$videoResourceId = string3;
        this.$shortTvMiniId = string4;
        this.$episode = n9;
        this.$resourceId = string5;
        this.$ep = n10;
        this.$resultCallback = function1;
        this.$subjectName = string6;
        this.$se = n11;
        this.$ops = string7;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        int n8 = this.$resStreamType;
        String string2 = this.$subjectId;
        String string3 = this.$videoResourceId;
        String string4 = this.$shortTvMiniId;
        int n9 = this.$episode;
        String string5 = this.$resourceId;
        int n10 = this.$ep;
        Function1 function1 = this.$resultCallback;
        String string6 = this.$subjectName;
        int n11 = this.$se;
        String string7 = this.$ops;
        GetInStationSubtitleListTask$download$1 getInStationSubtitleListTask$download$1 = new GetInStationSubtitleListTask$download$1(n8, string2, string3, string4, n9, string5, n10, function1, string6, n11, string7, continuation);
        getInStationSubtitleListTask$download$1.L$0 = object;
        return getInStationSubtitleListTask$download$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (GetInStationSubtitleListTask$download$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((GetInStationSubtitleListTask$download$1)object).invokeSuspend(object2);
    }

    /*
     * Exception decompiling
     */
    public final Object invokeSuspend(Object var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 1[TRYBLOCK] [1 : 210->214)] java.lang.Throwable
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

