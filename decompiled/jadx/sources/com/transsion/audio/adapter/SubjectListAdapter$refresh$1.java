package com.transsion.audio.adapter;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.audio.R$drawable;
import com.transsion.audio.adapter.SubjectListAdapter;
import com.transsion.moviedetailapi.DownloadItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.audio.adapter.SubjectListAdapter$refresh$1", f = "SubjectListAdapter.kt", l = {75}, m = "invokeSuspend")
/* compiled from: source */
final class SubjectListAdapter$refresh$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ DownloadItem $download;
    final /* synthetic */ BaseViewHolder $holder;
    int label;
    final /* synthetic */ SubjectListAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubjectListAdapter$refresh$1(DownloadItem downloadItem, BaseViewHolder baseViewHolder, SubjectListAdapter subjectListAdapter, Continuation<? super SubjectListAdapter$refresh$1> continuation) {
        super(2, continuation);
        this.$download = downloadItem;
        this.$holder = baseViewHolder;
        this.this$0 = subjectListAdapter;
    }

    /* access modifiers changed from: private */
    public static final void d(DownloadItem downloadItem, ImageView imageView, SubjectListAdapter subjectListAdapter, View view) {
        Integer status = downloadItem.getStatus();
        if (status != null && status.intValue() == 3) {
            imageView.setImageResource(R$drawable.play_progress_bg);
        } else {
            imageView.setImageResource(R$drawable.playing_progress_bg);
        }
        SubjectListAdapter.a H1 = subjectListAdapter.H1();
        if (H1 != null) {
            H1.a(downloadItem);
        }
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubjectListAdapter$refresh$1(this.$download, this.$holder, this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00e2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r12.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0018
            if (r1 != r3) goto L_0x0010
            kotlin.ResultKt.b(r13)
            goto L_0x0034
        L_0x0010:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x0018:
            kotlin.ResultKt.b(r13)
            com.transsion.moviedetailapi.DownloadItem r13 = r12.$download
            java.lang.String r13 = r13.getUrl()
            if (r13 == 0) goto L_0x0037
            com.transsion.audio.adapter.SubjectListAdapter r1 = r12.this$0
            jj.a r1 = r1.G1()
            if (r1 == 0) goto L_0x0037
            r12.label = r3
            java.lang.Object r13 = r1.c(r13, r12)
            if (r13 != r0) goto L_0x0034
            return r0
        L_0x0034:
            com.transsion.baselib.db.audio.AudioBean r13 = (com.transsion.baselib.db.audio.AudioBean) r13
            goto L_0x0038
        L_0x0037:
            r13 = r2
        L_0x0038:
            com.chad.library.adapter.base.viewholder.BaseViewHolder r0 = r12.$holder
            int r1 = com.transsion.audio.R$id.tv_process
            android.view.View r0 = r0.getView(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r4 = 0
            if (r13 == 0) goto L_0x0051
            java.lang.Long r1 = r13.getReadProcess()
            if (r1 == 0) goto L_0x0051
            long r6 = r1.longValue()
            goto L_0x0052
        L_0x0051:
            r6 = r4
        L_0x0052:
            r8 = 1
            if (r13 == 0) goto L_0x0061
            java.lang.Long r1 = r13.getDuration()
            if (r1 == 0) goto L_0x0061
            long r10 = r1.longValue()
            goto L_0x0062
        L_0x0061:
            r10 = r8
        L_0x0062:
            int r1 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r1 > 0) goto L_0x0067
            goto L_0x0068
        L_0x0067:
            r8 = r10
        L_0x0068:
            float r1 = (float) r6
            r4 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 * r4
            float r4 = (float) r8
            float r1 = r1 / r4
            r4 = 100
            float r4 = (float) r4
            float r1 = r1 * r4
            int r1 = (int) r1
            if (r1 < 0) goto L_0x0097
            r4 = 101(0x65, float:1.42E-43)
            if (r1 >= r4) goto L_0x0097
            com.transsion.audio.adapter.SubjectListAdapter r4 = r12.this$0
            android.content.Context r4 = r4.getContext()
            int r5 = com.transsion.audio.R$string.listened
            java.lang.String r4 = r4.getString(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r1)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r0.setText(r4)
        L_0x0097:
            com.chad.library.adapter.base.viewholder.BaseViewHolder r4 = r12.$holder
            int r5 = com.transsion.audio.R$id.pb_subject
            android.view.View r4 = r4.getView(r5)
            android.widget.ProgressBar r4 = (android.widget.ProgressBar) r4
            com.chad.library.adapter.base.viewholder.BaseViewHolder r5 = r12.$holder
            int r6 = com.transsion.audio.R$id.iv_subject
            android.view.View r5 = r5.getView(r6)
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r6 = 0
            r5.setVisibility(r6)
            r7 = 8
            r4.setVisibility(r7)
            int r8 = com.transsion.audio.R$drawable.play_progress_bg
            r5.setImageResource(r8)
            com.transsion.moviedetailapi.DownloadItem r8 = r12.$download
            java.lang.Integer r8 = r8.getStatus()
            if (r8 != 0) goto L_0x00cc
            if (r13 == 0) goto L_0x00cd
            int r13 = r13.getStatus()
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.d(r13)
            goto L_0x00cd
        L_0x00cc:
            r2 = r8
        L_0x00cd:
            if (r2 != 0) goto L_0x00d0
            goto L_0x00e2
        L_0x00d0:
            int r13 = r2.intValue()
            if (r13 != r3) goto L_0x00e2
            java.lang.String r13 = "Not open"
            r0.setText(r13)
            r4.setVisibility(r7)
            r5.setVisibility(r6)
            goto L_0x0129
        L_0x00e2:
            if (r2 != 0) goto L_0x00e5
            goto L_0x00f8
        L_0x00e5:
            int r13 = r2.intValue()
            r3 = 6
            if (r13 != r3) goto L_0x00f8
            java.lang.String r13 = "Finished"
            r0.setText(r13)
            r4.setVisibility(r7)
            r5.setVisibility(r6)
            goto L_0x0129
        L_0x00f8:
            if (r2 != 0) goto L_0x00fb
            goto L_0x010e
        L_0x00fb:
            int r13 = r2.intValue()
            r3 = 7
            if (r13 != r3) goto L_0x010e
            java.lang.String r13 = "ERROR"
            r0.setText(r13)
            r4.setVisibility(r7)
            r5.setVisibility(r6)
            goto L_0x0129
        L_0x010e:
            r4.setVisibility(r6)
            if (r2 != 0) goto L_0x0114
            goto L_0x0121
        L_0x0114:
            int r13 = r2.intValue()
            r0 = 3
            if (r13 != r0) goto L_0x0121
            int r13 = com.transsion.audio.R$drawable.playing_progress_bg
            r5.setImageResource(r13)
            goto L_0x0126
        L_0x0121:
            int r13 = com.transsion.audio.R$drawable.play_progress_bg
            r5.setImageResource(r13)
        L_0x0126:
            r4.setProgress(r1)
        L_0x0129:
            com.transsion.moviedetailapi.DownloadItem r13 = r12.$download
            com.transsion.audio.adapter.SubjectListAdapter r0 = r12.this$0
            com.transsion.audio.adapter.e r1 = new com.transsion.audio.adapter.e
            r1.<init>(r13, r5, r0)
            r5.setOnClickListener(r1)
            kotlin.Unit r13 = kotlin.Unit.f74408a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.audio.adapter.SubjectListAdapter$refresh$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SubjectListAdapter$refresh$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
