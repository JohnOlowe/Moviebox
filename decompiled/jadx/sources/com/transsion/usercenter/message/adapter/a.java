package com.transsion.usercenter.message.adapter;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.h;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.usercenter.R$color;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.message.bean.MessageEntity;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;
import rw.b;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \"2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001#B\u0011\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\rJ\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\rJ\u001d\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001b\u0010\rR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002XD¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001c8\u0002XD¢\u0006\u0006\n\u0004\b \u0010\u001e¨\u0006$"}, d2 = {"Lcom/transsion/usercenter/message/adapter/a;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/usercenter/message/bean/MessageEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "layoutResId", "<init>", "(I)V", "holder", "item", "", "J1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/usercenter/message/bean/MessageEntity;)V", "G1", "K1", "B1", "I1", "D1", "C1", "H1", "Landroid/content/Context;", "context", "", "dpVal", "F1", "(Landroid/content/Context;F)F", "E1", "", "F", "Ljava/lang/String;", "LIKE_ITEM", "G", "LIKE_COMMENT_ITEM", "H", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class a extends BaseQuickAdapter implements i {
    public static final C0767a H = new C0767a((DefaultConstructorMarker) null);
    public static final String I = "SYSTEM";
    public static final String J = "COMMENT";
    public static final String K = "REPLY_COMMENT";
    private final String F;
    private final String G;

    /* renamed from: com.transsion.usercenter.message.adapter.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0767a {
        public /* synthetic */ C0767a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0767a() {
        }
    }

    public a() {
        this(0, 1, (DefaultConstructorMarker) null);
    }

    private final void B1(BaseViewHolder baseViewHolder, MessageEntity messageEntity) {
        baseViewHolder.setText(R$id.tvContent, (CharSequence) messageEntity.getContent());
        I1(baseViewHolder, messageEntity);
        C1(baseViewHolder, messageEntity);
    }

    private final void C1(BaseViewHolder baseViewHolder, MessageEntity messageEntity) {
        SpannableStringBuilder spannableStringBuilder;
        int i11 = R$id.tvContent;
        String content = messageEntity.getContent();
        if (content != null) {
            spannableStringBuilder = rw.a.f76998a.a("", content, h.a(R$color.color_ff999999));
        } else {
            spannableStringBuilder = null;
        }
        baseViewHolder.setText(i11, (CharSequence) spannableStringBuilder);
    }

    private final void D1(BaseViewHolder baseViewHolder, MessageEntity messageEntity) {
        View view = baseViewHolder.getView(R$id.imAvatar);
        Intrinsics.f(view, "null cannot be cast to non-null type com.google.android.material.imageview.ShapeableImageView");
        baseViewHolder.setText(R$id.tvNickName, (CharSequence) messageEntity.getNickname());
        baseViewHolder.setText(R$id.tvTime, (CharSequence) b.f76999a.b(Long.parseLong(messageEntity.getCreatedAt())));
        baseViewHolder.setVisible(R$id.view_red_blank, Intrinsics.c(messageEntity.getStatus(), "UNREAD"));
        int a11 = a0.a(48.0f);
        f.f61182a.m(getContext()).g(messageEntity.getAvator()).m(a11).c(a11).d((ShapeableImageView) view);
    }

    private final void G1(BaseViewHolder baseViewHolder, MessageEntity messageEntity) {
        baseViewHolder.setText(R$id.tvContent, (CharSequence) messageEntity.getContent());
        I1(baseViewHolder, messageEntity);
    }

    private final void H1(BaseViewHolder baseViewHolder, MessageEntity messageEntity) {
        SpannableStringBuilder spannableStringBuilder;
        int i11 = R$id.tvContent;
        String content = messageEntity.getContent();
        if (content != null) {
            spannableStringBuilder = rw.a.f76998a.a("", content, h.a(R$color.color_ff999999));
        } else {
            spannableStringBuilder = null;
        }
        baseViewHolder.setText(i11, (CharSequence) spannableStringBuilder);
    }

    private final void I1(BaseViewHolder baseViewHolder, MessageEntity messageEntity) {
        View view = baseViewHolder.getView(R$id.imCover);
        Intrinsics.f(view, "null cannot be cast to non-null type android.widget.ImageView");
        int a11 = a0.a(56.0f);
        f.f61182a.m(getContext()).g(messageEntity.getPicture()).i(h.a(R$color.color_ff999999)).m(a11).c(a11).j((int) F1(getContext(), 2.0f)).d((ImageView) view);
    }

    private final void J1(BaseViewHolder baseViewHolder, MessageEntity messageEntity) {
        baseViewHolder.setText(R$id.tvContent, (CharSequence) messageEntity.getContent());
    }

    private final void K1(BaseViewHolder baseViewHolder, MessageEntity messageEntity) {
        String type = messageEntity.getType();
        int hashCode = type.hashCode();
        if (hashCode != -1833998801) {
            if (hashCode != 32166346) {
                if (hashCode == 1668381247 && type.equals(J)) {
                    C1(baseViewHolder, messageEntity);
                    I1(baseViewHolder, messageEntity);
                }
            } else if (type.equals(K)) {
                H1(baseViewHolder, messageEntity);
                I1(baseViewHolder, messageEntity);
            }
        } else if (type.equals(I)) {
            baseViewHolder.setText(R$id.tvContent, (CharSequence) messageEntity.getTitle());
            I1(baseViewHolder, messageEntity);
        }
        baseViewHolder.setText(R$id.tvContent, (CharSequence) messageEntity.getContent());
        I1(baseViewHolder, messageEntity);
    }

    /* access modifiers changed from: protected */
    /* renamed from: E1 */
    public void F(BaseViewHolder baseViewHolder, MessageEntity messageEntity) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(messageEntity, WebConstants.FIELD_ITEM);
        D1(baseViewHolder, messageEntity);
        K1(baseViewHolder, messageEntity);
    }

    public final float F1(Context context, float f11) {
        Intrinsics.h(context, "context");
        return TypedValue.applyDimension(1, f11, context.getApplicationContext().getResources().getDisplayMetrics());
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return r6.h.a(this, baseQuickAdapter);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? R$layout.item_message_comment : i11);
    }

    public a(int i11) {
        super(i11, (List) null, 2, (DefaultConstructorMarker) null);
        this.F = "LIKE";
        this.G = "LIKE_COMMENT";
    }
}
