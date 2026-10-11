/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.test;

import android.content.Context;
import android.os.Bundle;
import android.view.TextureView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.transsion.moviedetailapi.bean.GifBean;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.player.config.RenderType;
import com.transsion.player.enum.ScaleMode;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.g$a;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.test.TestActivity$a;
import com.transsion.postdetail.test.TestActivity$b;
import com.transsion.postdetail.test.a;
import ig.i;
import java.util.ArrayList;
import java.util.List;

public final class TestActivity
extends AppCompatActivity {
    private final String a;
    private final String b;
    private RecyclerView c;
    private a d;
    private final String e;
    private g f;
    private qn.a g;

    public TestActivity() {
        String string2;
        this.a = string2 = TestActivity.class.getSimpleName();
        this.b = "";
        this.e = "https://test-acdn.aoneroom.com/media/video/2022/08/11/5970c1ffed2920c3b2d80da029fe3944-sd.mp4";
    }

    public static final /* synthetic */ a R(TestActivity testActivity) {
        return testActivity.d;
    }

    public static final /* synthetic */ qn.a T(TestActivity testActivity) {
        return testActivity.g;
    }

    public static final /* synthetic */ String U(TestActivity testActivity) {
        return testActivity.a;
    }

    private final void V() {
        int n8;
        Object object;
        int n9;
        TestActivity testActivity = this;
        Object object2 = new ArrayList();
        a a9 = null;
        int n10 = 0;
        a a10 = null;
        while (true) {
            int n11 = 21;
            n9 = 200;
            if (n10 >= n11) break;
            ArrayList<Object> arrayList = new ArrayList<Object>();
            GifBean gifBean = object;
            Object object3 = "https://test-acdn.aoneroom.com/image/2022/08/16/61e43091d911c7e773efd9189332fadb.webp";
            String string2 = "https://test-acdn.aoneroom.com/media/video/2022/08/11/5970c1ffed2920c3b2d80da029fe3944-sd.mp4";
            Object object4 = object = new GifBean((String)object3, string2);
            Integer n12 = n9;
            n8 = 2000;
            Integer n13 = n8;
            Integer n14 = n9;
            int n15 = 16256;
            Object object5 = "https://cdn.shalltry.com/tcmservice/tcmservice/111630622592760357.jpg";
            object = new Image(n12, n13, (String)object5, n14, null, null, gifBean, null, null, 0.0f, 0.0f, 0, 0, 0, n15, null);
            n9 = n10 % 9;
            if (n9 >= 0) {
                n8 = 0;
                object3 = null;
                while (true) {
                    arrayList.add(object);
                    if (n8 == n9) break;
                    ++n8;
                }
            }
            object4 = MediaType.IMAGE.getValue();
            n12 = null;
            n13 = null;
            string2 = null;
            object3 = new Media(null, null, null, arrayList, (String)object4, null, null);
            object5 = object;
            int n16 = 1;
            n14 = null;
            gifBean = null;
            n15 = 0;
            int n17 = -524288;
            object = new PostSubjectItem(null, null, null, null, null, null, (Media)object3, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, null, false, null, false, false, false, false, null, n17, n16, null);
            object2.add(object);
            ++n10;
        }
        testActivity.d = a10 = new a((List)object2);
        int n18 = R$id.recycler_view;
        object2 = (RecyclerView)testActivity.findViewById(n18);
        n10 = 0;
        a10 = null;
        if (object2 != null) {
            object = new LinearLayoutManager(testActivity);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            n8 = 2;
            object = new i(n9, 0, n8, null);
            ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object);
            a9 = testActivity.d;
            ((RecyclerView)object2).setAdapter(a9);
        } else {
            n18 = 0;
            object2 = null;
        }
        testActivity.c = object2;
    }

    private final void W() {
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            TestActivity$b testActivity$b = new TestActivity$b(this);
            recyclerView.addOnScrollListener(testActivity$b);
        }
    }

    private final void initPlayer() {
        Object object = RenderType.TEXTURE_VIEW;
        Object object2 = new ORPlayerView((Context)this, (RenderType)((Object)object));
        object = new g$a(this);
        object = ((g$a)object).a();
        Object object3 = ((ORPlayerView)object2).getTextureView();
        object.setTextureView((TextureView)object3);
        object3 = ScaleMode.SCALE_ASPECT_FILL;
        object.setScaleMode((ScaleMode)((Object)object3));
        object3 = new qn.a((g)object, (ORPlayerView)object2);
        this.g = object3;
        object2 = new TestActivity$a(this);
        object.setPlayerListener((f)object2);
        this.f = object;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$layout.activity_test;
        this.setContentView(n8);
        this.V();
        this.initPlayer();
        this.W();
    }
}

