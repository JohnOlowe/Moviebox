package com.transsion.postdetail.ui.fragment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.layer.local.c0;
import com.transsion.subtitle.VideoSubtitleControl;
import com.transsion.subtitle.h;
import eu.a;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import nh.m;
import so.l;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$setSubtitle$1$1$1", f = "LocalVideoDetailFragment.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class LocalVideoDetailFragment$setSubtitle$1$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ DownloadBean $dBean;
    final /* synthetic */ List<a> $subtitleList;
    int label;
    final /* synthetic */ LocalVideoDetailFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LocalVideoDetailFragment$setSubtitle$1$1$1(List<a> list, LocalVideoDetailFragment localVideoDetailFragment, DownloadBean downloadBean, Continuation<? super LocalVideoDetailFragment$setSubtitle$1$1$1> continuation) {
        super(2, continuation);
        this.$subtitleList = list;
        this.this$0 = localVideoDetailFragment;
        this.$dBean = downloadBean;
    }

    /* access modifiers changed from: private */
    public static final void i(LocalVideoDetailFragment localVideoDetailFragment) {
        localVideoDetailFragment.v2();
    }

    /* access modifiers changed from: private */
    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x0002: MOVE  (r0v2 java.util.Collection) = (r0v0 java.util.List)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    public static final kotlin.Unit j(java.util.List r0, com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment r1, boolean r2) {
        /*
            if (r2 != 0) goto L_0x0022
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x000c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0022
        L_0x000c:
            g4.a r0 = r1.getMViewBinding()
            so.l r0 = (so.l) r0
            if (r0 == 0) goto L_0x0022
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            if (r0 == 0) goto L_0x0022
            com.transsion.postdetail.ui.fragment.x0 r2 = new com.transsion.postdetail.ui.fragment.x0
            r2.<init>(r1)
            r0.post(r2)
        L_0x0022:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$setSubtitle$1$1$1.j(java.util.List, com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment, boolean):kotlin.Unit");
    }

    /* access modifiers changed from: private */
    public static final void k(LocalVideoDetailFragment localVideoDetailFragment) {
        localVideoDetailFragment.v2();
    }

    /* access modifiers changed from: private */
    public static final void l(LocalVideoDetailFragment localVideoDetailFragment) {
        localVideoDetailFragment.v2();
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalVideoDetailFragment$setSubtitle$1$1$1(this.$subtitleList, this.this$0, this.$dBean, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        ConstraintLayout b11;
        l lVar;
        ConstraintLayout b12;
        c0 W0;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            List<a> list = this.$subtitleList;
            if (!(list == null || (W0 = this.this$0.f58390d) == null)) {
                W0.r(list);
            }
            VideoSubtitleControl c12 = this.this$0.N;
            if (c12 != null) {
                c12.h0(this.$subtitleList);
            }
            if (m.f34545a.e()) {
                DownloadBean Q0 = this.this$0.f58411r;
                if (Q0 == null || !Q0.isInnerRes()) {
                    Collection collection = this.$subtitleList;
                    if (!((collection != null && !collection.isEmpty()) || (lVar = (l) this.this$0.getMViewBinding()) == null || (b12 = lVar.getRoot()) == null)) {
                        Boxing.a(b12.post(new u0(this.this$0)));
                    }
                } else {
                    DownloadBean Q02 = this.this$0.f58411r;
                    if (Q02 != null) {
                        DownloadBean downloadBean = this.$dBean;
                        List<a> list2 = this.$subtitleList;
                        LocalVideoDetailFragment localVideoDetailFragment = this.this$0;
                        a.C0299a aVar = lg.a.f27369a;
                        String a11 = com.transsion.baselib.report.a.f52567a.a();
                        String totalTitleName = downloadBean.getTotalTitleName();
                        String subtitleResId = downloadBean.getSubtitleResId();
                        aVar.c(a11, "视频播放开始检测字幕,name:" + totalTitleName + ", subtitleResId:" + subtitleResId, true);
                        h.f2110a.b().e(Q02, new v0(list2, localVideoDetailFragment));
                    }
                }
            } else {
                Collection collection2 = this.$subtitleList;
                if (collection2 == null || collection2.isEmpty()) {
                    a.C0299a aVar2 = lg.a.f27369a;
                    String a12 = com.transsion.baselib.report.a.f52567a.a();
                    String totalTitleName2 = this.$dBean.getTotalTitleName();
                    String subtitleResId2 = this.$dBean.getSubtitleResId();
                    aVar2.c(a12, "展示无字幕ui,name:" + totalTitleName2 + ", subtitleResId:" + subtitleResId2, true);
                    l lVar2 = (l) this.this$0.getMViewBinding();
                    if (!(lVar2 == null || (b11 = lVar2.getRoot()) == null)) {
                        Boxing.a(b11.post(new w0(this.this$0)));
                    }
                }
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LocalVideoDetailFragment$setSubtitle$1$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
