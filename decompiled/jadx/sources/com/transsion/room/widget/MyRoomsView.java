package com.transsion.room.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import bq.j0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.baseui.util.c;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$layout;
import com.transsion.room.adapter.YourRoomsAdapter;
import com.transsion.room.helper.l;
import ig.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u00020\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u0019¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/transsion/room/widget/MyRoomsView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "item", "position", "", "n", "(Lcom/transsion/moviedetailapi/bean/RoomItem;I)V", "k", "m", "()V", "", "dataList", "setList", "(Ljava/util/List;)V", "", "getDataList", "()Ljava/util/List;", "Lbq/j0;", "a", "Lbq/j0;", "viewBinding", "Lcom/transsion/room/adapter/YourRoomsAdapter;", "b", "Lcom/transsion/room/adapter/YourRoomsAdapter;", "mAdapter", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MyRoomsView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private final j0 f60719a;

    /* renamed from: b  reason: collision with root package name */
    private YourRoomsAdapter f60720b;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public MyRoomsView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void j(MyRoomsView myRoomsView, View view) {
        myRoomsView.m();
    }

    private final void k(RoomItem roomItem, int i11) {
        if (roomItem != null) {
            roomItem.setNewPostCount(0L);
        }
        this.f60720b.notifyItemChanged(i11, 0L);
    }

    /* access modifiers changed from: private */
    public static final void l(MyRoomsView myRoomsView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        RoomItem roomItem;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "v");
        if (!c.f52699a.a(view.getId(), 500)) {
            Object item = baseQuickAdapter.getItem(i11);
            if (item instanceof RoomItem) {
                roomItem = (RoomItem) item;
            } else {
                roomItem = null;
            }
            if (roomItem != null) {
                myRoomsView.n(roomItem, i11);
            }
        }
    }

    private final void m() {
        l.f60486a.a("room_home");
        Navigator.x(TheRouter.c("/room/list").F("index", 0), getContext(), (bg.c) null, 2, (Object) null);
    }

    private final void n(RoomItem roomItem, int i11) {
        l.f60486a.b("room_home", roomItem);
        Navigator.x(TheRouter.c("/room/detail").K("id", roomItem.getGroupId()), getContext(), (bg.c) null, 2, (Object) null);
        k(roomItem, i11);
    }

    public final List<RoomItem> getDataList() {
        return this.f60720b.getData();
    }

    public final void setList(List<RoomItem> list) {
        Intrinsics.h(list, "dataList");
        if (list.size() > 4) {
            AppCompatTextView appCompatTextView = this.f60719a.f50516c;
            Intrinsics.g(appCompatTextView, "tvMore");
            jg.c.k(appCompatTextView);
            list = list.subList(0, 4);
        } else {
            AppCompatTextView appCompatTextView2 = this.f60719a.f50516c;
            Intrinsics.g(appCompatTextView2, "tvMore");
            jg.c.g(appCompatTextView2);
        }
        this.f60720b.n1(list);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public MyRoomsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MyRoomsView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        YourRoomsAdapter yourRoomsAdapter = new YourRoomsAdapter();
        yourRoomsAdapter.w1(new a(this));
        this.f60720b = yourRoomsAdapter;
        View.inflate(getContext(), R$layout.view_your_rooms, this);
        j0 a11 = j0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f60719a = a11;
        RecyclerView recyclerView = a11.f50515b;
        recyclerView.setLayoutManager(new NpaGridLayoutManager(recyclerView.getContext(), 4));
        recyclerView.addItemDecoration(new a(dk.a.b(8), 0, 0, 0));
        recyclerView.setAdapter(this.f60720b);
        a11.f50516c.setOnClickListener(new b(this));
    }
}
