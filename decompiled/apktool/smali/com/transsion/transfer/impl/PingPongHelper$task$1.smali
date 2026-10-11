.class public final Lcom/transsion/transfer/impl/PingPongHelper$task$1;
.super Ljava/util/TimerTask;
.source "source.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/transsion/transfer/impl/PingPongHelper;-><init>(Ljava/lang/String;ZLcom/transsion/transfer/androidasync/http/b0;Lcom/transsion/transfer/impl/PingPongHelper$a;)V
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
        "com/transsion/transfer/impl/PingPongHelper$task$1",
        "Ljava/util/TimerTask;",
        "run",
        "",
        "Transfer_psRelease"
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
.field final synthetic this$0:Lcom/transsion/transfer/impl/PingPongHelper;


# direct methods
.method constructor <init>(Lcom/transsion/transfer/impl/PingPongHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/transsion/transfer/impl/PingPongHelper$task$1;->this$0:Lcom/transsion/transfer/impl/PingPongHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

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
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/transsion/transfer/impl/PingPongHelper$task$1;->this$0:Lcom/transsion/transfer/impl/PingPongHelper;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/transsion/transfer/impl/PingPongHelper;->c(Lcom/transsion/transfer/impl/PingPongHelper;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/transsion/transfer/impl/PingPongHelper$task$1;->this$0:Lcom/transsion/transfer/impl/PingPongHelper;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/transsion/transfer/impl/PingPongHelper;->d(Lcom/transsion/transfer/impl/PingPongHelper;)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x1

    .line 14
    if-lt v0, v1, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/transsion/transfer/impl/PingPongHelper$task$1;->this$0:Lcom/transsion/transfer/impl/PingPongHelper;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/transsion/transfer/impl/PingPongHelper;->g(Lcom/transsion/transfer/impl/PingPongHelper;)Lcom/transsion/transfer/impl/PingPongHelper$a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/transsion/transfer/impl/PingPongHelper$task$1;->this$0:Lcom/transsion/transfer/impl/PingPongHelper;

    .line 23
    .line 24
    invoke-static {v1}, Lcom/transsion/transfer/impl/PingPongHelper;->h(Lcom/transsion/transfer/impl/PingPongHelper;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v3, p0, Lcom/transsion/transfer/impl/PingPongHelper$task$1;->this$0:Lcom/transsion/transfer/impl/PingPongHelper;

    .line 29
    .line 30
    invoke-static {v3}, Lcom/transsion/transfer/impl/PingPongHelper;->i(Lcom/transsion/transfer/impl/PingPongHelper;)Lcom/transsion/transfer/androidasync/http/b0;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-interface {v0, v1, v3}, Lcom/transsion/transfer/impl/PingPongHelper$a;->a(Ljava/lang/String;Lcom/transsion/transfer/androidasync/http/b0;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/transsion/transfer/impl/PingPongHelper$task$1;->this$0:Lcom/transsion/transfer/impl/PingPongHelper;

    .line 38
    .line 39
    invoke-static {v0, v2}, Lcom/transsion/transfer/impl/PingPongHelper;->l(Lcom/transsion/transfer/impl/PingPongHelper;Z)V

    .line 40
    .line 41
    .line 42
    :cond_0
    iget-object v0, p0, Lcom/transsion/transfer/impl/PingPongHelper$task$1;->this$0:Lcom/transsion/transfer/impl/PingPongHelper;

    .line 43
    .line 44
    invoke-static {v0}, Lcom/transsion/transfer/impl/PingPongHelper;->j(Lcom/transsion/transfer/impl/PingPongHelper;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    return-void

    .line 51
    :cond_1
    iget-object v0, p0, Lcom/transsion/transfer/impl/PingPongHelper$task$1;->this$0:Lcom/transsion/transfer/impl/PingPongHelper;

    .line 52
    .line 53
    invoke-static {v0}, Lcom/transsion/transfer/impl/PingPongHelper;->e(Lcom/transsion/transfer/impl/PingPongHelper;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v1, p0, Lcom/transsion/transfer/impl/PingPongHelper$task$1;->this$0:Lcom/transsion/transfer/impl/PingPongHelper;

    .line 58
    .line 59
    invoke-static {v1}, Lcom/transsion/transfer/impl/PingPongHelper;->f(Lcom/transsion/transfer/impl/PingPongHelper;)Ljava/util/Stack;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v1, v0}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    iget-object v1, p0, Lcom/transsion/transfer/impl/PingPongHelper$task$1;->this$0:Lcom/transsion/transfer/impl/PingPongHelper;

    .line 67
    .line 68
    invoke-static {v1}, Lcom/transsion/transfer/impl/PingPongHelper;->i(Lcom/transsion/transfer/impl/PingPongHelper;)Lcom/transsion/transfer/androidasync/http/b0;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-interface {v1, v0}, Lcom/transsion/transfer/androidasync/http/b0;->A(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, Lcom/transsion/transfer/impl/PingPongHelper$task$1;->this$0:Lcom/transsion/transfer/impl/PingPongHelper;

    .line 76
    .line 77
    invoke-static {v0}, Lcom/transsion/transfer/impl/PingPongHelper;->c(Lcom/transsion/transfer/impl/PingPongHelper;)I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    iget-object v1, p0, Lcom/transsion/transfer/impl/PingPongHelper$task$1;->this$0:Lcom/transsion/transfer/impl/PingPongHelper;

    .line 82
    .line 83
    add-int/2addr v0, v2

    .line 84
    invoke-static {v1, v0}, Lcom/transsion/transfer/impl/PingPongHelper;->k(Lcom/transsion/transfer/impl/PingPongHelper;I)V

    .line 85
    .line 86
    .line 87
    iget-object v0, p0, Lcom/transsion/transfer/impl/PingPongHelper$task$1;->this$0:Lcom/transsion/transfer/impl/PingPongHelper;

    .line 88
    .line 89
    invoke-static {v0}, Lcom/transsion/transfer/impl/PingPongHelper;->f(Lcom/transsion/transfer/impl/PingPongHelper;)Ljava/util/Stack;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    iget-object v1, p0, Lcom/transsion/transfer/impl/PingPongHelper$task$1;->this$0:Lcom/transsion/transfer/impl/PingPongHelper;

    .line 98
    .line 99
    invoke-static {v1}, Lcom/transsion/transfer/impl/PingPongHelper;->d(Lcom/transsion/transfer/impl/PingPongHelper;)I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-le v0, v1, :cond_2

    .line 104
    .line 105
    iget-object v0, p0, Lcom/transsion/transfer/impl/PingPongHelper$task$1;->this$0:Lcom/transsion/transfer/impl/PingPongHelper;

    .line 106
    .line 107
    invoke-static {v0}, Lcom/transsion/transfer/impl/PingPongHelper;->f(Lcom/transsion/transfer/impl/PingPongHelper;)Ljava/util/Stack;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    const/4 v1, 0x0

    .line 112
    invoke-virtual {v0, v1}, Ljava/util/AbstractList;->remove(I)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    :cond_2
    return-void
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
