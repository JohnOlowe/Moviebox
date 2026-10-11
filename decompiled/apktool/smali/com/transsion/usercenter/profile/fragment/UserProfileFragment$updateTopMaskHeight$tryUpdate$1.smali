.class public final Lcom/transsion/usercenter/profile/fragment/UserProfileFragment$updateTopMaskHeight$tryUpdate$1;
.super Ljava/lang/Object;
.source "source.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/transsion/usercenter/profile/fragment/UserProfileFragment;->z1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0008\u0010\u0002\u001a\u00020\u0003H\u0016\u00a8\u0006\u0004"
    }
    d2 = {
        "com/transsion/usercenter/profile/fragment/UserProfileFragment$updateTopMaskHeight$tryUpdate$1",
        "Ljava/lang/Runnable;",
        "run",
        "",
        "UserCenter_psRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $vb:Lfw/q0;

.field final synthetic this$0:Lcom/transsion/usercenter/profile/fragment/UserProfileFragment;


# direct methods
.method constructor <init>(Lfw/q0;Lcom/transsion/usercenter/profile/fragment/UserProfileFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/transsion/usercenter/profile/fragment/UserProfileFragment$updateTopMaskHeight$tryUpdate$1;->$vb:Lfw/q0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/transsion/usercenter/profile/fragment/UserProfileFragment$updateTopMaskHeight$tryUpdate$1;->this$0:Lcom/transsion/usercenter/profile/fragment/UserProfileFragment;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/transsion/usercenter/profile/fragment/UserProfileFragment$updateTopMaskHeight$tryUpdate$1;->$vb:Lfw/q0;

    .line 2
    .line 3
    iget-object v0, v0, Lfw/q0;->k:Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/transsion/usercenter/profile/fragment/UserProfileFragment$updateTopMaskHeight$tryUpdate$1;->$vb:Lfw/q0;

    .line 10
    .line 11
    iget-object v1, v1, Lfw/q0;->u:Landroid/view/View;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget-object v2, p0, Lcom/transsion/usercenter/profile/fragment/UserProfileFragment$updateTopMaskHeight$tryUpdate$1;->$vb:Lfw/q0;

    .line 18
    .line 19
    iget-object v2, v2, Lfw/q0;->c:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 20
    .line 21
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    add-int v3, v0, v1

    .line 26
    .line 27
    add-int/2addr v3, v2

    .line 28
    if-lez v3, :cond_0

    .line 29
    .line 30
    iget-object v4, p0, Lcom/transsion/usercenter/profile/fragment/UserProfileFragment$updateTopMaskHeight$tryUpdate$1;->this$0:Lcom/transsion/usercenter/profile/fragment/UserProfileFragment;

    .line 31
    .line 32
    invoke-static {v4, v0}, Lcom/transsion/usercenter/profile/fragment/UserProfileFragment;->J0(Lcom/transsion/usercenter/profile/fragment/UserProfileFragment;I)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/transsion/usercenter/profile/fragment/UserProfileFragment$updateTopMaskHeight$tryUpdate$1;->this$0:Lcom/transsion/usercenter/profile/fragment/UserProfileFragment;

    .line 36
    .line 37
    invoke-static {v0, v1}, Lcom/transsion/usercenter/profile/fragment/UserProfileFragment;->K0(Lcom/transsion/usercenter/profile/fragment/UserProfileFragment;I)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/transsion/usercenter/profile/fragment/UserProfileFragment$updateTopMaskHeight$tryUpdate$1;->this$0:Lcom/transsion/usercenter/profile/fragment/UserProfileFragment;

    .line 41
    .line 42
    invoke-static {v0, v2}, Lcom/transsion/usercenter/profile/fragment/UserProfileFragment;->L0(Lcom/transsion/usercenter/profile/fragment/UserProfileFragment;I)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/transsion/usercenter/profile/fragment/UserProfileFragment$updateTopMaskHeight$tryUpdate$1;->$vb:Lfw/q0;

    .line 46
    .line 47
    invoke-virtual {v0}, Lfw/q0;->b()Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget v1, Lcom/transsion/usercenter/R$id;->v_top_bg_color:I

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    const-string v2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"

    .line 62
    .line 63
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 67
    .line 68
    add-int/lit16 v4, v3, 0x12c

    .line 69
    .line 70
    iput v4, v1, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, Lcom/transsion/usercenter/profile/fragment/UserProfileFragment$updateTopMaskHeight$tryUpdate$1;->$vb:Lfw/q0;

    .line 76
    .line 77
    iget-object v0, v0, Lfw/q0;->l:Landroid/widget/ImageView;

    .line 78
    .line 79
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 87
    .line 88
    iput v3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 89
    .line 90
    iget-object v1, p0, Lcom/transsion/usercenter/profile/fragment/UserProfileFragment$updateTopMaskHeight$tryUpdate$1;->$vb:Lfw/q0;

    .line 91
    .line 92
    iget-object v1, v1, Lfw/q0;->l:Landroid/widget/ImageView;

    .line 93
    .line 94
    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 95
    .line 96
    .line 97
    iget-object v0, p0, Lcom/transsion/usercenter/profile/fragment/UserProfileFragment$updateTopMaskHeight$tryUpdate$1;->$vb:Lfw/q0;

    .line 98
    .line 99
    iget-object v0, v0, Lfw/q0;->k:Landroid/view/View;

    .line 100
    .line 101
    const-string v1, "ivTopBg"

    .line 102
    .line 103
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-static {v0}, Ljg/c;->e(Landroid/view/View;)V

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_0
    iget-object v0, p0, Lcom/transsion/usercenter/profile/fragment/UserProfileFragment$updateTopMaskHeight$tryUpdate$1;->$vb:Lfw/q0;

    .line 111
    .line 112
    invoke-virtual {v0}, Lfw/q0;->b()Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {v0, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 117
    .line 118
    .line 119
    :goto_0
    return-void
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
.end method
