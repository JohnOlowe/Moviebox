package com.transsnet.login.country.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.b;
import com.tn.lib.widget.R$color;
import com.transsnet.login.R$dimen;
import java.util.List;

/* compiled from: source */
public class SideBar extends View {

    /* renamed from: a  reason: collision with root package name */
    private List f72246a;

    /* renamed from: b  reason: collision with root package name */
    private TextPaint f72247b;

    /* renamed from: c  reason: collision with root package name */
    private int f72248c = -1;

    /* renamed from: d  reason: collision with root package name */
    private a f72249d;

    /* renamed from: e  reason: collision with root package name */
    private float f72250e = -1.0f;

    /* renamed from: f  reason: collision with root package name */
    private int f72251f = -1;

    /* renamed from: g  reason: collision with root package name */
    private int f72252g = -1;

    /* renamed from: h  reason: collision with root package name */
    private float f72253h = -1.0f;

    /* compiled from: source */
    public interface a {
        void g(String str);
    }

    public SideBar(Context context) {
        super(context.getApplicationContext());
    }

    private void a(Canvas canvas) {
        if (this.f72251f < 0) {
            this.f72251f = getContext().getResources().getDimensionPixelSize(R$dimen.side_bar_txt_size);
            this.f72252g = b.getColor(getContext(), R$color.text_03);
            this.f72250e = ((float) this.f72251f) * 1.5f;
        }
        int i11 = 0;
        for (String str : this.f72246a) {
            this.f72247b.setTextSize((float) this.f72251f);
            this.f72247b.setAntiAlias(true);
            this.f72247b.setColor(this.f72252g);
            if (i11 == this.f72248c) {
                this.f72247b.setColor(b.getColor(getContext(), R$color.text_01));
                this.f72247b.setFakeBoldText(true);
            }
            if (this.f72253h < 0.0f) {
                this.f72253h = ((((float) getWidth()) * 1.0f) / 2.0f) - (this.f72247b.measureText(str) / 2.0f);
            }
            float f11 = this.f72250e;
            int i12 = i11 + 1;
            canvas.drawText(str, this.f72253h, (((float) i11) * f11) + f11, this.f72247b);
            this.f72247b.reset();
            i11 = i12;
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f72246a == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        motionEvent.getX();
        float y10 = motionEvent.getY();
        int i11 = this.f72248c;
        int height = (int) ((y10 / ((float) getHeight())) * ((float) this.f72246a.size()));
        if (action == 1 || action == 3) {
            setBackgroundColor(0);
            invalidate();
        } else {
            setBackgroundColor(0);
            if (i11 != height && height >= 0 && height < this.f72246a.size()) {
                a aVar = this.f72249d;
                if (aVar != null) {
                    aVar.g((String) this.f72246a.get(height));
                }
                this.f72248c = height;
                invalidate();
            }
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        List list = this.f72246a;
        if (list != null && !list.isEmpty()) {
            if (this.f72247b == null) {
                this.f72247b = new TextPaint(1);
            }
            a(canvas);
        }
    }

    public void setIndexs(List<String> list) {
        this.f72246a = list;
        if (this.f72251f < 0) {
            this.f72251f = getContext().getResources().getDimensionPixelSize(R$dimen.side_bar_txt_size);
            this.f72252g = b.getColor(getContext(), R$color.text_03);
            this.f72250e = ((float) this.f72251f) * 1.5f;
        }
        if (list != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.height = (int) (this.f72250e * ((float) list.size()));
            setLayoutParams(layoutParams);
        }
        invalidate();
    }

    public void setScrollerListener(a aVar) {
        this.f72249d = aVar;
    }

    public void updateIndex(int i11) {
        this.f72248c = i11;
        invalidate();
    }

    public SideBar(Context context, AttributeSet attributeSet) {
        super(context.getApplicationContext(), attributeSet);
        setBackgroundColor(0);
    }
}
