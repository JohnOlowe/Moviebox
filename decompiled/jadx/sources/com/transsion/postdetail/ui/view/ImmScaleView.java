package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.baselib.helper.d;
import com.transsion.player.p008enum.ScaleMode;
import com.transsion.postdetail.R$mipmap;
import com.transsion.postdetail.R$string;
import hj.i;
import jg.c;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001%B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/transsion/postdetail/ui/view/ImmScaleView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/transsion/player/enum/ScaleMode;", "scaleMode", "", "c", "(Lcom/transsion/player/enum/ScaleMode;)V", "", "pageName", "subjectId", "setPageParams", "(Ljava/lang/String;Ljava/lang/String;)V", "ops", "setOps", "(Ljava/lang/String;)V", "d", "Ljava/lang/String;", "e", "f", "Lcom/transsion/postdetail/ui/view/ImmScaleView$a;", "g", "Lcom/transsion/postdetail/ui/view/ImmScaleView$a;", "getOnModelChangeListener", "()Lcom/transsion/postdetail/ui/view/ImmScaleView$a;", "setOnModelChangeListener", "(Lcom/transsion/postdetail/ui/view/ImmScaleView$a;)V", "onModelChangeListener", "a", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ImmScaleView extends AppCompatImageView {

    /* renamed from: d  reason: collision with root package name */
    private String f58771d;

    /* renamed from: e  reason: collision with root package name */
    private String f58772e;

    /* renamed from: f  reason: collision with root package name */
    private String f58773f;

    /* renamed from: g  reason: collision with root package name */
    private a f58774g;

    /* compiled from: source */
    public interface a {
        void a(ScaleMode scaleMode, String str);
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f58775a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.transsion.player.enum.ScaleMode[] r0 = com.transsion.player.p008enum.ScaleMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.player.enum.ScaleMode r1 = com.transsion.player.p008enum.ScaleMode.SCALE_TO_FILL     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.player.enum.ScaleMode r1 = com.transsion.player.p008enum.ScaleMode.SCALE_ASPECT_FIT     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.player.enum.ScaleMode r1 = com.transsion.player.p008enum.ScaleMode.SCALE_ASPECT_FILL     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f58775a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.view.ImmScaleView.b.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ImmScaleView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
        c(d.f52517a.c());
        c.c(this, 0, new a(this), 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit b(ImmScaleView immScaleView, View view) {
        ScaleMode scaleMode;
        String str;
        Intrinsics.h(view, "it");
        int i11 = b.f58775a[d.f52517a.c().ordinal()];
        if (i11 == 1) {
            scaleMode = ScaleMode.SCALE_ASPECT_FILL;
            str = immScaleView.getContext().getString(R$string.video_crop);
            Intrinsics.g(str, "getString(...)");
        } else if (i11 != 2) {
            scaleMode = ScaleMode.SCALE_ASPECT_FIT;
            str = immScaleView.getContext().getString(R$string.video_fit_screen);
            Intrinsics.g(str, "getString(...)");
        } else {
            scaleMode = ScaleMode.SCALE_TO_FILL;
            str = immScaleView.getContext().getString(R$string.video_stretch);
            Intrinsics.g(str, "getString(...)");
        }
        immScaleView.c(scaleMode);
        a aVar = immScaleView.f58774g;
        if (aVar != null) {
            aVar.a(scaleMode, str);
        }
        String str2 = immScaleView.f58771d;
        if (str2 != null) {
            i.f61672a.p(str2, MapsKt.m(new Pair("module_name", "scale_mode"), new Pair("subject_id", immScaleView.f58772e), new Pair("ops", immScaleView.f58773f), new Pair(NativeComponentConstants.KEY_COMPONENT_TYPE, String.valueOf(scaleMode.getValue()))));
        }
        return Unit.f74408a;
    }

    private final void c(ScaleMode scaleMode) {
        d.f52517a.f(scaleMode);
        int i11 = b.f58775a[scaleMode.ordinal()];
        if (i11 == 2) {
            setImageResource(R$mipmap.ic_video_fit_screen);
        } else if (i11 != 3) {
            setImageResource(R$mipmap.ic_video_stretch);
        } else {
            setImageResource(R$mipmap.ic_video_crop);
        }
    }

    public final a getOnModelChangeListener() {
        return this.f58774g;
    }

    public final void setOnModelChangeListener(a aVar) {
        this.f58774g = aVar;
    }

    public final void setOps(String str) {
        this.f58773f = str;
    }

    public final void setPageParams(String str, String str2) {
        Intrinsics.h(str2, "subjectId");
        this.f58771d = str;
        this.f58772e = str2;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ImmScaleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        c(d.f52517a.c());
        c.c(this, 0, new a(this), 1, (Object) null);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ImmScaleView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        c(d.f52517a.c());
        c.c(this, 0, new a(this), 1, (Object) null);
    }
}
