package com.transsion.postdetail.comment;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$color;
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
import kotlin.text.StringsKt;
import n6.a;
import nh.m;
import uh.b;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000f2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010 \u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010$R\u0018\u0010.\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u0010'R\u0018\u00104\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u0010'R\u0018\u00106\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u0010'R\u0018\u00108\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u0010-R\u0018\u0010;\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010:¨\u0006<"}, d2 = {"Lcom/transsion/postdetail/comment/CommentSubHolder;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/transsion/postdetail/comment/h0;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", "text", "target", "Landroid/text/SpannableString;", "k", "(Ljava/lang/String;Ljava/lang/String;)Landroid/text/SpannableString;", "Landroid/widget/TextView;", "textView", "", "count", "", "r", "(Landroid/widget/TextView;I)V", "Landroid/content/Context;", "context", "position", "", "Lcom/transsion/moviedetailapi/bean/Image;", "imageList", "q", "(Landroid/content/Context;ILjava/util/List;)V", "Ln6/a;", "info", "Lcom/transsion/postdetail/comment/g0;", "clickListener", "d", "(ILn6/a;Lcom/transsion/postdetail/comment/g0;)V", "Landroid/widget/ImageView;", "a", "Landroid/widget/ImageView;", "mAvatarView", "b", "Landroid/widget/TextView;", "mUserNameTV", "c", "mCommentContentTV", "mLikeView", "e", "Landroid/view/View;", "mLikeClickView", "f", "mReplyArrowIv", "g", "mReplyUserNameTv", "h", "mLikeCountTV", "i", "mCommentDataTV", "j", "mReplyView", "Lcom/google/android/material/imageview/ShapeableImageView;", "Lcom/google/android/material/imageview/ShapeableImageView;", "mSubCommentCover", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class CommentSubHolder extends BaseViewHolder implements h0 {

    /* renamed from: a  reason: collision with root package name */
    private ImageView f57585a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f57586b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f57587c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f57588d;

    /* renamed from: e  reason: collision with root package name */
    private View f57589e;

    /* renamed from: f  reason: collision with root package name */
    private View f57590f;

    /* renamed from: g  reason: collision with root package name */
    private TextView f57591g;

    /* renamed from: h  reason: collision with root package name */
    private TextView f57592h;

    /* renamed from: i  reason: collision with root package name */
    private TextView f57593i;

    /* renamed from: j  reason: collision with root package name */
    private View f57594j;

    /* renamed from: k  reason: collision with root package name */
    private ShapeableImageView f57595k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CommentSubHolder(View view) {
        super(view);
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        this.f57585a = (ImageView) view.findViewById(R$id.item_comment_sub_user_avatar);
        this.f57586b = (TextView) view.findViewById(R$id.item_comment_sub_user_name);
        this.f57587c = (TextView) view.findViewById(R$id.item_comment_sub_content);
        this.f57588d = (ImageView) view.findViewById(R$id.item_comment_sub_like_icon);
        this.f57592h = (TextView) view.findViewById(R$id.item_comment_sub_like_count);
        this.f57593i = (TextView) view.findViewById(R$id.item_comment_sub_data);
        this.f57594j = view.findViewById(R$id.item_comment_sub_reply);
        this.f57590f = view.findViewById(R$id.iv_comment_reply);
        this.f57591g = (TextView) view.findViewById(R$id.tv_comment_sub_reply_user_name);
        this.f57589e = view.findViewById(R$id.item_comment_sub_like_click_bg);
        this.f57595k = (ShapeableImageView) view.findViewById(R$id.sub_comment_cover);
        ImageView imageView = this.f57585a;
        if (imageView != null) {
            imageView.setClipToOutline(true);
            imageView.setOutlineProvider(new i((float) a0.a(10.0f)));
        }
    }

    private final SpannableString k(String str, String str2) {
        int o02 = StringsKt.o0(str, str2, 0, false, 6, (Object) null);
        SpannableString spannableString = new SpannableString(str);
        if (o02 >= 0) {
            spannableString.setSpan(new ForegroundColorSpan(Utils.a().getResources().getColor(R$color.white_60)), o02, str2.length() + o02, 33);
        }
        return spannableString;
    }

    /* access modifiers changed from: private */
    public static final void l(a aVar, CommentSubHolder commentSubHolder, View view) {
        String str;
        CommentSubHolder commentSubHolder2 = commentSubHolder;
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
        Context context = commentSubHolder2.itemView.getContext();
        Intrinsics.g(context, "getContext(...)");
        commentSubHolder2.q(context, 1, arrayList);
    }

    /* access modifiers changed from: private */
    public static final void m(g0 g0Var, a aVar, View view) {
        if (g0Var != null) {
            g0Var.Q((CommentBean) aVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void n(CommentSubHolder commentSubHolder, g0 g0Var, a aVar, View view) {
        if (!m.f34545a.e()) {
            b.f35468a.d(R$string.base_net_err);
            return;
        }
        ImageView imageView = commentSubHolder.f57588d;
        if (imageView != null) {
            if (imageView.isEnabled()) {
                imageView.setEnabled(false);
                TextView textView = commentSubHolder.f57592h;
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
                CommentBean commentBean2 = (CommentBean) aVar;
                commentBean2.setLikeStatu(Boolean.TRUE);
                commentBean2.setLikeCnt(commentBean2.getLikeCnt() + 1);
                TextView textView2 = commentSubHolder.f57592h;
                if (textView2 != null) {
                    textView2.setEnabled(true);
                }
            }
            commentSubHolder.r(commentSubHolder.f57592h, ((CommentBean) aVar).getLikeCnt());
        }
        if (g0Var != null) {
            g0Var.z((CommentBean) aVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void o(g0 g0Var, a aVar, View view) {
        if (g0Var != null) {
            g0Var.G((CommentBean) aVar);
        }
    }

    /* access modifiers changed from: private */
    public static final boolean p(g0 g0Var, a aVar, View view) {
        if (g0Var == null) {
            return true;
        }
        g0Var.P((CommentBean) aVar);
        return true;
    }

    private final void q(Context context, int i11, List list) {
        Intent intent = new Intent(context, GifImagePreviewActivity.class);
        Intrinsics.f(list, "null cannot be cast to non-null type java.io.Serializable");
        intent.putExtra(GifImagePreviewActivity.IMAGE_LIST, (Serializable) list);
        intent.putExtra("CURRENT_ITEM", i11);
        context.startActivity(intent);
    }

    private final void r(TextView textView, int i11) {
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
        String replyedNickName;
        String str;
        if (aVar instanceof CommentBean) {
            CommentBean commentBean = (CommentBean) aVar;
            ImageView imageView = this.f57585a;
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
                imageView.setOnClickListener(new v(g0Var, aVar));
            }
            List<Cover> imageList = commentBean.getImageList();
            boolean z10 = false;
            if (imageList == null || !(!imageList.isEmpty())) {
                ShapeableImageView shapeableImageView = this.f57595k;
                if (shapeableImageView != null) {
                    shapeableImageView.setVisibility(8);
                }
            } else {
                ShapeableImageView shapeableImageView2 = this.f57595k;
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
            TextView textView = this.f57586b;
            if (textView != null) {
                String nickName = commentBean.getNickName();
                if (nickName == null) {
                    nickName = str2;
                }
                textView.setText(nickName);
            }
            TextView textView2 = this.f57587c;
            if (textView2 != null) {
                l.e(textView2, commentBean.getContent(), (Function2) null);
                if (commentBean.getRootCommentId() == null || Intrinsics.c(commentBean.getRootCommentId(), commentBean.getReplyedCommentId()) || (replyedNickName = commentBean.getReplyedNickName()) == null || replyedNickName.length() == 0 || Intrinsics.c(commentBean.getReplyedCommentId(), "0")) {
                    textView2.setText(commentBean.getContent());
                } else {
                    String str3 = textView2.getContext().getString(R$string.comment_reply) + " " + commentBean.getReplyedNickName() + " " + commentBean.getContent();
                    String replyedNickName2 = commentBean.getReplyedNickName();
                    if (replyedNickName2 != null) {
                        str2 = replyedNickName2;
                    }
                    textView2.setText(k(str3, str2));
                }
            }
            r(this.f57592h, commentBean.getLikeCnt());
            ImageView imageView2 = this.f57588d;
            if (imageView2 != null) {
                Boolean likeStatu = commentBean.getLikeStatu();
                if (likeStatu != null) {
                    z10 = likeStatu.booleanValue();
                }
                imageView2.setEnabled(z10);
            }
            TextView textView3 = this.f57593i;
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
            View view = this.f57589e;
            if (view != null) {
                view.setOnClickListener(new w(this, g0Var, aVar));
            }
            this.itemView.setOnClickListener(new x(g0Var, aVar));
            this.itemView.setOnLongClickListener(new y(g0Var, aVar));
            ShapeableImageView shapeableImageView3 = this.f57595k;
            if (shapeableImageView3 != null) {
                shapeableImageView3.setOnClickListener(new z(aVar, this));
            }
        }
    }
}
