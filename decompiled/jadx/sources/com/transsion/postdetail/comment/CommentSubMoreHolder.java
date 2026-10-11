package com.transsion.postdetail.comment;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$string;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/transsion/postdetail/comment/CommentSubMoreHolder;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/transsion/postdetail/comment/h0;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", "position", "Ln6/a;", "info", "Lcom/transsion/postdetail/comment/g0;", "clickListener", "", "d", "(ILn6/a;Lcom/transsion/postdetail/comment/g0;)V", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "mTipTextTV", "b", "Landroid/view/View;", "mTipLayout", "Landroid/widget/ProgressBar;", "c", "Landroid/widget/ProgressBar;", "mLoadingProgressBar", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CommentSubMoreHolder extends BaseViewHolder implements h0 {

    /* renamed from: a  reason: collision with root package name */
    private TextView f57596a;

    /* renamed from: b  reason: collision with root package name */
    private View f57597b;

    /* renamed from: c  reason: collision with root package name */
    private ProgressBar f57598c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CommentSubMoreHolder(View view) {
        super(view);
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        this.f57596a = (TextView) view.findViewById(R$id.item_comment_sub_more_txt);
        this.f57597b = view.findViewById(R$id.item_comment_sub_more_layout);
        this.f57598c = (ProgressBar) view.findViewById(R$id.item_comment_sub_more_loading);
    }

    /* access modifiers changed from: private */
    public static final void g(CommentSubMoreHolder commentSubMoreHolder, a aVar, g0 g0Var, View view) {
        View view2 = commentSubMoreHolder.f57597b;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        ProgressBar progressBar = commentSubMoreHolder.f57598c;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        qo.a aVar2 = (qo.a) aVar;
        aVar2.g(true);
        if (g0Var != null) {
            g0Var.T(aVar2, 5);
        }
    }

    public void d(int i11, a aVar, g0 g0Var) {
        if (aVar instanceof qo.a) {
            qo.a aVar2 = (qo.a) aVar;
            int max = Math.max(aVar2.e() - aVar2.b(), 0);
            if (max <= 0) {
                this.itemView.setVisibility(8);
                return;
            }
            this.itemView.setVisibility(0);
            String string = this.itemView.getResources().getString(R$string.comment_sub_more_tip, new Object[]{Integer.valueOf(max)});
            Intrinsics.g(string, "getString(...)");
            TextView textView = this.f57596a;
            if (textView != null) {
                textView.setText(string);
            }
            if (aVar2.f()) {
                View view = this.f57597b;
                if (view != null) {
                    view.setVisibility(8);
                }
                ProgressBar progressBar = this.f57598c;
                if (progressBar != null) {
                    progressBar.setVisibility(0);
                }
            } else {
                View view2 = this.f57597b;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                ProgressBar progressBar2 = this.f57598c;
                if (progressBar2 != null) {
                    progressBar2.setVisibility(8);
                }
            }
            View view3 = this.f57597b;
            if (view3 == null || view3.getVisibility() != 0) {
                View view4 = this.f57597b;
                if (view4 != null) {
                    view4.setOnClickListener((View.OnClickListener) null);
                    return;
                }
                return;
            }
            View view5 = this.f57597b;
            if (view5 != null) {
                view5.setOnClickListener(new a0(this, aVar, g0Var));
            }
        }
    }
}
