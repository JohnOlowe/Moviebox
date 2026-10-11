/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.common;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.shorttv.ad.common.STCommonNativeAdHelper;
import com.transsion.shorttv.ad.common.a;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class STCommonNativeAdHelper$showAd$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ r $layoutProvider;
    final /* synthetic */ NativeWrapperAdView $nativeAdView;
    final /* synthetic */ Function1 $showCallback;
    int label;
    final /* synthetic */ STCommonNativeAdHelper this$0;

    STCommonNativeAdHelper$showAd$1(STCommonNativeAdHelper sTCommonNativeAdHelper, Function1 function1, NativeWrapperAdView nativeWrapperAdView, r r8, Continuation continuation) {
        this.this$0 = sTCommonNativeAdHelper;
        this.$showCallback = function1;
        this.$nativeAdView = nativeWrapperAdView;
        this.$layoutProvider = r8;
        super(2, continuation);
    }

    public static /* synthetic */ void a(NativeWrapperAdView nativeWrapperAdView) {
        STCommonNativeAdHelper$showAd$1.d(nativeWrapperAdView);
    }

    /*
     * Exception decompiling
     */
    private static final void d(NativeWrapperAdView var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 6[TRYBLOCK] [6 : 45->49)] java.lang.Throwable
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

    public final Continuation create(Object object, Continuation continuation) {
        STCommonNativeAdHelper sTCommonNativeAdHelper = this.this$0;
        Function1 function1 = this.$showCallback;
        NativeWrapperAdView nativeWrapperAdView = this.$nativeAdView;
        r r8 = this.$layoutProvider;
        object = new STCommonNativeAdHelper$showAd$1(sTCommonNativeAdHelper, function1, nativeWrapperAdView, r8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (STCommonNativeAdHelper$showAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((STCommonNativeAdHelper$showAd$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        boolean bl;
        Object object2;
        block5: {
            Throwable throwable2;
            block4: {
                Object object3;
                String string2;
                String string3;
                Object object4;
                IntrinsicsKt.f();
                int n8 = this.label;
                if (n8 != 0) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                object = this.this$0;
                object2 = this.$showCallback;
                NativeWrapperAdView nativeWrapperAdView = this.$nativeAdView;
                r r8 = this.$layoutProvider;
                try {
                    object4 = Result.Companion;
                    object4 = ur.a.a;
                    string3 = ((STCommonNativeAdHelper)object).o();
                    string2 = "trigger show ad";
                    object3 = STCommonNativeAdHelper.d((STCommonNativeAdHelper)object);
                    object3 = object3 != null ? ((AbsAdBidding)object3).getSceneId() : null;
                }
                catch (Throwable throwable2) {
                    break block4;
                }
                ((ur.a)object4).b(string3, string2, (String)object3);
                STCommonNativeAdHelper.l((STCommonNativeAdHelper)object, (Function1)object2);
                object2 = new WeakReference(nativeWrapperAdView);
                STCommonNativeAdHelper.j((STCommonNativeAdHelper)object, object2);
                object2 = STCommonNativeAdHelper.d((STCommonNativeAdHelper)object);
                object = STCommonNativeAdHelper.b((STCommonNativeAdHelper)object);
                nativeWrapperAdView.bindNativeView((BiddingNativeManager)object2, r8, (BiddingIntermediateMaterialBean)object);
                object = new a(nativeWrapperAdView);
                bl = nativeWrapperAdView.post((Runnable)object);
                object = Boxing.a(bl);
                object = Result.constructor-impl(object);
                break block5;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = this.$showCallback;
        object = Result.exceptionOrNull-impl(object);
        if (object != null && object2 != null) {
            bl = false;
            object = Boxing.a(false);
            object2.invoke(object);
        }
        return Unit.a;
    }
}

