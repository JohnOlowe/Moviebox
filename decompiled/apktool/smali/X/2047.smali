.class public final synthetic LX/2047;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic f$0:[Z

.field public final synthetic f$1:Landroid/widget/LinearLayout;

.field public final synthetic f$2:Landroid/app/Dialog;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x1c

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method public synthetic constructor <init>([ZLandroid/widget/LinearLayout;Landroid/app/Dialog;)V
    .locals 51

    move-object/from16 v3, p3

    move-object/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2047;->f$0:[Z

    iput-object v2, v0, LX/2047;->f$1:Landroid/widget/LinearLayout;

    iput-object v3, v0, LX/2047;->f$2:Landroid/app/Dialog;

    return-void
.end method

.method public static native osnc(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
.end method


# virtual methods
.method public final native onClick(Landroid/view/View;)V
.end method
