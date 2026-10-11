package com.transsion.publish.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.VideoView;

/* compiled from: source */
public class MatchParentVideoView extends VideoView {

    /* renamed from: a  reason: collision with root package name */
    private int f59533a;

    /* renamed from: b  reason: collision with root package name */
    private int f59534b;

    /* renamed from: c  reason: collision with root package name */
    private int f59535c;

    /* renamed from: d  reason: collision with root package name */
    private int f59536d;

    /* renamed from: e  reason: collision with root package name */
    private int f59537e;

    public MatchParentVideoView(Context context) {
        this(context, (AttributeSet) null);
    }

    public int getVideoHeight() {
        return this.f59534b;
    }

    public int getVideoWidth() {
        return this.f59533a;
    }

    public void setVideoPath(String str) {
        super.setVideoPath(str);
    }

    public MatchParentVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MatchParentVideoView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f59533a = 0;
        this.f59534b = 0;
        this.f59535c = 0;
        this.f59536d = 0;
        this.f59537e = 0;
    }
}
