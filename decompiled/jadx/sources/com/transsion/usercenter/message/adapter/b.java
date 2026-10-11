package com.transsion.usercenter.message.adapter;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$color;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.message.UserMessageType;
import com.transsion.usercenter.message.bean.MessageEntity;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.h;
import r6.i;
import rw.b;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0011\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/transsion/usercenter/message/adapter/b;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/usercenter/message/bean/MessageEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "layoutResId", "<init>", "(I)V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/usercenter/message/bean/MessageEntity;)V", "", "type", "D1", "(Ljava/lang/String;)Ljava/lang/String;", "C1", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class b extends BaseQuickAdapter implements i {
    public b() {
        this(0, 1, (DefaultConstructorMarker) null);
    }

    private final void B1(BaseViewHolder baseViewHolder, MessageEntity messageEntity) {
        String str;
        String url;
        View view = baseViewHolder.getView(R$id.iv_avatar);
        Intrinsics.f(view, "null cannot be cast to non-null type com.google.android.material.imageview.ShapeableImageView");
        baseViewHolder.setText(R$id.tv_avatar, (CharSequence) messageEntity.getNickname());
        int i11 = R$id.tv_date;
        b.a aVar = rw.b.f76999a;
        baseViewHolder.setText(i11, (CharSequence) aVar.b(Long.parseLong(messageEntity.getCreatedAt())));
        f.a aVar2 = f.f61182a;
        aVar2.m(getContext()).g(messageEntity.getAvator()).d((ShapeableImageView) view);
        AppCompatTextView appCompatTextView = (AppCompatTextView) baseViewHolder.getView(R$id.tv_content);
        String content = messageEntity.getContent();
        if (content == null || content.length() == 0) {
            appCompatTextView.setVisibility(8);
        } else {
            appCompatTextView.setText(messageEntity.getContent());
            appCompatTextView.setVisibility(0);
        }
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getView(R$id.comment_cover);
        List<Image> commentImages = messageEntity.getCommentImages();
        String str2 = "";
        if (commentImages == null || !(!commentImages.isEmpty())) {
            shapeableImageView.setVisibility(8);
        } else {
            shapeableImageView.setVisibility(0);
            Context context = shapeableImageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b m11 = aVar2.m(context);
            List<Image> commentImages2 = messageEntity.getCommentImages();
            Intrinsics.e(commentImages2);
            String url2 = commentImages2.get(0).getUrl();
            if (url2 == null) {
                url2 = str2;
            }
            m11.g(url2).d(shapeableImageView);
        }
        int i12 = R$id.tv_date;
        String D1 = D1(messageEntity.getType());
        String b11 = aVar.b(Long.parseLong(messageEntity.getCreatedAt()));
        baseViewHolder.setText(i12, (CharSequence) D1 + " " + b11);
        ShapeableImageView shapeableImageView2 = (ShapeableImageView) baseViewHolder.getView(R$id.iv_comment);
        Cover image = messageEntity.getImage();
        if (image != null) {
            str = image.getUrl();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            shapeableImageView2.setVisibility(8);
        } else {
            f.b m12 = aVar2.m(getContext());
            Cover image2 = messageEntity.getImage();
            if (!(image2 == null || (url = image2.getUrl()) == null)) {
                str2 = url;
            }
            m12.g(str2).d(shapeableImageView2);
            shapeableImageView2.setVisibility(0);
        }
        baseViewHolder.setVisible(R$id.view_red_blank, Intrinsics.c(messageEntity.getStatus(), "UNREAD"));
        if (Intrinsics.c(messageEntity.getStatus(), "UNREAD")) {
            baseViewHolder.itemView.setBackgroundColor(androidx.core.content.b.getColor(getContext(), R$color.white_10));
        } else {
            baseViewHolder.itemView.setBackgroundColor(0);
        }
    }

    private final String D1(String str) {
        if (Intrinsics.c(str, UserMessageType.LIKE.getValue())) {
            String string = getContext().getString(R$string.message_like_type);
            Intrinsics.g(string, "getString(...)");
            return string;
        } else if (Intrinsics.c(str, UserMessageType.LIKE_COMMENT.getValue())) {
            String string2 = getContext().getString(R$string.message_like_comment_type);
            Intrinsics.g(string2, "getString(...)");
            return string2;
        } else if (Intrinsics.c(str, UserMessageType.COMMENT.getValue())) {
            String string3 = getContext().getString(R$string.message_comment_type);
            Intrinsics.g(string3, "getString(...)");
            return string3;
        } else if (!Intrinsics.c(str, UserMessageType.REPLY_COMMENT.getValue())) {
            return "";
        } else {
            String string4 = getContext().getString(R$string.message_reply_comment_type);
            Intrinsics.g(string4, "getString(...)");
            return string4;
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void F(BaseViewHolder baseViewHolder, MessageEntity messageEntity) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(messageEntity, WebConstants.FIELD_ITEM);
        B1(baseViewHolder, messageEntity);
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? R$layout.item_room_message : i11);
    }

    public b(int i11) {
        super(i11, (List) null, 2, (DefaultConstructorMarker) null);
    }
}
