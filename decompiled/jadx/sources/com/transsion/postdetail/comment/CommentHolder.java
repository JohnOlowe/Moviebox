package com.transsion.postdetail.comment;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.util.l;
import com.transsion.baseui.widget.i;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.GifBean;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$string;
import ej.f;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n6.a;
import nh.m;
import uh.b;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\t2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\u0018\u0010*\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010!R\u0018\u0010.\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010!R\u0018\u00100\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010)R\u0018\u00102\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u0010)R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/transsion/postdetail/comment/CommentHolder;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/transsion/postdetail/comment/h0;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "textView", "", "count", "", "q", "(Landroid/widget/TextView;I)V", "Landroid/content/Context;", "context", "position", "", "Lcom/transsion/moviedetailapi/bean/Image;", "imageList", "p", "(Landroid/content/Context;ILjava/util/List;)V", "Ln6/a;", "info", "Lcom/transsion/postdetail/comment/g0;", "clickListener", "d", "(ILn6/a;Lcom/transsion/postdetail/comment/g0;)V", "Landroid/widget/ImageView;", "a", "Landroid/widget/ImageView;", "mAvatarView", "b", "Landroid/widget/TextView;", "mUserNameTV", "Landroidx/appcompat/widget/AppCompatTextView;", "c", "Landroidx/appcompat/widget/AppCompatTextView;", "mCommentContentTV", "mLikeView", "e", "Landroid/view/View;", "mLikeClickView", "f", "mLikeCountTV", "g", "mCommentDataTV", "h", "mReplyView", "i", "mTopLine", "Lcom/google/android/material/imageview/ShapeableImageView;", "j", "Lcom/google/android/material/imageview/ShapeableImageView;", "mCommentCover", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class CommentHolder extends BaseViewHolder implements h0 {

    /* renamed from: a  reason: collision with root package name */
    private ImageView f57575a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f57576b;

    /* renamed from: c  reason: collision with root package name */
    private AppCompatTextView f57577c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f57578d;

    /* renamed from: e  reason: collision with root package name */
    private View f57579e;

    /* renamed from: f  reason: collision with root package name */
    private TextView f57580f;

    /* renamed from: g  reason: collision with root package name */
    private TextView f57581g;

    /* renamed from: h  reason: collision with root package name */
    private View f57582h;

    /* renamed from: i  reason: collision with root package name */
    private View f57583i;

    /* renamed from: j  reason: collision with root package name */
    private ShapeableImageView f57584j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CommentHolder(View view) {
        super(view);
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        this.f57575a = (ImageView) view.findViewById(R$id.item_comment_user_avatar);
        this.f57576b = (TextView) view.findViewById(R$id.item_comment_user_name);
        this.f57577c = (AppCompatTextView) view.findViewById(R$id.item_comment_content);
        this.f57578d = (ImageView) view.findViewById(R$id.item_comment_like_icon);
        this.f57580f = (TextView) view.findViewById(R$id.item_comment_like_count);
        this.f57581g = (TextView) view.findViewById(R$id.item_comment_data);
        this.f57582h = view.findViewById(R$id.item_comment_reply);
        this.f57579e = view.findViewById(R$id.item_comment_like_click_bg);
        this.f57583i = view.findViewById(R$id.item_comment_top_line);
        this.f57584j = (ShapeableImageView) view.findViewById(R$id.comment_cover);
        ImageView imageView = this.f57575a;
        if (imageView != null) {
            imageView.setClipToOutline(true);
            imageView.setOutlineProvider(new i((float) a0.a(16.0f)));
        }
    }

    /* access modifiers changed from: private */
    public static final void k(a aVar, CommentHolder commentHolder, View view) {
        String str;
        CommentHolder commentHolder2 = commentHolder;
        ArrayList arrayList = new ArrayList();
        List<Cover> imageList = ((CommentBean) aVar).getImageList();
        if (imageList != null) {
            for (Cover cover : imageList) {
                Image image = r4;
                Image image2 = new Image((Integer) null, (Integer) null, (String) null, (Integer) null, (String) null, (String) null, (GifBean) null, (String) null, (String) null, 0.0f, 0.0f, 0, 0, 0, 16383, (DefaultConstructorMarker) null);
                if (cover != null) {
                    str = cover.getUrl();
                } else {
                    str = null;
                }
                Image image3 = image;
                image3.setUrl(str);
                arrayList.add(image3);
            }
        }
        Context context = commentHolder2.itemView.getContext();
        Intrinsics.g(context, "getContext(...)");
        commentHolder2.p(context, 1, arrayList);
    }

    /* access modifiers changed from: private */
    public static final void l(g0 g0Var, a aVar, View view) {
        if (g0Var != null) {
            g0Var.Q((CommentBean) aVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void m(CommentHolder commentHolder, a aVar, g0 g0Var, View view) {
        if (!m.f34545a.e()) {
            b.f35468a.d(R$string.base_net_err);
            return;
        }
        ImageView imageView = commentHolder.f57578d;
        if (imageView != null) {
            if (imageView.isEnabled()) {
                imageView.setEnabled(false);
                TextView textView = commentHolder.f57580f;
                if (textView != null) {
                    textView.setEnabled(false);
                }
                CommentBean commentBean = (CommentBean) aVar;
                commentBean.setLikeStatu(Boolean.FALSE);
                if (commentBean.getLikeCnt() > 0) {
                    commentBean.setLikeCnt(commentBean.getLikeCnt() - 1);
                }
            } else {
                imageView.setEnabled(true);
                TextView textView2 = commentHolder.f57580f;
                if (textView2 != null) {
                    textView2.setEnabled(true);
                }
                CommentBean commentBean2 = (CommentBean) aVar;
                commentBean2.setLikeStatu(Boolean.TRUE);
                commentBean2.setLikeCnt(commentBean2.getLikeCnt() + 1);
            }
        }
        CommentBean commentBean3 = (CommentBean) aVar;
        commentHolder.q(commentHolder.f57580f, commentBean3.getLikeCnt());
        if (g0Var != null) {
            g0Var.z(commentBean3);
        }
    }

    /* access modifiers changed from: private */
    public static final void n(g0 g0Var, a aVar, View view) {
        if (g0Var != null) {
            g0Var.G((CommentBean) aVar);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean o(g0 g0Var, a aVar, View view) {
        if (g0Var == null) {
            return true;
        }
        g0Var.P((CommentBean) aVar);
        return true;
    }

    private final void p(Context context, int i11, List list) {
        Intent intent = new Intent(context, GifImagePreviewActivity.class);
        Intrinsics.f(list, "null cannot be cast to non-null type java.io.Serializable");
        intent.putExtra(GifImagePreviewActivity.IMAGE_LIST, (Serializable) list);
        intent.putExtra("CURRENT_ITEM", i11);
        context.startActivity(intent);
    }

    private final void q(TextView textView, int i11) {
        String str;
        if (textView != null) {
            if (i11 > 0) {
                str = t.f57667a.a(i11);
            } else {
                str = "";
            }
            textView.setText(str);
        }
    }

    public void d(int i11, a aVar, g0 g0Var) {
        long j11;
        boolean z10;
        String str;
        if (aVar instanceof CommentBean) {
            CommentBean commentBean = (CommentBean) aVar;
            ImageView imageView = this.f57575a;
            String str2 = "";
            if (imageView != null) {
                f.a aVar2 = f.f61182a;
                Context context = imageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar2.m(context);
                String avatarUrl = commentBean.getAvatarUrl();
                if (avatarUrl == null) {
                    avatarUrl = str2;
                }
                m11.g(avatarUrl).d(imageView);
                imageView.setOnClickListener(new o(g0Var, aVar));
            }
            List<Cover> imageList = commentBean.getImageList();
            boolean z11 = false;
            if (imageList == null || !(!imageList.isEmpty())) {
                ShapeableImageView shapeableImageView = this.f57584j;
                if (shapeableImageView != null) {
                    shapeableImageView.setVisibility(8);
                }
            } else {
                ShapeableImageView shapeableImageView2 = this.f57584j;
                if (shapeableImageView2 != null) {
                    shapeableImageView2.setVisibility(0);
                    f.a aVar3 = f.f61182a;
                    Context context2 = shapeableImageView2.getContext();
                    Intrinsics.g(context2, "getContext(...)");
                    f.b m12 = aVar3.m(context2);
                    List<Cover> imageList2 = commentBean.getImageList();
                    Intrinsics.e(imageList2);
                    Cover cover = imageList2.get(0);
                    if (cover == null || (str = cover.getUrl()) == null) {
                        str = str2;
                    }
                    m12.g(str).d(shapeableImageView2);
                }
            }
            TextView textView = this.f57576b;
            if (textView != null) {
                String nickName = commentBean.getNickName();
                if (nickName != null) {
                    str2 = nickName;
                }
                textView.setText(str2);
            }
            AppCompatTextView appCompatTextView = this.f57577c;
            if (appCompatTextView != null) {
                l.e(appCompatTextView, commentBean.getContent(), (Function2) null);
            }
            ImageView imageView2 = this.f57578d;
            if (imageView2 != null) {
                Boolean likeStatu = commentBean.getLikeStatu();
                if (likeStatu != null) {
                    z10 = likeStatu.booleanValue();
                } else {
                    z10 = false;
                }
                imageView2.setEnabled(z10);
            }
            TextView textView2 = this.f57580f;
            if (textView2 != null) {
                Boolean likeStatu2 = commentBean.getLikeStatu();
                if (likeStatu2 != null) {
                    z11 = likeStatu2.booleanValue();
                }
                textView2.setEnabled(z11);
            }
            q(this.f57580f, commentBean.getLikeCnt());
            TextView textView3 = this.f57581g;
            if (textView3 != null) {
                t tVar = t.f57667a;
                Context context3 = this.itemView.getContext();
                Intrinsics.g(context3, "getContext(...)");
                Long createdAt = commentBean.getCreatedAt();
                if (createdAt != null) {
                    j11 = createdAt.longValue();
                } else {
                    j11 = 0;
                }
                textView3.setText(tVar.c(context3, j11));
            }
            View view = this.f57579e;
            if (view != null) {
                view.setOnClickListener(new p(this, aVar, g0Var));
            }
            this.itemView.setOnClickListener(new q(g0Var, aVar));
            this.itemView.setOnLongClickListener(new r(g0Var, aVar));
            ShapeableImageView shapeableImageView3 = this.f57584j;
            if (shapeableImageView3 != null) {
                shapeableImageView3.setOnClickListener(new s(aVar, this));
            }
        }
    }
}
