package com.transsion.player.longvideo.intercept;

import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.baselib.helper.f;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.R$string;
import go.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import ti.n;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.player.longvideo.intercept.PlaybackPremiumTipView$setPreviewing$1$1", f = "PlaybackPremiumTipView.kt", l = {86}, m = "invokeSuspend")
/* compiled from: source */
final class PlaybackPremiumTipView$setPreviewing$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ a $bean;
    final /* synthetic */ a $longVdPlayerBean;
    final /* synthetic */ PlaybackInterceptionManager $manager;
    int label;
    final /* synthetic */ PlaybackPremiumTipView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PlaybackPremiumTipView$setPreviewing$1$1(PlaybackPremiumTipView playbackPremiumTipView, a aVar, a aVar2, PlaybackInterceptionManager playbackInterceptionManager, Continuation<? super PlaybackPremiumTipView$setPreviewing$1$1> continuation) {
        super(2, continuation);
        this.this$0 = playbackPremiumTipView;
        this.$bean = aVar;
        this.$longVdPlayerBean = aVar2;
        this.$manager = playbackInterceptionManager;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlaybackPremiumTipView$setPreviewing$1$1(this.this$0, this.$bean, this.$longVdPlayerBean, this.$manager, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        VipInfo vipInfo;
        Integer requireMemberType;
        String str;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            PlaybackRecordDao access$getPlaybackRecordDao = this.this$0.getPlaybackRecordDao();
            Subject m11 = this.$bean.m();
            if (m11 == null || (str = m11.getSubjectId()) == null) {
                str = "";
            }
            int l11 = this.$longVdPlayerBean.l();
            int e11 = this.$longVdPlayerBean.e();
            this.label = 1;
            obj2 = access$getPlaybackRecordDao.a(str, l11, e11, this);
            if (obj2 == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
            obj2 = obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        PlaybackRecordTable playbackRecordTable = (PlaybackRecordTable) obj2;
        if (playbackRecordTable == null || !playbackRecordTable.getRewardUnlock()) {
            a.C0299a aVar = lg.a.f27369a;
            String i12 = this.$bean.i();
            a.C0299a.f(aVar, "premium_p", "PlaybackPremiumTipView --> onRenderFirstFrame() --> 试看提示 --> pageName = " + i12 + " --> 试看提示", false, 4, (Object) null);
            this.this$0.setVisibility(0);
            this.this$0.getBinding().f61871d.setVisibility(8);
            this.this$0.getBinding().f61870c.setVisibility(0);
            this.this$0.f56975d = n.f63665a.b();
            f.f52521a.h(this.$bean.i(), "player/resolution_upgrade", this.this$0.f56975d, this.$bean.o(), 0);
            Subject m12 = this.$bean.m();
            if (m12 == null || (vipInfo = m12.getVipInfo()) == null || (requireMemberType = vipInfo.getRequireMemberType()) == null || requireMemberType.intValue() != 1) {
                this.this$0.getBinding().f61872e.setText(this.this$0.getContext().getString(R$string.p_v2_hd_previewing));
                this.this$0.getBinding().f61873f.setText(this.this$0.getContext().getString(R$string.p_v2_unlock_hd));
            } else {
                this.this$0.getBinding().f61872e.setText(this.this$0.getContext().getString(R$string.p_v2_previewing));
                this.this$0.getBinding().f61873f.setText(this.this$0.getContext().getString(R$string.p_v2_unlock_full_access));
            }
            this.this$0.g(this.$bean.i(), this.$bean.o(), this.$manager);
        } else {
            a.C0299a aVar2 = lg.a.f27369a;
            String i13 = this.$bean.i();
            a.C0299a.f(aVar2, "premium_p", "PlaybackPremiumTipView --> onRenderFirstFrame() --> 试看提示 --> pageName = " + i13 + " --> 当前已经解锁，不展示提示", false, 4, (Object) null);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PlaybackPremiumTipView$setPreviewing$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
