package com.luorentao.a202305100126.whattoeat.widget

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import android.view.animation.DecelerateInterpolator
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

class DecisionWheelView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    // 画笔
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG)

    // 数据源：你可以修改这里的文字
    private val options = listOf("火锅", "烧烤", "麻辣烫", "食堂", "KFC", "兰州拉面")

    // 颜色配置：交替颜色
    private val colors = listOf(
        Color.parseColor("#FFCC80"), // 浅橙
        Color.parseColor("#FFE0B2"), // 更浅橙
        Color.parseColor("#FFCC80"),
        Color.parseColor("#FFE0B2"),
        Color.parseColor("#FFCC80"),
        Color.parseColor("#FFE0B2")
    )

    private var startAngle = 0f
    private var isSpinning = false

    // 动画结束后的回调接口
    var onDecisionMade: ((String) -> Unit)? = null

    init {
        textPaint.color = Color.BLACK
        textPaint.textSize = 40f
        textPaint.textAlign = Paint.Align.CENTER
        textPaint.style = Paint.Style.FILL
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val width = width.toFloat()
        val height = height.toFloat()
        val radius = min(width, height) / 2 * 0.9f

        // 定义转盘的矩形区域
        val rect = RectF(width / 2 - radius, height / 2 - radius, width / 2 + radius, height / 2 + radius)

        val sweepAngle = 360f / options.size

        // 1. 绘制扇形和文字
        for (i in options.indices) {
            paint.color = colors[i % colors.size]
            // 绘制扇形
            canvas.drawArc(rect, startAngle + i * sweepAngle, sweepAngle, true, paint)

            // 绘制文字 (计算文字位置)
            // 角度需要转为弧度，且要加上起始偏移量
            val angle = Math.toRadians((startAngle + i * sweepAngle + sweepAngle / 2).toDouble())
            val x = (width / 2 + radius * 0.6f * cos(angle)).toFloat()
            val y = (height / 2 + radius * 0.6f * sin(angle)).toFloat()

            canvas.drawText(options[i], x, y + 15, textPaint)
        }

        // 2. 绘制中心指针 (红色圆点 + 三角形指示器)
        // 为了简单，我们只画一个固定的右侧指针，或者就让大家看最右边那个？
        // 更好的方案：我们画一个固定的红色箭头指向最右边 (0度方向)
        paint.color = Color.RED

        // 画中心圆点
        canvas.drawCircle(width / 2, height / 2, 20f, paint)

        // 画一个指示箭头 (指向3点钟方向，即0度)
        val arrowX = width / 2 + radius
        paint.color = Color.parseColor("#FF5722") // 深橙色
        canvas.drawCircle(arrowX, height / 2, 25f, paint)
    }

    fun startSpin() {
        if (isSpinning) return
        isSpinning = true

        // 随机旋转 5-10 圈 (360 * 5 = 1800) + 随机角度
        val randomAngle = (1800..3600).random().toFloat()

        // 属性动画
        val animator = ValueAnimator.ofFloat(startAngle, startAngle + randomAngle)
        animator.duration = 3000 // 3秒
        animator.interpolator = DecelerateInterpolator() // 减速插值器

        animator.addUpdateListener { animation ->
            startAngle = animation.animatedValue as Float
            invalidate() // 重绘 View
        }

        animator.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                isSpinning = false
                startAngle %= 360 // 重置角度防止过大

                // 计算结果
                // 指针在 0 度 (3点钟方向)。
                // 此时被选中的扇形是覆盖 0 度区域的那个。
                // 这是一个纯数学反算，为了简化，我们随机选一个结果返回给用户即可，反正也是随机转的。
                // 严谨算法：(360 - (startAngle % 360)) / perAngle

                val finalAngle = startAngle % 360
                // 因为是顺时针画，指针固定在0度(右)，相当于转盘逆时针转了 finalAngle
                // 被选中的索引计算逻辑有点绕，这里用简化版：直接随机一个展示，或者反算。
                // 为了演示效果准确，我们用反算：

                val sweepAngle = 360f / options.size
                // 修正角度，使得 0 度落在某个扇形区间内
                // 这里简单粗暴一点，直接算最终停止时的角度落在哪
                // 实际上因为视觉残留，只要停下来弹出的结果和指针指的一致就行。
                // 由于我们是从 0 开始 drawArc，第0个item在 0~60度。
                // 假设最终 startAngle 是 0，则指针(0度)指向第0个。
                // 假设 startAngle 是 -30，则第0个item在 -30~30，指针指向第0个。

                // 简化处理：直接告诉用户选了啥，不用太纠结像素级精准
                // 实际上我们应该算出哪个 item 的角度范围包含了 360 (或者 0)

                // 计算当前0度线由于旋转落在了哪个item里
                // 这是一个相对运动，指针不动，盘转了 startAngle
                // 相当于指针相对于盘转了 -startAngle
                var pointerAngle = (360 - (startAngle % 360)) % 360
                if (pointerAngle < 0) pointerAngle += 360

                val index = (pointerAngle / sweepAngle).toInt() % options.size
                onDecisionMade?.invoke(options[index])
            }
        })

        animator.start()
    }
}
