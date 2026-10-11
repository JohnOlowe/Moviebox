/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.activity;

import com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UGCVideoDetailActivity this$0;

    UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1(UGCVideoDetailActivity uGCVideoDetailActivity, Continuation continuation) {
        this.this$0 = uGCVideoDetailActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCVideoDetailActivity uGCVideoDetailActivity = this.this$0;
        UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1 uGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1 = new UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1(uGCVideoDetailActivity, continuation);
        uGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1.L$0 = object;
        return uGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCVideoDetailActivity$requestVideoDetailAndCreateFragment$1)object).invokeSuspend(object2);
    }

    /*
     * Exception decompiling
     */
    public final Object invokeSuspend(Object var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 1[TRYBLOCK] [1 : 94->98)] java.lang.Throwable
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

