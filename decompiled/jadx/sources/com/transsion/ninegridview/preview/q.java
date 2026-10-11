package com.transsion.ninegridview.preview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager.widget.PagerAdapter;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.R$drawable;
import com.transsion.ninegridview.R$id;
import com.transsion.ninegridview.R$layout;
import com.transsion.photoview.PhotoView;
import com.transsion.photoview.i;
import ej.f;
import java.util.List;
import oh.h;

/* compiled from: source */
public class q extends PagerAdapter {

    /* renamed from: a  reason: collision with root package name */
    private final List f56625a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final Context f56626b;

    /* renamed from: c  reason: collision with root package name */
    private View f56627c;

    /* compiled from: source */
    class a implements i {
        a() {
        }

        public void a() {
            ((ImagePreviewActivity) q.this.f56626b).finish();
        }
    }

    public q(Context context, List list) {
        this.f56625a = list;
        this.f56626b = context;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        ((ImagePreviewActivity) this.f56626b).finishActivityAnim();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        ((ImagePreviewActivity) this.f56626b).finishActivityAnim();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(ImageInfo imageInfo, PhotoView photoView) {
        try {
            f.b m11 = f.f61182a.m(this.f56626b);
            String str = imageInfo.bigImageUrl;
            if (str == null) {
                str = "";
            }
            m11.g(str).i(R$drawable.ic_default_color).j(0).f(true).l(imageInfo.thumbnailUrl).e(true).k(false).h(false).d(photoView);
        } catch (Exception unused) {
        }
    }

    public void destroyItem(ViewGroup viewGroup, int i11, Object obj) {
        viewGroup.removeView((View) obj);
    }

    public PhotoView e() {
        return (PhotoView) this.f56627c.findViewById(R$id.f56558pv);
    }

    public ImageView f() {
        return (ImageView) this.f56627c.findViewById(R$id.thumb);
    }

    public View g() {
        return this.f56627c;
    }

    public int getCount() {
        List list = this.f56625a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public Object instantiateItem(ViewGroup viewGroup, int i11) {
        View inflate = LayoutInflater.from(this.f56626b).inflate(R$layout.item_photoview, viewGroup, false);
        inflate.findViewById(R$id.root).setOnClickListener(new n(this));
        ImageInfo imageInfo = (ImageInfo) this.f56625a.get(i11);
        if (imageInfo == null) {
            return inflate;
        }
        try {
            float f11 = imageInfo.imageViewWidth;
            h hVar = h.f34729a;
            if (f11 > ((float) hVar.e(this.f56626b)) || imageInfo.imageViewHeight > ((float) hVar.c(this.f56626b))) {
                float f12 = imageInfo.imageViewWidth / imageInfo.imageViewHeight;
                imageInfo.imageViewWidth = (float) hVar.e(this.f56626b);
                imageInfo.imageViewHeight = ((float) hVar.e(this.f56626b)) / f12;
            }
        } catch (Exception unused) {
        }
        PhotoView photoView = (PhotoView) inflate.findViewById(R$id.f56558pv);
        photoView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        photoView.setOnClickListener(new o(this));
        photoView.setSlideUpAndDownListener(new a());
        photoView.post(new p(this, imageInfo, photoView));
        viewGroup.addView(inflate);
        return inflate;
    }

    public boolean isViewFromObject(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }

    public void setPrimaryItem(ViewGroup viewGroup, int i11, Object obj) {
        super.setPrimaryItem(viewGroup, i11, obj);
        this.f56627c = (View) obj;
    }
}
