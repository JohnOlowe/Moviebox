package com.transsion.postdetail.ui.adapter;

import ab.n;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.drawable.DrawableCreator;
import com.tn.lib.widget.R$color;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import com.transsion.postdetail.R$dimen;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.web.api.WebConstants;
import dk.a;
import ej.f;
import java.io.Serializable;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B3\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010\n\u001a\u0004\u0018\u00010\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010&R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010\"R\u0014\u0010,\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010\"R\u0014\u0010.\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010\"¨\u0006/"}, d2 = {"Lcom/transsion/postdetail/ui/adapter/RoomPostContentImageAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/Image;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "spanCount", "", "isTablet", "", "pageName", "pageFrom", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "item", "<init>", "(IZLjava/lang/String;Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "Landroid/view/View;", "view", "position", "", "imageList", "", "G1", "(Landroid/view/View;ILjava/util/List;)V", "Landroid/widget/ImageView;", "ivCover", "H1", "(Landroid/widget/ImageView;Lcom/transsion/moviedetailapi/bean/Image;)V", "holder", "Lcom/google/android/material/imageview/ShapeableImageView;", "I1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/google/android/material/imageview/ShapeableImageView;)V", "D1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/Image;)V", "F", "I", "G", "Z", "H", "Ljava/lang/String;", "J", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "K", "rootWidth", "L", "dp78", "M", "dp280", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RoomPostContentImageAdapter extends BaseQuickAdapter {
    private final int F;
    private final boolean G;
    private final String H;
    private final String I;
    private final PostSubjectItem J;
    private final int K;
    private final int L;
    private final int M;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RoomPostContentImageAdapter(int i11, boolean z10, String str, String str2, PostSubjectItem postSubjectItem) {
        super(R$layout.item_room_post_content_image, (List) null, 2, (DefaultConstructorMarker) null);
        int i12;
        Intrinsics.h(postSubjectItem, WebConstants.FIELD_ITEM);
        this.F = i11;
        this.G = z10;
        this.H = str;
        this.I = str2;
        this.J = postSubjectItem;
        if (z10) {
            i12 = a.b(300);
        } else {
            i12 = y.e() - a.b(72);
        }
        this.K = i12;
        this.L = a.b(78);
        this.M = a.b(280);
    }

    /* access modifiers changed from: private */
    public static final void E1(RoomPostContentImageAdapter roomPostContentImageAdapter, BaseViewHolder baseViewHolder, Image image, ShapeableImageView shapeableImageView) {
        if (roomPostContentImageAdapter.J.getBuiltIn()) {
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new RoomPostContentImageAdapter$convert$1$1(image, shapeableImageView, (Continuation<? super RoomPostContentImageAdapter$convert$1$1>) null), 3, (Object) null);
            return;
        }
        f.a aVar = f.f61182a;
        Context context = baseViewHolder.itemView.getContext();
        Intrinsics.g(context, "getContext(...)");
        f.b m11 = aVar.m(context);
        String url = image.getUrl();
        String str = "";
        if (url == null) {
            url = str;
        }
        f.b g11 = m11.g(url);
        String thumbnail = image.getThumbnail();
        if (thumbnail != null) {
            str = thumbnail;
        }
        g11.l(str).d(shapeableImageView);
    }

    /* access modifiers changed from: private */
    public static final void F1(RoomPostContentImageAdapter roomPostContentImageAdapter, BaseViewHolder baseViewHolder, View view) {
        Intrinsics.e(view);
        roomPostContentImageAdapter.G1(view, baseViewHolder.getLayoutPosition(), roomPostContentImageAdapter.getData());
    }

    private final void G1(View view, int i11, List<Image> list) {
        String str = this.H;
        if (str != null) {
            com.transsion.postdetail.helper.a.f57755a.o(this.J, str, this.I);
        }
        try {
            Result.Companion companion = Result.Companion;
            Intent intent = new Intent(view.getContext(), GifImagePreviewActivity.class);
            Intrinsics.f(list, "null cannot be cast to non-null type java.io.Serializable");
            intent.putExtra(GifImagePreviewActivity.IMAGE_LIST, (Serializable) list);
            intent.putExtra("CURRENT_ITEM", i11);
            intent.putExtra(GifImagePreviewActivity.IS_BUILTIN, this.J.getBuiltIn());
            intent.putExtra(GifImagePreviewActivity.POST_ID, this.J.getPostId());
            view.getContext().startActivity(intent);
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    private final void H1(ImageView imageView, Image image) {
        int i11;
        int i12;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i13 = this.F;
        if (i13 == 1) {
            Integer height = image.getHeight();
            int i14 = 0;
            if (height != null) {
                i11 = height.intValue();
            } else {
                i11 = 0;
            }
            Integer width = image.getWidth();
            if (width != null) {
                i14 = width.intValue();
            }
            if (i11 <= 0 || i14 <= 0) {
                marginLayoutParams.width = -1;
                marginLayoutParams.height = this.K;
            } else {
                if (i14 / i11 < 1) {
                    i12 = this.K - a.b(38);
                } else {
                    i12 = this.K;
                }
                marginLayoutParams.width = i12;
                int i15 = (i11 * i12) / i14;
                if (i15 > (i12 * 36) / 26) {
                    i15 = (i12 * 36) / 26;
                }
                marginLayoutParams.height = i15;
            }
        } else if (i13 != 2) {
            marginLayoutParams.width = -1;
            marginLayoutParams.height = (this.K - a.b(6)) / 3;
        } else {
            marginLayoutParams.width = -1;
            marginLayoutParams.height = (this.K - a.b(6)) / 2;
        }
        imageView.setLayoutParams(marginLayoutParams);
    }

    private final void I1(BaseViewHolder baseViewHolder, ShapeableImageView shapeableImageView) {
        boolean z10;
        float f11;
        float f12;
        float f13;
        float f14;
        BaseViewHolder baseViewHolder2 = baseViewHolder;
        int bindingAdapterPosition = baseViewHolder.getBindingAdapterPosition();
        float dimension = baseViewHolder2.itemView.getResources().getDimension(R$dimen.corner_radius);
        n.b a11 = n.a();
        Intrinsics.g(a11, "builder(...)");
        int size = getData().size();
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        DrawableCreator.Builder builder = new DrawableCreator.Builder();
        int i11 = this.F;
        if (i11 != 1) {
            float f15 = 0.0f;
            if (i11 != 2) {
                float b11 = (float) a.b(4);
                if (bindingAdapterPosition != 0) {
                    f12 = 0.0f;
                    f11 = 0.0f;
                } else if (z10) {
                    a11.J(0, dimension);
                    f11 = b11;
                    f12 = 0.0f;
                } else {
                    a11.E(0, dimension);
                    f12 = b11;
                    f11 = 0.0f;
                }
                if (bindingAdapterPosition == 2) {
                    if (z10) {
                        a11.E(0, dimension);
                        f12 = b11;
                    } else {
                        a11.J(0, dimension);
                        f11 = b11;
                    }
                }
                int i12 = size - 1;
                if (bindingAdapterPosition != i12 || size % 3 != 0) {
                    f13 = 0.0f;
                } else if (z10) {
                    a11.t(0, dimension);
                    f13 = 0.0f;
                    f15 = b11;
                } else {
                    a11.y(0, dimension);
                    f13 = b11;
                }
                int i13 = size % 3;
                if ((i13 != 1 || bindingAdapterPosition != i12) && ((i13 != 2 || bindingAdapterPosition != size - 2) && (i13 != 0 || bindingAdapterPosition != size - 3))) {
                    b11 = f15;
                } else if (z10) {
                    a11.y(0, dimension);
                    f14 = b11;
                    b11 = f15;
                    builder.setCornersRadius(b11, f14, f12, f11);
                } else {
                    a11.t(0, dimension);
                }
                f14 = f13;
                builder.setCornersRadius(b11, f14, f12, f11);
            } else {
                if (bindingAdapterPosition == 0) {
                    if (z10) {
                        a11.J(0, dimension);
                        builder.setCornersRadius(0.0f, 0.0f, 0.0f, (float) a.b(4));
                    } else {
                        a11.E(0, dimension);
                        builder.setCornersRadius(0.0f, 0.0f, (float) a.b(4), 0.0f);
                    }
                }
                if (bindingAdapterPosition == 1) {
                    if (z10) {
                        a11.E(0, dimension);
                        builder.setCornersRadius(0.0f, 0.0f, (float) a.b(4), 0.0f);
                    } else {
                        a11.J(0, dimension);
                        builder.setCornersRadius(0.0f, 0.0f, 0.0f, (float) a.b(4));
                    }
                }
                if (bindingAdapterPosition == size - 1 && size % 2 == 0) {
                    if (z10) {
                        a11.t(0, dimension);
                        builder.setCornersRadius((float) a.b(4), 0.0f, 0.0f, 0.0f);
                    } else {
                        a11.y(0, dimension);
                        builder.setCornersRadius(0.0f, (float) a.b(4), 0.0f, 0.0f);
                    }
                }
                if (bindingAdapterPosition == size - 2 && size >= 2 && size % 2 == 0) {
                    if (z10) {
                        a11.y(0, dimension);
                        builder.setCornersRadius(0.0f, (float) a.b(4), 0.0f, 0.0f);
                    } else {
                        a11.t(0, dimension);
                        builder.setCornersRadius((float) a.b(4), 0.0f, 0.0f, 0.0f);
                    }
                }
                Unit unit = Unit.f74408a;
            }
        } else {
            a11.q(0, dimension);
            builder.setCornersRadius((float) a.b(4));
        }
        baseViewHolder2.getView(R$id.v_stroke).setBackground(builder.setStrokeColor(Utils.a().getResources().getColor(R$color.white_10)).setStrokeWidth((float) a.b(1)).build());
        shapeableImageView.setShapeAppearanceModel(a11.m());
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public void F(BaseViewHolder baseViewHolder, Image image) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(image, WebConstants.FIELD_ITEM);
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getView(R$id.iv_cover);
        H1(shapeableImageView, image);
        I1(baseViewHolder, shapeableImageView);
        baseViewHolder.itemView.post(new j(this, baseViewHolder, image, shapeableImageView));
        shapeableImageView.setOnClickListener(new k(this, baseViewHolder));
    }
}
