/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.adapter;

import ab.n;
import ab.n$b;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.drawable.DrawableCreator$Builder;
import com.tn.lib.widget.R$color;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import com.transsion.postdetail.R$dimen;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.helper.a;
import com.transsion.postdetail.ui.adapter.RoomPostContentImageAdapter$convert$1$1;
import com.transsion.postdetail.ui.adapter.j;
import com.transsion.postdetail.ui.adapter.k;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.io.Serializable;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class RoomPostContentImageAdapter
extends BaseQuickAdapter {
    private final int F;
    private final boolean G;
    private final String H;
    private final String I;
    private final PostSubjectItem J;
    private final int K;
    private final int L;
    private final int M;

    /*
     * WARNING - void declaration
     */
    public RoomPostContentImageAdapter(int n8, boolean bl, String string2, String string3, PostSubjectItem postSubjectItem) {
        void var4_5;
        void var3_4;
        void var5_6;
        String string4 = "item";
        Intrinsics.h(var5_6, string4);
        int n9 = R$layout.item_room_post_content_image;
        int n10 = 2;
        super(n9, null, n10, null);
        this.F = n8;
        this.G = bl;
        this.H = var3_4;
        this.I = var4_5;
        this.J = var5_6;
        if (bl) {
            n8 = dk.a.b(300);
        } else {
            n8 = y.e();
            int n11 = dk.a.b(72);
            n8 -= n11;
        }
        this.K = n8;
        this.L = n8 = dk.a.b(78);
        this.M = n8 = dk.a.b(280);
    }

    public static /* synthetic */ void B1(RoomPostContentImageAdapter roomPostContentImageAdapter, BaseViewHolder baseViewHolder, View view) {
        RoomPostContentImageAdapter.F1(roomPostContentImageAdapter, baseViewHolder, view);
    }

    public static /* synthetic */ void C1(RoomPostContentImageAdapter roomPostContentImageAdapter, BaseViewHolder baseViewHolder, Image image, ShapeableImageView shapeableImageView) {
        RoomPostContentImageAdapter.E1(roomPostContentImageAdapter, baseViewHolder, image, shapeableImageView);
    }

    private static final void E1(RoomPostContentImageAdapter object, BaseViewHolder object2, Image image, ShapeableImageView shapeableImageView) {
        object = ((RoomPostContentImageAdapter)object).J;
        boolean bl = ((PostSubjectItem)object).getBuiltIn();
        if (bl) {
            n0 n02 = o0.a(y0.b());
            bl = false;
            object = null;
            RoomPostContentImageAdapter$convert$1$1 roomPostContentImageAdapter$convert$1$1 = new RoomPostContentImageAdapter$convert$1$1(image, shapeableImageView, null);
            int n8 = 3;
            i.d(n02, null, null, roomPostContentImageAdapter$convert$1$1, n8, null);
        } else {
            object = f.a;
            object2 = ((RecyclerView$b0)object2).itemView.getContext();
            Intrinsics.g(object2, "getContext(...)");
            object = ((f$a)object).m((Context)object2);
            object2 = image.getUrl();
            Object object3 = "";
            if (object2 == null) {
                object2 = object3;
            }
            object = ((f$b)object).g((String)object2);
            object2 = image.getThumbnail();
            if (object2 != null) {
                object3 = object2;
            }
            object = ((f$b)object).l((String)object3);
            ((f$b)object).d(shapeableImageView);
        }
    }

    private static final void F1(RoomPostContentImageAdapter roomPostContentImageAdapter, BaseViewHolder baseViewHolder, View view) {
        Intrinsics.e(view);
        int n8 = baseViewHolder.getLayoutPosition();
        List list2 = roomPostContentImageAdapter.getData();
        roomPostContentImageAdapter.G1(view, n8, list2);
    }

    private final void G1(View object, int n8, List object2) {
        Object object3;
        Object object4;
        Object object5 = this.H;
        if (object5 != null) {
            object4 = a.a;
            object3 = this.J;
            String string2 = this.I;
            ((a)object4).o((PostSubjectItem)object3, (String)object5, string2);
        }
        object5 = Result.Companion;
        object4 = ((View)object).getContext();
        object3 = GifImagePreviewActivity.class;
        object5 = new Intent((Context)object4, (Class<?>)object3);
        object4 = "image_list";
        object3 = "null cannot be cast to non-null type java.io.Serializable";
        Intrinsics.f(object2, (String)object3);
        object2 = (Serializable)object2;
        ((Intent)object5).putExtra((String)object4, (Serializable)object2);
        object2 = "CURRENT_ITEM";
        ((Intent)object5).putExtra((String)object2, n8);
        Object object6 = "IS_BUILTIN";
        object2 = this.J;
        boolean bl = ((PostSubjectItem)object2).getBuiltIn();
        ((Intent)object5).putExtra((String)object6, bl);
        object6 = "POST_ID";
        object2 = this.J;
        object2 = ((PostSubjectItem)object2).getPostId();
        ((Intent)object5).putExtra((String)object6, (String)object2);
        object = ((View)object).getContext();
        ((Context)object).startActivity((Intent)object5);
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object6 = Result.Companion;
            Object object7 = ResultKt.a(throwable);
            Result.constructor-impl(object7);
        }
    }

    private final void H1(ImageView imageView, Image serializable) {
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Object object = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams";
        Intrinsics.f(layoutParams, (String)object);
        layoutParams = (ViewGroup.MarginLayoutParams)layoutParams;
        int n8 = this.F;
        int n9 = 1;
        int n10 = -1;
        if (n8 != n9) {
            int n11 = 6;
            n9 = 2;
            if (n8 != n9) {
                ((ViewGroup.MarginLayoutParams)layoutParams).width = n10;
                n8 = this.K;
                n11 = dk.a.b(n11);
                ((ViewGroup.MarginLayoutParams)layoutParams).height = n8 = (n8 - n11) / 3;
            } else {
                ((ViewGroup.MarginLayoutParams)layoutParams).width = n10;
                n8 = this.K;
                n11 = dk.a.b(n11);
                ((ViewGroup.MarginLayoutParams)layoutParams).height = n8 = (n8 - n11) / n9;
            }
        } else {
            object = ((Image)serializable).getHeight();
            int n12 = 0;
            if (object != null) {
                n8 = (Integer)object;
            } else {
                n8 = 0;
                object = null;
            }
            serializable = ((Image)serializable).getWidth();
            if (serializable != null) {
                n12 = (Integer)serializable;
            }
            if (n8 > 0 && n12 > 0) {
                int n13 = n12 / n8;
                if (n13 < n9) {
                    n13 = this.K;
                    n9 = dk.a.b(38);
                    n13 -= n9;
                } else {
                    n13 = this.K;
                }
                ((ViewGroup.MarginLayoutParams)layoutParams).width = n13;
                n8 = n8 * n13 / n12;
                n9 = n13 * 36 / 26;
                if (n8 > n9) {
                    n8 = (n13 *= 36) / 26;
                }
                ((ViewGroup.MarginLayoutParams)layoutParams).height = n8;
            } else {
                int n14;
                ((ViewGroup.MarginLayoutParams)layoutParams).width = n10;
                ((ViewGroup.MarginLayoutParams)layoutParams).height = n14 = this.K;
            }
        }
        imageView.setLayoutParams(layoutParams);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void I1(BaseViewHolder baseViewHolder, ShapeableImageView shapeableImageView) {
        Object object;
        DrawableCreator$Builder drawableCreator$Builder;
        int n8;
        n$b n$b;
        int n9;
        int n10;
        Object object2;
        block33: {
            int n11;
            float f9;
            float f10;
            block27: {
                float f11;
                int n12;
                float f12;
                int n13;
                int n14;
                int n15;
                block28: {
                    float f13;
                    float f14;
                    float f15;
                    block31: {
                        float f16;
                        block32: {
                            float f17;
                            block29: {
                                block30: {
                                    int n16;
                                    int n17;
                                    object2 = baseViewHolder;
                                    n10 = 2;
                                    f10 = 2.8E-45f;
                                    n9 = baseViewHolder.getBindingAdapterPosition();
                                    Resources resources = baseViewHolder.itemView.getResources();
                                    int n18 = R$dimen.corner_radius;
                                    f9 = resources.getDimension(n18);
                                    n$b = n.a();
                                    Intrinsics.g(n$b, "builder(...)");
                                    List list2 = this.getData();
                                    n15 = list2.size();
                                    Locale locale = Locale.getDefault();
                                    n14 = TextUtils.getLayoutDirectionFromLocale(locale);
                                    n13 = 0;
                                    f12 = 0.0f;
                                    n8 = 1;
                                    if (n14 == n8) {
                                        n14 = n8;
                                    } else {
                                        n14 = 0;
                                        locale = null;
                                    }
                                    drawableCreator$Builder = new DrawableCreator$Builder();
                                    n12 = this.F;
                                    n11 = 4;
                                    f15 = 5.6E-45f;
                                    if (n12 == n8) break block27;
                                    f17 = 0.0f;
                                    if (n12 == n10) break block28;
                                    n12 = dk.a.b(n11);
                                    f14 = n12;
                                    if (n9 == 0) {
                                        if (n14 != 0) {
                                            n$b.J(0, f9);
                                            f13 = f14;
                                            n11 = 0;
                                            f15 = 0.0f;
                                        } else {
                                            n$b.E(0, f9);
                                            f15 = f14;
                                            f13 = 0.0f;
                                        }
                                    } else {
                                        n11 = 0;
                                        f15 = 0.0f;
                                        f13 = 0.0f;
                                    }
                                    if (n9 == n10) {
                                        if (n14 != 0) {
                                            n$b.E(0, f9);
                                            f15 = f14;
                                        } else {
                                            n$b.J(0, f9);
                                            f13 = f14;
                                        }
                                    }
                                    if (n9 == (n17 = n15 + -1) && (n16 = n15 % 3) == 0) {
                                        if (n14 != 0) {
                                            n$b.t(0, f9);
                                            n16 = 0;
                                            f16 = 0.0f;
                                            f17 = f14;
                                        } else {
                                            n$b.y(0, f9);
                                            f16 = f14;
                                        }
                                    } else {
                                        n16 = 0;
                                        f16 = 0.0f;
                                    }
                                    n13 = n15 % 3;
                                    if (!(n13 == n8 && n9 == n17 || n13 == n10 && n9 == (n10 = n15 + -2)) && (n13 != 0 || n9 != (n15 += -3))) break block29;
                                    if (n14 == 0) break block30;
                                    n13 = 0;
                                    f12 = 0.0f;
                                    n$b.y(0, f9);
                                    f10 = f14;
                                    f14 = f17;
                                    break block31;
                                }
                                n13 = 0;
                                f12 = 0.0f;
                                n$b.t(0, f9);
                                break block32;
                            }
                            f14 = f17;
                        }
                        f10 = f16;
                    }
                    drawableCreator$Builder.setCornersRadius(f14, f10, f15, f13);
                    break block33;
                }
                if (n9 == 0) {
                    if (n14 != 0) {
                        n$b.J(0, f9);
                        n12 = dk.a.b(n11);
                        f11 = n12;
                        drawableCreator$Builder.setCornersRadius(0.0f, 0.0f, 0.0f, f11);
                    } else {
                        n$b.E(0, f9);
                        n12 = dk.a.b(n11);
                        f11 = n12;
                        drawableCreator$Builder.setCornersRadius(0.0f, 0.0f, f11, 0.0f);
                    }
                }
                if (n9 == n8) {
                    if (n14 != 0) {
                        n$b.E(0, f9);
                        n12 = dk.a.b(n11);
                        f11 = n12;
                        drawableCreator$Builder.setCornersRadius(0.0f, 0.0f, f11, 0.0f);
                    } else {
                        n$b.J(0, f9);
                        n13 = dk.a.b(n11);
                        f12 = n13;
                        drawableCreator$Builder.setCornersRadius(0.0f, 0.0f, 0.0f, f12);
                    }
                }
                if (n9 == (n13 = n15 + -1) && (n13 = n15 % 2) == 0) {
                    if (n14 != 0) {
                        n13 = 0;
                        f12 = 0.0f;
                        n$b.t(0, f9);
                        n12 = dk.a.b(n11);
                        f11 = n12;
                        drawableCreator$Builder.setCornersRadius(f11, 0.0f, 0.0f, 0.0f);
                    } else {
                        n$b.y(0, f9);
                        n13 = dk.a.b(n11);
                        f12 = n13;
                        drawableCreator$Builder.setCornersRadius(0.0f, f12, 0.0f, 0.0f);
                    }
                }
                if (n9 == (n13 = n15 + -2) && n15 >= n10 && (n15 %= n10) == 0) {
                    if (n14 != 0) {
                        object = null;
                        n$b.y(0, f9);
                        n10 = dk.a.b(n11);
                        f10 = n10;
                        drawableCreator$Builder.setCornersRadius(0.0f, f10, 0.0f, 0.0f);
                    } else {
                        object = null;
                        n$b.t(0, f9);
                        n10 = dk.a.b(n11);
                        f10 = n10;
                        drawableCreator$Builder.setCornersRadius(f10, 0.0f, 0.0f, 0.0f);
                    }
                }
                object = Unit.a;
                break block33;
            }
            object = null;
            n$b.q(0, f9);
            n10 = dk.a.b(n11);
            f10 = n10;
            drawableCreator$Builder.setCornersRadius(f10);
        }
        object = ((Context)Utils.a()).getResources();
        n9 = R$color.white_10;
        n10 = ((Resources)object).getColor(n9);
        object = drawableCreator$Builder.setStrokeColor(n10);
        float f18 = dk.a.b(n8);
        object = ((DrawableCreator$Builder)object).setStrokeWidth(f18).build();
        n9 = R$id.v_stroke;
        ((BaseViewHolder)object2).getView(n9).setBackground((Drawable)object);
        object2 = n$b.m();
        object = shapeableImageView;
        shapeableImageView.setShapeAppearanceModel((n)object2);
    }

    protected void D1(BaseViewHolder baseViewHolder, Image object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "item");
        int n8 = R$id.iv_cover;
        ShapeableImageView shapeableImageView = (ShapeableImageView)baseViewHolder.getView(n8);
        this.H1(shapeableImageView, (Image)object);
        this.I1(baseViewHolder, shapeableImageView);
        View view = baseViewHolder.itemView;
        j j8 = new j(this, baseViewHolder, (Image)object, shapeableImageView);
        view.post(j8);
        object = new k(this, baseViewHolder);
        shapeableImageView.setOnClickListener((View.OnClickListener)object);
    }
}

