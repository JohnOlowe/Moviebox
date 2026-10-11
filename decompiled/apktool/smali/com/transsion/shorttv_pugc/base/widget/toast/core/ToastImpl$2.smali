.class Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl$2;
.super Ljava/lang/Object;
.source "source.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;


# direct methods
.method constructor <init>(Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl$2;->this$0:Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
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
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl$2;->this$0:Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;

    .line 3
    .line 4
    invoke-static {v1}, Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;->c(Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;)Lcom/transsion/shorttv_pugc/base/widget/toast/core/i;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Lcom/transsion/shorttv_pugc/base/widget/toast/core/i;->a()Landroid/app/Activity;

    .line 9
    .line 10
    .line 11
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    :goto_0
    iget-object v1, p0, Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl$2;->this$0:Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;

    .line 15
    .line 16
    invoke-static {v1}, Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;->c(Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;)Lcom/transsion/shorttv_pugc/base/widget/toast/core/i;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Lcom/transsion/shorttv_pugc/base/widget/toast/core/i;->c()V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl$2;->this$0:Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;->g(Z)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    :try_start_1
    const-string v2, "window"

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Landroid/view/WindowManager;

    .line 36
    .line 37
    if-nez v1, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object v2, p0, Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl$2;->this$0:Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;

    .line 41
    .line 42
    invoke-static {v2}, Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;->b(Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;)Llt/a;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-interface {v2}, Llt/a;->getView()Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-interface {v1, v2}, Landroid/view/WindowManager;->removeViewImmediate(Landroid/view/View;)V
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    .line 52
    .line 53
    :goto_1
    iget-object v1, p0, Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl$2;->this$0:Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;

    .line 54
    .line 55
    invoke-static {v1}, Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;->c(Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;)Lcom/transsion/shorttv_pugc/base/widget/toast/core/i;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v1}, Lcom/transsion/shorttv_pugc/base/widget/toast/core/i;->c()V

    .line 60
    .line 61
    .line 62
    iget-object v1, p0, Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl$2;->this$0:Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;

    .line 63
    .line 64
    invoke-virtual {v1, v0}, Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;->g(Z)V

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :catchall_0
    move-exception v1

    .line 69
    goto :goto_3

    .line 70
    :catch_0
    move-exception v1

    .line 71
    :try_start_2
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :goto_2
    return-void

    .line 76
    :goto_3
    iget-object v2, p0, Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl$2;->this$0:Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;

    .line 77
    .line 78
    invoke-static {v2}, Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;->c(Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;)Lcom/transsion/shorttv_pugc/base/widget/toast/core/i;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v2}, Lcom/transsion/shorttv_pugc/base/widget/toast/core/i;->c()V

    .line 83
    .line 84
    .line 85
    iget-object v2, p0, Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl$2;->this$0:Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;

    .line 86
    .line 87
    invoke-virtual {v2, v0}, Lcom/transsion/shorttv_pugc/base/widget/toast/core/ToastImpl;->g(Z)V

    .line 88
    .line 89
    .line 90
    throw v1
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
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
