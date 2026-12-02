//Copyright (C) 2025 Voltual
// 本程序是自由软件：你可以根据自由软件基金会发布的 GNU 通用公共许可证第3版
//（或任意更新的版本）的条款重新分发和/或修改它。
//本程序是基于希望它有用而分发的，但没有任何担保；甚至没有适销性或特定用途适用性的隐含担保。
// 有关更多细节，请参阅 GNU 通用公共许可证。
//
// 你应该已经收到了一份 GNU 通用公共许可证的副本
// 如果没有，请查阅 <http://www.gnu.org/licenses/>.
package me.voltual.pyrolysis.core.ui.icons.mdi

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
import me.voltual.pyrolysis.core.ui.icons.MDI

private var _handCoin: ImageVector? = null

val MDI.HandCoin: ImageVector
    get() {
        if (_handCoin != null) {
            return _handCoin!!
        }
        _handCoin = ImageVector.Builder(
            name = "MDI.HandCoin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 1f,
                stroke = null,
                strokeAlpha = 1f,
                strokeLineWidth = 1f,
                strokeLineCap = StrokeCap.Butt,
                strokeLineJoin = StrokeJoin.Miter,
                strokeLineMiter = 1f,
                pathFillType = PathFillType.NonZero
            ) {
                moveTo(15f, 4f)
                arcTo(6f, 6f, 0f, isMoreThanHalf = false, isPositiveArc = true, 21f, 10f)
                arcTo(6f, 6f, 0f, isMoreThanHalf = false, isPositiveArc = true, 15f, 16f)
                arcTo(6f, 6f, 0f, isMoreThanHalf = false, isPositiveArc = true, 9f, 10f)
                arcTo(6f, 6f, 0f, isMoreThanHalf = false, isPositiveArc = true, 15f, 4f)
                moveTo(15f, 6f)
                arcTo(4f, 4f, 0f, isMoreThanHalf = false, isPositiveArc = false, 11f, 10f)
                arcTo(4f, 4f, 0f, isMoreThanHalf = false, isPositiveArc = false, 15f, 14f)
                arcTo(4f, 4f, 0f, isMoreThanHalf = false, isPositiveArc = false, 19f, 10f)
                arcTo(4f, 4f, 0f, isMoreThanHalf = false, isPositiveArc = false, 15f, 6f)
                moveTo(14.5f, 7.5f)
                horizontalLineTo(15.5f)
                verticalLineTo(8f)
                horizontalLineTo(16.5f)
                verticalLineTo(9f)
                horizontalLineTo(14f)
                verticalLineTo(9.5f)
                horizontalLineTo(15.5f)
                arcTo(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, 16.5f, 10.5f)
                verticalLineTo(11.5f)
                arcTo(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, 15.5f, 12.5f)
                verticalLineTo(13f)
                horizontalLineTo(14.5f)
                verticalLineTo(12.5f)
                horizontalLineTo(13.5f)
                verticalLineTo(11.5f)
                horizontalLineTo(16f)
                verticalLineTo(11f)
                horizontalLineTo(14.5f)
                arcTo(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, 13.5f, 10f)
                verticalLineTo(9f)
                arcTo(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, 14.5f, 8f)
                verticalLineTo(7.5f)
                moveTo(1f, 14f)
                horizontalLineTo(4f)
                lineTo(9.23f, 16.09f)
                curveTo(9.67f, 16.27f, 10.15f, 16.36f, 10.64f, 16.36f)
                horizontalLineTo(17f)
                arcTo(2f, 2f, 0f, isMoreThanHalf = false, isPositiveArc = true, 19f, 18.36f)
                curveTo(19f, 19.07f, 18.63f, 19.72f, 18.03f, 20.09f)
                lineTo(13.86f, 22.69f)
                curveTo(13.23f, 23.08f, 12.5f, 23.29f, 11.76f, 23.29f)
                horizontalLineTo(1f)
                verticalLineTo(14f)
                close()
            }
        }.build()
        return _handCoin!!
    }